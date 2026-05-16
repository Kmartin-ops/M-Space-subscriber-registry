package com.mspace.bean;

import com.mspace.dao.SubscriberDAO;
import com.mspace.model.Subscriber;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.List;

@ManagedBean(name = "subscriberBean")
@ViewScoped
public class SubscriberBean implements Serializable {

    private static final long serialVersionUID = 1L;


    private List<Subscriber> subscribers;
    private Subscriber newSubscriber;
    private Subscriber selected;

    private static final String PHONE_FORMAT_MSG =
            "Phone must start with 254 followed by 9 digits (12 digits total, e.g. 254712345678).";

    private final SubscriberDAO dao = new SubscriberDAO();


    @PostConstruct
    public void init() {
        newSubscriber = new Subscriber();
        selected = new Subscriber();
        loadSubscribers();
    }

    public void loadSubscribers() {
        try {
            subscribers = dao.findAll();
        } catch (Exception e) {
            addError("Could not load subscribers: " + e.getMessage());
        }
    }

    public void addSubscriber() {
        if (!newSubscriber.getPhone().matches("^254\\d{9}$")) {
            addError(PHONE_FORMAT_MSG);
            return;
        }
        try {
            dao.create(newSubscriber);
            addInfo("Subscriber '" + newSubscriber.getFullName() + "' added!");
            newSubscriber = new Subscriber();
            loadSubscribers();
        } catch (Exception e) {
            e.printStackTrace();
            addError("Failed to add: " + e.getMessage());
        }
    }

    public void prepareEdit(Subscriber s) {
        selected = new Subscriber(
                s.getId(),
                s.getFullName(),
                s.getPhone(),
                s.getStatus()
        );
    }


    public void updateSubscriber() {
        if (!selected.getPhone().matches("^254\\d{9}$")) {
            addError(PHONE_FORMAT_MSG);
            return;
        }
        try {
            dao.update(selected);
            addInfo("Subscriber updated successfully.");
            loadSubscribers();
        } catch (Exception e) {
            addError("Failed to update: " + e.getMessage());
        }
    }


    public void deleteSubscriber(int id) {
        try {
            dao.delete(id);
            addInfo("Subscriber deleted.");
            loadSubscribers();
        } catch (Exception e) {
            addError("Failed to delete: " + e.getMessage());
        }
    }


    private void addInfo(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Success", msg));
    }

    private void addError(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", msg));
    }



    public List<Subscriber> getSubscribers() { return subscribers; }

    public Subscriber getNewSubscriber() { return newSubscriber; }
    public void setNewSubscriber(Subscriber s) { this.newSubscriber = s; }

    public Subscriber getSelected() { return selected; }
    public void setSelected(Subscriber s) { this.selected = s; }
}
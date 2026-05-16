 package com.mspace.model;

import java.io.Serializable;

public class Subscriber implements Serializable {

    private static final long serialVersionUID = 1L;

    private int    id;
    private String fullName;
    private String phone;
    private String status;

    public Subscriber() {}

    public Subscriber(int id, String fullName, String phone, String status) {
        this.id       = id;
        this.fullName = fullName;
        this.phone    = phone;
        this.status   = status;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

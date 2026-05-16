package com.mspace.dao;

import com.mspace.model.Subscriber;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubscriberDAO {


    public void create(Subscriber s) throws Exception {
        String sql = "INSERT INTO subscribers (full_name, phone, status) " +
                "VALUES (?, ?, ?)";
        Connection connection = null;
        PreparedStatement psStmt = null;
        try {
            connection = DBUtil.getConnection();
            psStmt  = connection.prepareStatement(sql);
            psStmt.setString(1, s.getFullName());
            psStmt.setString(2, s.getPhone());
            psStmt.setString(3, s.getStatus());
            psStmt.executeUpdate();
        } finally {
            close(psStmt, connection);
        }
    }


    public List<Subscriber> findAll() throws Exception {
        String sql = "SELECT id, full_name, phone, status " +
                "FROM subscribers ORDER BY id DESC";
        List<Subscriber> list = new ArrayList<>();
        Connection connection = null;
        PreparedStatement psStmt = null;
        ResultSet resultSet = null;
        try {
            connection = DBUtil.getConnection();
            psStmt   = connection.prepareStatement(sql);
            resultSet   = psStmt.executeQuery();
            while (resultSet.next()) {
                Subscriber s = new Subscriber(
                        resultSet.getInt("id"),
                        resultSet.getString("full_name"),
                        resultSet.getString("phone"),
                        resultSet.getString("status")
                );
                list.add(s);
            }
        } finally {
            close(resultSet, psStmt, connection);
        }
        return list;
    }


    public void update(Subscriber s) throws Exception {
        String sql = "UPDATE subscribers SET full_name=?, phone=?, status=? " +
                "WHERE id=?";
        Connection connection = null;
        PreparedStatement psStmt = null;
        try {
            connection = DBUtil.getConnection();
            psStmt   = connection.prepareStatement(sql);
            psStmt.setString(1, s.getFullName());
            psStmt.setString(2, s.getPhone());
            psStmt.setString(3, s.getStatus());
            psStmt.setInt(4,    s.getId());
            psStmt.executeUpdate();
        } finally {
            close(psStmt, connection);
        }
    }


    public void delete(int id) throws Exception {
        String sql = "DELETE FROM subscribers WHERE id = ?";
        Connection connection = null;
        PreparedStatement psStmt = null;
        try {
            connection = DBUtil.getConnection();
            psStmt  = connection.prepareStatement(sql);
            psStmt.setInt(1, id);
            psStmt.executeUpdate();
        } finally {
            close(psStmt, connection);
        }
    }



    private void close(PreparedStatement psStmt, Connection connection) {
        close(null, psStmt, connection);
    }

    private void close(ResultSet resultSet,
                       PreparedStatement psStmt,
                       Connection connection) {

        try {
            if (resultSet != null) {
                resultSet.close();
            }
        } catch (SQLException ignored) {
        }

        try {
            if (psStmt != null) {
                psStmt.close();
            }
        } catch (SQLException ignored) {
        }

        try {
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException ignored) {
        }
    }
}
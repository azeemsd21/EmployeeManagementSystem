package com.employee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.employee.model.Employee;
import com.employee.util.DBConnection;

public class EmployeeDAO {

    // -------------------- Login --------------------

    public boolean validateAdmin(String username, String password) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }

    // -------------------- Add Employee --------------------

    public boolean addEmployee(Employee emp) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employee(emp_id,name,email,phone,department,designation,salary,joining_date) VALUES(?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getPhone());
            ps.setString(5, emp.getDepartment());
            ps.setString(6, emp.getDesignation());
            ps.setDouble(7, emp.getSalary());
            ps.setString(8, emp.getJoiningDate());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }

    // -------------------- View Employees --------------------

    public ArrayList<Employee> getAllEmployees() {

        ArrayList<Employee> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee emp = new Employee();

                emp.setId(rs.getInt("id"));
                emp.setEmpId(rs.getString("emp_id"));
                emp.setName(rs.getString("name"));
                emp.setEmail(rs.getString("email"));
                emp.setPhone(rs.getString("phone"));
                emp.setDepartment(rs.getString("department"));
                emp.setDesignation(rs.getString("designation"));
                emp.setSalary(rs.getDouble("salary"));
                emp.setJoiningDate(rs.getString("joining_date"));

                list.add(emp);

            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;

    }

    // -------------------- Get Employee By Id --------------------

    public Employee getEmployeeById(int id) {

        Employee emp = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                emp = new Employee();

                emp.setId(rs.getInt("id"));
                emp.setEmpId(rs.getString("emp_id"));
                emp.setName(rs.getString("name"));
                emp.setEmail(rs.getString("email"));
                emp.setPhone(rs.getString("phone"));
                emp.setDepartment(rs.getString("department"));
                emp.setDesignation(rs.getString("designation"));
                emp.setSalary(rs.getDouble("salary"));
                emp.setJoiningDate(rs.getString("joining_date"));

            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return emp;

    }

    // -------------------- Update Employee --------------------

    public boolean updateEmployee(Employee emp) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE employee SET emp_id=?,name=?,email=?,phone=?,department=?,designation=?,salary=?,joining_date=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getPhone());
            ps.setString(5, emp.getDepartment());
            ps.setString(6, emp.getDesignation());
            ps.setDouble(7, emp.getSalary());
            ps.setString(8, emp.getJoiningDate());
            ps.setInt(9, emp.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;

    }

    // -------------------- Delete Employee --------------------

    public boolean deleteEmployee(int id) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM employee WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;

    }

    // -------------------- Search Employee --------------------

    public ArrayList<Employee> searchEmployee(String keyword) {

        ArrayList<Employee> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee WHERE emp_id LIKE ? OR name LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee emp = new Employee();

                emp.setId(rs.getInt("id"));
                emp.setEmpId(rs.getString("emp_id"));
                emp.setName(rs.getString("name"));
                emp.setEmail(rs.getString("email"));
                emp.setPhone(rs.getString("phone"));
                emp.setDepartment(rs.getString("department"));
                emp.setDesignation(rs.getString("designation"));
                emp.setSalary(rs.getDouble("salary"));
                emp.setJoiningDate(rs.getString("joining_date"));

                list.add(emp);

            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;

    }

}
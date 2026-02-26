package db;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderHeader {

    private int id;
    private Date date;
    private String status;
    private int customerId;
    private int employeeId;
    private String customerName;
    
    private double totalAmount;

    private List<OrderDetail> details;

    public OrderHeader() {
        this.details = new ArrayList<>();
    }

    public int getId() {
        return id;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    // ✅ GET / SET totalAmount
    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<OrderDetail> getDetails() {
        return details;
    }

    public void setDetails(List<OrderDetail> details) {
        this.details = details;
    }

    public void add(OrderDetail orderDetail) {
        this.details.add(orderDetail);
    }
}

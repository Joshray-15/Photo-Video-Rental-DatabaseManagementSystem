package org.example;

public class Customer {
    private String customer_id;
    private String customer_name;
    private String dob;
    private String contact_info;
    private String id_type;

    public Customer(String cust_id, String cust_name, String dob, String contact_info, String id_type) {
        this.customer_id = cust_id;
        this.customer_name = cust_name;
        this.dob = dob;
        this.contact_info = contact_info;
        this.id_type = id_type;
    }

    public String getCustomer_id(){
        return this.customer_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getContact_info() {
        return contact_info;
    }

    public String getDob() {
        return dob;
    }

    public String getId_type() {
        return id_type;
    }
    public void setCustomer_id(String custId) {
        this.customer_id = custId;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setContact_info(String contact_info) {
        this.contact_info = contact_info;
    }

    public void setId_type(String id_type) {
        this.id_type = id_type;
    }
}

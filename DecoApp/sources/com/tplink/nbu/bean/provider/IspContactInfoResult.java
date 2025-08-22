package com.tplink.nbu.bean.provider;

import java.util.ArrayList;
import java.util.List;

public class IspContactInfoResult {
    private String company;
    private List<String> email = new ArrayList();
    private List<String> phoneNumber = new ArrayList();
    private List<String> serviceTime = new ArrayList();

    public String getCompany() {
        return this.company;
    }

    public List<String> getEmail() {
        return this.email;
    }

    public List<String> getPhoneNumber() {
        return this.phoneNumber;
    }

    public List<String> getServiceTime() {
        return this.serviceTime;
    }

    public void setCompany(String str) {
        this.company = str;
    }

    public void setEmail(List<String> list) {
        this.email = list;
    }

    public void setPhoneNumber(List<String> list) {
        this.phoneNumber = list;
    }

    public void setServiceTime(List<String> list) {
        this.serviceTime = list;
    }
}

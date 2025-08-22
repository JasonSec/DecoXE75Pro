package com.tplink.tpm5.component.antivirus.tm.repository.bo;

public class CategoryOrRuleBean {

    /* renamed from: id  reason: collision with root package name */
    private String f59916id;
    private String name;

    public CategoryOrRuleBean() {
    }

    public CategoryOrRuleBean(String str, String str2) {
        this.f59916id = str;
        this.name = str2;
    }

    public String getId() {
        return this.f59916id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(String str) {
        this.f59916id = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}

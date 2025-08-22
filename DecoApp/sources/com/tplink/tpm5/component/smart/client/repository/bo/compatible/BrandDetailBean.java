package com.tplink.tpm5.component.smart.client.repository.bo.compatible;

import java.io.Serializable;
import ob.a;
import org.json.JSONObject;

public class BrandDetailBean implements Serializable {
    private String category;
    private String model;
    private String protocol;

    public BrandDetailBean() {
    }

    public BrandDetailBean(JSONObject jSONObject) {
        this.category = jSONObject.optString("category");
        this.protocol = jSONObject.optString("protocol");
        this.model = jSONObject.optString(a.e.f49635i);
    }

    public String getCategory() {
        return this.category;
    }

    public String getModel() {
        return this.model;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setProtocol(String str) {
        this.protocol = str;
    }
}

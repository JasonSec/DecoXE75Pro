package com.tplink.tpm5.component.smart.client.repository.bo.compatible;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import ob.a;
import org.json.JSONArray;
import org.json.JSONObject;

public class BrandInfoBean implements Serializable {
    private String brand;
    @SerializedName("detail")
    private List<BrandDetailBean> brand_detail_List = new ArrayList();
    private List<String> model_list = new ArrayList();
    @Expose(deserialize = false, serialize = false)
    private IotBrandVendor vendor;

    public BrandInfoBean() {
    }

    public BrandInfoBean(JSONObject jSONObject) {
        String optString = jSONObject.optString(a.e.f49634h);
        this.brand = optString;
        this.vendor = IotBrandVendor.fromString(optString);
        this.brand_detail_List.clear();
        this.model_list.clear();
        JSONArray optJSONArray = jSONObject.optJSONArray(AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_DETAIL);
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            this.brand_detail_List.add(new BrandDetailBean(optJSONArray.optJSONObject(i10)));
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("model_list");
        for (int i11 = 0; i11 < optJSONArray2.length(); i11++) {
            this.model_list.add(optJSONArray2.optString(i11));
        }
    }

    public String getBrand() {
        return this.brand;
    }

    public List<BrandDetailBean> getBrand_detail_List() {
        return this.brand_detail_List;
    }

    public List<String> getModel_list() {
        return this.model_list;
    }

    public IotBrandVendor getVendor() {
        return this.vendor;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setBrand_detail_List(List<BrandDetailBean> list) {
        this.brand_detail_List = list;
    }

    public void setModel_list(List<String> list) {
        this.model_list = list;
    }

    public void setVendor(IotBrandVendor iotBrandVendor) {
        this.vendor = iotBrandVendor;
    }
}

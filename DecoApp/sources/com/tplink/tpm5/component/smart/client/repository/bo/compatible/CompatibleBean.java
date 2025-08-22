package com.tplink.tpm5.component.smart.client.repository.bo.compatible;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class CompatibleBean implements Serializable {
    private List<BrandInfoBean> data;
    private long timestamp;
    private int version;

    public CompatibleBean() {
        this.data = new ArrayList();
        this.version = -1;
    }

    public CompatibleBean(JSONObject jSONObject) {
        this.data = new ArrayList();
        this.version = jSONObject.optInt("version");
        this.timestamp = jSONObject.optLong("timestamp");
        this.data.clear();
        JSONArray optJSONArray = jSONObject.optJSONArray("data");
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            this.data.add(new BrandInfoBean(optJSONArray.optJSONObject(i10)));
        }
    }

    private String checkBrandName(String str) {
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            for (BrandInfoBean next : this.data) {
                if (next.getModel_list().contains(str)) {
                    Iterator<BrandDetailBean> it2 = next.getBrand_detail_List().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (it2.next().getModel().equals(str)) {
                                str2 = next.getBrand();
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        return str2;
    }

    private IotBrandVendor checkBrandVendor(String str) {
        IotBrandVendor iotBrandVendor = null;
        if (!TextUtils.isEmpty(str)) {
            for (BrandInfoBean next : this.data) {
                if (next.getModel_list().contains(str)) {
                    Iterator<BrandDetailBean> it2 = next.getBrand_detail_List().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (it2.next().getModel().equals(str)) {
                                iotBrandVendor = next.getVendor();
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        return iotBrandVendor;
    }

    private String checkCategory(String str) {
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            for (BrandInfoBean next : this.data) {
                if (next.getModel_list().contains(str)) {
                    Iterator<BrandDetailBean> it2 = next.getBrand_detail_List().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        BrandDetailBean next2 = it2.next();
                        if (next2.getModel().equals(str)) {
                            str2 = next2.getCategory();
                            break;
                        }
                    }
                }
            }
        }
        return str2;
    }

    private boolean checkInCompatibilityList(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (BrandInfoBean model_list : this.data) {
                if (model_list.getModel_list().contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r0 = r2.indexOf("(");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String eraseBracket(java.lang.String r2) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L_0x001f
            java.lang.String r0 = "("
            boolean r1 = r2.contains(r0)
            if (r1 == 0) goto L_0x001f
            int r0 = r2.indexOf(r0)
            if (r0 <= 0) goto L_0x001f
            int r1 = r2.length()
            if (r0 >= r1) goto L_0x001f
            r1 = 0
            java.lang.String r2 = r2.substring(r1, r0)
        L_0x001f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.client.repository.bo.compatible.CompatibleBean.eraseBracket(java.lang.String):java.lang.String");
    }

    public String getCategoryByModel(String str) {
        String checkCategory = checkCategory(str);
        return TextUtils.isEmpty(checkCategory) ? checkCategory(eraseBracket(str)) : checkCategory;
    }

    public List<BrandInfoBean> getData() {
        return this.data;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isDeviceInCompatibilityList(String str) {
        boolean checkInCompatibilityList = checkInCompatibilityList(str);
        return !checkInCompatibilityList ? checkInCompatibilityList(eraseBracket(str)) : checkInCompatibilityList;
    }

    public String recognizeBrandNameByModel(String str) {
        String checkBrandName = checkBrandName(str);
        return TextUtils.isEmpty(checkBrandName) ? checkBrandName(eraseBracket(str)) : checkBrandName;
    }

    public IotBrandVendor recognizeBrandVendorByModel(String str) {
        IotBrandVendor checkBrandVendor = checkBrandVendor(str);
        return checkBrandVendor == null ? checkBrandVendor(eraseBracket(str)) : checkBrandVendor;
    }

    public void setData(List<BrandInfoBean> list) {
        this.data = list;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}

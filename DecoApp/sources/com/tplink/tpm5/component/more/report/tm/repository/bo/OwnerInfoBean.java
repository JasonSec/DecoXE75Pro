package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OwnerInfoBean implements Serializable {
    @SerializedName("app_web_list")
    private List<AppWebsiteBean> appWebList = new ArrayList();
    @SerializedName("forbidden_app_web_list")
    private List<ForbiddenAppWebsiteBean> forbiddenAppWebList = new ArrayList();
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("owner_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String ownerName;

    public List<AppWebsiteBean> getAppWebList() {
        return this.appWebList;
    }

    public List<ForbiddenAppWebsiteBean> getForbiddenAppWebList() {
        return this.forbiddenAppWebList;
    }

    public String getName() {
        return this.ownerName;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setAppWebList(List<AppWebsiteBean> list) {
        this.appWebList = list;
    }

    public void setForbiddenAppWebList(List<ForbiddenAppWebsiteBean> list) {
        this.forbiddenAppWebList = list;
    }

    public void setName(String str) {
        this.ownerName = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}

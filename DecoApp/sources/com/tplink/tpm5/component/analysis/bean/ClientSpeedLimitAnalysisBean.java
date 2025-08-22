package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.b;

public class ClientSpeedLimitAnalysisBean {
    private EnumIotCategoryType category;
    @SerializedName("client_type")
    private String clientType;
    private int download;
    private EnumIotModuleType module;
    private int upload;

    public ClientSpeedLimitAnalysisBean(IotClientBean iotClientBean) {
        this.category = x.g(iotClientBean.getCategory());
        this.module = x.h(iotClientBean.getModule());
        this.download = iotClientBean.getSpeedLimit().getDownSpeed();
        this.upload = iotClientBean.getSpeedLimit().getUpSpeed();
    }

    public ClientSpeedLimitAnalysisBean(ClientBean clientBean) {
        this.clientType = b.Q(clientBean);
        this.download = clientBean.getSpeedLimit().getDownload().getSpeed();
        this.upload = clientBean.getSpeedLimit().getUpload().getSpeed();
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public String getClientType() {
        return this.clientType;
    }

    public int getDownload() {
        return this.download;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public int getUpload() {
        return this.upload;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setDownload(int i10) {
        this.download = i10;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }

    public void setUpload(int i10) {
        this.upload = i10;
    }

    public String toString() {
        return rd.b.a().z(this);
    }
}

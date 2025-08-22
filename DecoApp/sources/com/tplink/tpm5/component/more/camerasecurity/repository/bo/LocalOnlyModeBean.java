package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class LocalOnlyModeBean {
    @SerializedName("camera_list")
    private List<CameraClientBean> cameraList;
    private Boolean enable;

    public LocalOnlyModeBean() {
    }

    public LocalOnlyModeBean(Boolean bool, List<CameraClientBean> list) {
        this.enable = bool;
        this.cameraList = list;
    }

    public List<CameraClientBean> getCameraList() {
        return this.cameraList;
    }

    public Boolean isEnable() {
        return this.enable;
    }

    public void merge(LocalOnlyModeBean localOnlyModeBean) {
        if (localOnlyModeBean != null) {
            Boolean bool = localOnlyModeBean.enable;
            if (bool != null) {
                this.enable = bool;
            }
            List<CameraClientBean> list = localOnlyModeBean.cameraList;
            if (list != null) {
                this.cameraList = list;
            }
        }
    }

    public void setCameraList(List<CameraClientBean> list) {
        this.cameraList = list;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}

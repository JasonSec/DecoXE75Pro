package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public class CameraSecurityBean {
    @SerializedName("home_mode")
    private HomeModeBean homeMode;
    @SerializedName("home_mode_camera_max_count")
    private Integer homeModeCameraMaxCount;
    @SerializedName("local_only_mode")
    private LocalOnlyModeBean localOnlyMode;
    @SerializedName("local_only_mode_camera_max_count")
    private Integer localOnlyModeCameraMaxCount;
    @SerializedName("trigger_client_max_count")
    private Integer triggerClientMaxCount;

    private boolean isHomeModeSetAutoBlock() {
        HomeModeBean homeModeBean = this.homeMode;
        return (homeModeBean == null || homeModeBean.getAutoBlock() == null || this.homeMode.getAutoBlock().getTriggerClientList() == null || this.homeMode.getAutoBlock().getTriggerClientList().isEmpty()) ? false : true;
    }

    private boolean isHomeModeSetTimingBlock() {
        HomeModeBean homeModeBean = this.homeMode;
        return (homeModeBean == null || homeModeBean.getTimingBlock() == null || this.homeMode.getTimingBlock().getEnable() == null || !Boolean.TRUE.equals(this.homeMode.getTimingBlock().getEnable())) ? false : true;
    }

    public CameraClientBean getCameraByMac(String str) {
        if (getHomeModeClients() == null) {
            return null;
        }
        for (CameraClientBean next : getHomeModeClients()) {
            if (Objects.equals(str, next.getMac())) {
                return next;
            }
        }
        return null;
    }

    public HomeModeBean getHomeMode() {
        return this.homeMode;
    }

    public Integer getHomeModeCameraMaxCount() {
        return this.homeModeCameraMaxCount;
    }

    public List<CameraClientBean> getHomeModeClients() {
        HomeModeBean homeModeBean = this.homeMode;
        if (homeModeBean != null) {
            return homeModeBean.getCameraList();
        }
        return null;
    }

    public List<CameraClientBean> getLocalOnlyClients() {
        LocalOnlyModeBean localOnlyModeBean = this.localOnlyMode;
        if (localOnlyModeBean != null) {
            return localOnlyModeBean.getCameraList();
        }
        return null;
    }

    public LocalOnlyModeBean getLocalOnlyMode() {
        return this.localOnlyMode;
    }

    public Integer getLocalOnlyModeCameraMaxCount() {
        return this.localOnlyModeCameraMaxCount;
    }

    public Integer getTriggerClientMaxCount() {
        return this.triggerClientMaxCount;
    }

    public boolean isHomeEffective() {
        HomeModeBean homeModeBean = this.homeMode;
        return homeModeBean != null && "blocked".equals(homeModeBean.getStatus());
    }

    public boolean isHomeModeOn() {
        HomeModeBean homeModeBean = this.homeMode;
        return (homeModeBean == null || homeModeBean.getCameraList() == null || this.homeMode.getCameraList().isEmpty()) ? false : true;
    }

    public boolean isHomeModeSetBlockSchedule() {
        return isHomeModeSetTimingBlock() || isHomeModeSetAutoBlock();
    }

    public boolean isLocalOnlyOn() {
        LocalOnlyModeBean localOnlyModeBean = this.localOnlyMode;
        return (localOnlyModeBean == null || localOnlyModeBean.isEnable() == null || !this.localOnlyMode.isEnable().booleanValue()) ? false : true;
    }

    public void merge(CameraSecurityBean cameraSecurityBean) {
        if (cameraSecurityBean != null) {
            HomeModeBean homeModeBean = this.homeMode;
            if (homeModeBean != null) {
                homeModeBean.merge(cameraSecurityBean.homeMode);
            } else {
                this.homeMode = cameraSecurityBean.homeMode;
            }
            LocalOnlyModeBean localOnlyModeBean = this.localOnlyMode;
            LocalOnlyModeBean localOnlyModeBean2 = cameraSecurityBean.localOnlyMode;
            if (localOnlyModeBean != null) {
                localOnlyModeBean.merge(localOnlyModeBean2);
            } else {
                this.localOnlyMode = localOnlyModeBean2;
            }
        }
    }

    public void setHomeMode(HomeModeBean homeModeBean) {
        this.homeMode = homeModeBean;
    }

    public void setHomeModeCameraMaxCount(Integer num) {
        this.homeModeCameraMaxCount = num;
    }

    public void setLocalOnlyMode(LocalOnlyModeBean localOnlyModeBean) {
        this.localOnlyMode = localOnlyModeBean;
    }

    public void setLocalOnlyModeCameraMaxCount(Integer num) {
        this.localOnlyModeCameraMaxCount = num;
    }

    public void setTriggerClientMaxCount(Integer num) {
        this.triggerClientMaxCount = num;
    }
}

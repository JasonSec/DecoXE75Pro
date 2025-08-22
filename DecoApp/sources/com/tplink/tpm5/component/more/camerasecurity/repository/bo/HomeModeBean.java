package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HomeModeBean {
    @SerializedName("auto_block")
    private AutoBlockBean autoBlock;
    @SerializedName("camera_list")
    private List<CameraClientBean> cameraList;
    @SerializedName("internet_blocked")
    private Boolean internetBlocked;
    private String status;
    @SerializedName("timing_block")
    private TimeBlockBean timingBlock;

    public HomeModeBean() {
    }

    public HomeModeBean(String str, Boolean bool, TimeBlockBean timeBlockBean, AutoBlockBean autoBlockBean, List<CameraClientBean> list) {
        this.status = str;
        this.internetBlocked = bool;
        this.timingBlock = timeBlockBean;
        this.autoBlock = autoBlockBean;
        this.cameraList = list;
    }

    public AutoBlockBean getAutoBlock() {
        return this.autoBlock;
    }

    public List<CameraClientBean> getCameraList() {
        return this.cameraList;
    }

    public String getStatus() {
        return this.status;
    }

    public TimeBlockBean getTimingBlock() {
        return this.timingBlock;
    }

    public Boolean isInternetBlocked() {
        return this.internetBlocked;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0018, code lost:
        r0 = r2.autoBlock;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isTimeBlockOff() {
        /*
            r2 = this;
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean r0 = r2.timingBlock
            if (r0 == 0) goto L_0x0018
            java.lang.Boolean r0 = r0.getEnable()
            if (r0 == 0) goto L_0x0018
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean r1 = r2.timingBlock
            java.lang.Boolean r1 = r1.getEnable()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002f
        L_0x0018:
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean r0 = r2.autoBlock
            if (r0 == 0) goto L_0x0031
            java.util.List r0 = r0.getTriggerClientList()
            if (r0 == 0) goto L_0x0031
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean r0 = r2.autoBlock
            java.util.List r0 = r0.getTriggerClientList()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x002f
            goto L_0x0031
        L_0x002f:
            r0 = 0
            goto L_0x0032
        L_0x0031:
            r0 = 1
        L_0x0032:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean.isTimeBlockOff():boolean");
    }

    public void merge(HomeModeBean homeModeBean) {
        if (homeModeBean != null) {
            Boolean bool = homeModeBean.internetBlocked;
            if (bool != null) {
                this.internetBlocked = bool;
                if (Boolean.TRUE.equals(homeModeBean.internetBlocked)) {
                    this.status = "blocked";
                }
            }
            TimeBlockBean timeBlockBean = homeModeBean.timingBlock;
            if (timeBlockBean != null) {
                this.timingBlock = timeBlockBean;
            }
            AutoBlockBean autoBlockBean = homeModeBean.autoBlock;
            if (autoBlockBean != null) {
                this.autoBlock = autoBlockBean;
            }
            List<CameraClientBean> list = homeModeBean.cameraList;
            if (list != null) {
                this.cameraList = list;
            }
        }
    }

    public void setAutoBlock(AutoBlockBean autoBlockBean) {
        this.autoBlock = autoBlockBean;
    }

    public void setCameraList(List<CameraClientBean> list) {
        this.cameraList = list;
    }

    public void setInternetBlocked(Boolean bool) {
        this.internetBlocked = bool;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTimingBlock(TimeBlockBean timeBlockBean) {
        this.timingBlock = timeBlockBean;
    }
}

package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import java.util.List;

public class DeviceAnalysisBean {
    @SerializedName("connection_type")
    private List<EnumConnectionType> connectionType;
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("easymesh_role")
    private EnumEasyMeshRole easyMeshRole;
    @SerializedName("group_status")
    private EnumGroupStatus groupStatus;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    @SerializedName("inet_status")
    private EnumDeviceInetStatus inetStatus;
    private boolean main;
    @SerializedName("software_ver")
    private String softwareVer;

    public DeviceAnalysisBean(TMPDeviceBaseBean tMPDeviceBaseBean) {
        this.deviceModel = tMPDeviceBaseBean.getDeviceModel();
        this.main = EnumDeviceRole.ROLE_MASTER.equals(tMPDeviceBaseBean.getRole());
        this.hardwareVer = tMPDeviceBaseBean.getHardwareVer();
        this.softwareVer = tMPDeviceBaseBean.getSoftwareVer();
        this.inetStatus = tMPDeviceBaseBean.getInetStatus();
        this.groupStatus = tMPDeviceBaseBean.getGroupStatus();
        this.connectionType = tMPDeviceBaseBean.getConnectionTypes();
        this.easyMeshRole = tMPDeviceBaseBean.getEasymeshRole();
    }

    public List<EnumConnectionType> getConnectionType() {
        return this.connectionType;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public EnumEasyMeshRole getEasyMeshRole() {
        return this.easyMeshRole;
    }

    public EnumGroupStatus getGroupStatus() {
        return this.groupStatus;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public EnumDeviceInetStatus getInetStatus() {
        return this.inetStatus;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public boolean isMain() {
        return this.main;
    }

    public void setConnectionType(List<EnumConnectionType> list) {
        this.connectionType = list;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setEasyMeshRole(EnumEasyMeshRole enumEasyMeshRole) {
        this.easyMeshRole = enumEasyMeshRole;
    }

    public void setGroupStatus(EnumGroupStatus enumGroupStatus) {
        this.groupStatus = enumGroupStatus;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setInetStatus(EnumDeviceInetStatus enumDeviceInetStatus) {
        this.inetStatus = enumDeviceInetStatus;
    }

    public void setMain(boolean z10) {
        this.main = z10;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }
}

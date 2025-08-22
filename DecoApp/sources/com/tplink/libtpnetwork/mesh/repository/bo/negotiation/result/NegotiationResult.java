package com.tplink.libtpnetwork.mesh.repository.bo.negotiation.result;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumWorkingStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.EcoModeStatusBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationGroupBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationGroupDeserializer;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import java.util.ArrayList;
import java.util.List;

public class NegotiationResult {
    @SerializedName("alert_operation_mode_switch")
    private boolean alertOperationModeSwitch = true;
    @SerializedName("component_list")
    private List<NegotiationComponentBean> componentList = new ArrayList();
    @SerializedName("device_color")
    private String deviceColor;
    @SerializedName("easymesh_role")
    private EnumEasyMeshRole easyMeshRole;
    @SerializedName("eco_mode_advanced_status")
    private String ecoModeAdvancedStatus;
    @SerializedName("eco_mode_status")
    private EcoModeStatusBean ecoModeStatus = new EcoModeStatusBean();
    @SerializedName("extra_isp")
    private ProviderExtraBean extraISP;
    @SerializedName("front_modem")
    private String frontModem;
    @SerializedName("group_data")
    @JsonAdapter(NegotiationGroupDeserializer.class)
    private NegotiationGroupBean groupData;
    @SerializedName("operation_mode")
    private EnumOperationMode operationMode = EnumOperationMode.MODE_ROUTER;
    private AccountRegionBean region;
    @SerializedName("topology_limit")
    private Boolean topologyLimit;
    @SerializedName("working_status")
    private EnumWorkingStatus workingStatus = EnumWorkingStatus.WELL;

    public List<NegotiationComponentBean> getComponentList() {
        return this.componentList;
    }

    public String getDeviceColor() {
        return this.deviceColor;
    }

    public EnumEasyMeshRole getEasyMeshRole() {
        return this.easyMeshRole;
    }

    public String getEcoModeAdvancedStatus() {
        return this.ecoModeAdvancedStatus;
    }

    public EcoModeStatusBean getEcoModeStatus() {
        return this.ecoModeStatus;
    }

    public ProviderExtraBean getExtraISP() {
        return this.extraISP;
    }

    public String getFrontModem() {
        return this.frontModem;
    }

    public NegotiationGroupBean getGroupData() {
        return this.groupData;
    }

    public EnumOperationMode getOperationMode() {
        return this.operationMode;
    }

    public AccountRegionBean getRegion() {
        return this.region;
    }

    public Boolean getTopologyLimit() {
        return this.topologyLimit;
    }

    public EnumWorkingStatus getWorkingStatus() {
        return this.workingStatus;
    }

    public boolean isAlertOperationModeSwitch() {
        return this.alertOperationModeSwitch;
    }

    public void setAlertOperationModeSwitch(boolean z10) {
        this.alertOperationModeSwitch = z10;
    }

    public void setComponentList(List<NegotiationComponentBean> list) {
        this.componentList = list;
    }

    public void setDeviceColor(String str) {
        this.deviceColor = str;
    }

    public void setEasyMeshRole(EnumEasyMeshRole enumEasyMeshRole) {
        this.easyMeshRole = enumEasyMeshRole;
    }

    public void setEcoModeAdvancedStatus(String str) {
        this.ecoModeAdvancedStatus = str;
    }

    public void setEcoModeStatus(EcoModeStatusBean ecoModeStatusBean) {
        this.ecoModeStatus = ecoModeStatusBean;
    }

    public void setExtraISP(ProviderExtraBean providerExtraBean) {
        this.extraISP = providerExtraBean;
    }

    public void setFrontModem(String str) {
        this.frontModem = str;
    }

    public void setGroupData(NegotiationGroupBean negotiationGroupBean) {
        this.groupData = negotiationGroupBean;
    }

    public void setOperationMode(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }

    public void setRegion(AccountRegionBean accountRegionBean) {
        this.region = accountRegionBean;
    }

    public void setTopologyLimit(Boolean bool) {
        this.topologyLimit = bool;
    }

    public void setWorkingStatus(EnumWorkingStatus enumWorkingStatus) {
        this.workingStatus = enumWorkingStatus;
    }
}

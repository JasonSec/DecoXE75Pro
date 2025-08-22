package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class QsVoipBean implements Serializable {
    private static final long serialVersionUID = -3409454462300440747L;
    @SerializedName("atm_encap")
    private String atmEncap;
    @SerializedName("bind_to_internet")
    private Boolean bindToInternet;
    @SerializedName("dial_type")
    private String dialType;
    @SerializedName("xdsl_mode")
    private String mode;
    private Integer priority;
    private Integer vci;
    @SerializedName("vlan_id")
    private Integer vlanId;
    private Integer vpi;
    private Integer vtag;

    public String getAtmEncap() {
        return this.atmEncap;
    }

    public Boolean getBindToInternet() {
        return this.bindToInternet;
    }

    public String getDialType() {
        return this.dialType;
    }

    public String getMode() {
        return this.mode;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public Integer getVci() {
        return this.vci;
    }

    public Integer getVlanId() {
        return this.vlanId;
    }

    public Integer getVpi() {
        return this.vpi;
    }

    public Integer getVtag() {
        return this.vtag;
    }

    public void setAtmEncap(String str) {
        this.atmEncap = str;
    }

    public void setBindToInternet(Boolean bool) {
        this.bindToInternet = bool;
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setVci(Integer num) {
        this.vci = num;
    }

    public void setVlanId(Integer num) {
        this.vlanId = num;
    }

    public void setVpi(Integer num) {
        this.vpi = num;
    }

    public void setVtag(Integer num) {
        this.vtag = num;
    }
}

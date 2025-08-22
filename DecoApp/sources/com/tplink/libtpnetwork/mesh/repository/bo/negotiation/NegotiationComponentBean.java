package com.tplink.libtpnetwork.mesh.repository.bo.negotiation;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import java.io.Serializable;

public class NegotiationComponentBean implements Serializable, Comparable<NegotiationComponentBean>, Cloneable {
    @SerializedName(alternate = {"component"}, value = "id")
    private EnumComponent componentId;
    @SerializedName("lock")
    private Integer lock;
    @SerializedName("ver_code")
    private int verCode;

    public NegotiationComponentBean() {
        this.componentId = EnumComponent.UNKNOWN;
    }

    public NegotiationComponentBean(EnumComponent enumComponent, int i10) {
        EnumComponent enumComponent2 = EnumComponent.UNKNOWN;
        this.componentId = enumComponent;
        this.verCode = i10;
    }

    public NegotiationComponentBean clone() {
        try {
            return (NegotiationComponentBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int compareTo(@NonNull NegotiationComponentBean negotiationComponentBean) {
        return this.verCode - negotiationComponentBean.verCode;
    }

    public EnumComponent getComponentId() {
        return this.componentId;
    }

    public Integer getLock() {
        return this.lock;
    }

    public int getVerCode() {
        return this.verCode;
    }

    public void setComponentId(EnumComponent enumComponent) {
        this.componentId = enumComponent;
    }

    public void setLock(Integer num) {
        this.lock = num;
    }

    public void setVerCode(int i10) {
        this.verCode = i10;
    }
}

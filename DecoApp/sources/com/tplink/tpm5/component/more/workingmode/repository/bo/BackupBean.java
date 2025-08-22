package com.tplink.tpm5.component.more.workingmode.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BackupBean implements Parcelable {
    public static final Parcelable.Creator<BackupBean> CREATOR = new Parcelable.Creator<BackupBean>() {
        public BackupBean createFromParcel(Parcel parcel) {
            return new BackupBean(parcel);
        }

        public BackupBean[] newArray(int i10) {
            return new BackupBean[i10];
        }
    };
    @SerializedName("auto_hide")
    private Boolean autoHide;
    @SerializedName("backup_component_list")
    private List<NegotiationComponentBean> backupComponentList = new ArrayList();
    private boolean enable;
    @SerializedName("fixed_wan_port")
    private Integer fixedWanPort;
    private EnumOperationMode mode;
    private String type;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BackupType {
        public static final String DSL_LTE = "dsl_lte";
        public static final String ETHERNET = "ethernet";
        public static final String LTE = "lte";
        public static final String MOBILE_5G = "mobile_5g";
    }

    public BackupBean() {
    }

    protected BackupBean(Parcel parcel) {
        int readInt = parcel.readInt();
        Integer num = null;
        this.mode = readInt == -1 ? null : EnumOperationMode.values()[readInt];
        this.type = parcel.readString();
        boolean z10 = false;
        this.enable = parcel.readByte() != 0;
        byte readByte = parcel.readByte();
        if (readByte == 0) {
            this.autoHide = null;
        } else {
            this.autoHide = Boolean.valueOf(readByte == 1 ? true : z10);
        }
        this.backupComponentList = (List) parcel.readSerializable();
        int readInt2 = parcel.readInt();
        this.fixedWanPort = readInt2 != -1 ? Integer.valueOf(readInt2) : num;
    }

    public BackupBean(EnumOperationMode enumOperationMode, String str, boolean z10) {
        this.mode = enumOperationMode;
        this.type = str;
        this.enable = z10;
    }

    public int describeContents() {
        return 0;
    }

    public Boolean getAutoHide() {
        return this.autoHide;
    }

    public List<NegotiationComponentBean> getBackupComponentList() {
        return this.backupComponentList;
    }

    public Set<EnumComponent> getBackupComponentSet() {
        HashSet hashSet = new HashSet();
        List<NegotiationComponentBean> list = this.backupComponentList;
        if (list != null && !list.isEmpty()) {
            for (NegotiationComponentBean componentId : this.backupComponentList) {
                hashSet.add(componentId.getComponentId());
            }
        }
        return hashSet;
    }

    public Integer getFixedWanPort() {
        return this.fixedWanPort;
    }

    public EnumOperationMode getMode() {
        return this.mode;
    }

    public String getType() {
        return this.type;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setAutoHide(Boolean bool) {
        this.autoHide = bool;
    }

    public void setBackupComponentList(List<NegotiationComponentBean> list) {
        this.backupComponentList = list;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setFixedWanPort(Integer num) {
        this.fixedWanPort = num;
    }

    public void setMode(EnumOperationMode enumOperationMode) {
        this.mode = enumOperationMode;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        EnumOperationMode enumOperationMode = this.mode;
        int i11 = -1;
        parcel.writeInt(enumOperationMode == null ? -1 : enumOperationMode.ordinal());
        parcel.writeString(this.type);
        parcel.writeByte(this.enable ? (byte) 1 : 0);
        Boolean bool = this.autoHide;
        parcel.writeByte(bool == null ? 0 : bool.booleanValue() ? (byte) 1 : 2);
        parcel.writeSerializable((Serializable) this.backupComponentList);
        Integer num = this.fixedWanPort;
        if (num != null) {
            i11 = num.intValue();
        }
        parcel.writeInt(i11);
    }
}

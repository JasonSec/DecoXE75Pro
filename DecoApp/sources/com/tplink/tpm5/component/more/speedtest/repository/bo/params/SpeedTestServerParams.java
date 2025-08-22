package com.tplink.tpm5.component.more.speedtest.repository.bo.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SpeedTestServerParams implements Parcelable {
    public static final Parcelable.Creator<SpeedTestServerParams> CREATOR = new Parcelable.Creator<SpeedTestServerParams>() {
        public SpeedTestServerParams createFromParcel(Parcel parcel) {
            return new SpeedTestServerParams(parcel);
        }

        public SpeedTestServerParams[] newArray(int i10) {
            return new SpeedTestServerParams[i10];
        }
    };
    @SerializedName("is_auto")
    private Boolean isAutoSelect;
    @SerializedName("type")
    private String modeType;
    @SerializedName("select_server_id_list")
    private List<String> selectServerIdList;
    @SerializedName("select_server_id")
    private String serverId;

    public SpeedTestServerParams() {
    }

    protected SpeedTestServerParams(Parcel parcel) {
        Boolean bool;
        byte readByte = parcel.readByte();
        if (readByte == 0) {
            bool = null;
        } else {
            bool = Boolean.valueOf(readByte != 1 ? false : true);
        }
        this.isAutoSelect = bool;
        this.serverId = parcel.readString();
    }

    public int describeContents() {
        return 0;
    }

    public Boolean getAutoSelect() {
        return this.isAutoSelect;
    }

    public String getModeType() {
        return this.modeType;
    }

    public List<String> getSelectServerIdList() {
        return this.selectServerIdList;
    }

    public String getServerId() {
        return this.serverId;
    }

    public void setAutoSelect(Boolean bool) {
        this.isAutoSelect = bool;
    }

    public void setModeType(String str) {
        this.modeType = str;
    }

    public void setSelectServerIdList(List<String> list) {
        this.selectServerIdList = list;
    }

    public void setServerId(String str) {
        this.serverId = str;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        Boolean bool = this.isAutoSelect;
        parcel.writeByte((byte) (bool == null ? 0 : bool.booleanValue() ? 1 : 2));
        parcel.writeString(this.serverId);
    }
}

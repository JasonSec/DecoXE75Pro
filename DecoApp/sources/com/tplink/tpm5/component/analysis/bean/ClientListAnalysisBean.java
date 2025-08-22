package com.tplink.tpm5.component.analysis.bean;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;
import com.tplink.tpm5.component.more.wan.view.InternetConnectionActivity;
import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.util.extensions.b;

public class ClientListAnalysisBean {
    @SerializedName("block_type")
    private String blockType;
    @SerializedName("client_count")
    private Integer clientCount;
    @SerializedName("client_type")
    private String clientType;
    @SerializedName("data_type")
    private String dataType;
    @SerializedName("network_type")
    private String networkType;
    private Boolean online;
    private SaveResultType saveResult;
    @SerializedName("sort_type")
    private String sortType;

    public ClientListAnalysisBean() {
    }

    public ClientListAnalysisBean(int i10, int i11, boolean z10) {
        this.sortType = transformSortType(i10);
        this.clientCount = Integer.valueOf(i11);
        this.dataType = transformDataType(z10);
    }

    public ClientListAnalysisBean(NetworkDeviceBean networkDeviceBean, SaveResultType saveResultType) {
        this.clientType = TextUtils.isEmpty(networkDeviceBean.getCustomClientType()) ? b.S(networkDeviceBean.getClientType()) : networkDeviceBean.getCustomClientType();
        this.online = Boolean.valueOf(networkDeviceBean.isOnline());
        this.networkType = networkDeviceBean.getInterfaceType();
        this.saveResult = saveResultType;
    }

    public ClientListAnalysisBean(Boolean bool, Boolean bool2) {
        if (bool != null) {
            this.dataType = transformDataType(bool.booleanValue());
        }
        if (bool2 != null) {
            this.blockType = transformBlockType(bool2.booleanValue());
        }
    }

    private String transformBlockType(boolean z10) {
        return z10 ? AccessControlModeBean.Mode.WHITE_LIST : "black_list";
    }

    private String transformDataType(boolean z10) {
        return z10 ? "offline_clients" : "online_clients";
    }

    private String transformSortType(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "client_name" : "mac_address" : "ip_address" : AddressReservationFragment.f32368u : InternetConnectionActivity.X : "network_type";
    }

    public String getBlockType() {
        return this.blockType;
    }

    public Integer getClientCount() {
        return this.clientCount;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public Boolean getOnline() {
        return this.online;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public String getSortType() {
        return this.sortType;
    }

    public void setBlockType(String str) {
        this.blockType = str;
    }

    public void setClientCount(Integer num) {
        this.clientCount = num;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setDataType(String str) {
        this.dataType = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setOnline(Boolean bool) {
        this.online = bool;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setSortType(String str) {
        this.sortType = str;
    }

    @NonNull
    public String toString() {
        return rd.b.a().z(this);
    }
}

package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MonthReportBeanV2 implements Serializable {
    @SerializedName("attacks_blocked")
    private int attacksBlockedCount;
    @SerializedName("highest_speed")
    private int highestSpeed;
    private List<InternetHistoryBeanV2> internet_history = new ArrayList();
    private String month;
    @SerializedName("new_connected_devices")
    private int newConnectedDevicesCount;
    @SerializedName("spend_online_top3")
    private List<ClientSpendOnlineBeanV2> spendOnlineTopList = new ArrayList();
    private String year;

    public int getAttacksBlockedCount() {
        return this.attacksBlockedCount;
    }

    public int getHighestSpeed() {
        return this.highestSpeed;
    }

    public List<InternetHistoryBeanV2> getInternet_history() {
        return this.internet_history;
    }

    public String getMonth() {
        return this.month;
    }

    public int getNewConnectedDevicesCount() {
        return this.newConnectedDevicesCount;
    }

    public List<ClientSpendOnlineBeanV2> getSpendOnlineTopList() {
        return this.spendOnlineTopList;
    }

    public String getYear() {
        return this.year;
    }

    public void setAttacksBlockedCount(int i10) {
        this.attacksBlockedCount = i10;
    }

    public void setHighestSpeed(int i10) {
        this.highestSpeed = i10;
    }

    public void setInternet_history(List<InternetHistoryBeanV2> list) {
        this.internet_history = list;
    }

    public void setMonth(String str) {
        this.month = str;
    }

    public void setNewConnectedDevicesCount(int i10) {
        this.newConnectedDevicesCount = i10;
    }

    public void setSpendOnlineTopList(List<ClientSpendOnlineBeanV2> list) {
        this.spendOnlineTopList = list;
    }

    public void setYear(String str) {
        this.year = str;
    }
}

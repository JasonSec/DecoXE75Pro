package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class IotDeviceStatusBean implements Serializable {
    @SerializedName("iot_total_count")
    private int iotTotalCount;
    @SerializedName("issue_iot_list")
    private List<ClientInfoBean> issueIotList = new ArrayList();
    @SerializedName("new_iot_list")
    private List<ClientInfoBean> newIotList = new ArrayList();

    public int getIotTotalCount() {
        return this.iotTotalCount;
    }

    public List<ClientInfoBean> getIssueIotList() {
        return this.issueIotList;
    }

    public List<ClientInfoBean> getNewIotList() {
        return this.newIotList;
    }

    public void setIotTotalCount(int i10) {
        this.iotTotalCount = i10;
    }

    public void setIssueIotList(List<ClientInfoBean> list) {
        this.issueIotList = list;
    }

    public void setNewIotList(List<ClientInfoBean> list) {
        this.newIotList = list;
    }
}

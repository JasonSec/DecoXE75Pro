package com.tplink.tpm5.component.more.trafficusage.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.util.ArrayList;
import java.util.List;

public class ClientTrafficUsageBean {
    @SerializedName("client_mac")
    private String clientMac;
    @SerializedName("client_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String clientName;
    @SerializedName("client_type")
    private String clientType;
    @SerializedName("custom_client_type")
    private String customClientType;
    @SerializedName("traffic_usage_download")
    private long trafficUsageDownload;
    @SerializedName("traffic_usage_upload")
    private long trafficUsageUpload;
    @SerializedName("traffic_used_list_download")
    private List<Long> trafficUsedListDownload;
    @SerializedName("traffic_used_list_upload")
    private List<Long> trafficUsedListUpload;

    public ClientTrafficUsageBean() {
        this.trafficUsedListDownload = new ArrayList();
        this.trafficUsedListUpload = new ArrayList();
    }

    public ClientTrafficUsageBean(String str, String str2, String str3, String str4, long j10, long j11, List<Long> list, List<Long> list2) {
        this.clientName = str;
        this.clientType = str2;
        this.customClientType = str3;
        this.clientMac = str4;
        this.trafficUsageDownload = j10;
        this.trafficUsageUpload = j11;
        this.trafficUsedListDownload = list;
        this.trafficUsedListUpload = list2;
    }

    public String getClientMac() {
        return this.clientMac;
    }

    public String getClientName() {
        return this.clientName;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getCustomClientType() {
        return this.customClientType;
    }

    public long getTrafficUsageDownload() {
        return this.trafficUsageDownload;
    }

    public long getTrafficUsageUpload() {
        return this.trafficUsageUpload;
    }

    public List<Long> getTrafficUsedListDownload() {
        return this.trafficUsedListDownload;
    }

    public List<Long> getTrafficUsedListUpload() {
        return this.trafficUsedListUpload;
    }

    public ClientTrafficUsageBean mergeDay(ClientTrafficUsageBean clientTrafficUsageBean, int i10) {
        List<Long> list;
        long j10;
        List<Long> list2;
        Long l10;
        ClientTrafficUsageBean clientTrafficUsageBean2 = new ClientTrafficUsageBean();
        clientTrafficUsageBean2.setClientName(this.clientName);
        clientTrafficUsageBean2.setClientMac(this.clientMac);
        clientTrafficUsageBean2.setClientType(this.clientType);
        clientTrafficUsageBean2.setCustomClientType(this.customClientType);
        clientTrafficUsageBean2.trafficUsageDownload = this.trafficUsageDownload + clientTrafficUsageBean.trafficUsageDownload;
        clientTrafficUsageBean2.trafficUsageUpload = this.trafficUsageUpload + clientTrafficUsageBean.trafficUsageUpload;
        for (int i11 = 0; i11 < 7; i11++) {
            int i12 = i10 - 1;
            long j11 = 0;
            if (i11 == i12) {
                list = clientTrafficUsageBean2.trafficUsedListDownload;
                j10 = Long.valueOf(clientTrafficUsageBean.trafficUsageDownload);
            } else if (i11 + 1 < this.trafficUsedListDownload.size()) {
                list = clientTrafficUsageBean2.trafficUsedListDownload;
                j10 = this.trafficUsedListDownload.get(i11);
            } else {
                list = clientTrafficUsageBean2.trafficUsedListDownload;
                j10 = 0L;
            }
            list.add(j10);
            if (i11 == i12) {
                list2 = clientTrafficUsageBean2.trafficUsedListUpload;
                j11 = clientTrafficUsageBean.trafficUsageUpload;
            } else if (i11 + 1 < this.trafficUsedListUpload.size()) {
                list2 = clientTrafficUsageBean2.trafficUsedListUpload;
                l10 = this.trafficUsedListUpload.get(i11);
                list2.add(l10);
            } else {
                list2 = clientTrafficUsageBean2.trafficUsedListUpload;
            }
            l10 = Long.valueOf(j11);
            list2.add(l10);
        }
        return clientTrafficUsageBean2;
    }

    public void setClientMac(String str) {
        this.clientMac = str;
    }

    public void setClientName(String str) {
        this.clientName = str;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setCustomClientType(String str) {
        this.customClientType = str;
    }

    public void setTrafficUsageDownload(long j10) {
        this.trafficUsageDownload = j10;
    }

    public void setTrafficUsageUpload(long j10) {
        this.trafficUsageUpload = j10;
    }

    public void setTrafficUsedListDownload(List<Long> list) {
        this.trafficUsedListDownload = list;
    }

    public void setTrafficUsedListUpload(List<Long> list) {
        this.trafficUsedListUpload = list;
    }
}

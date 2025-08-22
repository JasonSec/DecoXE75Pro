package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.util.extensions.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class QosMultiAnalysisBean implements Serializable {
    @SerializedName("client_list")
    private List<QosAnalysisClientBean> clientList;
    @SerializedName("downstream_bandwidth")
    private Integer downstreamBandwidth;
    @SerializedName("offline_num")
    private Integer offlineNum;
    @SerializedName("online_num")
    private Integer onlineNum;
    private SaveResultType saveResult;
    @SerializedName("upstream_bandwidth")
    private Integer upstreamBandwidth;
    private String version;

    public static class QosAnalysisClientBean implements Serializable {
        @SerializedName("client_mac")
        private String clientMac;
        @SerializedName("client_name")
        private String clientName;
        @SerializedName("client_type")
        private String clientType;
        @SerializedName("network_type")
        private String networkType;
        private Boolean online;
        private SaveResultType saveResult;
        @SerializedName("time_period")
        private Integer timePeriod;
        private String version;

        public QosAnalysisClientBean() {
        }

        public QosAnalysisClientBean(ClientBean clientBean) {
            this.clientName = clientBean.getName();
            this.clientMac = clientBean.getMac();
            this.clientType = b.Q(clientBean);
            this.online = Boolean.valueOf(clientBean.isOnline());
            this.networkType = clientBean.getInterfaceType();
        }

        public QosAnalysisClientBean(ClientBean clientBean, int i10, boolean z10) {
            this(clientBean);
            this.timePeriod = Integer.valueOf(i10);
            this.saveResult = z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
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

        public String getNetworkType() {
            return this.networkType;
        }

        public SaveResultType getSaveResult() {
            return this.saveResult;
        }

        public Integer getTimePeriod() {
            return this.timePeriod;
        }

        public String getVersion() {
            return this.version;
        }

        public boolean isOnline() {
            return this.online.booleanValue();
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

        public void setNetworkType(String str) {
            this.networkType = str;
        }

        public void setOnline(boolean z10) {
            this.online = Boolean.valueOf(z10);
        }

        public void setSaveResult(SaveResultType saveResultType) {
            this.saveResult = saveResultType;
        }

        public void setTimePeriod(Integer num) {
            this.timePeriod = num;
        }

        public void setVersion(String str) {
            this.version = str;
        }

        @NonNull
        public String toString() {
            return rd.b.a().z(this);
        }
    }

    public QosMultiAnalysisBean() {
    }

    public QosMultiAnalysisBean(BandWidthBean bandWidthBean) {
        this.upstreamBandwidth = Integer.valueOf(bandWidthBean.getUpstreamBandwidth());
        this.downstreamBandwidth = Integer.valueOf(bandWidthBean.getDownstreamBandwidth());
    }

    public QosMultiAnalysisBean(List<ClientBean> list, Map<String, String> map, boolean z10) {
        this.clientList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        for (ClientBean next : list) {
            if (next.isOnline()) {
                i10++;
            } else {
                i11++;
            }
            QosAnalysisClientBean qosAnalysisClientBean = new QosAnalysisClientBean(next);
            qosAnalysisClientBean.setNetworkType(map.get(next.getMac()));
            this.clientList.add(qosAnalysisClientBean);
        }
        this.onlineNum = Integer.valueOf(i10);
        this.offlineNum = Integer.valueOf(i11);
        this.saveResult = z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
    }

    public List<QosAnalysisClientBean> getClientList() {
        return this.clientList;
    }

    public int getDownstreamBandwidth() {
        return this.downstreamBandwidth.intValue();
    }

    public int getOfflineNum() {
        return this.offlineNum.intValue();
    }

    public int getOnlineNum() {
        return this.onlineNum.intValue();
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public int getUpstreamBandwidth() {
        return this.upstreamBandwidth.intValue();
    }

    public String getVersion() {
        return this.version;
    }

    public void setClientList(List<QosAnalysisClientBean> list) {
        this.clientList = list;
    }

    public void setDownstreamBandwidth(int i10) {
        this.downstreamBandwidth = Integer.valueOf(i10);
    }

    public void setOfflineNum(int i10) {
        this.offlineNum = Integer.valueOf(i10);
    }

    public void setOnlineNum(int i10) {
        this.onlineNum = Integer.valueOf(i10);
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setUpstreamBandwidth(int i10) {
        this.upstreamBandwidth = Integer.valueOf(i10);
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return rd.b.a().z(this);
    }
}

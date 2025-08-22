package com.tplink.tpm5.component.more.trafficusage.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.TrafficUsagePeriodMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class TrafficUsageInfoResult {
    private int amount;
    @SerializedName("client_traffic_usage_list")
    private List<ClientTrafficUsageBean> clientTrafficUsageList = new ArrayList();
    @SerializedName("period_mode")
    @TrafficUsagePeriodMode
    private String periodMode;
    @SerializedName("start_index")
    private int startIndex;
    private int sum;
    @SerializedName("total_traffic_usage_download")
    private long totalTrafficUsageDownload;
    @SerializedName("total_traffic_usage_upload")
    private long totalTrafficUsageUpload;
    @SerializedName("total_traffic_used_list_download")
    private List<Long> totalTrafficUsedListDownload = new ArrayList();
    @SerializedName("total_traffic_used_list_upload")
    private List<Long> totalTrafficUsedListUpload = new ArrayList();

    public int getAmount() {
        return this.amount;
    }

    public List<ClientTrafficUsageBean> getClientTrafficUsageList() {
        return this.clientTrafficUsageList;
    }

    public String getPeriodMode() {
        return this.periodMode;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getSum() {
        return this.sum;
    }

    public long getTotalTrafficUsageDownload() {
        return this.totalTrafficUsageDownload;
    }

    public long getTotalTrafficUsageUpload() {
        return this.totalTrafficUsageUpload;
    }

    public List<Long> getTotalTrafficUsedListDownload() {
        return this.totalTrafficUsedListDownload;
    }

    public List<Long> getTotalTrafficUsedListUpload() {
        return this.totalTrafficUsedListUpload;
    }

    public void mergeClientTrafficUsageList(List<ClientTrafficUsageBean> list, int i10) {
        ArrayList<ClientTrafficUsageBean> arrayList = new ArrayList<>(list);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ClientTrafficUsageBean clientTrafficUsageBean = (ClientTrafficUsageBean) it2.next();
            Iterator<ClientTrafficUsageBean> it3 = this.clientTrafficUsageList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                ClientTrafficUsageBean next = it3.next();
                if (Objects.equals(next.getClientMac(), clientTrafficUsageBean.getClientMac())) {
                    it2.remove();
                    it3.remove();
                    this.clientTrafficUsageList.add(next.mergeDay(clientTrafficUsageBean, i10));
                    break;
                }
            }
        }
        for (ClientTrafficUsageBean clientTrafficUsageBean2 : arrayList) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (int i11 = 0; i11 < 7; i11++) {
                arrayList2.add(0L);
                arrayList3.add(0L);
            }
            int i12 = i10 - 1;
            arrayList2.set(i12, Long.valueOf(clientTrafficUsageBean2.getTrafficUsageDownload()));
            arrayList3.set(i12, Long.valueOf(clientTrafficUsageBean2.getTrafficUsageUpload()));
            clientTrafficUsageBean2.setTrafficUsedListDownload(arrayList2);
            clientTrafficUsageBean2.setTrafficUsedListUpload(arrayList3);
            this.clientTrafficUsageList.add(clientTrafficUsageBean2);
        }
    }

    public TrafficUsageInfoResult mergeDay(TrafficUsageInfoResult trafficUsageInfoResult, int i10) {
        List<Long> list;
        long j10;
        List<Long> list2;
        Long l10;
        TrafficUsageInfoResult trafficUsageInfoResult2 = new TrafficUsageInfoResult();
        trafficUsageInfoResult2.totalTrafficUsageDownload = this.totalTrafficUsageDownload + trafficUsageInfoResult.totalTrafficUsageDownload;
        trafficUsageInfoResult2.totalTrafficUsageUpload = this.totalTrafficUsageUpload + trafficUsageInfoResult.totalTrafficUsageUpload;
        for (int i11 = 0; i11 < 7; i11++) {
            int i12 = i10 - 1;
            long j11 = 0;
            if (i11 == i12) {
                list = trafficUsageInfoResult2.totalTrafficUsedListDownload;
                j10 = Long.valueOf(trafficUsageInfoResult.totalTrafficUsageDownload);
            } else if (i11 + 1 < this.totalTrafficUsedListDownload.size()) {
                list = trafficUsageInfoResult2.totalTrafficUsedListDownload;
                j10 = this.totalTrafficUsedListDownload.get(i11);
            } else {
                list = trafficUsageInfoResult2.totalTrafficUsedListDownload;
                j10 = 0L;
            }
            list.add(j10);
            if (i11 == i12) {
                list2 = trafficUsageInfoResult2.totalTrafficUsedListUpload;
                j11 = trafficUsageInfoResult.totalTrafficUsageUpload;
            } else if (i11 + 1 < this.totalTrafficUsedListUpload.size()) {
                list2 = trafficUsageInfoResult2.totalTrafficUsedListUpload;
                l10 = this.totalTrafficUsedListUpload.get(i11);
                list2.add(l10);
            } else {
                list2 = trafficUsageInfoResult2.totalTrafficUsedListUpload;
            }
            l10 = Long.valueOf(j11);
            list2.add(l10);
        }
        trafficUsageInfoResult2.setClientTrafficUsageList(this.clientTrafficUsageList);
        trafficUsageInfoResult2.mergeClientTrafficUsageList(trafficUsageInfoResult.clientTrafficUsageList, i10);
        return trafficUsageInfoResult2;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setClientTrafficUsageList(List<ClientTrafficUsageBean> list) {
        this.clientTrafficUsageList = list;
    }

    public void setPeriodMode(String str) {
        this.periodMode = str;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }

    public void setSum(int i10) {
        this.sum = i10;
    }

    public void setTotalTrafficUsageDownload(long j10) {
        this.totalTrafficUsageDownload = j10;
    }

    public void setTotalTrafficUsageUpload(long j10) {
        this.totalTrafficUsageUpload = j10;
    }

    public void setTotalTrafficUsedListDownload(List<Long> list) {
        this.totalTrafficUsedListDownload = list;
    }

    public void setTotalTrafficUsedListUpload(List<Long> list) {
        this.totalTrafficUsedListUpload = list;
    }
}

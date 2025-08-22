package com.tplink.tpm5.component.more.trafficusage.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.AppCategoryTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.TrafficUsagePeriodMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class TrafficUsageClientInfoResult {
    private int amount;
    @SerializedName("app_traffic_usage_list")
    private List<AppCategoryTrafficUsageBean> appTrafficUsageList = new ArrayList();
    @SerializedName("category_traffic_usage_list")
    private List<AppCategoryTrafficUsageBean> categoryTrafficUsageList = new ArrayList();
    @SerializedName("period_mode")
    @TrafficUsagePeriodMode
    private String periodMode;
    @SerializedName("start_index")
    private int startIndex;
    private int sum;
    @SerializedName("total_traffic_used_list_download")
    private List<Long> totalTrafficUsedListDownload = new ArrayList();
    @SerializedName("total_traffic_used_list_upload")
    private List<Long> totalTrafficUsedListUpload = new ArrayList();
    @SerializedName("traffic_usage_download")
    private long trafficUsageDownload;
    @SerializedName("traffic_usage_upload")
    private long trafficUsageUpload;

    private void mergeAppCategoryBeanList(List<AppCategoryTrafficUsageBean> list, boolean z10, int i10) {
        AppCategoryTrafficUsageBean next;
        List<AppCategoryTrafficUsageBean> list2;
        ArrayList<AppCategoryTrafficUsageBean> arrayList = new ArrayList<>(list);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AppCategoryTrafficUsageBean appCategoryTrafficUsageBean = (AppCategoryTrafficUsageBean) it2.next();
            if (!z10) {
                Iterator<AppCategoryTrafficUsageBean> it3 = this.categoryTrafficUsageList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    next = it3.next();
                    if (Objects.equals(next.getAppId(), appCategoryTrafficUsageBean.getAppId())) {
                        it2.remove();
                        it3.remove();
                        list2 = this.categoryTrafficUsageList;
                        break;
                    }
                }
            } else {
                Iterator<AppCategoryTrafficUsageBean> it4 = this.appTrafficUsageList.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    next = it4.next();
                    if (Objects.equals(next.getAppId(), appCategoryTrafficUsageBean.getAppId())) {
                        it2.remove();
                        it4.remove();
                        list2 = this.appTrafficUsageList;
                        break;
                    }
                }
            }
            list2.add(next.mergeDay(appCategoryTrafficUsageBean, i10));
        }
        for (AppCategoryTrafficUsageBean appCategoryTrafficUsageBean2 : arrayList) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (int i11 = 0; i11 < 7; i11++) {
                arrayList2.add(0L);
                arrayList3.add(0L);
            }
            int i12 = i10 - 1;
            arrayList2.set(i12, Long.valueOf(appCategoryTrafficUsageBean2.getTrafficUsageDownload()));
            arrayList3.set(i12, Long.valueOf(appCategoryTrafficUsageBean2.getTrafficUsageUpload()));
            appCategoryTrafficUsageBean2.setTrafficUsedListDownload(arrayList2);
            appCategoryTrafficUsageBean2.setTrafficUsedListUpload(arrayList3);
            (z10 ? this.appTrafficUsageList : this.categoryTrafficUsageList).add(appCategoryTrafficUsageBean2);
        }
    }

    public int getAmount() {
        return this.amount;
    }

    public List<AppCategoryTrafficUsageBean> getAppTrafficUsageList() {
        return this.appTrafficUsageList;
    }

    public List<AppCategoryTrafficUsageBean> getCategoryTrafficUsageList() {
        return this.categoryTrafficUsageList;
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

    public List<Long> getTotalTrafficUsedListDownload() {
        return this.totalTrafficUsedListDownload;
    }

    public List<Long> getTotalTrafficUsedListUpload() {
        return this.totalTrafficUsedListUpload;
    }

    public long getTrafficUsageDownload() {
        return this.trafficUsageDownload;
    }

    public long getTrafficUsageUpload() {
        return this.trafficUsageUpload;
    }

    public TrafficUsageClientInfoResult mergeDay(TrafficUsageClientInfoResult trafficUsageClientInfoResult, int i10) {
        List<Long> list;
        long j10;
        List<Long> list2;
        Long l10;
        TrafficUsageClientInfoResult trafficUsageClientInfoResult2 = new TrafficUsageClientInfoResult();
        trafficUsageClientInfoResult2.trafficUsageDownload = this.trafficUsageDownload + trafficUsageClientInfoResult.trafficUsageDownload;
        trafficUsageClientInfoResult2.trafficUsageUpload = this.trafficUsageUpload + trafficUsageClientInfoResult.trafficUsageUpload;
        for (int i11 = 0; i11 < 7; i11++) {
            int i12 = i10 - 1;
            long j11 = 0;
            if (i11 == i12) {
                list = trafficUsageClientInfoResult2.totalTrafficUsedListDownload;
                j10 = Long.valueOf(trafficUsageClientInfoResult.trafficUsageDownload);
            } else if (i11 + 1 < this.totalTrafficUsedListDownload.size()) {
                list = trafficUsageClientInfoResult2.totalTrafficUsedListDownload;
                j10 = this.totalTrafficUsedListDownload.get(i11);
            } else {
                list = trafficUsageClientInfoResult2.totalTrafficUsedListDownload;
                j10 = 0L;
            }
            list.add(j10);
            if (i11 == i12) {
                list2 = trafficUsageClientInfoResult2.totalTrafficUsedListUpload;
                j11 = trafficUsageClientInfoResult.trafficUsageUpload;
            } else if (i11 + 1 < this.totalTrafficUsedListUpload.size()) {
                list2 = trafficUsageClientInfoResult2.totalTrafficUsedListUpload;
                l10 = this.totalTrafficUsedListUpload.get(i11);
                list2.add(l10);
            } else {
                list2 = trafficUsageClientInfoResult2.totalTrafficUsedListUpload;
            }
            l10 = Long.valueOf(j11);
            list2.add(l10);
        }
        trafficUsageClientInfoResult2.setAppTrafficUsageList(this.appTrafficUsageList);
        trafficUsageClientInfoResult2.setCategoryTrafficUsageList(this.categoryTrafficUsageList);
        trafficUsageClientInfoResult2.mergeAppCategoryBeanList(trafficUsageClientInfoResult.appTrafficUsageList, true, i10);
        trafficUsageClientInfoResult2.mergeAppCategoryBeanList(trafficUsageClientInfoResult.categoryTrafficUsageList, false, i10);
        return trafficUsageClientInfoResult2;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setAppTrafficUsageList(List<AppCategoryTrafficUsageBean> list) {
        this.appTrafficUsageList = list;
    }

    public void setCategoryTrafficUsageList(List<AppCategoryTrafficUsageBean> list) {
        this.categoryTrafficUsageList = list;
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

    public void setTotalTrafficUsedListDownload(List<Long> list) {
        this.totalTrafficUsedListDownload = list;
    }

    public void setTotalTrafficUsedListUpload(List<Long> list) {
        this.totalTrafficUsedListUpload = list;
    }

    public void setTrafficUsageDownload(long j10) {
        this.trafficUsageDownload = j10;
    }

    public void setTrafficUsageUpload(long j10) {
        this.trafficUsageUpload = j10;
    }
}

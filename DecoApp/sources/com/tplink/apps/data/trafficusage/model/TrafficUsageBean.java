package com.tplink.apps.data.trafficusage.model;

import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\f\u0012\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\f\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000bj\b\u0012\u0004\u0012\u00020\u000f`\f¢\u0006\u0002\u0010\u0010J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u0019\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\fHÆ\u0003J\u0019\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\fHÆ\u0003J\u0019\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000bj\b\u0012\u0004\u0012\u00020\u000f`\fHÆ\u0003J\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\f2\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\f2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000bj\b\u0012\u0004\u0012\u00020\u000f`\fHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\u0006HÖ\u0001R!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000bj\b\u0012\u0004\u0012\u00020\u000f`\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010 R*\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010 ¨\u00062"}, d2 = {"Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "Ljava/io/Serializable;", "sum", "", "maxClientNum", "periodMode", "", "totalTrafficUsageDownload", "", "totalTrafficUsageUpload", "totalTrafficUsedDownloadList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "totalTrafficUsedUploadList", "clientTrafficUsageList", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "(IILjava/lang/String;JJLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getClientTrafficUsageList", "()Ljava/util/ArrayList;", "getMaxClientNum", "()I", "getPeriodMode", "()Ljava/lang/String;", "getSum", "getTotalTrafficUsageDownload", "()J", "setTotalTrafficUsageDownload", "(J)V", "getTotalTrafficUsageUpload", "setTotalTrafficUsageUpload", "getTotalTrafficUsedDownloadList", "setTotalTrafficUsedDownloadList", "(Ljava/util/ArrayList;)V", "getTotalTrafficUsedUploadList", "setTotalTrafficUsedUploadList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "trafficusage_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrafficUsageBean implements Serializable {
    @NotNull
    private final ArrayList<TrafficUsageClientBean> clientTrafficUsageList;
    private final int maxClientNum;
    @NotNull
    private final String periodMode;
    private final int sum;
    private long totalTrafficUsageDownload;
    private long totalTrafficUsageUpload;
    @NotNull
    private ArrayList<Long> totalTrafficUsedDownloadList;
    @NotNull
    private ArrayList<Long> totalTrafficUsedUploadList;

    public TrafficUsageBean(int i10, int i11, @NotNull String str, long j10, long j11, @NotNull ArrayList<Long> arrayList, @NotNull ArrayList<Long> arrayList2, @NotNull ArrayList<TrafficUsageClientBean> arrayList3) {
        f0.p(str, "periodMode");
        f0.p(arrayList, "totalTrafficUsedDownloadList");
        f0.p(arrayList2, "totalTrafficUsedUploadList");
        f0.p(arrayList3, "clientTrafficUsageList");
        this.sum = i10;
        this.maxClientNum = i11;
        this.periodMode = str;
        this.totalTrafficUsageDownload = j10;
        this.totalTrafficUsageUpload = j11;
        this.totalTrafficUsedDownloadList = arrayList;
        this.totalTrafficUsedUploadList = arrayList2;
        this.clientTrafficUsageList = arrayList3;
    }

    public static /* synthetic */ TrafficUsageBean copy$default(TrafficUsageBean trafficUsageBean, int i10, int i11, String str, long j10, long j11, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i12, Object obj) {
        TrafficUsageBean trafficUsageBean2 = trafficUsageBean;
        int i13 = i12;
        return trafficUsageBean.copy((i13 & 1) != 0 ? trafficUsageBean2.sum : i10, (i13 & 2) != 0 ? trafficUsageBean2.maxClientNum : i11, (i13 & 4) != 0 ? trafficUsageBean2.periodMode : str, (i13 & 8) != 0 ? trafficUsageBean2.totalTrafficUsageDownload : j10, (i13 & 16) != 0 ? trafficUsageBean2.totalTrafficUsageUpload : j11, (i13 & 32) != 0 ? trafficUsageBean2.totalTrafficUsedDownloadList : arrayList, (i13 & 64) != 0 ? trafficUsageBean2.totalTrafficUsedUploadList : arrayList2, (i13 & 128) != 0 ? trafficUsageBean2.clientTrafficUsageList : arrayList3);
    }

    public final int component1() {
        return this.sum;
    }

    public final int component2() {
        return this.maxClientNum;
    }

    @NotNull
    public final String component3() {
        return this.periodMode;
    }

    public final long component4() {
        return this.totalTrafficUsageDownload;
    }

    public final long component5() {
        return this.totalTrafficUsageUpload;
    }

    @NotNull
    public final ArrayList<Long> component6() {
        return this.totalTrafficUsedDownloadList;
    }

    @NotNull
    public final ArrayList<Long> component7() {
        return this.totalTrafficUsedUploadList;
    }

    @NotNull
    public final ArrayList<TrafficUsageClientBean> component8() {
        return this.clientTrafficUsageList;
    }

    @NotNull
    public final TrafficUsageBean copy(int i10, int i11, @NotNull String str, long j10, long j11, @NotNull ArrayList<Long> arrayList, @NotNull ArrayList<Long> arrayList2, @NotNull ArrayList<TrafficUsageClientBean> arrayList3) {
        f0.p(str, "periodMode");
        ArrayList<Long> arrayList4 = arrayList;
        f0.p(arrayList4, "totalTrafficUsedDownloadList");
        ArrayList<Long> arrayList5 = arrayList2;
        f0.p(arrayList5, "totalTrafficUsedUploadList");
        ArrayList<TrafficUsageClientBean> arrayList6 = arrayList3;
        f0.p(arrayList6, "clientTrafficUsageList");
        return new TrafficUsageBean(i10, i11, str, j10, j11, arrayList4, arrayList5, arrayList6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrafficUsageBean)) {
            return false;
        }
        TrafficUsageBean trafficUsageBean = (TrafficUsageBean) obj;
        return this.sum == trafficUsageBean.sum && this.maxClientNum == trafficUsageBean.maxClientNum && f0.g(this.periodMode, trafficUsageBean.periodMode) && this.totalTrafficUsageDownload == trafficUsageBean.totalTrafficUsageDownload && this.totalTrafficUsageUpload == trafficUsageBean.totalTrafficUsageUpload && f0.g(this.totalTrafficUsedDownloadList, trafficUsageBean.totalTrafficUsedDownloadList) && f0.g(this.totalTrafficUsedUploadList, trafficUsageBean.totalTrafficUsedUploadList) && f0.g(this.clientTrafficUsageList, trafficUsageBean.clientTrafficUsageList);
    }

    @NotNull
    public final ArrayList<TrafficUsageClientBean> getClientTrafficUsageList() {
        return this.clientTrafficUsageList;
    }

    public final int getMaxClientNum() {
        return this.maxClientNum;
    }

    @NotNull
    public final String getPeriodMode() {
        return this.periodMode;
    }

    public final int getSum() {
        return this.sum;
    }

    public final long getTotalTrafficUsageDownload() {
        return this.totalTrafficUsageDownload;
    }

    public final long getTotalTrafficUsageUpload() {
        return this.totalTrafficUsageUpload;
    }

    @NotNull
    public final ArrayList<Long> getTotalTrafficUsedDownloadList() {
        return this.totalTrafficUsedDownloadList;
    }

    @NotNull
    public final ArrayList<Long> getTotalTrafficUsedUploadList() {
        return this.totalTrafficUsedUploadList;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.sum) * 31) + Integer.hashCode(this.maxClientNum)) * 31) + this.periodMode.hashCode()) * 31) + Long.hashCode(this.totalTrafficUsageDownload)) * 31) + Long.hashCode(this.totalTrafficUsageUpload)) * 31) + this.totalTrafficUsedDownloadList.hashCode()) * 31) + this.totalTrafficUsedUploadList.hashCode()) * 31) + this.clientTrafficUsageList.hashCode();
    }

    public final void setTotalTrafficUsageDownload(long j10) {
        this.totalTrafficUsageDownload = j10;
    }

    public final void setTotalTrafficUsageUpload(long j10) {
        this.totalTrafficUsageUpload = j10;
    }

    public final void setTotalTrafficUsedDownloadList(@NotNull ArrayList<Long> arrayList) {
        f0.p(arrayList, "<set-?>");
        this.totalTrafficUsedDownloadList = arrayList;
    }

    public final void setTotalTrafficUsedUploadList(@NotNull ArrayList<Long> arrayList) {
        f0.p(arrayList, "<set-?>");
        this.totalTrafficUsedUploadList = arrayList;
    }

    @NotNull
    public String toString() {
        return "TrafficUsageBean(sum=" + this.sum + ", maxClientNum=" + this.maxClientNum + ", periodMode=" + this.periodMode + ", totalTrafficUsageDownload=" + this.totalTrafficUsageDownload + ", totalTrafficUsageUpload=" + this.totalTrafficUsageUpload + ", totalTrafficUsedDownloadList=" + this.totalTrafficUsedDownloadList + ", totalTrafficUsedUploadList=" + this.totalTrafficUsedUploadList + ", clientTrafficUsageList=" + this.clientTrafficUsageList + ')';
    }
}

package com.tplink.apps.data.trafficusage.model;

import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000b\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000b\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000b\u0012\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000b¢\u0006\u0002\u0010\u0010J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u0019\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000bHÆ\u0003J\u0019\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000bHÆ\u0003J\u001d\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000bHÆ\u0003J\u001d\u0010*\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000bHÆ\u0003J¡\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000b2\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000b2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000bHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R%\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010 R*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00070\nj\b\u0012\u0004\u0012\u00020\u0007`\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010 ¨\u00062"}, d2 = {"Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "Ljava/io/Serializable;", "sum", "", "periodMode", "", "totalTrafficUsageDownload", "", "totalTrafficUsageUpload", "totalTrafficUsedDownloadList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "totalTrafficUsedUploadList", "appTrafficUsageList", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "categoryTrafficUsageList", "(ILjava/lang/String;JJLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getAppTrafficUsageList", "()Ljava/util/ArrayList;", "getCategoryTrafficUsageList", "getPeriodMode", "()Ljava/lang/String;", "getSum", "()I", "getTotalTrafficUsageDownload", "()J", "setTotalTrafficUsageDownload", "(J)V", "getTotalTrafficUsageUpload", "setTotalTrafficUsageUpload", "getTotalTrafficUsedDownloadList", "setTotalTrafficUsedDownloadList", "(Ljava/util/ArrayList;)V", "getTotalTrafficUsedUploadList", "setTotalTrafficUsedUploadList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "trafficusage_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DetailTrafficUsageBean implements Serializable {
    @Nullable
    private final ArrayList<TrafficUsageAppCategoryBean> appTrafficUsageList;
    @Nullable
    private final ArrayList<TrafficUsageAppCategoryBean> categoryTrafficUsageList;
    @NotNull
    private final String periodMode;
    private final int sum;
    private long totalTrafficUsageDownload;
    private long totalTrafficUsageUpload;
    @NotNull
    private ArrayList<Long> totalTrafficUsedDownloadList;
    @NotNull
    private ArrayList<Long> totalTrafficUsedUploadList;

    public DetailTrafficUsageBean(int i10, @NotNull String str, long j10, long j11, @NotNull ArrayList<Long> arrayList, @NotNull ArrayList<Long> arrayList2, @Nullable ArrayList<TrafficUsageAppCategoryBean> arrayList3, @Nullable ArrayList<TrafficUsageAppCategoryBean> arrayList4) {
        f0.p(str, "periodMode");
        f0.p(arrayList, "totalTrafficUsedDownloadList");
        f0.p(arrayList2, "totalTrafficUsedUploadList");
        this.sum = i10;
        this.periodMode = str;
        this.totalTrafficUsageDownload = j10;
        this.totalTrafficUsageUpload = j11;
        this.totalTrafficUsedDownloadList = arrayList;
        this.totalTrafficUsedUploadList = arrayList2;
        this.appTrafficUsageList = arrayList3;
        this.categoryTrafficUsageList = arrayList4;
    }

    public static /* synthetic */ DetailTrafficUsageBean copy$default(DetailTrafficUsageBean detailTrafficUsageBean, int i10, String str, long j10, long j11, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, int i11, Object obj) {
        DetailTrafficUsageBean detailTrafficUsageBean2 = detailTrafficUsageBean;
        int i12 = i11;
        return detailTrafficUsageBean.copy((i12 & 1) != 0 ? detailTrafficUsageBean2.sum : i10, (i12 & 2) != 0 ? detailTrafficUsageBean2.periodMode : str, (i12 & 4) != 0 ? detailTrafficUsageBean2.totalTrafficUsageDownload : j10, (i12 & 8) != 0 ? detailTrafficUsageBean2.totalTrafficUsageUpload : j11, (i12 & 16) != 0 ? detailTrafficUsageBean2.totalTrafficUsedDownloadList : arrayList, (i12 & 32) != 0 ? detailTrafficUsageBean2.totalTrafficUsedUploadList : arrayList2, (i12 & 64) != 0 ? detailTrafficUsageBean2.appTrafficUsageList : arrayList3, (i12 & 128) != 0 ? detailTrafficUsageBean2.categoryTrafficUsageList : arrayList4);
    }

    public final int component1() {
        return this.sum;
    }

    @NotNull
    public final String component2() {
        return this.periodMode;
    }

    public final long component3() {
        return this.totalTrafficUsageDownload;
    }

    public final long component4() {
        return this.totalTrafficUsageUpload;
    }

    @NotNull
    public final ArrayList<Long> component5() {
        return this.totalTrafficUsedDownloadList;
    }

    @NotNull
    public final ArrayList<Long> component6() {
        return this.totalTrafficUsedUploadList;
    }

    @Nullable
    public final ArrayList<TrafficUsageAppCategoryBean> component7() {
        return this.appTrafficUsageList;
    }

    @Nullable
    public final ArrayList<TrafficUsageAppCategoryBean> component8() {
        return this.categoryTrafficUsageList;
    }

    @NotNull
    public final DetailTrafficUsageBean copy(int i10, @NotNull String str, long j10, long j11, @NotNull ArrayList<Long> arrayList, @NotNull ArrayList<Long> arrayList2, @Nullable ArrayList<TrafficUsageAppCategoryBean> arrayList3, @Nullable ArrayList<TrafficUsageAppCategoryBean> arrayList4) {
        f0.p(str, "periodMode");
        ArrayList<Long> arrayList5 = arrayList;
        f0.p(arrayList5, "totalTrafficUsedDownloadList");
        ArrayList<Long> arrayList6 = arrayList2;
        f0.p(arrayList6, "totalTrafficUsedUploadList");
        return new DetailTrafficUsageBean(i10, str, j10, j11, arrayList5, arrayList6, arrayList3, arrayList4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailTrafficUsageBean)) {
            return false;
        }
        DetailTrafficUsageBean detailTrafficUsageBean = (DetailTrafficUsageBean) obj;
        return this.sum == detailTrafficUsageBean.sum && f0.g(this.periodMode, detailTrafficUsageBean.periodMode) && this.totalTrafficUsageDownload == detailTrafficUsageBean.totalTrafficUsageDownload && this.totalTrafficUsageUpload == detailTrafficUsageBean.totalTrafficUsageUpload && f0.g(this.totalTrafficUsedDownloadList, detailTrafficUsageBean.totalTrafficUsedDownloadList) && f0.g(this.totalTrafficUsedUploadList, detailTrafficUsageBean.totalTrafficUsedUploadList) && f0.g(this.appTrafficUsageList, detailTrafficUsageBean.appTrafficUsageList) && f0.g(this.categoryTrafficUsageList, detailTrafficUsageBean.categoryTrafficUsageList);
    }

    @Nullable
    public final ArrayList<TrafficUsageAppCategoryBean> getAppTrafficUsageList() {
        return this.appTrafficUsageList;
    }

    @Nullable
    public final ArrayList<TrafficUsageAppCategoryBean> getCategoryTrafficUsageList() {
        return this.categoryTrafficUsageList;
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
        int hashCode = ((((((((((Integer.hashCode(this.sum) * 31) + this.periodMode.hashCode()) * 31) + Long.hashCode(this.totalTrafficUsageDownload)) * 31) + Long.hashCode(this.totalTrafficUsageUpload)) * 31) + this.totalTrafficUsedDownloadList.hashCode()) * 31) + this.totalTrafficUsedUploadList.hashCode()) * 31;
        ArrayList<TrafficUsageAppCategoryBean> arrayList = this.appTrafficUsageList;
        int i10 = 0;
        int hashCode2 = (hashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<TrafficUsageAppCategoryBean> arrayList2 = this.categoryTrafficUsageList;
        if (arrayList2 != null) {
            i10 = arrayList2.hashCode();
        }
        return hashCode2 + i10;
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
        return "DetailTrafficUsageBean(sum=" + this.sum + ", periodMode=" + this.periodMode + ", totalTrafficUsageDownload=" + this.totalTrafficUsageDownload + ", totalTrafficUsageUpload=" + this.totalTrafficUsageUpload + ", totalTrafficUsedDownloadList=" + this.totalTrafficUsedDownloadList + ", totalTrafficUsedUploadList=" + this.totalTrafficUsedUploadList + ", appTrafficUsageList=" + this.appTrafficUsageList + ", categoryTrafficUsageList=" + this.categoryTrafficUsageList + ')';
    }
}

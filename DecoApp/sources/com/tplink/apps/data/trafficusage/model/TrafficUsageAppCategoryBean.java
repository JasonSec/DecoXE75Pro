package com.tplink.apps.data.trafficusage.model;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\f0\u000fHÆ\u0003J¢\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020\tHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&¨\u0006;"}, d2 = {"Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "Ljava/io/Serializable;", "appId", "", "appIconUrl", "localizeAppNameMap", "", "categoryId", "categoryImgRes", "", "categoryNameRes", "trafficUsageDownload", "", "trafficUsageUpload", "trafficUsedDownloadList", "", "trafficUsedUploadList", "countType", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;JJLjava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getAppIconUrl", "()Ljava/lang/String;", "getAppId", "getCategoryId", "getCategoryImgRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCategoryNameRes", "getCountType", "setCountType", "(Ljava/lang/String;)V", "getLocalizeAppNameMap", "()Ljava/util/Map;", "setLocalizeAppNameMap", "(Ljava/util/Map;)V", "getTrafficUsageDownload", "()J", "getTrafficUsageUpload", "getTrafficUsedDownloadList", "()Ljava/util/List;", "getTrafficUsedUploadList", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;JJLjava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "equals", "", "other", "", "hashCode", "toString", "trafficusage_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrafficUsageAppCategoryBean implements Serializable {
    @Nullable
    private final String appIconUrl;
    @Nullable
    private final String appId;
    @Nullable
    private final String categoryId;
    @Nullable
    private final Integer categoryImgRes;
    @Nullable
    private final Integer categoryNameRes;
    @Nullable
    private String countType;
    @Nullable
    private Map<String, String> localizeAppNameMap;
    private final long trafficUsageDownload;
    private final long trafficUsageUpload;
    @NotNull
    private final List<Long> trafficUsedDownloadList;
    @NotNull
    private final List<Long> trafficUsedUploadList;

    public TrafficUsageAppCategoryBean(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2, long j10, long j11, @NotNull List<Long> list, @NotNull List<Long> list2, @Nullable String str4) {
        f0.p(list, "trafficUsedDownloadList");
        f0.p(list2, "trafficUsedUploadList");
        this.appId = str;
        this.appIconUrl = str2;
        this.localizeAppNameMap = map;
        this.categoryId = str3;
        this.categoryImgRes = num;
        this.categoryNameRes = num2;
        this.trafficUsageDownload = j10;
        this.trafficUsageUpload = j11;
        this.trafficUsedDownloadList = list;
        this.trafficUsedUploadList = list2;
        this.countType = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TrafficUsageAppCategoryBean(String str, String str2, Map map, String str3, Integer num, Integer num2, long j10, long j11, List list, List list2, String str4, int i10, u uVar) {
        this(str, str2, map, str3, num, num2, j10, j11, list, list2, (i10 & 1024) != 0 ? null : str4);
    }

    public static /* synthetic */ TrafficUsageAppCategoryBean copy$default(TrafficUsageAppCategoryBean trafficUsageAppCategoryBean, String str, String str2, Map map, String str3, Integer num, Integer num2, long j10, long j11, List list, List list2, String str4, int i10, Object obj) {
        TrafficUsageAppCategoryBean trafficUsageAppCategoryBean2 = trafficUsageAppCategoryBean;
        int i11 = i10;
        return trafficUsageAppCategoryBean.copy((i11 & 1) != 0 ? trafficUsageAppCategoryBean2.appId : str, (i11 & 2) != 0 ? trafficUsageAppCategoryBean2.appIconUrl : str2, (i11 & 4) != 0 ? trafficUsageAppCategoryBean2.localizeAppNameMap : map, (i11 & 8) != 0 ? trafficUsageAppCategoryBean2.categoryId : str3, (i11 & 16) != 0 ? trafficUsageAppCategoryBean2.categoryImgRes : num, (i11 & 32) != 0 ? trafficUsageAppCategoryBean2.categoryNameRes : num2, (i11 & 64) != 0 ? trafficUsageAppCategoryBean2.trafficUsageDownload : j10, (i11 & 128) != 0 ? trafficUsageAppCategoryBean2.trafficUsageUpload : j11, (i11 & 256) != 0 ? trafficUsageAppCategoryBean2.trafficUsedDownloadList : list, (i11 & 512) != 0 ? trafficUsageAppCategoryBean2.trafficUsedUploadList : list2, (i11 & 1024) != 0 ? trafficUsageAppCategoryBean2.countType : str4);
    }

    @Nullable
    public final String component1() {
        return this.appId;
    }

    @NotNull
    public final List<Long> component10() {
        return this.trafficUsedUploadList;
    }

    @Nullable
    public final String component11() {
        return this.countType;
    }

    @Nullable
    public final String component2() {
        return this.appIconUrl;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.localizeAppNameMap;
    }

    @Nullable
    public final String component4() {
        return this.categoryId;
    }

    @Nullable
    public final Integer component5() {
        return this.categoryImgRes;
    }

    @Nullable
    public final Integer component6() {
        return this.categoryNameRes;
    }

    public final long component7() {
        return this.trafficUsageDownload;
    }

    public final long component8() {
        return this.trafficUsageUpload;
    }

    @NotNull
    public final List<Long> component9() {
        return this.trafficUsedDownloadList;
    }

    @NotNull
    public final TrafficUsageAppCategoryBean copy(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2, long j10, long j11, @NotNull List<Long> list, @NotNull List<Long> list2, @Nullable String str4) {
        List<Long> list3 = list;
        f0.p(list3, "trafficUsedDownloadList");
        List<Long> list4 = list2;
        f0.p(list4, "trafficUsedUploadList");
        return new TrafficUsageAppCategoryBean(str, str2, map, str3, num, num2, j10, j11, list3, list4, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrafficUsageAppCategoryBean)) {
            return false;
        }
        TrafficUsageAppCategoryBean trafficUsageAppCategoryBean = (TrafficUsageAppCategoryBean) obj;
        return f0.g(this.appId, trafficUsageAppCategoryBean.appId) && f0.g(this.appIconUrl, trafficUsageAppCategoryBean.appIconUrl) && f0.g(this.localizeAppNameMap, trafficUsageAppCategoryBean.localizeAppNameMap) && f0.g(this.categoryId, trafficUsageAppCategoryBean.categoryId) && f0.g(this.categoryImgRes, trafficUsageAppCategoryBean.categoryImgRes) && f0.g(this.categoryNameRes, trafficUsageAppCategoryBean.categoryNameRes) && this.trafficUsageDownload == trafficUsageAppCategoryBean.trafficUsageDownload && this.trafficUsageUpload == trafficUsageAppCategoryBean.trafficUsageUpload && f0.g(this.trafficUsedDownloadList, trafficUsageAppCategoryBean.trafficUsedDownloadList) && f0.g(this.trafficUsedUploadList, trafficUsageAppCategoryBean.trafficUsedUploadList) && f0.g(this.countType, trafficUsageAppCategoryBean.countType);
    }

    @Nullable
    public final String getAppIconUrl() {
        return this.appIconUrl;
    }

    @Nullable
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final Integer getCategoryImgRes() {
        return this.categoryImgRes;
    }

    @Nullable
    public final Integer getCategoryNameRes() {
        return this.categoryNameRes;
    }

    @Nullable
    public final String getCountType() {
        return this.countType;
    }

    @Nullable
    public final Map<String, String> getLocalizeAppNameMap() {
        return this.localizeAppNameMap;
    }

    public final long getTrafficUsageDownload() {
        return this.trafficUsageDownload;
    }

    public final long getTrafficUsageUpload() {
        return this.trafficUsageUpload;
    }

    @NotNull
    public final List<Long> getTrafficUsedDownloadList() {
        return this.trafficUsedDownloadList;
    }

    @NotNull
    public final List<Long> getTrafficUsedUploadList() {
        return this.trafficUsedUploadList;
    }

    public int hashCode() {
        String str = this.appId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.appIconUrl;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.localizeAppNameMap;
        int hashCode3 = (hashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.categoryId;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.categoryImgRes;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.categoryNameRes;
        int hashCode6 = (((((((((hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31) + Long.hashCode(this.trafficUsageDownload)) * 31) + Long.hashCode(this.trafficUsageUpload)) * 31) + this.trafficUsedDownloadList.hashCode()) * 31) + this.trafficUsedUploadList.hashCode()) * 31;
        String str4 = this.countType;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode6 + i10;
    }

    public final void setCountType(@Nullable String str) {
        this.countType = str;
    }

    public final void setLocalizeAppNameMap(@Nullable Map<String, String> map) {
        this.localizeAppNameMap = map;
    }

    @NotNull
    public String toString() {
        return "TrafficUsageAppCategoryBean(appId=" + this.appId + ", appIconUrl=" + this.appIconUrl + ", localizeAppNameMap=" + this.localizeAppNameMap + ", categoryId=" + this.categoryId + ", categoryImgRes=" + this.categoryImgRes + ", categoryNameRes=" + this.categoryNameRes + ", trafficUsageDownload=" + this.trafficUsageDownload + ", trafficUsageUpload=" + this.trafficUsageUpload + ", trafficUsedDownloadList=" + this.trafficUsedDownloadList + ", trafficUsedUploadList=" + this.trafficUsedUploadList + ", countType=" + this.countType + ')';
    }
}

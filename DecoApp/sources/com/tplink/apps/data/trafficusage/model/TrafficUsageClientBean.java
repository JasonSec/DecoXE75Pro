package com.tplink.apps.data.trafficusage.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006+"}, d2 = {"Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "Ljava/io/Serializable;", "clientName", "", "clientType", "clientMac", "clientTrafficUsageDownload", "", "clientTrafficUsageUpload", "trafficUsedDownloadList", "", "trafficUsedUploadList", "countType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getClientMac", "()Ljava/lang/String;", "getClientName", "getClientTrafficUsageDownload", "()J", "getClientTrafficUsageUpload", "getClientType", "getCountType", "setCountType", "(Ljava/lang/String;)V", "getTrafficUsedDownloadList", "()Ljava/util/List;", "getTrafficUsedUploadList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "trafficusage_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrafficUsageClientBean implements Serializable {
    @NotNull
    private final String clientMac;
    @NotNull
    private final String clientName;
    private final long clientTrafficUsageDownload;
    private final long clientTrafficUsageUpload;
    @NotNull
    private final String clientType;
    @Nullable
    private String countType;
    @NotNull
    private final List<Long> trafficUsedDownloadList;
    @NotNull
    private final List<Long> trafficUsedUploadList;

    public TrafficUsageClientBean(@NotNull String str, @NotNull String str2, @NotNull String str3, long j10, long j11, @NotNull List<Long> list, @NotNull List<Long> list2, @Nullable String str4) {
        f0.p(str, "clientName");
        f0.p(str2, "clientType");
        f0.p(str3, "clientMac");
        f0.p(list, "trafficUsedDownloadList");
        f0.p(list2, "trafficUsedUploadList");
        this.clientName = str;
        this.clientType = str2;
        this.clientMac = str3;
        this.clientTrafficUsageDownload = j10;
        this.clientTrafficUsageUpload = j11;
        this.trafficUsedDownloadList = list;
        this.trafficUsedUploadList = list2;
        this.countType = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TrafficUsageClientBean(String str, String str2, String str3, long j10, long j11, List list, List list2, String str4, int i10, u uVar) {
        this(str, str2, str3, j10, j11, list, list2, (i10 & 128) != 0 ? null : str4);
    }

    public static /* synthetic */ TrafficUsageClientBean copy$default(TrafficUsageClientBean trafficUsageClientBean, String str, String str2, String str3, long j10, long j11, List list, List list2, String str4, int i10, Object obj) {
        TrafficUsageClientBean trafficUsageClientBean2 = trafficUsageClientBean;
        int i11 = i10;
        return trafficUsageClientBean.copy((i11 & 1) != 0 ? trafficUsageClientBean2.clientName : str, (i11 & 2) != 0 ? trafficUsageClientBean2.clientType : str2, (i11 & 4) != 0 ? trafficUsageClientBean2.clientMac : str3, (i11 & 8) != 0 ? trafficUsageClientBean2.clientTrafficUsageDownload : j10, (i11 & 16) != 0 ? trafficUsageClientBean2.clientTrafficUsageUpload : j11, (i11 & 32) != 0 ? trafficUsageClientBean2.trafficUsedDownloadList : list, (i11 & 64) != 0 ? trafficUsageClientBean2.trafficUsedUploadList : list2, (i11 & 128) != 0 ? trafficUsageClientBean2.countType : str4);
    }

    @NotNull
    public final String component1() {
        return this.clientName;
    }

    @NotNull
    public final String component2() {
        return this.clientType;
    }

    @NotNull
    public final String component3() {
        return this.clientMac;
    }

    public final long component4() {
        return this.clientTrafficUsageDownload;
    }

    public final long component5() {
        return this.clientTrafficUsageUpload;
    }

    @NotNull
    public final List<Long> component6() {
        return this.trafficUsedDownloadList;
    }

    @NotNull
    public final List<Long> component7() {
        return this.trafficUsedUploadList;
    }

    @Nullable
    public final String component8() {
        return this.countType;
    }

    @NotNull
    public final TrafficUsageClientBean copy(@NotNull String str, @NotNull String str2, @NotNull String str3, long j10, long j11, @NotNull List<Long> list, @NotNull List<Long> list2, @Nullable String str4) {
        f0.p(str, "clientName");
        f0.p(str2, "clientType");
        f0.p(str3, "clientMac");
        List<Long> list3 = list;
        f0.p(list3, "trafficUsedDownloadList");
        List<Long> list4 = list2;
        f0.p(list4, "trafficUsedUploadList");
        return new TrafficUsageClientBean(str, str2, str3, j10, j11, list3, list4, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrafficUsageClientBean)) {
            return false;
        }
        TrafficUsageClientBean trafficUsageClientBean = (TrafficUsageClientBean) obj;
        return f0.g(this.clientName, trafficUsageClientBean.clientName) && f0.g(this.clientType, trafficUsageClientBean.clientType) && f0.g(this.clientMac, trafficUsageClientBean.clientMac) && this.clientTrafficUsageDownload == trafficUsageClientBean.clientTrafficUsageDownload && this.clientTrafficUsageUpload == trafficUsageClientBean.clientTrafficUsageUpload && f0.g(this.trafficUsedDownloadList, trafficUsageClientBean.trafficUsedDownloadList) && f0.g(this.trafficUsedUploadList, trafficUsageClientBean.trafficUsedUploadList) && f0.g(this.countType, trafficUsageClientBean.countType);
    }

    @NotNull
    public final String getClientMac() {
        return this.clientMac;
    }

    @NotNull
    public final String getClientName() {
        return this.clientName;
    }

    public final long getClientTrafficUsageDownload() {
        return this.clientTrafficUsageDownload;
    }

    public final long getClientTrafficUsageUpload() {
        return this.clientTrafficUsageUpload;
    }

    @NotNull
    public final String getClientType() {
        return this.clientType;
    }

    @Nullable
    public final String getCountType() {
        return this.countType;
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
        int hashCode = ((((((((((((this.clientName.hashCode() * 31) + this.clientType.hashCode()) * 31) + this.clientMac.hashCode()) * 31) + Long.hashCode(this.clientTrafficUsageDownload)) * 31) + Long.hashCode(this.clientTrafficUsageUpload)) * 31) + this.trafficUsedDownloadList.hashCode()) * 31) + this.trafficUsedUploadList.hashCode()) * 31;
        String str = this.countType;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setCountType(@Nullable String str) {
        this.countType = str;
    }

    @NotNull
    public String toString() {
        return "TrafficUsageClientBean(clientName=" + this.clientName + ", clientType=" + this.clientType + ", clientMac=" + this.clientMac + ", clientTrafficUsageDownload=" + this.clientTrafficUsageDownload + ", clientTrafficUsageUpload=" + this.clientTrafficUsageUpload + ", trafficUsedDownloadList=" + this.trafficUsedDownloadList + ", trafficUsedUploadList=" + this.trafficUsedUploadList + ", countType=" + this.countType + ')';
    }
}

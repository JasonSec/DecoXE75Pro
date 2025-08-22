package com.tplink.apps.feature.lan.ip.lanip.bean.analysis;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/bean/analysis/LANIPSaveInfoReportBean;", "", "lanIp", "", "subnetMask", "result", "Lcom/tplink/apps/feature/lan/ip/lanip/bean/analysis/SaveResult;", "failedReason", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/feature/lan/ip/lanip/bean/analysis/SaveResult;Ljava/lang/String;)V", "getFailedReason", "()Ljava/lang/String;", "setFailedReason", "(Ljava/lang/String;)V", "getLanIp", "setLanIp", "getResult", "()Lcom/tplink/apps/feature/lan/ip/lanip/bean/analysis/SaveResult;", "setResult", "(Lcom/tplink/apps/feature/lan/ip/lanip/bean/analysis/SaveResult;)V", "getSubnetMask", "setSubnetMask", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ip_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LANIPSaveInfoReportBean {
    @Nullable
    private String failedReason;
    @Nullable
    private String lanIp;
    @Nullable
    private SaveResult result;
    @Nullable
    private String subnetMask;

    public LANIPSaveInfoReportBean(@Nullable String str, @Nullable String str2, @Nullable SaveResult saveResult, @Nullable String str3) {
        this.lanIp = str;
        this.subnetMask = str2;
        this.result = saveResult;
        this.failedReason = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LANIPSaveInfoReportBean(String str, String str2, SaveResult saveResult, String str3, int i10, u uVar) {
        this(str, str2, (i10 & 4) != 0 ? null : saveResult, (i10 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ LANIPSaveInfoReportBean copy$default(LANIPSaveInfoReportBean lANIPSaveInfoReportBean, String str, String str2, SaveResult saveResult, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lANIPSaveInfoReportBean.lanIp;
        }
        if ((i10 & 2) != 0) {
            str2 = lANIPSaveInfoReportBean.subnetMask;
        }
        if ((i10 & 4) != 0) {
            saveResult = lANIPSaveInfoReportBean.result;
        }
        if ((i10 & 8) != 0) {
            str3 = lANIPSaveInfoReportBean.failedReason;
        }
        return lANIPSaveInfoReportBean.copy(str, str2, saveResult, str3);
    }

    @Nullable
    public final String component1() {
        return this.lanIp;
    }

    @Nullable
    public final String component2() {
        return this.subnetMask;
    }

    @Nullable
    public final SaveResult component3() {
        return this.result;
    }

    @Nullable
    public final String component4() {
        return this.failedReason;
    }

    @NotNull
    public final LANIPSaveInfoReportBean copy(@Nullable String str, @Nullable String str2, @Nullable SaveResult saveResult, @Nullable String str3) {
        return new LANIPSaveInfoReportBean(str, str2, saveResult, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LANIPSaveInfoReportBean)) {
            return false;
        }
        LANIPSaveInfoReportBean lANIPSaveInfoReportBean = (LANIPSaveInfoReportBean) obj;
        return f0.g(this.lanIp, lANIPSaveInfoReportBean.lanIp) && f0.g(this.subnetMask, lANIPSaveInfoReportBean.subnetMask) && this.result == lANIPSaveInfoReportBean.result && f0.g(this.failedReason, lANIPSaveInfoReportBean.failedReason);
    }

    @Nullable
    public final String getFailedReason() {
        return this.failedReason;
    }

    @Nullable
    public final String getLanIp() {
        return this.lanIp;
    }

    @Nullable
    public final SaveResult getResult() {
        return this.result;
    }

    @Nullable
    public final String getSubnetMask() {
        return this.subnetMask;
    }

    public int hashCode() {
        String str = this.lanIp;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subnetMask;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SaveResult saveResult = this.result;
        int hashCode3 = (hashCode2 + (saveResult == null ? 0 : saveResult.hashCode())) * 31;
        String str3 = this.failedReason;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode3 + i10;
    }

    public final void setFailedReason(@Nullable String str) {
        this.failedReason = str;
    }

    public final void setLanIp(@Nullable String str) {
        this.lanIp = str;
    }

    public final void setResult(@Nullable SaveResult saveResult) {
        this.result = saveResult;
    }

    public final void setSubnetMask(@Nullable String str) {
        this.subnetMask = str;
    }

    @NotNull
    public String toString() {
        return "LANIPSaveInfoReportBean(lanIp=" + this.lanIp + ", subnetMask=" + this.subnetMask + ", result=" + this.result + ", failedReason=" + this.failedReason + ')';
    }
}

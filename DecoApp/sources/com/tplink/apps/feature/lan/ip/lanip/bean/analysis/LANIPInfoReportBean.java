package com.tplink.apps.feature.lan.ip.lanip.bean.analysis;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/bean/analysis/LANIPInfoReportBean;", "", "lanIp", "", "subnetMask", "(Ljava/lang/String;Ljava/lang/String;)V", "getLanIp", "()Ljava/lang/String;", "setLanIp", "(Ljava/lang/String;)V", "getSubnetMask", "setSubnetMask", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ip_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LANIPInfoReportBean {
    @Nullable
    private String lanIp;
    @Nullable
    private String subnetMask;

    public LANIPInfoReportBean(@Nullable String str, @Nullable String str2) {
        this.lanIp = str;
        this.subnetMask = str2;
    }

    public static /* synthetic */ LANIPInfoReportBean copy$default(LANIPInfoReportBean lANIPInfoReportBean, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lANIPInfoReportBean.lanIp;
        }
        if ((i10 & 2) != 0) {
            str2 = lANIPInfoReportBean.subnetMask;
        }
        return lANIPInfoReportBean.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.lanIp;
    }

    @Nullable
    public final String component2() {
        return this.subnetMask;
    }

    @NotNull
    public final LANIPInfoReportBean copy(@Nullable String str, @Nullable String str2) {
        return new LANIPInfoReportBean(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LANIPInfoReportBean)) {
            return false;
        }
        LANIPInfoReportBean lANIPInfoReportBean = (LANIPInfoReportBean) obj;
        return f0.g(this.lanIp, lANIPInfoReportBean.lanIp) && f0.g(this.subnetMask, lANIPInfoReportBean.subnetMask);
    }

    @Nullable
    public final String getLanIp() {
        return this.lanIp;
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
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    public final void setLanIp(@Nullable String str) {
        this.lanIp = str;
    }

    public final void setSubnetMask(@Nullable String str) {
        this.subnetMask = str;
    }

    @NotNull
    public String toString() {
        return "LANIPInfoReportBean(lanIp=" + this.lanIp + ", subnetMask=" + this.subnetMask + ')';
    }
}

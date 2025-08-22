package com.tplink.apps.feature.nat.upnp.bean.analysis;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/nat/upnp/bean/analysis/UPnPGetInfoReportBean;", "", "enable", "", "(Z)V", "getEnable", "()Z", "setEnable", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UPnPGetInfoReportBean {
    @SerializedName("enable")
    private boolean enable;

    public UPnPGetInfoReportBean(boolean z10) {
        this.enable = z10;
    }

    public static /* synthetic */ UPnPGetInfoReportBean copy$default(UPnPGetInfoReportBean uPnPGetInfoReportBean, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = uPnPGetInfoReportBean.enable;
        }
        return uPnPGetInfoReportBean.copy(z10);
    }

    public final boolean component1() {
        return this.enable;
    }

    @NotNull
    public final UPnPGetInfoReportBean copy(boolean z10) {
        return new UPnPGetInfoReportBean(z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UPnPGetInfoReportBean) && this.enable == ((UPnPGetInfoReportBean) obj).enable;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        boolean z10 = this.enable;
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    public final void setEnable(boolean z10) {
        this.enable = z10;
    }

    @NotNull
    public String toString() {
        return "UPnPGetInfoReportBean(enable=" + this.enable + ')';
    }
}

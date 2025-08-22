package com.tplink.apps.feature.nat.upnp.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/nat/upnp/bean/analysis/UPnPSaveInfoReportBean;", "", "enable", "", "result", "Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "failedReason", "", "(ZLcom/tplink/apps/feature/nat/analysis/SaveResult;Ljava/lang/String;)V", "getEnable", "()Z", "setEnable", "(Z)V", "getFailedReason", "()Ljava/lang/String;", "setFailedReason", "(Ljava/lang/String;)V", "getResult", "()Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "setResult", "(Lcom/tplink/apps/feature/nat/analysis/SaveResult;)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UPnPSaveInfoReportBean {
    @SerializedName("enable")
    private boolean enable;
    @SerializedName("failed_reason")
    @Nullable
    private String failedReason;
    @SerializedName("result")
    @Nullable
    private SaveResult result;

    public UPnPSaveInfoReportBean(boolean z10, @Nullable SaveResult saveResult, @Nullable String str) {
        this.enable = z10;
        this.result = saveResult;
        this.failedReason = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UPnPSaveInfoReportBean(boolean z10, SaveResult saveResult, String str, int i10, u uVar) {
        this(z10, (i10 & 2) != 0 ? null : saveResult, (i10 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ UPnPSaveInfoReportBean copy$default(UPnPSaveInfoReportBean uPnPSaveInfoReportBean, boolean z10, SaveResult saveResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = uPnPSaveInfoReportBean.enable;
        }
        if ((i10 & 2) != 0) {
            saveResult = uPnPSaveInfoReportBean.result;
        }
        if ((i10 & 4) != 0) {
            str = uPnPSaveInfoReportBean.failedReason;
        }
        return uPnPSaveInfoReportBean.copy(z10, saveResult, str);
    }

    public final boolean component1() {
        return this.enable;
    }

    @Nullable
    public final SaveResult component2() {
        return this.result;
    }

    @Nullable
    public final String component3() {
        return this.failedReason;
    }

    @NotNull
    public final UPnPSaveInfoReportBean copy(boolean z10, @Nullable SaveResult saveResult, @Nullable String str) {
        return new UPnPSaveInfoReportBean(z10, saveResult, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UPnPSaveInfoReportBean)) {
            return false;
        }
        UPnPSaveInfoReportBean uPnPSaveInfoReportBean = (UPnPSaveInfoReportBean) obj;
        return this.enable == uPnPSaveInfoReportBean.enable && this.result == uPnPSaveInfoReportBean.result && f0.g(this.failedReason, uPnPSaveInfoReportBean.failedReason);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final String getFailedReason() {
        return this.failedReason;
    }

    @Nullable
    public final SaveResult getResult() {
        return this.result;
    }

    public int hashCode() {
        boolean z10 = this.enable;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        SaveResult saveResult = this.result;
        int i11 = 0;
        int hashCode = (i10 + (saveResult == null ? 0 : saveResult.hashCode())) * 31;
        String str = this.failedReason;
        if (str != null) {
            i11 = str.hashCode();
        }
        return hashCode + i11;
    }

    public final void setEnable(boolean z10) {
        this.enable = z10;
    }

    public final void setFailedReason(@Nullable String str) {
        this.failedReason = str;
    }

    public final void setResult(@Nullable SaveResult saveResult) {
        this.result = saveResult;
    }

    @NotNull
    public String toString() {
        return "UPnPSaveInfoReportBean(enable=" + this.enable + ", result=" + this.result + ", failedReason=" + this.failedReason + ')';
    }
}

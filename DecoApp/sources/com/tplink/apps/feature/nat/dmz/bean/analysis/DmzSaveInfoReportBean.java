package com.tplink.apps.feature.nat.dmz.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w5.b;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b!\u0010\"J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u0006HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/bean/analysis/DmzSaveInfoReportBean;", "", "Lw5/b;", "component1", "Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "component2", "", "component3", "dmzSaveInfo", "result", "failedReason", "copy", "toString", "", "hashCode", "other", "", "equals", "Lw5/b;", "getDmzSaveInfo", "()Lw5/b;", "setDmzSaveInfo", "(Lw5/b;)V", "Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "getResult", "()Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "setResult", "(Lcom/tplink/apps/feature/nat/analysis/SaveResult;)V", "Ljava/lang/String;", "getFailedReason", "()Ljava/lang/String;", "setFailedReason", "(Ljava/lang/String;)V", "<init>", "(Lw5/b;Lcom/tplink/apps/feature/nat/analysis/SaveResult;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class DmzSaveInfoReportBean {
    @SerializedName("dmz_save_info")
    @Nullable
    private b dmzSaveInfo;
    @SerializedName("failed_reason")
    @Nullable
    private String failedReason;
    @SerializedName("result")
    @Nullable
    private SaveResult result;

    public DmzSaveInfoReportBean() {
        this((b) null, (SaveResult) null, (String) null, 7, (u) null);
    }

    public DmzSaveInfoReportBean(@Nullable b bVar, @Nullable SaveResult saveResult, @Nullable String str) {
        this.dmzSaveInfo = bVar;
        this.result = saveResult;
        this.failedReason = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DmzSaveInfoReportBean(b bVar, SaveResult saveResult, String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bVar, (i10 & 2) != 0 ? null : saveResult, (i10 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ DmzSaveInfoReportBean copy$default(DmzSaveInfoReportBean dmzSaveInfoReportBean, b bVar, SaveResult saveResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = dmzSaveInfoReportBean.dmzSaveInfo;
        }
        if ((i10 & 2) != 0) {
            saveResult = dmzSaveInfoReportBean.result;
        }
        if ((i10 & 4) != 0) {
            str = dmzSaveInfoReportBean.failedReason;
        }
        return dmzSaveInfoReportBean.copy(bVar, saveResult, str);
    }

    @Nullable
    public final b component1() {
        return this.dmzSaveInfo;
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
    public final DmzSaveInfoReportBean copy(@Nullable b bVar, @Nullable SaveResult saveResult, @Nullable String str) {
        return new DmzSaveInfoReportBean(bVar, saveResult, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DmzSaveInfoReportBean)) {
            return false;
        }
        DmzSaveInfoReportBean dmzSaveInfoReportBean = (DmzSaveInfoReportBean) obj;
        return f0.g(this.dmzSaveInfo, dmzSaveInfoReportBean.dmzSaveInfo) && this.result == dmzSaveInfoReportBean.result && f0.g(this.failedReason, dmzSaveInfoReportBean.failedReason);
    }

    @Nullable
    public final b getDmzSaveInfo() {
        return this.dmzSaveInfo;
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
        b bVar = this.dmzSaveInfo;
        int i10 = 0;
        int hashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        SaveResult saveResult = this.result;
        int hashCode2 = (hashCode + (saveResult == null ? 0 : saveResult.hashCode())) * 31;
        String str = this.failedReason;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setDmzSaveInfo(@Nullable b bVar) {
        this.dmzSaveInfo = bVar;
    }

    public final void setFailedReason(@Nullable String str) {
        this.failedReason = str;
    }

    public final void setResult(@Nullable SaveResult saveResult) {
        this.result = saveResult;
    }

    @NotNull
    public String toString() {
        return "DmzSaveInfoReportBean(dmzSaveInfo=" + this.dmzSaveInfo + ", result=" + this.result + ", failedReason=" + this.failedReason + ')';
    }
}

package com.tplink.apps.feature.lan.ip.dhcp.bean.analysis;

import com.tplink.apps.data.lan.ip.dhcp.model.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b!\u0010\"J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u0006HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/bean/analysis/DHCPServerSaveReportBean;", "", "Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "component1", "Lcom/tplink/apps/feature/lan/ip/dhcp/bean/analysis/SaveResult;", "component2", "", "component3", "dhcpSaveInfo", "result", "failedReason", "copy", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "getDhcpSaveInfo", "()Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "setDhcpSaveInfo", "(Lcom/tplink/apps/data/lan/ip/dhcp/model/a;)V", "Lcom/tplink/apps/feature/lan/ip/dhcp/bean/analysis/SaveResult;", "getResult", "()Lcom/tplink/apps/feature/lan/ip/dhcp/bean/analysis/SaveResult;", "setResult", "(Lcom/tplink/apps/feature/lan/ip/dhcp/bean/analysis/SaveResult;)V", "Ljava/lang/String;", "getFailedReason", "()Ljava/lang/String;", "setFailedReason", "(Ljava/lang/String;)V", "<init>", "(Lcom/tplink/apps/data/lan/ip/dhcp/model/a;Lcom/tplink/apps/feature/lan/ip/dhcp/bean/analysis/SaveResult;Ljava/lang/String;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class DHCPServerSaveReportBean {
    @Nullable
    private a dhcpSaveInfo;
    @Nullable
    private String failedReason;
    @Nullable
    private SaveResult result;

    public DHCPServerSaveReportBean() {
        this((a) null, (SaveResult) null, (String) null, 7, (u) null);
    }

    public DHCPServerSaveReportBean(@Nullable a aVar, @Nullable SaveResult saveResult, @Nullable String str) {
        this.dhcpSaveInfo = aVar;
        this.result = saveResult;
        this.failedReason = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DHCPServerSaveReportBean(a aVar, SaveResult saveResult, String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : aVar, (i10 & 2) != 0 ? null : saveResult, (i10 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ DHCPServerSaveReportBean copy$default(DHCPServerSaveReportBean dHCPServerSaveReportBean, a aVar, SaveResult saveResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = dHCPServerSaveReportBean.dhcpSaveInfo;
        }
        if ((i10 & 2) != 0) {
            saveResult = dHCPServerSaveReportBean.result;
        }
        if ((i10 & 4) != 0) {
            str = dHCPServerSaveReportBean.failedReason;
        }
        return dHCPServerSaveReportBean.copy(aVar, saveResult, str);
    }

    @Nullable
    public final a component1() {
        return this.dhcpSaveInfo;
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
    public final DHCPServerSaveReportBean copy(@Nullable a aVar, @Nullable SaveResult saveResult, @Nullable String str) {
        return new DHCPServerSaveReportBean(aVar, saveResult, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DHCPServerSaveReportBean)) {
            return false;
        }
        DHCPServerSaveReportBean dHCPServerSaveReportBean = (DHCPServerSaveReportBean) obj;
        return f0.g(this.dhcpSaveInfo, dHCPServerSaveReportBean.dhcpSaveInfo) && this.result == dHCPServerSaveReportBean.result && f0.g(this.failedReason, dHCPServerSaveReportBean.failedReason);
    }

    @Nullable
    public final a getDhcpSaveInfo() {
        return this.dhcpSaveInfo;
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
        a aVar = this.dhcpSaveInfo;
        int i10 = 0;
        int hashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        SaveResult saveResult = this.result;
        int hashCode2 = (hashCode + (saveResult == null ? 0 : saveResult.hashCode())) * 31;
        String str = this.failedReason;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setDhcpSaveInfo(@Nullable a aVar) {
        this.dhcpSaveInfo = aVar;
    }

    public final void setFailedReason(@Nullable String str) {
        this.failedReason = str;
    }

    public final void setResult(@Nullable SaveResult saveResult) {
        this.result = saveResult;
    }

    @NotNull
    public String toString() {
        return "DHCPServerSaveReportBean(dhcpSaveInfo=" + this.dhcpSaveInfo + ", result=" + this.result + ", failedReason=" + this.failedReason + ')';
    }
}

package com.tplink.apps.feature.nat.portforwarding.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/bean/analysis/PortForwardingModifyReportBean;", "", "portForwarding", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "result", "Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "failedReason", "", "(Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;Lcom/tplink/apps/feature/nat/analysis/SaveResult;Ljava/lang/String;)V", "getFailedReason", "()Ljava/lang/String;", "setFailedReason", "(Ljava/lang/String;)V", "getPortForwarding", "()Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "setPortForwarding", "(Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;)V", "getResult", "()Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "setResult", "(Lcom/tplink/apps/feature/nat/analysis/SaveResult;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortForwardingModifyReportBean {
    @SerializedName("failed_reason")
    @Nullable
    private String failedReason;
    @SerializedName("port_forwarding")
    @Nullable
    private PortForwardingInfo portForwarding;
    @SerializedName("result")
    @Nullable
    private SaveResult result;

    public PortForwardingModifyReportBean() {
        this((PortForwardingInfo) null, (SaveResult) null, (String) null, 7, (u) null);
    }

    public PortForwardingModifyReportBean(@Nullable PortForwardingInfo portForwardingInfo, @Nullable SaveResult saveResult, @Nullable String str) {
        this.portForwarding = portForwardingInfo;
        this.result = saveResult;
        this.failedReason = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PortForwardingModifyReportBean(PortForwardingInfo portForwardingInfo, SaveResult saveResult, String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : portForwardingInfo, (i10 & 2) != 0 ? null : saveResult, (i10 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ PortForwardingModifyReportBean copy$default(PortForwardingModifyReportBean portForwardingModifyReportBean, PortForwardingInfo portForwardingInfo, SaveResult saveResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            portForwardingInfo = portForwardingModifyReportBean.portForwarding;
        }
        if ((i10 & 2) != 0) {
            saveResult = portForwardingModifyReportBean.result;
        }
        if ((i10 & 4) != 0) {
            str = portForwardingModifyReportBean.failedReason;
        }
        return portForwardingModifyReportBean.copy(portForwardingInfo, saveResult, str);
    }

    @Nullable
    public final PortForwardingInfo component1() {
        return this.portForwarding;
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
    public final PortForwardingModifyReportBean copy(@Nullable PortForwardingInfo portForwardingInfo, @Nullable SaveResult saveResult, @Nullable String str) {
        return new PortForwardingModifyReportBean(portForwardingInfo, saveResult, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortForwardingModifyReportBean)) {
            return false;
        }
        PortForwardingModifyReportBean portForwardingModifyReportBean = (PortForwardingModifyReportBean) obj;
        return f0.g(this.portForwarding, portForwardingModifyReportBean.portForwarding) && this.result == portForwardingModifyReportBean.result && f0.g(this.failedReason, portForwardingModifyReportBean.failedReason);
    }

    @Nullable
    public final String getFailedReason() {
        return this.failedReason;
    }

    @Nullable
    public final PortForwardingInfo getPortForwarding() {
        return this.portForwarding;
    }

    @Nullable
    public final SaveResult getResult() {
        return this.result;
    }

    public int hashCode() {
        PortForwardingInfo portForwardingInfo = this.portForwarding;
        int i10 = 0;
        int hashCode = (portForwardingInfo == null ? 0 : portForwardingInfo.hashCode()) * 31;
        SaveResult saveResult = this.result;
        int hashCode2 = (hashCode + (saveResult == null ? 0 : saveResult.hashCode())) * 31;
        String str = this.failedReason;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setFailedReason(@Nullable String str) {
        this.failedReason = str;
    }

    public final void setPortForwarding(@Nullable PortForwardingInfo portForwardingInfo) {
        this.portForwarding = portForwardingInfo;
    }

    public final void setResult(@Nullable SaveResult saveResult) {
        this.result = saveResult;
    }

    @NotNull
    public String toString() {
        return "PortForwardingModifyReportBean(portForwarding=" + this.portForwarding + ", result=" + this.result + ", failedReason=" + this.failedReason + ')';
    }
}

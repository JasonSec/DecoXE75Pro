package com.tplink.lib.networktoolsbox.ui.monitor.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/DiagnosisInfo;", "", "lastDiagnosisTimeStr", "", "wifiRating", "", "wifiUpSpeed", "wifiDownSpeed", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLastDiagnosisTimeStr", "()Ljava/lang/String;", "setLastDiagnosisTimeStr", "(Ljava/lang/String;)V", "getWifiDownSpeed", "setWifiDownSpeed", "getWifiRating", "()I", "setWifiRating", "(I)V", "getWifiUpSpeed", "setWifiUpSpeed", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DiagnosisInfo {
    @NotNull
    private String lastDiagnosisTimeStr;
    @NotNull
    private String wifiDownSpeed;
    private int wifiRating;
    @NotNull
    private String wifiUpSpeed;

    public DiagnosisInfo() {
        this((String) null, 0, (String) null, (String) null, 15, (u) null);
    }

    public DiagnosisInfo(@NotNull String str, int i10, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "lastDiagnosisTimeStr");
        f0.p(str2, "wifiUpSpeed");
        f0.p(str3, "wifiDownSpeed");
        this.lastDiagnosisTimeStr = str;
        this.wifiRating = i10;
        this.wifiUpSpeed = str2;
        this.wifiDownSpeed = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DiagnosisInfo(String str, int i10, String str2, String str3, int i11, u uVar) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? "-" : str2, (i11 & 8) != 0 ? "-" : str3);
    }

    public static /* synthetic */ DiagnosisInfo copy$default(DiagnosisInfo diagnosisInfo, String str, int i10, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = diagnosisInfo.lastDiagnosisTimeStr;
        }
        if ((i11 & 2) != 0) {
            i10 = diagnosisInfo.wifiRating;
        }
        if ((i11 & 4) != 0) {
            str2 = diagnosisInfo.wifiUpSpeed;
        }
        if ((i11 & 8) != 0) {
            str3 = diagnosisInfo.wifiDownSpeed;
        }
        return diagnosisInfo.copy(str, i10, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.lastDiagnosisTimeStr;
    }

    public final int component2() {
        return this.wifiRating;
    }

    @NotNull
    public final String component3() {
        return this.wifiUpSpeed;
    }

    @NotNull
    public final String component4() {
        return this.wifiDownSpeed;
    }

    @NotNull
    public final DiagnosisInfo copy(@NotNull String str, int i10, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "lastDiagnosisTimeStr");
        f0.p(str2, "wifiUpSpeed");
        f0.p(str3, "wifiDownSpeed");
        return new DiagnosisInfo(str, i10, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiagnosisInfo)) {
            return false;
        }
        DiagnosisInfo diagnosisInfo = (DiagnosisInfo) obj;
        return f0.g(this.lastDiagnosisTimeStr, diagnosisInfo.lastDiagnosisTimeStr) && this.wifiRating == diagnosisInfo.wifiRating && f0.g(this.wifiUpSpeed, diagnosisInfo.wifiUpSpeed) && f0.g(this.wifiDownSpeed, diagnosisInfo.wifiDownSpeed);
    }

    @NotNull
    public final String getLastDiagnosisTimeStr() {
        return this.lastDiagnosisTimeStr;
    }

    @NotNull
    public final String getWifiDownSpeed() {
        return this.wifiDownSpeed;
    }

    public final int getWifiRating() {
        return this.wifiRating;
    }

    @NotNull
    public final String getWifiUpSpeed() {
        return this.wifiUpSpeed;
    }

    public int hashCode() {
        return (((((this.lastDiagnosisTimeStr.hashCode() * 31) + Integer.hashCode(this.wifiRating)) * 31) + this.wifiUpSpeed.hashCode()) * 31) + this.wifiDownSpeed.hashCode();
    }

    public final void setLastDiagnosisTimeStr(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.lastDiagnosisTimeStr = str;
    }

    public final void setWifiDownSpeed(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.wifiDownSpeed = str;
    }

    public final void setWifiRating(int i10) {
        this.wifiRating = i10;
    }

    public final void setWifiUpSpeed(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.wifiUpSpeed = str;
    }

    @NotNull
    public String toString() {
        return "DiagnosisInfo(lastDiagnosisTimeStr=" + this.lastDiagnosisTimeStr + ", wifiRating=" + this.wifiRating + ", wifiUpSpeed=" + this.wifiUpSpeed + ", wifiDownSpeed=" + this.wifiDownSpeed + ')';
    }
}

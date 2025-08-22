package com.tplink.apps.data.tss.model;

import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003JU\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\fHÖ\u0001R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00064"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssReport;", "", "errorNum", "", "provisionee", "Lcom/tplink/apps/data/tss/model/TssProvisionee;", "provisioner", "Lcom/tplink/apps/data/tss/model/TssProvisioner;", "capability", "Lcom/tplink/apps/data/tss/model/TssCapability;", "rssi", "shellColor", "", "replacementVersion", "(ILcom/tplink/apps/data/tss/model/TssProvisionee;Lcom/tplink/apps/data/tss/model/TssProvisioner;Lcom/tplink/apps/data/tss/model/TssCapability;ILjava/lang/String;I)V", "getCapability", "()Lcom/tplink/apps/data/tss/model/TssCapability;", "setCapability", "(Lcom/tplink/apps/data/tss/model/TssCapability;)V", "getErrorNum", "()I", "setErrorNum", "(I)V", "getProvisionee", "()Lcom/tplink/apps/data/tss/model/TssProvisionee;", "setProvisionee", "(Lcom/tplink/apps/data/tss/model/TssProvisionee;)V", "getProvisioner", "()Lcom/tplink/apps/data/tss/model/TssProvisioner;", "setProvisioner", "(Lcom/tplink/apps/data/tss/model/TssProvisioner;)V", "getReplacementVersion", "setReplacementVersion", "getRssi", "setRssi", "getShellColor", "()Ljava/lang/String;", "setShellColor", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@TLVStructure
public final class TssReport {
    @Nullable
    @TLVType(1)
    private TssCapability capability;
    @TLVType(46)
    private int errorNum;
    @Nullable
    @TLVType(3)
    private TssProvisionee provisionee;
    @Nullable
    @TLVType(2)
    private TssProvisioner provisioner;
    @TLVType(56)
    private int replacementVersion;
    @TLVType(17)
    private int rssi;
    @NotNull
    @TLVType(59)
    private String shellColor;

    public TssReport() {
        this(0, (TssProvisionee) null, (TssProvisioner) null, (TssCapability) null, 0, (String) null, 0, 127, (u) null);
    }

    public TssReport(int i10, @Nullable TssProvisionee tssProvisionee, @Nullable TssProvisioner tssProvisioner, @Nullable TssCapability tssCapability, int i11, @NotNull String str, int i12) {
        f0.p(str, "shellColor");
        this.errorNum = i10;
        this.provisionee = tssProvisionee;
        this.provisioner = tssProvisioner;
        this.capability = tssCapability;
        this.rssi = i11;
        this.shellColor = str;
        this.replacementVersion = i12;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TssReport(int r7, com.tplink.apps.data.tss.model.TssProvisionee r8, com.tplink.apps.data.tss.model.TssProvisioner r9, com.tplink.apps.data.tss.model.TssCapability r10, int r11, java.lang.String r12, int r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            r1 = 0
            if (r7 == 0) goto L_0x000f
            r2 = r1
            goto L_0x0010
        L_0x000f:
            r2 = r8
        L_0x0010:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0016
            r3 = r1
            goto L_0x0017
        L_0x0016:
            r3 = r9
        L_0x0017:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r1 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            java.lang.String r12 = ""
        L_0x002a:
            r5 = r12
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r2
            r10 = r3
            r11 = r1
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssReport.<init>(int, com.tplink.apps.data.tss.model.TssProvisionee, com.tplink.apps.data.tss.model.TssProvisioner, com.tplink.apps.data.tss.model.TssCapability, int, java.lang.String, int, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ TssReport copy$default(TssReport tssReport, int i10, TssProvisionee tssProvisionee, TssProvisioner tssProvisioner, TssCapability tssCapability, int i11, String str, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = tssReport.errorNum;
        }
        if ((i13 & 2) != 0) {
            tssProvisionee = tssReport.provisionee;
        }
        TssProvisionee tssProvisionee2 = tssProvisionee;
        if ((i13 & 4) != 0) {
            tssProvisioner = tssReport.provisioner;
        }
        TssProvisioner tssProvisioner2 = tssProvisioner;
        if ((i13 & 8) != 0) {
            tssCapability = tssReport.capability;
        }
        TssCapability tssCapability2 = tssCapability;
        if ((i13 & 16) != 0) {
            i11 = tssReport.rssi;
        }
        int i14 = i11;
        if ((i13 & 32) != 0) {
            str = tssReport.shellColor;
        }
        String str2 = str;
        if ((i13 & 64) != 0) {
            i12 = tssReport.replacementVersion;
        }
        return tssReport.copy(i10, tssProvisionee2, tssProvisioner2, tssCapability2, i14, str2, i12);
    }

    public final int component1() {
        return this.errorNum;
    }

    @Nullable
    public final TssProvisionee component2() {
        return this.provisionee;
    }

    @Nullable
    public final TssProvisioner component3() {
        return this.provisioner;
    }

    @Nullable
    public final TssCapability component4() {
        return this.capability;
    }

    public final int component5() {
        return this.rssi;
    }

    @NotNull
    public final String component6() {
        return this.shellColor;
    }

    public final int component7() {
        return this.replacementVersion;
    }

    @NotNull
    public final TssReport copy(int i10, @Nullable TssProvisionee tssProvisionee, @Nullable TssProvisioner tssProvisioner, @Nullable TssCapability tssCapability, int i11, @NotNull String str, int i12) {
        f0.p(str, "shellColor");
        return new TssReport(i10, tssProvisionee, tssProvisioner, tssCapability, i11, str, i12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TssReport)) {
            return false;
        }
        TssReport tssReport = (TssReport) obj;
        return this.errorNum == tssReport.errorNum && f0.g(this.provisionee, tssReport.provisionee) && f0.g(this.provisioner, tssReport.provisioner) && f0.g(this.capability, tssReport.capability) && this.rssi == tssReport.rssi && f0.g(this.shellColor, tssReport.shellColor) && this.replacementVersion == tssReport.replacementVersion;
    }

    @Nullable
    public final TssCapability getCapability() {
        return this.capability;
    }

    public final int getErrorNum() {
        return this.errorNum;
    }

    @Nullable
    public final TssProvisionee getProvisionee() {
        return this.provisionee;
    }

    @Nullable
    public final TssProvisioner getProvisioner() {
        return this.provisioner;
    }

    public final int getReplacementVersion() {
        return this.replacementVersion;
    }

    public final int getRssi() {
        return this.rssi;
    }

    @NotNull
    public final String getShellColor() {
        return this.shellColor;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.errorNum) * 31;
        TssProvisionee tssProvisionee = this.provisionee;
        int i10 = 0;
        int hashCode2 = (hashCode + (tssProvisionee == null ? 0 : tssProvisionee.hashCode())) * 31;
        TssProvisioner tssProvisioner = this.provisioner;
        int hashCode3 = (hashCode2 + (tssProvisioner == null ? 0 : tssProvisioner.hashCode())) * 31;
        TssCapability tssCapability = this.capability;
        if (tssCapability != null) {
            i10 = tssCapability.hashCode();
        }
        return ((((((hashCode3 + i10) * 31) + Integer.hashCode(this.rssi)) * 31) + this.shellColor.hashCode()) * 31) + Integer.hashCode(this.replacementVersion);
    }

    public final void setCapability(@Nullable TssCapability tssCapability) {
        this.capability = tssCapability;
    }

    public final void setErrorNum(int i10) {
        this.errorNum = i10;
    }

    public final void setProvisionee(@Nullable TssProvisionee tssProvisionee) {
        this.provisionee = tssProvisionee;
    }

    public final void setProvisioner(@Nullable TssProvisioner tssProvisioner) {
        this.provisioner = tssProvisioner;
    }

    public final void setReplacementVersion(int i10) {
        this.replacementVersion = i10;
    }

    public final void setRssi(int i10) {
        this.rssi = i10;
    }

    public final void setShellColor(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.shellColor = str;
    }

    @NotNull
    public String toString() {
        return "TssReport(errorNum=" + this.errorNum + ", provisionee=" + this.provisionee + ", provisioner=" + this.provisioner + ", capability=" + this.capability + ", rssi=" + this.rssi + ", shellColor=" + this.shellColor + ", replacementVersion=" + this.replacementVersion + ')';
    }
}

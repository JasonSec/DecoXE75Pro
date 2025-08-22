package com.tplink.apps.feature.nat.addressreservation.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/bean/analysis/ReservationListModifyReportBean;", "", "ip", "", "mac", "originalIp", "originalMac", "result", "Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "failedReason", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/feature/nat/analysis/SaveResult;Ljava/lang/String;)V", "getFailedReason", "()Ljava/lang/String;", "setFailedReason", "(Ljava/lang/String;)V", "getIp", "setIp", "getMac", "setMac", "getOriginalIp", "setOriginalIp", "getOriginalMac", "setOriginalMac", "getResult", "()Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "setResult", "(Lcom/tplink/apps/feature/nat/analysis/SaveResult;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ReservationListModifyReportBean {
    @SerializedName("failed_reason")
    @Nullable
    private String failedReason;
    @Nullable

    /* renamed from: ip  reason: collision with root package name */
    private String f32361ip;
    @Nullable
    private String mac;
    @SerializedName("original_ip")
    @Nullable
    private String originalIp;
    @SerializedName("original_mac")
    @Nullable
    private String originalMac;
    @SerializedName("result")
    @Nullable
    private SaveResult result;

    public ReservationListModifyReportBean() {
        this((String) null, (String) null, (String) null, (String) null, (SaveResult) null, (String) null, 63, (u) null);
    }

    public ReservationListModifyReportBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable SaveResult saveResult, @Nullable String str5) {
        this.f32361ip = str;
        this.mac = str2;
        this.originalIp = str3;
        this.originalMac = str4;
        this.result = saveResult;
        this.failedReason = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ReservationListModifyReportBean(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, com.tplink.apps.feature.nat.analysis.SaveResult r10, java.lang.String r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.bean.analysis.ReservationListModifyReportBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.tplink.apps.feature.nat.analysis.SaveResult, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ReservationListModifyReportBean copy$default(ReservationListModifyReportBean reservationListModifyReportBean, String str, String str2, String str3, String str4, SaveResult saveResult, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = reservationListModifyReportBean.f32361ip;
        }
        if ((i10 & 2) != 0) {
            str2 = reservationListModifyReportBean.mac;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = reservationListModifyReportBean.originalIp;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = reservationListModifyReportBean.originalMac;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            saveResult = reservationListModifyReportBean.result;
        }
        SaveResult saveResult2 = saveResult;
        if ((i10 & 32) != 0) {
            str5 = reservationListModifyReportBean.failedReason;
        }
        return reservationListModifyReportBean.copy(str, str6, str7, str8, saveResult2, str5);
    }

    @Nullable
    public final String component1() {
        return this.f32361ip;
    }

    @Nullable
    public final String component2() {
        return this.mac;
    }

    @Nullable
    public final String component3() {
        return this.originalIp;
    }

    @Nullable
    public final String component4() {
        return this.originalMac;
    }

    @Nullable
    public final SaveResult component5() {
        return this.result;
    }

    @Nullable
    public final String component6() {
        return this.failedReason;
    }

    @NotNull
    public final ReservationListModifyReportBean copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable SaveResult saveResult, @Nullable String str5) {
        return new ReservationListModifyReportBean(str, str2, str3, str4, saveResult, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReservationListModifyReportBean)) {
            return false;
        }
        ReservationListModifyReportBean reservationListModifyReportBean = (ReservationListModifyReportBean) obj;
        return f0.g(this.f32361ip, reservationListModifyReportBean.f32361ip) && f0.g(this.mac, reservationListModifyReportBean.mac) && f0.g(this.originalIp, reservationListModifyReportBean.originalIp) && f0.g(this.originalMac, reservationListModifyReportBean.originalMac) && this.result == reservationListModifyReportBean.result && f0.g(this.failedReason, reservationListModifyReportBean.failedReason);
    }

    @Nullable
    public final String getFailedReason() {
        return this.failedReason;
    }

    @Nullable
    public final String getIp() {
        return this.f32361ip;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getOriginalIp() {
        return this.originalIp;
    }

    @Nullable
    public final String getOriginalMac() {
        return this.originalMac;
    }

    @Nullable
    public final SaveResult getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.f32361ip;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mac;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalIp;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.originalMac;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        SaveResult saveResult = this.result;
        int hashCode5 = (hashCode4 + (saveResult == null ? 0 : saveResult.hashCode())) * 31;
        String str5 = this.failedReason;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return hashCode5 + i10;
    }

    public final void setFailedReason(@Nullable String str) {
        this.failedReason = str;
    }

    public final void setIp(@Nullable String str) {
        this.f32361ip = str;
    }

    public final void setMac(@Nullable String str) {
        this.mac = str;
    }

    public final void setOriginalIp(@Nullable String str) {
        this.originalIp = str;
    }

    public final void setOriginalMac(@Nullable String str) {
        this.originalMac = str;
    }

    public final void setResult(@Nullable SaveResult saveResult) {
        this.result = saveResult;
    }

    @NotNull
    public String toString() {
        return "ReservationListModifyReportBean(ip=" + this.f32361ip + ", mac=" + this.mac + ", originalIp=" + this.originalIp + ", originalMac=" + this.originalMac + ", result=" + this.result + ", failedReason=" + this.failedReason + ')';
    }
}

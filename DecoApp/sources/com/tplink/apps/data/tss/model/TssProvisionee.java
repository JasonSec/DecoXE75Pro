package com.tplink.apps.data.tss.model;

import androidx.core.app.FrameMetricsAggregator;
import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jy\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00064"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssProvisionee;", "", "deviceModel", "", "deviceType", "deviceMac", "groupId", "systemMode", "", "hardwareVersion", "countryCode", "publicKey", "ca", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCa", "()Ljava/lang/String;", "setCa", "(Ljava/lang/String;)V", "getCountryCode", "setCountryCode", "getDeviceMac", "setDeviceMac", "getDeviceModel", "setDeviceModel", "getDeviceType", "setDeviceType", "getGroupId", "setGroupId", "getHardwareVersion", "setHardwareVersion", "getPublicKey", "setPublicKey", "getSystemMode", "()Ljava/util/List;", "setSystemMode", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@TLVStructure
public final class TssProvisionee {
    @Nullable
    @TLVType(42)

    /* renamed from: ca  reason: collision with root package name */
    private String f29335ca;
    @Nullable
    @TLVType(58)
    private String countryCode;
    @Nullable
    @TLVType(15)
    private String deviceMac;
    @Nullable
    @TLVType(14)
    private String deviceModel;
    @Nullable
    @TLVType(11)
    private String deviceType;
    @Nullable
    @TLVType(47)
    private String groupId;
    @Nullable
    @TLVType(57)
    private String hardwareVersion;
    @Nullable
    @TLVType(39)
    private String publicKey;
    @NotNull
    @TLVType(4)
    private List<String> systemMode;

    public TssProvisionee() {
        this((String) null, (String) null, (String) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    public TssProvisionee(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull List<String> list, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        f0.p(list, "systemMode");
        this.deviceModel = str;
        this.deviceType = str2;
        this.deviceMac = str3;
        this.groupId = str4;
        this.systemMode = list;
        this.hardwareVersion = str5;
        this.countryCode = str6;
        this.publicKey = str7;
        this.f29335ca = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TssProvisionee(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.util.List r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.u r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            goto L_0x002a
        L_0x0029:
            r6 = r15
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = r2
            goto L_0x0032
        L_0x0030:
            r7 = r16
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = r2
            goto L_0x003a
        L_0x0038:
            r8 = r17
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = r2
            goto L_0x0042
        L_0x0040:
            r9 = r18
        L_0x0042:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0047
            goto L_0x0049
        L_0x0047:
            r2 = r19
        L_0x0049:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssProvisionee.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ TssProvisionee copy$default(TssProvisionee tssProvisionee, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, int i10, Object obj) {
        TssProvisionee tssProvisionee2 = tssProvisionee;
        int i11 = i10;
        return tssProvisionee.copy((i11 & 1) != 0 ? tssProvisionee2.deviceModel : str, (i11 & 2) != 0 ? tssProvisionee2.deviceType : str2, (i11 & 4) != 0 ? tssProvisionee2.deviceMac : str3, (i11 & 8) != 0 ? tssProvisionee2.groupId : str4, (i11 & 16) != 0 ? tssProvisionee2.systemMode : list, (i11 & 32) != 0 ? tssProvisionee2.hardwareVersion : str5, (i11 & 64) != 0 ? tssProvisionee2.countryCode : str6, (i11 & 128) != 0 ? tssProvisionee2.publicKey : str7, (i11 & 256) != 0 ? tssProvisionee2.f29335ca : str8);
    }

    @Nullable
    public final String component1() {
        return this.deviceModel;
    }

    @Nullable
    public final String component2() {
        return this.deviceType;
    }

    @Nullable
    public final String component3() {
        return this.deviceMac;
    }

    @Nullable
    public final String component4() {
        return this.groupId;
    }

    @NotNull
    public final List<String> component5() {
        return this.systemMode;
    }

    @Nullable
    public final String component6() {
        return this.hardwareVersion;
    }

    @Nullable
    public final String component7() {
        return this.countryCode;
    }

    @Nullable
    public final String component8() {
        return this.publicKey;
    }

    @Nullable
    public final String component9() {
        return this.f29335ca;
    }

    @NotNull
    public final TssProvisionee copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull List<String> list, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        List<String> list2 = list;
        f0.p(list2, "systemMode");
        return new TssProvisionee(str, str2, str3, str4, list2, str5, str6, str7, str8);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TssProvisionee)) {
            return false;
        }
        TssProvisionee tssProvisionee = (TssProvisionee) obj;
        return f0.g(this.deviceModel, tssProvisionee.deviceModel) && f0.g(this.deviceType, tssProvisionee.deviceType) && f0.g(this.deviceMac, tssProvisionee.deviceMac) && f0.g(this.groupId, tssProvisionee.groupId) && f0.g(this.systemMode, tssProvisionee.systemMode) && f0.g(this.hardwareVersion, tssProvisionee.hardwareVersion) && f0.g(this.countryCode, tssProvisionee.countryCode) && f0.g(this.publicKey, tssProvisionee.publicKey) && f0.g(this.f29335ca, tssProvisionee.f29335ca);
    }

    @Nullable
    public final String getCa() {
        return this.f29335ca;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getGroupId() {
        return this.groupId;
    }

    @Nullable
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    @Nullable
    public final String getPublicKey() {
        return this.publicKey;
    }

    @NotNull
    public final List<String> getSystemMode() {
        return this.systemMode;
    }

    public int hashCode() {
        String str = this.deviceModel;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceType;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceMac;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.groupId;
        int hashCode4 = (((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.systemMode.hashCode()) * 31;
        String str5 = this.hardwareVersion;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.countryCode;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.publicKey;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f29335ca;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return hashCode7 + i10;
    }

    public final void setCa(@Nullable String str) {
        this.f29335ca = str;
    }

    public final void setCountryCode(@Nullable String str) {
        this.countryCode = str;
    }

    public final void setDeviceMac(@Nullable String str) {
        this.deviceMac = str;
    }

    public final void setDeviceModel(@Nullable String str) {
        this.deviceModel = str;
    }

    public final void setDeviceType(@Nullable String str) {
        this.deviceType = str;
    }

    public final void setGroupId(@Nullable String str) {
        this.groupId = str;
    }

    public final void setHardwareVersion(@Nullable String str) {
        this.hardwareVersion = str;
    }

    public final void setPublicKey(@Nullable String str) {
        this.publicKey = str;
    }

    public final void setSystemMode(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.systemMode = list;
    }

    @NotNull
    public String toString() {
        return "TssProvisionee(deviceModel=" + this.deviceModel + ", deviceType=" + this.deviceType + ", deviceMac=" + this.deviceMac + ", groupId=" + this.groupId + ", systemMode=" + this.systemMode + ", hardwareVersion=" + this.hardwareVersion + ", countryCode=" + this.countryCode + ", publicKey=" + this.publicKey + ", ca=" + this.f29335ca + ')';
    }
}

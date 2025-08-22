package com.tplink.base.util.wireless.tdp.bean;

import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtputility.tlv.annotation.TLVCustomAdapter;
import com.tplink.libtputility.tlv.annotation.TLVType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.a;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0019\b\u0016\u0018\u00002\u00020\u0001B«\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e¢\u0006\u0002\u0010\u0014J\b\u0010&\u001a\u00020\u0003H\u0016R\u001a\u0010\u0013\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0011\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u001bR\u0016\u0010\u000f\u001a\u00020\u000e8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0016\u0010\u0010\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001b¨\u0006'"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/TDPTLVDevice;", "Lcom/tplink/base/util/wireless/tdp/bean/TDPGenericDevice;", "ip", "", "mac", "deviceId", "deviceType", "deviceModel", "factoryDefault", "", "subnetMask", "hostname", "ssid", "productId", "", "loginMode", "tpFileEnable", "isEncrypted", "nickname", "fwType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IZZLjava/lang/String;I)V", "getFwType", "()I", "setFwType", "(I)V", "getHostname", "()Ljava/lang/String;", "()Z", "getLoginMode", "getNickname", "setNickname", "(Ljava/lang/String;)V", "getProductId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSsid", "getSubnetMask", "getTpFileEnable", "getDeviceIdMd5", "libNTC_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TDPTLVDevice extends TDPGenericDevice {
    private int fwType;
    @Nullable
    @TLVType(5)
    private final String hostname;
    @TLVCustomAdapter(ByteToBoolAdapter2.class)
    @TLVType(17)
    private final boolean isEncrypted;
    @TLVType(8)
    private final int loginMode;
    @Nullable
    private String nickname;
    @Nullable
    @TLVType(4)
    private final Integer productId;
    @Nullable
    @TLVType(3)
    private final String ssid;
    @Nullable
    @TLVCustomAdapter(CompatSubnetMaskAdapter.class)
    @TLVType(6)
    private final String subnetMask;
    @TLVCustomAdapter(ByteToBoolAdapter.class)
    @TLVType(10)
    private final boolean tpFileEnable;

    @JvmOverloads
    public TDPTLVDevice() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32767, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32766, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32764, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, false, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32760, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, false, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32752, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, false, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32736, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        this(str, str2, str3, str4, str5, z10, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32704, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6) {
        this(str, str2, str3, str4, str5, z10, str6, (String) null, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32640, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, z10, str6, str7, (String) null, (Integer) null, 0, false, false, (String) null, 0, 32512, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, (Integer) null, 0, false, false, (String) null, 0, 32256, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, num, 0, false, false, (String) null, 0, 31744, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, int i10) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, num, i10, false, false, (String) null, 0, 30720, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, int i10, boolean z11) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, num, i10, z11, false, (String) null, 0, 28672, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, int i10, boolean z11, boolean z12) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, num, i10, z11, z12, (String) null, 0, 24576, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, int i10, boolean z11, boolean z12, @Nullable String str9) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, num, i10, z11, z12, str9, 0, 16384, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPTLVDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, int i10, boolean z11, boolean z12, @Nullable String str9, int i11) {
        super(str, str2, str3, str4, str5, z10, 0, 64, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
        this.subnetMask = str6;
        this.hostname = str7;
        this.ssid = str8;
        this.productId = num;
        this.loginMode = i10;
        this.tpFileEnable = z11;
        this.isEncrypted = z12;
        this.nickname = str9;
        this.fwType = i11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TDPTLVDevice(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.Integer r26, int r27, boolean r28, boolean r29, java.lang.String r30, int r31, int r32, kotlin.jvm.internal.u r33) {
        /*
            r16 = this;
            r0 = r32
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r17
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r18
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r2 = r19
        L_0x001b:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0021
            r4 = 0
            goto L_0x0023
        L_0x0021:
            r4 = r20
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = 0
            goto L_0x002b
        L_0x0029:
            r6 = r21
        L_0x002b:
            r7 = r0 & 32
            r8 = 0
            if (r7 == 0) goto L_0x0032
            r7 = r8
            goto L_0x0034
        L_0x0032:
            r7 = r22
        L_0x0034:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x003a
            r9 = 0
            goto L_0x003c
        L_0x003a:
            r9 = r23
        L_0x003c:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L_0x0042
            r10 = 0
            goto L_0x0044
        L_0x0042:
            r10 = r24
        L_0x0044:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x004a
            r11 = 0
            goto L_0x004c
        L_0x004a:
            r11 = r25
        L_0x004c:
            r12 = r0 & 512(0x200, float:7.175E-43)
            if (r12 == 0) goto L_0x0052
            r12 = 0
            goto L_0x0054
        L_0x0052:
            r12 = r26
        L_0x0054:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x005a
            r13 = 1
            goto L_0x005c
        L_0x005a:
            r13 = r27
        L_0x005c:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0062
            r14 = r8
            goto L_0x0064
        L_0x0062:
            r14 = r28
        L_0x0064:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x006a
            r15 = r8
            goto L_0x006c
        L_0x006a:
            r15 = r29
        L_0x006c:
            r5 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r5 == 0) goto L_0x0072
            r5 = 0
            goto L_0x0074
        L_0x0072:
            r5 = r30
        L_0x0074:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x0079
            goto L_0x007b
        L_0x0079:
            r8 = r31
        L_0x007b:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r2
            r21 = r4
            r22 = r6
            r23 = r7
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r14
            r30 = r15
            r31 = r5
            r32 = r8
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPTLVDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.String, int, int, kotlin.jvm.internal.u):void");
    }

    @NotNull
    public String getDeviceIdMd5() {
        if (this.isEncrypted) {
            return getDeviceId();
        }
        String r10 = a.r("TETHER_KEY_V1_(" + getDeviceId() + ')');
        f0.o(r10, "{\n            CodecUtils…1_($deviceId)\")\n        }");
        return r10;
    }

    public final int getFwType() {
        return this.fwType;
    }

    @Nullable
    public final String getHostname() {
        return this.hostname;
    }

    public final int getLoginMode() {
        return this.loginMode;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    public final Integer getProductId() {
        return this.productId;
    }

    @Nullable
    public final String getSsid() {
        return this.ssid;
    }

    @Nullable
    public final String getSubnetMask() {
        return this.subnetMask;
    }

    public final boolean getTpFileEnable() {
        return this.tpFileEnable;
    }

    public final boolean isEncrypted() {
        return this.isEncrypted;
    }

    public final void setFwType(int i10) {
        this.fwType = i10;
    }

    public final void setNickname(@Nullable String str) {
        this.nickname = str;
    }
}

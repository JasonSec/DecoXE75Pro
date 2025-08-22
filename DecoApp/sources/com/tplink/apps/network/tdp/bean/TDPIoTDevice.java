package com.tplink.apps.network.tdp.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B½\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000f¢\u0006\u0002\u0010\u0018J\u0006\u0010\u001f\u001a\u00020\tJ\u0006\u0010 \u001a\u00020\u000fJ\r\u0010!\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020\tH\u0016J\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020\tR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0017\u001a\u00020\u000f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006&"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPIoTDevice;", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "ip", "", "mac", "deviceId", "deviceType", "deviceModel", "factoryDefault", "", "role", "owner", "groupId", "groupName", "bannerType", "", "trans", "Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;", "extraIsp", "Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;", "encryptScheme", "Lcom/tplink/apps/network/tdp/bean/EncryptScheme;", "hardwareVersion", "protocolVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;Lcom/tplink/apps/network/tdp/bean/EncryptScheme;Ljava/lang/String;I)V", "getEncryptScheme", "()Lcom/tplink/apps/network/tdp/bean/EncryptScheme;", "getHardwareVersion", "()Ljava/lang/String;", "getProtocolVersion", "()I", "getANS", "getHttpPort", "getKlapVersion", "()Ljava/lang/Integer;", "isMaster", "isSupportHttps", "isSupportTdpOpt", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TDPIoTDevice extends TDPGenericDevice {
    @SerializedName("mgt_encrypt_schm")
    @Nullable
    private final EncryptScheme encryptScheme;
    @SerializedName("hw_ver")
    @Nullable
    private final String hardwareVersion;
    @SerializedName("protocol_version")
    private final int protocolVersion;

    @JvmOverloads
    public TDPIoTDevice() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65535, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65534, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65532, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65528, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65520, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65504, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        this(str, str2, str3, str4, str5, z10, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65472, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6) {
        this(str, str2, str3, str4, str5, z10, str6, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65408, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, z10, str6, str7, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65280, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 65024, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 64512, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, (LocalTransMetadata) null, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 63488, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, (TDPExtraIsp) null, (EncryptScheme) null, (String) null, 0, 61440, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, (EncryptScheme) null, (String) null, 0, 57344, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp, @Nullable EncryptScheme encryptScheme2) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, encryptScheme2, (String) null, 0, 49152, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIoTDevice(@org.jetbrains.annotations.NotNull java.lang.String r22, @org.jetbrains.annotations.NotNull java.lang.String r23, @org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.Nullable java.lang.String r25, @org.jetbrains.annotations.Nullable java.lang.String r26, boolean r27, @org.jetbrains.annotations.Nullable java.lang.String r28, @org.jetbrains.annotations.Nullable java.lang.String r29, @org.jetbrains.annotations.Nullable java.lang.String r30, @org.jetbrains.annotations.Nullable java.lang.String r31, @org.jetbrains.annotations.Nullable java.lang.Integer r32, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r33, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r34, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.EncryptScheme r35, @org.jetbrains.annotations.Nullable java.lang.String r36) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r9 = r30
            r10 = r31
            r11 = r32
            r12 = r33
            r13 = r34
            r14 = r35
            r15 = r36
            r19 = r0
            java.lang.String r0 = "ip"
            r20 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r23
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r24
            kotlin.jvm.internal.f0.p(r1, r0)
            r16 = 0
            r17 = 32768(0x8000, float:4.5918E-41)
            r18 = 0
            r0 = r19
            r1 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIoTDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, com.tplink.apps.network.tdp.bean.EncryptScheme, java.lang.String):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIoTDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp, @Nullable EncryptScheme encryptScheme2, @Nullable String str10, int i10) {
        super(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, 0, 8192, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
        this.encryptScheme = encryptScheme2;
        this.hardwareVersion = str10;
        this.protocolVersion = i10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TDPIoTDevice(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.Integer r28, com.tplink.apps.network.tdp.bean.LocalTransMetadata r29, com.tplink.apps.network.tdp.bean.TDPExtraIsp r30, com.tplink.apps.network.tdp.bean.EncryptScheme r31, java.lang.String r32, int r33, int r34, kotlin.jvm.internal.u r35) {
        /*
            r17 = this;
            r0 = r34
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r18
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r19
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r2 = r20
        L_0x001b:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0021
            r4 = 0
            goto L_0x0023
        L_0x0021:
            r4 = r21
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = 0
            goto L_0x002b
        L_0x0029:
            r6 = r22
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0031
            r7 = 0
            goto L_0x0033
        L_0x0031:
            r7 = r23
        L_0x0033:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0039
            r9 = 0
            goto L_0x003b
        L_0x0039:
            r9 = r24
        L_0x003b:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L_0x0041
            r10 = 0
            goto L_0x0043
        L_0x0041:
            r10 = r25
        L_0x0043:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0049
            r11 = 0
            goto L_0x004b
        L_0x0049:
            r11 = r26
        L_0x004b:
            r12 = r0 & 512(0x200, float:7.175E-43)
            if (r12 == 0) goto L_0x0051
            r12 = 0
            goto L_0x0053
        L_0x0051:
            r12 = r27
        L_0x0053:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x0059
            r13 = 0
            goto L_0x005b
        L_0x0059:
            r13 = r28
        L_0x005b:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0061
            r14 = 0
            goto L_0x0063
        L_0x0061:
            r14 = r29
        L_0x0063:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x0069
            r15 = 0
            goto L_0x006b
        L_0x0069:
            r15 = r30
        L_0x006b:
            r5 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r5 == 0) goto L_0x0071
            r5 = 0
            goto L_0x0073
        L_0x0071:
            r5 = r31
        L_0x0073:
            r8 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r8 == 0) goto L_0x0079
            r8 = 0
            goto L_0x007b
        L_0x0079:
            r8 = r32
        L_0x007b:
            r16 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r16
            if (r0 == 0) goto L_0x0084
            r0 = 0
            goto L_0x0086
        L_0x0084:
            r0 = r33
        L_0x0086:
            r18 = r17
            r19 = r1
            r20 = r3
            r21 = r2
            r22 = r4
            r23 = r6
            r24 = r7
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            r32 = r5
            r33 = r8
            r34 = r0
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIoTDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, com.tplink.apps.network.tdp.bean.EncryptScheme, java.lang.String, int, int, kotlin.jvm.internal.u):void");
    }

    public final boolean getANS() {
        EncryptScheme encryptScheme2 = this.encryptScheme;
        return encryptScheme2 != null && f0.g(encryptScheme2.getAns(), Boolean.TRUE);
    }

    @Nullable
    public final EncryptScheme getEncryptScheme() {
        return this.encryptScheme;
    }

    @Nullable
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public final int getHttpPort() {
        EncryptScheme encryptScheme2 = this.encryptScheme;
        if (encryptScheme2 != null) {
            return encryptScheme2.getHttpPort();
        }
        return 0;
    }

    @Nullable
    public final Integer getKlapVersion() {
        EncryptScheme encryptScheme2 = this.encryptScheme;
        if (encryptScheme2 != null) {
            return encryptScheme2.getKlapVer();
        }
        return null;
    }

    public final int getProtocolVersion() {
        return this.protocolVersion;
    }

    public boolean isMaster() {
        return true;
    }

    public final boolean isSupportHttps() {
        EncryptScheme encryptScheme2 = this.encryptScheme;
        if (encryptScheme2 != null) {
            return encryptScheme2.isSupportHttps();
        }
        return false;
    }

    public final boolean isSupportTdpOpt() {
        return this.protocolVersion >= 1;
    }
}

package com.tplink.apps.network.tdp.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B£\u0002\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010 J\b\u00100\u001a\u00020\u000fH\u0016J\n\u00101\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u00102\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000104H\u0016J\b\u00105\u001a\u00020\tH\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0016\u0010\u0019\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010)R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001d8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.¨\u00066"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPMeshDevice;", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "ip", "", "mac", "deviceId", "deviceType", "deviceModel", "factoryDefault", "", "role", "owner", "groupId", "groupName", "bannerType", "", "trans", "Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;", "extraIsp", "Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;", "masterDeviceId", "channel2G", "channel5G", "channel5G2", "channel6G", "isNeedAccountDigest", "hardwareVer", "firmwareVer", "tmpPorts", "", "deviceColor", "ver", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "getChannel2G", "()Ljava/lang/String;", "getChannel5G", "getChannel5G2", "getChannel6G", "getDeviceColor", "getFirmwareVer", "getHardwareVer", "()Z", "getMasterDeviceId", "getTmpPorts", "()Ljava/util/List;", "getVer", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLocalAccessPort", "getMasterDeviceIdMd5", "isLocalAccessEnable", "accountInfo", "Lcom/tplink/cloud/context/TCAccountBean;", "isMaster", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TDPMeshDevice extends TDPGenericDevice {
    @SerializedName("channel_2g")
    @Nullable
    private final String channel2G;
    @SerializedName("channel_5g")
    @Nullable
    private final String channel5G;
    @SerializedName("channel_5g_2")
    @Nullable
    private final String channel5G2;
    @SerializedName("channel_6g")
    @Nullable
    private final String channel6G;
    @SerializedName("device_color")
    @Nullable
    private final String deviceColor;
    @SerializedName(alternate = {"firmware_version"}, value = "firmware_ver")
    @Nullable
    private final String firmwareVer;
    @SerializedName("hardware_version")
    @Nullable
    private final String hardwareVer;
    @SerializedName("need_account_digest")
    private final boolean isNeedAccountDigest;
    @SerializedName("master_device_id")
    @Nullable
    private final String masterDeviceId;
    @SerializedName("tmp_port")
    @Nullable
    private final List<Integer> tmpPorts;
    @Nullable
    private final Integer ver;

    @JvmOverloads
    public TDPMeshDevice() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16777215, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16777214, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16777212, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16777208, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16777200, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16777184, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        this(str, str2, str3, str4, str5, z10, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16777152, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6) {
        this(str, str2, str3, str4, str5, z10, str6, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16777088, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, z10, str6, str7, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16776960, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16776704, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16776192, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16775168, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16773120, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16769024, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp, @Nullable String str10) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, str10, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (List) null, (String) null, (Integer) null, 16760832, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 16744448(0xff8000, float:2.3463969E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 16711680(0xff0000, float:2.3418052E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 16646144(0xfe0000, float:2.3326216E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r18 = r47
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 16515072(0xfc0000, float:2.3142545E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r18 = r47
            r19 = r48
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 16252928(0xf80000, float:2.2775203E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, @org.jetbrains.annotations.Nullable java.lang.String r49) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r18 = r47
            r19 = r48
            r20 = r49
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 15728640(0xf00000, float:2.2040519E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r18 = r47
            r19 = r48
            r20 = r49
            r21 = r50
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 14680064(0xe00000, float:2.0571151E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r51) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r18 = r47
            r19 = r48
            r20 = r49
            r21 = r50
            r22 = r51
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r23 = 0
            r24 = 0
            r25 = 12582912(0xc00000, float:1.7632415E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.util.List):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPMeshDevice(@org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.Nullable java.lang.String r33, @org.jetbrains.annotations.Nullable java.lang.String r34, boolean r35, @org.jetbrains.annotations.Nullable java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.Integer r40, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r41, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r51, @org.jetbrains.annotations.Nullable java.lang.String r52) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r18 = r47
            r19 = r48
            r20 = r49
            r21 = r50
            r22 = r51
            r23 = r52
            r27 = r0
            java.lang.String r0 = "ip"
            r28 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            r24 = 0
            r25 = 8388608(0x800000, float:1.17549435E-38)
            r26 = 0
            r0 = r27
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.util.List, java.lang.String):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPMeshDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, boolean z11, @Nullable String str15, @Nullable String str16, @Nullable List<Integer> list, @Nullable String str17, @Nullable Integer num2) {
        super(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, 0, 8192, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
        this.masterDeviceId = str10;
        this.channel2G = str11;
        this.channel5G = str12;
        this.channel5G2 = str13;
        this.channel6G = str14;
        this.isNeedAccountDigest = z11;
        this.hardwareVer = str15;
        this.firmwareVer = str16;
        this.tmpPorts = list;
        this.deviceColor = str17;
        this.ver = num2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TDPMeshDevice(java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, boolean r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.Integer r36, com.tplink.apps.network.tdp.bean.LocalTransMetadata r37, com.tplink.apps.network.tdp.bean.TDPExtraIsp r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, boolean r44, java.lang.String r45, java.lang.String r46, java.util.List r47, java.lang.String r48, java.lang.Integer r49, int r50, kotlin.jvm.internal.u r51) {
        /*
            r25 = this;
            r0 = r50
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r26
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r27
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r2 = r28
        L_0x001b:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0021
            r4 = 0
            goto L_0x0023
        L_0x0021:
            r4 = r29
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = 0
            goto L_0x002b
        L_0x0029:
            r6 = r30
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0031
            r7 = 0
            goto L_0x0033
        L_0x0031:
            r7 = r31
        L_0x0033:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0039
            r9 = 0
            goto L_0x003b
        L_0x0039:
            r9 = r32
        L_0x003b:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L_0x0041
            r10 = 0
            goto L_0x0043
        L_0x0041:
            r10 = r33
        L_0x0043:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0049
            r11 = 0
            goto L_0x004b
        L_0x0049:
            r11 = r34
        L_0x004b:
            r12 = r0 & 512(0x200, float:7.175E-43)
            if (r12 == 0) goto L_0x0051
            r12 = 0
            goto L_0x0053
        L_0x0051:
            r12 = r35
        L_0x0053:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x0059
            r13 = 0
            goto L_0x005b
        L_0x0059:
            r13 = r36
        L_0x005b:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0061
            r14 = 0
            goto L_0x0063
        L_0x0061:
            r14 = r37
        L_0x0063:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x0069
            r15 = 0
            goto L_0x006b
        L_0x0069:
            r15 = r38
        L_0x006b:
            r5 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r5 == 0) goto L_0x0071
            r5 = 0
            goto L_0x0073
        L_0x0071:
            r5 = r39
        L_0x0073:
            r8 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r8 == 0) goto L_0x0079
            r8 = 0
            goto L_0x007b
        L_0x0079:
            r8 = r40
        L_0x007b:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0085
            r16 = 0
            goto L_0x0087
        L_0x0085:
            r16 = r41
        L_0x0087:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0090
            r17 = 0
            goto L_0x0092
        L_0x0090:
            r17 = r42
        L_0x0092:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009b
            r18 = 0
            goto L_0x009d
        L_0x009b:
            r18 = r43
        L_0x009d:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a6
            r19 = 0
            goto L_0x00a8
        L_0x00a6:
            r19 = r44
        L_0x00a8:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b1
            r20 = 0
            goto L_0x00b3
        L_0x00b1:
            r20 = r45
        L_0x00b3:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00bc
            r21 = 0
            goto L_0x00be
        L_0x00bc:
            r21 = r46
        L_0x00be:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c7
            r22 = 0
            goto L_0x00c9
        L_0x00c7:
            r22 = r47
        L_0x00c9:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d2
            r23 = 0
            goto L_0x00d4
        L_0x00d2:
            r23 = r48
        L_0x00d4:
            r24 = 8388608(0x800000, float:1.17549435E-38)
            r0 = r0 & r24
            if (r0 == 0) goto L_0x00dc
            r0 = 0
            goto L_0x00de
        L_0x00dc:
            r0 = r49
        L_0x00de:
            r26 = r25
            r27 = r1
            r28 = r3
            r29 = r2
            r30 = r4
            r31 = r6
            r32 = r7
            r33 = r9
            r34 = r10
            r35 = r11
            r36 = r12
            r37 = r13
            r38 = r14
            r39 = r15
            r40 = r5
            r41 = r8
            r42 = r16
            r43 = r17
            r44 = r18
            r45 = r19
            r46 = r20
            r47 = r21
            r48 = r22
            r49 = r23
            r50 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    @Nullable
    public final String getChannel2G() {
        return this.channel2G;
    }

    @Nullable
    public final String getChannel5G() {
        return this.channel5G;
    }

    @Nullable
    public final String getChannel5G2() {
        return this.channel5G2;
    }

    @Nullable
    public final String getChannel6G() {
        return this.channel6G;
    }

    @Nullable
    public final String getDeviceColor() {
        return this.deviceColor;
    }

    @Nullable
    public final String getFirmwareVer() {
        return this.firmwareVer;
    }

    @Nullable
    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        if ((!r0.isEmpty()) == true) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getLocalAccessPort() {
        /*
            r3 = this;
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r0 = r3.getTrans()
            if (r0 != 0) goto L_0x0026
            java.util.List<java.lang.Integer> r0 = r3.tmpPorts
            r1 = 0
            if (r0 == 0) goto L_0x0016
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r2 = 1
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r2 = r1
        L_0x0017:
            if (r2 == 0) goto L_0x0026
            java.util.List<java.lang.Integer> r0 = r3.tmpPorts
            java.lang.Object r0 = r0.get(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L_0x002a
        L_0x0026:
            int r0 = super.getLocalAccessPort()
        L_0x002a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPMeshDevice.getLocalAccessPort():int");
    }

    @Nullable
    public final String getMasterDeviceId() {
        return this.masterDeviceId;
    }

    @Nullable
    public String getMasterDeviceIdMd5() {
        String str = this.masterDeviceId;
        return str == null || str.length() == 0 ? super.getMasterDeviceIdMd5() : this.masterDeviceId;
    }

    @Nullable
    public final List<Integer> getTmpPorts() {
        return this.tmpPorts;
    }

    @Nullable
    public final Integer getVer() {
        return this.ver;
    }

    public boolean isLocalAccessEnable(@Nullable TCAccountBean tCAccountBean) {
        if (getFactoryDefault()) {
            return false;
        }
        if (!(getIp().length() > 0)) {
            return false;
        }
        if (getOwner() != null) {
            String owner = getOwner();
            String cloudUserName = tCAccountBean != null ? tCAccountBean.getCloudUserName() : null;
            if (cloudUserName == null) {
                cloudUserName = "";
            }
            if (!u.K1(owner, a.r(cloudUserName), true)) {
                return false;
            }
        }
        return true;
    }

    public boolean isMaster() {
        return f0.g("master", getRole());
    }

    public final boolean isNeedAccountDigest() {
        return this.isNeedAccountDigest;
    }
}

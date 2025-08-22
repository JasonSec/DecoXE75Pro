package com.tplink.apps.network.tdp.bean;

import com.tplink.apps.extensions.tlv.Base64TLVAdapter;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtputility.tlv.annotation.TLVCustomAdapter;
import com.tplink.libtputility.tlv.annotation.TLVType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001Bó\u0002\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\u001c\b\u0002\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010#j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010*J\u0013\u00103\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u000105H\u0002J\b\u00106\u001a\u00020\u000fH\u0016J\b\u00107\u001a\u00020\tH\u0016J\u0006\u00108\u001a\u00020\tR\u0018\u0010'\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010)\u001a\u0004\u0018\u00010\u001e8\u0006X\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R \u0010(\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010,\"\u0004\b1\u00102¨\u00069"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPIspDevice;", "Lcom/tplink/apps/network/tdp/bean/TDPArcherDevice;", "ip", "", "mac", "deviceId", "deviceType", "deviceModel", "factoryDefault", "", "role", "owner", "groupId", "groupName", "bannerType", "", "trans", "Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;", "extraIsp", "Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;", "subnetMask", "hostname", "ssid", "productId", "loginMode", "tpFileEnable", "isEncrypted", "port", "", "needAutoLogin", "", "appTypeLoginType", "operationMode", "Lcom/tplink/apps/network/tdp/bean/TDPOperationMode;", "supportConnTypeList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "tdpVer", "webServerVersion", "deviceSubType", "networkName", "loginWithoutDefaultPassword", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IZZLjava/lang/Short;Ljava/lang/Byte;Ljava/lang/Byte;Lcom/tplink/apps/network/tdp/bean/TDPOperationMode;Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Byte;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Byte;)V", "getDeviceSubType", "()Ljava/lang/String;", "getLoginWithoutDefaultPassword", "()Ljava/lang/Byte;", "Ljava/lang/Byte;", "getNetworkName", "setNetworkName", "(Ljava/lang/String;)V", "equals", "other", "", "hashCode", "isMaster", "isOldBBA", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TDPIspDevice extends TDPArcherDevice {
    @Nullable
    @TLVType(4106)
    private final String deviceSubType;
    @Nullable
    @TLVType(4108)
    private final Byte loginWithoutDefaultPassword;
    @Nullable
    @TLVCustomAdapter(Base64TLVAdapter.class)
    @TLVType(4107)
    private String networkName;

    @JvmOverloads
    public TDPIspDevice() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741822, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741820, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741816, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741808, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741792, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        this(str, str2, str3, str4, str5, z10, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741760, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6) {
        this(str, str2, str3, str4, str5, z10, str6, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741696, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, z10, str6, str7, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741568, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073741312, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073740800, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073739776, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073737728, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073733632, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPIspDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp, @Nullable String str10) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, str10, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, (String) null, (String) null, (Byte) null, 1073725440, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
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
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1073709056(0x3fff8000, float:1.9960938)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1073676288(0x3fff0000, float:1.9921875)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1073610752(0x3ffe0000, float:1.984375)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1073479680(0x3ffc0000, float:1.96875)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1073217536(0x3ff80000, float:1.9375)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1072693248(0x3ff00000, float:1.875)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1071644672(0x3fe00000, float:1.75)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56, @org.jetbrains.annotations.Nullable java.lang.Byte r57) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r22 = r57
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1069547520(0x3fc00000, float:1.5)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56, @org.jetbrains.annotations.Nullable java.lang.Byte r57, @org.jetbrains.annotations.Nullable java.lang.Byte r58) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r22 = r57
            r23 = r58
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1065353216(0x3f800000, float:1.0)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56, @org.jetbrains.annotations.Nullable java.lang.Byte r57, @org.jetbrains.annotations.Nullable java.lang.Byte r58, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r59) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r22 = r57
            r23 = r58
            r24 = r59
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1056964608(0x3f000000, float:0.5)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56, @org.jetbrains.annotations.Nullable java.lang.Byte r57, @org.jetbrains.annotations.Nullable java.lang.Byte r58, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r59, @org.jetbrains.annotations.Nullable java.util.ArrayList<java.lang.Byte> r60) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r22 = r57
            r23 = r58
            r24 = r59
            r25 = r60
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1040187392(0x3e000000, float:0.125)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56, @org.jetbrains.annotations.Nullable java.lang.Byte r57, @org.jetbrains.annotations.Nullable java.lang.Byte r58, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r59, @org.jetbrains.annotations.Nullable java.util.ArrayList<java.lang.Byte> r60, @org.jetbrains.annotations.Nullable java.lang.Integer r61) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r22 = r57
            r23 = r58
            r24 = r59
            r25 = r60
            r26 = r61
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 1006632960(0x3c000000, float:0.0078125)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56, @org.jetbrains.annotations.Nullable java.lang.Byte r57, @org.jetbrains.annotations.Nullable java.lang.Byte r58, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r59, @org.jetbrains.annotations.Nullable java.util.ArrayList<java.lang.Byte> r60, @org.jetbrains.annotations.Nullable java.lang.Integer r61, @org.jetbrains.annotations.Nullable java.lang.Byte r62) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r22 = r57
            r23 = r58
            r24 = r59
            r25 = r60
            r26 = r61
            r27 = r62
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 939524096(0x38000000, float:3.0517578E-5)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList, java.lang.Integer, java.lang.Byte):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56, @org.jetbrains.annotations.Nullable java.lang.Byte r57, @org.jetbrains.annotations.Nullable java.lang.Byte r58, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r59, @org.jetbrains.annotations.Nullable java.util.ArrayList<java.lang.Byte> r60, @org.jetbrains.annotations.Nullable java.lang.Integer r61, @org.jetbrains.annotations.Nullable java.lang.Byte r62, @org.jetbrains.annotations.Nullable java.lang.String r63) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r22 = r57
            r23 = r58
            r24 = r59
            r25 = r60
            r26 = r61
            r27 = r62
            r28 = r63
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r29 = 0
            r30 = 0
            r31 = 805306368(0x30000000, float:4.656613E-10)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList, java.lang.Integer, java.lang.Byte, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, boolean r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.Integer r46, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r47, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, int r53, boolean r54, boolean r55, @org.jetbrains.annotations.Nullable java.lang.Short r56, @org.jetbrains.annotations.Nullable java.lang.Byte r57, @org.jetbrains.annotations.Nullable java.lang.Byte r58, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r59, @org.jetbrains.annotations.Nullable java.util.ArrayList<java.lang.Byte> r60, @org.jetbrains.annotations.Nullable java.lang.Integer r61, @org.jetbrains.annotations.Nullable java.lang.Byte r62, @org.jetbrains.annotations.Nullable java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r53
            r19 = r54
            r20 = r55
            r21 = r56
            r22 = r57
            r23 = r58
            r24 = r59
            r25 = r60
            r26 = r61
            r27 = r62
            r28 = r63
            r29 = r64
            r33 = r0
            java.lang.String r0 = "ip"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r30 = 0
            r31 = 536870912(0x20000000, float:1.0842022E-19)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList, java.lang.Integer, java.lang.Byte, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPIspDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.Byte r60, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r61, @org.jetbrains.annotations.Nullable java.util.ArrayList<java.lang.Byte> r62, @org.jetbrains.annotations.Nullable java.lang.Integer r63, @org.jetbrains.annotations.Nullable java.lang.Byte r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.Byte r67) {
        /*
            r37 = this;
            r15 = r37
            r0 = r37
            r1 = r38
            r2 = r39
            r3 = r40
            r4 = r41
            r5 = r42
            r6 = r43
            r7 = r44
            r8 = r45
            r9 = r46
            r10 = r47
            r11 = r48
            r12 = r49
            r13 = r50
            r14 = r51
            r15 = r52
            r16 = r53
            r17 = r54
            r18 = r55
            r19 = r56
            r20 = r57
            r21 = r58
            r22 = r59
            r28 = r60
            r29 = r61
            r30 = r62
            r31 = r63
            r32 = r64
            r35 = r0
            java.lang.String r0 = "ip"
            r36 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "mac"
            r1 = r39
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r40
            kotlin.jvm.internal.f0.p(r1, r0)
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r33 = 130023424(0x7c00000, float:2.888895E-34)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r0 = r37
            r1 = r65
            r0.deviceSubType = r1
            r1 = r66
            r0.networkName = r1
            r1 = r67
            r0.loginWithoutDefaultPassword = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList, java.lang.Integer, java.lang.Byte, java.lang.String, java.lang.String, java.lang.Byte):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TDPIspDevice(java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, boolean r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.Integer r42, com.tplink.apps.network.tdp.bean.LocalTransMetadata r43, com.tplink.apps.network.tdp.bean.TDPExtraIsp r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.Integer r48, int r49, boolean r50, boolean r51, java.lang.Short r52, java.lang.Byte r53, java.lang.Byte r54, com.tplink.apps.network.tdp.bean.TDPOperationMode r55, java.util.ArrayList r56, java.lang.Integer r57, java.lang.Byte r58, java.lang.String r59, java.lang.String r60, java.lang.Byte r61, int r62, kotlin.jvm.internal.u r63) {
        /*
            r31 = this;
            r0 = r62
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r32
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r33
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r2 = r34
        L_0x001b:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0021
            r4 = 0
            goto L_0x0023
        L_0x0021:
            r4 = r35
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = 0
            goto L_0x002b
        L_0x0029:
            r6 = r36
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0031
            r7 = 0
            goto L_0x0033
        L_0x0031:
            r7 = r37
        L_0x0033:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0039
            r9 = 0
            goto L_0x003b
        L_0x0039:
            r9 = r38
        L_0x003b:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L_0x0041
            r10 = 0
            goto L_0x0043
        L_0x0041:
            r10 = r39
        L_0x0043:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0049
            r11 = 0
            goto L_0x004b
        L_0x0049:
            r11 = r40
        L_0x004b:
            r12 = r0 & 512(0x200, float:7.175E-43)
            if (r12 == 0) goto L_0x0051
            r12 = 0
            goto L_0x0053
        L_0x0051:
            r12 = r41
        L_0x0053:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x0059
            r13 = 0
            goto L_0x005b
        L_0x0059:
            r13 = r42
        L_0x005b:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0061
            r14 = 0
            goto L_0x0063
        L_0x0061:
            r14 = r43
        L_0x0063:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x0069
            r15 = 0
            goto L_0x006b
        L_0x0069:
            r15 = r44
        L_0x006b:
            r5 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r5 == 0) goto L_0x0072
            java.lang.String r5 = "255.255.255.0"
            goto L_0x0074
        L_0x0072:
            r5 = r45
        L_0x0074:
            r8 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r8 == 0) goto L_0x007a
            r8 = 0
            goto L_0x007c
        L_0x007a:
            r8 = r46
        L_0x007c:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0086
            r16 = 0
            goto L_0x0088
        L_0x0086:
            r16 = r47
        L_0x0088:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0091
            r17 = 0
            goto L_0x0093
        L_0x0091:
            r17 = r48
        L_0x0093:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009c
            r18 = 1
            goto L_0x009e
        L_0x009c:
            r18 = r49
        L_0x009e:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a7
            r19 = 0
            goto L_0x00a9
        L_0x00a7:
            r19 = r50
        L_0x00a9:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b2
            r20 = 0
            goto L_0x00b4
        L_0x00b2:
            r20 = r51
        L_0x00b4:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00bd
            r21 = 0
            goto L_0x00bf
        L_0x00bd:
            r21 = r52
        L_0x00bf:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c8
            r22 = 0
            goto L_0x00ca
        L_0x00c8:
            r22 = r53
        L_0x00ca:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d3
            r23 = 0
            goto L_0x00d5
        L_0x00d3:
            r23 = r54
        L_0x00d5:
            r24 = 8388608(0x800000, float:1.17549435E-38)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00de
            r24 = 0
            goto L_0x00e0
        L_0x00de:
            r24 = r55
        L_0x00e0:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00e9
            r25 = 0
            goto L_0x00eb
        L_0x00e9:
            r25 = r56
        L_0x00eb:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00f4
            r26 = 0
            goto L_0x00f6
        L_0x00f4:
            r26 = r57
        L_0x00f6:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00ff
            r27 = 0
            goto L_0x0101
        L_0x00ff:
            r27 = r58
        L_0x0101:
            r28 = 134217728(0x8000000, float:3.85186E-34)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x010a
            r28 = 0
            goto L_0x010c
        L_0x010a:
            r28 = r59
        L_0x010c:
            r29 = 268435456(0x10000000, float:2.5243549E-29)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x0115
            r29 = 0
            goto L_0x0117
        L_0x0115:
            r29 = r60
        L_0x0117:
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r30
            if (r0 == 0) goto L_0x011f
            r0 = 0
            goto L_0x0121
        L_0x011f:
            r0 = r61
        L_0x0121:
            r32 = r31
            r33 = r1
            r34 = r3
            r35 = r2
            r36 = r4
            r37 = r6
            r38 = r7
            r39 = r9
            r40 = r10
            r41 = r11
            r42 = r12
            r43 = r13
            r44 = r14
            r45 = r15
            r46 = r5
            r47 = r8
            r48 = r16
            r49 = r17
            r50 = r18
            r51 = r19
            r52 = r20
            r53 = r21
            r54 = r22
            r55 = r23
            r56 = r24
            r57 = r25
            r58 = r26
            r59 = r27
            r60 = r28
            r61 = r29
            r62 = r0
            r32.<init>(r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPIspDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList, java.lang.Integer, java.lang.Byte, java.lang.String, java.lang.String, java.lang.Byte, int, kotlin.jvm.internal.u):void");
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof TDPIspDevice)) {
            return super.equals(obj);
        }
        TDPIspDevice tDPIspDevice = (TDPIspDevice) obj;
        return f0.g(getMac(), tDPIspDevice.getMac()) && f0.g(getDeviceId(), tDPIspDevice.getDeviceId());
    }

    @Nullable
    public final String getDeviceSubType() {
        return this.deviceSubType;
    }

    @Nullable
    public final Byte getLoginWithoutDefaultPassword() {
        return this.loginWithoutDefaultPassword;
    }

    @Nullable
    public final String getNetworkName() {
        return this.networkName;
    }

    public int hashCode() {
        String deviceModel = getDeviceModel();
        int i10 = 0;
        int hashCode = (((deviceModel != null ? deviceModel.hashCode() : 0) * 31) + (getFactoryDefault() ? 1 : 0)) * 31;
        TDPOperationMode operationMode = getOperationMode();
        int hashCode2 = (hashCode + (operationMode != null ? operationMode.hashCode() : 0)) * 31;
        ArrayList<Byte> supportConnTypeList = getSupportConnTypeList();
        int hashCode3 = (hashCode2 + (supportConnTypeList != null ? supportConnTypeList.hashCode() : 0)) * 31;
        String owner = getOwner();
        int hashCode4 = (hashCode3 + (owner != null ? owner.hashCode() : 0)) * 31;
        String role = getRole();
        int hashCode5 = (hashCode4 + (role != null ? role.hashCode() : 0)) * 31;
        String groupName = getGroupName();
        int hashCode6 = (hashCode5 + (groupName != null ? groupName.hashCode() : 0)) * 31;
        String groupId = getGroupId();
        int hashCode7 = (hashCode6 + (groupId != null ? groupId.hashCode() : 0)) * 31;
        TDPExtraIsp extraIsp = getExtraIsp();
        int hashCode8 = (hashCode7 + (extraIsp != null ? extraIsp.hashCode() : 0)) * 31;
        String str = this.networkName;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode8 + i10;
    }

    public boolean isMaster() {
        return f0.g(getRole(), "controller");
    }

    public final boolean isOldBBA() {
        return getDeviceModel() == null;
    }

    public final void setNetworkName(@Nullable String str) {
        this.networkName = str;
    }
}

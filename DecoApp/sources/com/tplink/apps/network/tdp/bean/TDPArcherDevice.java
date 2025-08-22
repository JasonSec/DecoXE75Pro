package com.tplink.apps.network.tdp.bean;

import androidx.core.view.e0;
import com.tplink.apps.extensions.tlv.Base64TLVAdapter;
import com.tplink.apps.extensions.tlv.ByteToBoolAdapter;
import com.tplink.apps.extensions.tlv.ByteToBoolAdapter2;
import com.tplink.apps.extensions.tlv.CompatSubnetMaskAdapter;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtputility.tlv.annotation.TLVCustomAdapter;
import com.tplink.libtputility.tlv.annotation.TLVType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.a;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b*\b\u0016\u0018\u00002\u00020\u0001B\u0003\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010(j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010,J\b\u0010P\u001a\u00020\u0003H\u0016J\b\u0010Q\u001a\u00020\u000fH\u0016J\b\u0010R\u001a\u00020\tH\u0016R\"\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0018\u0010#\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0018\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u0016\u0010\u001a\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u00106R\u0016\u0010\u0018\u001a\u00020\u000f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00103R \u0010!\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00103\"\u0004\b;\u0010<R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\b=\u0010.R\u0018\u0010%\u001a\u0004\u0018\u00010&8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006X\u0004¢\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010AR\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u00103R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u00103R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u00103R*\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010(j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`)8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\"\u0010*\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bK\u0010D\"\u0004\bL\u0010MR\u0016\u0010\u0019\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u00106R\u001a\u0010+\u001a\u0004\u0018\u00010\u001e8\u0006X\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\bO\u0010.¨\u0006S"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPArcherDevice;", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "ip", "", "mac", "deviceId", "deviceType", "deviceModel", "factoryDefault", "", "role", "owner", "groupId", "groupName", "bannerType", "", "trans", "Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;", "extraIsp", "Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;", "subnetMask", "hostname", "ssid", "productId", "loginMode", "tpFileEnable", "isEncrypted", "port", "", "needAutoLogin", "", "regionCode", "hardwareVersion", "meshRole", "masterDeviceMac", "deviceLocation", "appTypeLoginType", "operationMode", "Lcom/tplink/apps/network/tdp/bean/TDPOperationMode;", "supportConnTypeList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "tdpVer", "webServerVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IZZLjava/lang/Short;Ljava/lang/Byte;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Byte;Lcom/tplink/apps/network/tdp/bean/TDPOperationMode;Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Byte;)V", "getAppTypeLoginType", "()Ljava/lang/Byte;", "setAppTypeLoginType", "(Ljava/lang/Byte;)V", "Ljava/lang/Byte;", "getDeviceLocation", "()Ljava/lang/String;", "getHardwareVersion", "getHostname", "()Z", "getLoginMode", "()I", "getMasterDeviceMac", "getMeshRole", "setMeshRole", "(Ljava/lang/String;)V", "getNeedAutoLogin", "getOperationMode", "()Lcom/tplink/apps/network/tdp/bean/TDPOperationMode;", "getPort", "()Ljava/lang/Short;", "Ljava/lang/Short;", "getProductId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRegionCode", "getSsid", "getSubnetMask", "getSupportConnTypeList", "()Ljava/util/ArrayList;", "getTdpVer", "setTdpVer", "(Ljava/lang/Integer;)V", "getTpFileEnable", "getWebServerVersion", "getDeviceIdMd5", "getLocalAccessPort", "isMaster", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TDPArcherDevice extends TDPGenericDevice {
    @Nullable
    @TLVType(4109)
    private Byte appTypeLoginType;
    @Nullable
    @TLVCustomAdapter(Base64TLVAdapter.class)
    @TLVType(23)
    private final String deviceLocation;
    @Nullable
    @TLVType(25)
    private final String hardwareVersion;
    @Nullable
    @TLVType(5)
    private final String hostname;
    @TLVCustomAdapter(ByteToBoolAdapter2.class)
    @TLVType(17)
    private final boolean isEncrypted;
    @TLVType(8)
    private final int loginMode;
    @Nullable
    @TLVType(22)
    private final String masterDeviceMac;
    @Nullable
    @TLVType(21)
    private String meshRole;
    @Nullable
    @TLVType(19)
    private final Byte needAutoLogin;
    @Nullable
    @TLVType(4098)
    private final TDPOperationMode operationMode;
    @Nullable
    @TLVType(18)
    private final Short port;
    @Nullable
    @TLVType(4)
    private final Integer productId;
    @Nullable
    @TLVType(24)
    private final String regionCode;
    @Nullable
    @TLVType(3)
    private final String ssid;
    @Nullable
    @TLVCustomAdapter(CompatSubnetMaskAdapter.class)
    @TLVType(6)
    private final String subnetMask;
    @Nullable
    @TLVType(4100)
    private final ArrayList<Byte> supportConnTypeList;
    @Nullable
    @TLVType(28)
    private Integer tdpVer;
    @TLVCustomAdapter(ByteToBoolAdapter.class)
    @TLVType(10)
    private final boolean tpFileEnable;
    @Nullable
    @TLVType(27)
    private final Byte webServerVersion;

    @JvmOverloads
    public TDPArcherDevice() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -1, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -2, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -4, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -8, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -16, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -32, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        this(str, str2, str3, str4, str5, z10, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -64, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6) {
        this(str, str2, str3, str4, str5, z10, str6, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -128, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, z10, str6, str7, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, e0.f9840u, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -512, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -1024, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, (LocalTransMetadata) null, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -2048, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, (TDPExtraIsp) null, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -4096, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, (String) null, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -8192, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp, @Nullable String str10) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, str10, (String) null, (String) null, (Integer) null, 0, false, false, (Short) null, (Byte) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Byte) null, (TDPOperationMode) null, (ArrayList) null, (Integer) null, (Byte) null, -16384, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52) {
        /*
            r37 = this;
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
            r31 = 0
            r32 = 0
            r33 = -32768(0xffffffffffff8000, float:NaN)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53) {
        /*
            r37 = this;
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
            r31 = 0
            r32 = 0
            r33 = -65536(0xffffffffffff0000, float:NaN)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54) {
        /*
            r37 = this;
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
            r31 = 0
            r32 = 0
            r33 = -131072(0xfffffffffffe0000, float:NaN)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55) {
        /*
            r37 = this;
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
            r31 = 0
            r32 = 0
            r33 = -262144(0xfffffffffffc0000, float:NaN)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56) {
        /*
            r37 = this;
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
            r31 = 0
            r32 = 0
            r33 = -524288(0xfffffffffff80000, float:NaN)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57) {
        /*
            r37 = this;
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
            r31 = 0
            r32 = 0
            r33 = -1048576(0xfffffffffff00000, float:NaN)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58) {
        /*
            r37 = this;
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
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -2097152(0xffffffffffe00000, float:NaN)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59) {
        /*
            r37 = this;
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
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -4194304(0xffffffffffc00000, float:NaN)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60) {
        /*
            r37 = this;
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
            r23 = r60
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
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -8388608(0xffffffffff800000, float:-Infinity)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60, @org.jetbrains.annotations.Nullable java.lang.String r61) {
        /*
            r37 = this;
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
            r23 = r60
            r24 = r61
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
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60, @org.jetbrains.annotations.Nullable java.lang.String r61, @org.jetbrains.annotations.Nullable java.lang.String r62) {
        /*
            r37 = this;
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
            r23 = r60
            r24 = r61
            r25 = r62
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
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -33554432(0xfffffffffe000000, float:-4.2535296E37)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60, @org.jetbrains.annotations.Nullable java.lang.String r61, @org.jetbrains.annotations.Nullable java.lang.String r62, @org.jetbrains.annotations.Nullable java.lang.String r63) {
        /*
            r37 = this;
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
            r23 = r60
            r24 = r61
            r25 = r62
            r26 = r63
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
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -67108864(0xfffffffffc000000, float:-2.658456E36)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60, @org.jetbrains.annotations.Nullable java.lang.String r61, @org.jetbrains.annotations.Nullable java.lang.String r62, @org.jetbrains.annotations.Nullable java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64) {
        /*
            r37 = this;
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
            r23 = r60
            r24 = r61
            r25 = r62
            r26 = r63
            r27 = r64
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
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -134217728(0xfffffffff8000000, float:-1.0384594E34)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60, @org.jetbrains.annotations.Nullable java.lang.String r61, @org.jetbrains.annotations.Nullable java.lang.String r62, @org.jetbrains.annotations.Nullable java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.Byte r65) {
        /*
            r37 = this;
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
            r23 = r60
            r24 = r61
            r25 = r62
            r26 = r63
            r27 = r64
            r28 = r65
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
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -268435456(0xfffffffff0000000, float:-1.58456325E29)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Byte):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60, @org.jetbrains.annotations.Nullable java.lang.String r61, @org.jetbrains.annotations.Nullable java.lang.String r62, @org.jetbrains.annotations.Nullable java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.Byte r65, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r66) {
        /*
            r37 = this;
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
            r23 = r60
            r24 = r61
            r25 = r62
            r26 = r63
            r27 = r64
            r28 = r65
            r29 = r66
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
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = -536870912(0xffffffffe0000000, float:-3.6893488E19)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60, @org.jetbrains.annotations.Nullable java.lang.String r61, @org.jetbrains.annotations.Nullable java.lang.String r62, @org.jetbrains.annotations.Nullable java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.Byte r65, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r66, @org.jetbrains.annotations.Nullable java.util.ArrayList<java.lang.Byte> r67) {
        /*
            r37 = this;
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
            r23 = r60
            r24 = r61
            r25 = r62
            r26 = r63
            r27 = r64
            r28 = r65
            r29 = r66
            r30 = r67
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
            r31 = 0
            r32 = 0
            r33 = -1073741824(0xffffffffc0000000, float:-2.0)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPArcherDevice(@org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, boolean r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, @org.jetbrains.annotations.Nullable java.lang.Integer r48, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.LocalTransMetadata r49, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPExtraIsp r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.String r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, int r55, boolean r56, boolean r57, @org.jetbrains.annotations.Nullable java.lang.Short r58, @org.jetbrains.annotations.Nullable java.lang.Byte r59, @org.jetbrains.annotations.Nullable java.lang.String r60, @org.jetbrains.annotations.Nullable java.lang.String r61, @org.jetbrains.annotations.Nullable java.lang.String r62, @org.jetbrains.annotations.Nullable java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.Byte r65, @org.jetbrains.annotations.Nullable com.tplink.apps.network.tdp.bean.TDPOperationMode r66, @org.jetbrains.annotations.Nullable java.util.ArrayList<java.lang.Byte> r67, @org.jetbrains.annotations.Nullable java.lang.Integer r68) {
        /*
            r37 = this;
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
            r23 = r60
            r24 = r61
            r25 = r62
            r26 = r63
            r27 = r64
            r28 = r65
            r29 = r66
            r30 = r67
            r31 = r68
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
            r32 = 0
            r33 = -2147483648(0xffffffff80000000, float:-0.0)
            r34 = 0
            r0 = r35
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList, java.lang.Integer):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPArcherDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable Integer num2, int i10, boolean z11, boolean z12, @Nullable Short sh2, @Nullable Byte b10, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable Byte b11, @Nullable TDPOperationMode tDPOperationMode, @Nullable ArrayList<Byte> arrayList, @Nullable Integer num3, @Nullable Byte b12) {
        super(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, 0, 8192, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
        this.subnetMask = str10;
        this.hostname = str11;
        this.ssid = str12;
        this.productId = num2;
        this.loginMode = i10;
        this.tpFileEnable = z11;
        this.isEncrypted = z12;
        this.port = sh2;
        this.needAutoLogin = b10;
        this.regionCode = str13;
        this.hardwareVersion = str14;
        this.meshRole = str15;
        this.masterDeviceMac = str16;
        this.deviceLocation = str17;
        this.appTypeLoginType = b11;
        this.operationMode = tDPOperationMode;
        this.supportConnTypeList = arrayList;
        this.tdpVer = num3;
        this.webServerVersion = b12;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TDPArcherDevice(java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, boolean r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.Integer r44, com.tplink.apps.network.tdp.bean.LocalTransMetadata r45, com.tplink.apps.network.tdp.bean.TDPExtraIsp r46, java.lang.String r47, java.lang.String r48, java.lang.String r49, java.lang.Integer r50, int r51, boolean r52, boolean r53, java.lang.Short r54, java.lang.Byte r55, java.lang.String r56, java.lang.String r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, java.lang.Byte r61, com.tplink.apps.network.tdp.bean.TDPOperationMode r62, java.util.ArrayList r63, java.lang.Integer r64, java.lang.Byte r65, int r66, kotlin.jvm.internal.u r67) {
        /*
            r33 = this;
            r0 = r66
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r34
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r35
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r2 = r36
        L_0x001b:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0021
            r4 = 0
            goto L_0x0023
        L_0x0021:
            r4 = r37
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = 0
            goto L_0x002b
        L_0x0029:
            r6 = r38
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0031
            r7 = 0
            goto L_0x0033
        L_0x0031:
            r7 = r39
        L_0x0033:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0039
            r9 = 0
            goto L_0x003b
        L_0x0039:
            r9 = r40
        L_0x003b:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L_0x0041
            r10 = 0
            goto L_0x0043
        L_0x0041:
            r10 = r41
        L_0x0043:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0049
            r11 = 0
            goto L_0x004b
        L_0x0049:
            r11 = r42
        L_0x004b:
            r12 = r0 & 512(0x200, float:7.175E-43)
            if (r12 == 0) goto L_0x0051
            r12 = 0
            goto L_0x0053
        L_0x0051:
            r12 = r43
        L_0x0053:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x0059
            r13 = 0
            goto L_0x005b
        L_0x0059:
            r13 = r44
        L_0x005b:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0061
            r14 = 0
            goto L_0x0063
        L_0x0061:
            r14 = r45
        L_0x0063:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x0069
            r15 = 0
            goto L_0x006b
        L_0x0069:
            r15 = r46
        L_0x006b:
            r5 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r5 == 0) goto L_0x0072
            java.lang.String r5 = "255.255.255.0"
            goto L_0x0074
        L_0x0072:
            r5 = r47
        L_0x0074:
            r8 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r8 == 0) goto L_0x007a
            r8 = 0
            goto L_0x007c
        L_0x007a:
            r8 = r48
        L_0x007c:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0086
            r16 = 0
            goto L_0x0088
        L_0x0086:
            r16 = r49
        L_0x0088:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0091
            r17 = 0
            goto L_0x0093
        L_0x0091:
            r17 = r50
        L_0x0093:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009c
            r18 = 1
            goto L_0x009e
        L_0x009c:
            r18 = r51
        L_0x009e:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a7
            r19 = 0
            goto L_0x00a9
        L_0x00a7:
            r19 = r52
        L_0x00a9:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b2
            r20 = 0
            goto L_0x00b4
        L_0x00b2:
            r20 = r53
        L_0x00b4:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00bd
            r21 = 0
            goto L_0x00bf
        L_0x00bd:
            r21 = r54
        L_0x00bf:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c8
            r22 = 0
            goto L_0x00ca
        L_0x00c8:
            r22 = r55
        L_0x00ca:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d3
            r23 = 0
            goto L_0x00d5
        L_0x00d3:
            r23 = r56
        L_0x00d5:
            r24 = 8388608(0x800000, float:1.17549435E-38)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00de
            r24 = 0
            goto L_0x00e0
        L_0x00de:
            r24 = r57
        L_0x00e0:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00e9
            r25 = 0
            goto L_0x00eb
        L_0x00e9:
            r25 = r58
        L_0x00eb:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00f4
            r26 = 0
            goto L_0x00f6
        L_0x00f4:
            r26 = r59
        L_0x00f6:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00ff
            r27 = 0
            goto L_0x0101
        L_0x00ff:
            r27 = r60
        L_0x0101:
            r28 = 134217728(0x8000000, float:3.85186E-34)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x010a
            r28 = 0
            goto L_0x010c
        L_0x010a:
            r28 = r61
        L_0x010c:
            r29 = 268435456(0x10000000, float:2.5243549E-29)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x0115
            r29 = 0
            goto L_0x0117
        L_0x0115:
            r29 = r62
        L_0x0117:
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x0120
            r30 = 0
            goto L_0x0122
        L_0x0120:
            r30 = r63
        L_0x0122:
            r31 = 1073741824(0x40000000, float:2.0)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x012b
            r31 = 0
            goto L_0x012d
        L_0x012b:
            r31 = r64
        L_0x012d:
            r32 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r32
            if (r0 == 0) goto L_0x0135
            r0 = 0
            goto L_0x0137
        L_0x0135:
            r0 = r65
        L_0x0137:
            r34 = r33
            r35 = r1
            r36 = r3
            r37 = r2
            r38 = r4
            r39 = r6
            r40 = r7
            r41 = r9
            r42 = r10
            r43 = r11
            r44 = r12
            r45 = r13
            r46 = r14
            r47 = r15
            r48 = r5
            r49 = r8
            r50 = r16
            r51 = r17
            r52 = r18
            r53 = r19
            r54 = r20
            r55 = r21
            r56 = r22
            r57 = r23
            r58 = r24
            r59 = r25
            r60 = r26
            r61 = r27
            r62 = r28
            r63 = r29
            r64 = r30
            r65 = r31
            r66 = r0
            r34.<init>(r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, boolean, boolean, java.lang.Short, java.lang.Byte, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Byte, com.tplink.apps.network.tdp.bean.TDPOperationMode, java.util.ArrayList, java.lang.Integer, java.lang.Byte, int, kotlin.jvm.internal.u):void");
    }

    @Nullable
    public final Byte getAppTypeLoginType() {
        return this.appTypeLoginType;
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

    @Nullable
    public final String getDeviceLocation() {
        return this.deviceLocation;
    }

    @Nullable
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    @Nullable
    public final String getHostname() {
        return this.hostname;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r1.port;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getLocalAccessPort() {
        /*
            r1 = this;
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r0 = r1.getTrans()
            if (r0 != 0) goto L_0x000f
            java.lang.Short r0 = r1.port
            if (r0 == 0) goto L_0x000f
            short r0 = r0.shortValue()
            goto L_0x0013
        L_0x000f:
            int r0 = super.getLocalAccessPort()
        L_0x0013:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPArcherDevice.getLocalAccessPort():int");
    }

    public final int getLoginMode() {
        return this.loginMode;
    }

    @Nullable
    public final String getMasterDeviceMac() {
        return this.masterDeviceMac;
    }

    @Nullable
    public final String getMeshRole() {
        return this.meshRole;
    }

    @Nullable
    public final Byte getNeedAutoLogin() {
        return this.needAutoLogin;
    }

    @Nullable
    public final TDPOperationMode getOperationMode() {
        return this.operationMode;
    }

    @Nullable
    public final Short getPort() {
        return this.port;
    }

    @Nullable
    public final Integer getProductId() {
        return this.productId;
    }

    @Nullable
    public final String getRegionCode() {
        return this.regionCode;
    }

    @Nullable
    public final String getSsid() {
        return this.ssid;
    }

    @Nullable
    public final String getSubnetMask() {
        return this.subnetMask;
    }

    @Nullable
    public final ArrayList<Byte> getSupportConnTypeList() {
        return this.supportConnTypeList;
    }

    @Nullable
    public final Integer getTdpVer() {
        return this.tdpVer;
    }

    public final boolean getTpFileEnable() {
        return this.tpFileEnable;
    }

    @Nullable
    public final Byte getWebServerVersion() {
        return this.webServerVersion;
    }

    public final boolean isEncrypted() {
        return this.isEncrypted;
    }

    public boolean isMaster() {
        return true;
    }

    public final void setAppTypeLoginType(@Nullable Byte b10) {
        this.appTypeLoginType = b10;
    }

    public final void setMeshRole(@Nullable String str) {
        this.meshRole = str;
    }

    public final void setTdpVer(@Nullable Integer num) {
        this.tdpVer = num;
    }
}

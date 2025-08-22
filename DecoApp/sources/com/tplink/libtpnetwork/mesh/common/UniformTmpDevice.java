package com.tplink.libtpnetwork.mesh.common;

import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\b&\u0018\u00002\u00020\u0001Bá\u0002\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*¢\u0006\u0002\u0010+J\b\u0010?\u001a\u00020\u0003H\u0016J\u0006\u0010@\u001a\u00020\u0003J\u0006\u0010A\u001a\u00020\u0003J\u0006\u0010B\u001a\u00020\u0017J\u0006\u0010C\u001a\u00020\u0017J\b\u0010D\u001a\u00020\u0010H\u0016J\b\u0010E\u001a\u00020\u0010H\u0016J\b\u0010F\u001a\u00020\u0010H\u0016J\b\u0010G\u001a\u00020\u0010H\u0016J\b\u0010H\u001a\u00020\u0010H\u0016J\b\u0010I\u001a\u00020\u0010H\u0016J\b\u0010J\u001a\u00020\u0010H\u0016J\b\u0010K\u001a\u00020\u0010H\u0016J\b\u0010L\u001a\u00020\u0010H\u0016J\b\u0010M\u001a\u00020\u0010H\u0016J\b\u0010N\u001a\u00020\u0010H\u0016R\u0019\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010\u001f\u001a\u00020 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010%\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>¨\u0006O"}, d2 = {"Lcom/tplink/libtpnetwork/mesh/common/UniformTmpDevice;", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "deviceId", "", "deviceType", "deviceModel", "mac", "ip", "nickName", "hwId", "oemId", "hardwareVer", "softwareVer", "masterDeviceId", "parentDeviceId", "easyMeshSupport", "", "gatewayFeature", "gatewaySupport", "defaultSsid", "defaultPassword", "resourceSupport", "resourceInterval", "", "runtime", "onlineTime", "lastOnlineTimestamp", "", "easyMeshRole", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;", "customNickname", "inetStatus", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInetStatus;", "inetErrorMsg", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInternetErrorType;", "signalLevel", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceSignalBean;", "signalStrength", "connectionTypes", "", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumConnectionType;", "wlanCertInfo", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/WlanCertInfoBean;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;Ljava/lang/String;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInetStatus;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInternetErrorType;Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceSignalBean;Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceSignalBean;Ljava/util/List;Lcom/tplink/libtpnetwork/mesh/repository/bo/device/WlanCertInfoBean;)V", "getConnectionTypes", "()Ljava/util/List;", "getCustomNickname", "()Ljava/lang/String;", "getEasyMeshRole", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;", "getInetErrorMsg", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInternetErrorType;", "setInetErrorMsg", "(Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInternetErrorType;)V", "getInetStatus", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInetStatus;", "setInetStatus", "(Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInetStatus;)V", "getSignalLevel", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceSignalBean;", "getSignalStrength", "getWlanCertInfo", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/device/WlanCertInfoBean;", "getDeviceNickName", "getOriginalNickname", "getRawNickname", "getSignalWirelessLevel", "getSignalWirelessValue", "isEasyMeshAgent", "isEasyMeshController", "isGroupConnected", "isInetAvailable", "isInetBackupOnline", "isInetLoop", "isInetOffline", "isInetReBackupOnline", "isInetWeak", "isInetWell", "isNetworkStateCpeError", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class UniformTmpDevice extends TmpGenericDevice {
    @Nullable
    private final List<EnumConnectionType> connectionTypes;
    @Nullable
    private final String customNickname;
    @Nullable
    private final EnumEasyMeshRole easyMeshRole;
    @Nullable
    private EnumDeviceInternetErrorType inetErrorMsg;
    @NotNull
    private EnumDeviceInetStatus inetStatus;
    @Nullable
    private final DeviceSignalBean signalLevel;
    @Nullable
    private final DeviceSignalBean signalStrength;
    @Nullable
    private final WlanCertInfoBean wlanCertInfo;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073741816, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073741808, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073741792, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(str, str2, str3, str4, str5, str6, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073741760, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, str6, str7, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073741696, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, str6, str7, str8, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073741568, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073741312, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (String) null, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073740800, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, (String) null, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073739776, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, false, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073737728, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, boolean z10) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z10, false, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073733632, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, boolean z10, boolean z11) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z10, z11, false, (String) null, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, 1073725440, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56, @org.jetbrains.annotations.Nullable java.lang.Long r57) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56, @org.jetbrains.annotations.Nullable java.lang.Long r57, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r58) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56, @org.jetbrains.annotations.Nullable java.lang.Long r57, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r58, @org.jetbrains.annotations.Nullable java.lang.String r59) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56, @org.jetbrains.annotations.Nullable java.lang.Long r57, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r58, @org.jetbrains.annotations.Nullable java.lang.String r59, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r60) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r60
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56, @org.jetbrains.annotations.Nullable java.lang.Long r57, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r58, @org.jetbrains.annotations.Nullable java.lang.String r59, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r60, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r61) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r60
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56, @org.jetbrains.annotations.Nullable java.lang.Long r57, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r58, @org.jetbrains.annotations.Nullable java.lang.String r59, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r60, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r61, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r62) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r60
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56, @org.jetbrains.annotations.Nullable java.lang.Long r57, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r58, @org.jetbrains.annotations.Nullable java.lang.String r59, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r60, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r61, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r62, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r63) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r60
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniformTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, @org.jetbrains.annotations.Nullable java.lang.String r46, @org.jetbrains.annotations.Nullable java.lang.String r47, boolean r48, boolean r49, boolean r50, @org.jetbrains.annotations.Nullable java.lang.String r51, @org.jetbrains.annotations.Nullable java.lang.String r52, @org.jetbrains.annotations.Nullable java.lang.Boolean r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Integer r55, @org.jetbrains.annotations.Nullable java.lang.Integer r56, @org.jetbrains.annotations.Nullable java.lang.Long r57, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r58, @org.jetbrains.annotations.Nullable java.lang.String r59, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r60, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r61, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r62, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r63, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r64) {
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
            java.lang.String r0 = "deviceId"
            r34 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r37
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r60
            kotlin.jvm.internal.f0.p(r1, r0)
            r30 = 0
            r31 = 536870912(0x20000000, float:1.0842022E-19)
            r32 = 0
            r0 = r33
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UniformTmpDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, boolean z10, boolean z11, boolean z12, @Nullable String str13, @Nullable String str14, @Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Long l10, @Nullable EnumEasyMeshRole enumEasyMeshRole, @Nullable String str15, @NotNull EnumDeviceInetStatus enumDeviceInetStatus, @Nullable EnumDeviceInternetErrorType enumDeviceInternetErrorType, @Nullable DeviceSignalBean deviceSignalBean, @Nullable DeviceSignalBean deviceSignalBean2, @Nullable List<? extends EnumConnectionType> list, @Nullable WlanCertInfoBean wlanCertInfoBean) {
        super(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z10, z11, z12, str13, str14, bool, num, num2, num3, l10);
        EnumDeviceInetStatus enumDeviceInetStatus2 = enumDeviceInetStatus;
        String str16 = str;
        f0.p(str, "deviceId");
        String str17 = str2;
        f0.p(str2, "deviceType");
        String str18 = str3;
        f0.p(str3, "deviceModel");
        f0.p(enumDeviceInetStatus2, "inetStatus");
        this.easyMeshRole = enumEasyMeshRole;
        this.customNickname = str15;
        this.inetStatus = enumDeviceInetStatus2;
        this.inetErrorMsg = enumDeviceInternetErrorType;
        this.signalLevel = deviceSignalBean;
        this.signalStrength = deviceSignalBean2;
        this.connectionTypes = list;
        this.wlanCertInfo = wlanCertInfoBean;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UniformTmpDevice(java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, boolean r47, boolean r48, boolean r49, java.lang.String r50, java.lang.String r51, java.lang.Boolean r52, java.lang.Integer r53, java.lang.Integer r54, java.lang.Integer r55, java.lang.Long r56, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r57, java.lang.String r58, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r59, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r60, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r61, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r62, java.util.List r63, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r64, int r65, kotlin.jvm.internal.u r66) {
        /*
            r34 = this;
            r0 = r65
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r7 = r2
            goto L_0x000b
        L_0x0009:
            r7 = r38
        L_0x000b:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0011
            r8 = r2
            goto L_0x0013
        L_0x0011:
            r8 = r39
        L_0x0013:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0019
            r9 = r2
            goto L_0x001b
        L_0x0019:
            r9 = r40
        L_0x001b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0021
            r10 = r2
            goto L_0x0023
        L_0x0021:
            r10 = r41
        L_0x0023:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0029
            r11 = r2
            goto L_0x002b
        L_0x0029:
            r11 = r42
        L_0x002b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0031
            r12 = r2
            goto L_0x0033
        L_0x0031:
            r12 = r43
        L_0x0033:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0039
            r13 = r2
            goto L_0x003b
        L_0x0039:
            r13 = r44
        L_0x003b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0041
            r14 = r2
            goto L_0x0043
        L_0x0041:
            r14 = r45
        L_0x0043:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0049
            r15 = r2
            goto L_0x004b
        L_0x0049:
            r15 = r46
        L_0x004b:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0053
            r1 = 0
            r16 = r1
            goto L_0x0055
        L_0x0053:
            r16 = r47
        L_0x0055:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            r3 = 1
            if (r1 == 0) goto L_0x005d
            r17 = r3
            goto L_0x005f
        L_0x005d:
            r17 = r48
        L_0x005f:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x0066
            r18 = r3
            goto L_0x0068
        L_0x0066:
            r18 = r49
        L_0x0068:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0071
            r19 = r2
            goto L_0x0073
        L_0x0071:
            r19 = r50
        L_0x0073:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x007b
            r20 = r2
            goto L_0x007d
        L_0x007b:
            r20 = r51
        L_0x007d:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0085
            r21 = r2
            goto L_0x0087
        L_0x0085:
            r21 = r52
        L_0x0087:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x008f
            r22 = r2
            goto L_0x0091
        L_0x008f:
            r22 = r53
        L_0x0091:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0099
            r23 = r2
            goto L_0x009b
        L_0x0099:
            r23 = r54
        L_0x009b:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00a3
            r24 = r2
            goto L_0x00a5
        L_0x00a3:
            r24 = r55
        L_0x00a5:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00ad
            r25 = r2
            goto L_0x00af
        L_0x00ad:
            r25 = r56
        L_0x00af:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00b7
            r26 = r2
            goto L_0x00b9
        L_0x00b7:
            r26 = r57
        L_0x00b9:
            r1 = 8388608(0x800000, float:1.17549435E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00c1
            r27 = r2
            goto L_0x00c3
        L_0x00c1:
            r27 = r58
        L_0x00c3:
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00cd
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE
            r28 = r1
            goto L_0x00cf
        L_0x00cd:
            r28 = r59
        L_0x00cf:
            r1 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00d7
            r29 = r2
            goto L_0x00d9
        L_0x00d7:
            r29 = r60
        L_0x00d9:
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00e1
            r30 = r2
            goto L_0x00e3
        L_0x00e1:
            r30 = r61
        L_0x00e3:
            r1 = 134217728(0x8000000, float:3.85186E-34)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00eb
            r31 = r2
            goto L_0x00ed
        L_0x00eb:
            r31 = r62
        L_0x00ed:
            r1 = 268435456(0x10000000, float:2.5243549E-29)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00f5
            r32 = r2
            goto L_0x00f7
        L_0x00f5:
            r32 = r63
        L_0x00f7:
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00ff
            r33 = r2
            goto L_0x0101
        L_0x00ff:
            r33 = r64
        L_0x0101:
            r3 = r34
            r4 = r35
            r5 = r36
            r6 = r37
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, int, kotlin.jvm.internal.u):void");
    }

    @Nullable
    public final List<EnumConnectionType> getConnectionTypes() {
        return this.connectionTypes;
    }

    @Nullable
    public final String getCustomNickname() {
        return this.customNickname;
    }

    @NotNull
    public String getDeviceNickName() {
        String str;
        String str2;
        EnumDeviceNicknameType fromString = EnumDeviceNicknameType.fromString(this.nickName);
        if (fromString == null || fromString == EnumDeviceNicknameType.CUSTOM) {
            str2 = EnumDeviceNicknameType.getCustomNicknameWithoutMagic(this.customNickname);
            if (str2 == null) {
                str2 = EnumDeviceNicknameType.fromType(EnumDeviceNicknameType.CUSTOM);
            }
            str = "{\n            EnumDevice…M\n            )\n        }";
        } else {
            str2 = EnumDeviceNicknameType.fromType(fromString);
            str = "{\n            EnumDevice…mpNicknameType)\n        }";
        }
        f0.o(str2, str);
        return str2;
    }

    @Nullable
    public final EnumEasyMeshRole getEasyMeshRole() {
        return this.easyMeshRole;
    }

    @Nullable
    public final EnumDeviceInternetErrorType getInetErrorMsg() {
        return this.inetErrorMsg;
    }

    @NotNull
    public final EnumDeviceInetStatus getInetStatus() {
        return this.inetStatus;
    }

    @NotNull
    public final String getOriginalNickname() {
        String str;
        String str2;
        EnumDeviceNicknameType fromString = EnumDeviceNicknameType.fromString(this.nickName);
        if (fromString == null || fromString == EnumDeviceNicknameType.CUSTOM) {
            str2 = this.customNickname;
            if (str2 == null) {
                str2 = EnumDeviceNicknameType.fromType(EnumDeviceNicknameType.CUSTOM);
            }
            str = "{\n            customNick…ameType.CUSTOM)\n        }";
        } else {
            str2 = EnumDeviceNicknameType.fromType(fromString);
            str = "{\n            EnumDevice…mpNicknameType)\n        }";
        }
        f0.o(str2, str);
        return str2;
    }

    @NotNull
    public final String getRawNickname() {
        EnumDeviceNicknameType fromString = EnumDeviceNicknameType.fromString(this.nickName);
        String name = fromString != null ? fromString.getName() : null;
        if (name != null) {
            return name;
        }
        String name2 = EnumDeviceNicknameType.CUSTOM.getName();
        f0.o(name2, "CUSTOM.getName()");
        return name2;
    }

    @Nullable
    public final DeviceSignalBean getSignalLevel() {
        return this.signalLevel;
    }

    @Nullable
    public final DeviceSignalBean getSignalStrength() {
        return this.signalStrength;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        r1 = kotlin.text.t.X0(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getSignalWirelessLevel() {
        /*
            r4 = this;
            com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r0 = r4.signalLevel
            if (r0 != 0) goto L_0x0006
            r0 = 3
            return r0
        L_0x0006:
            java.lang.String r1 = r0.getBand2G4()
            r2 = 0
            if (r1 == 0) goto L_0x0018
            java.lang.Integer r1 = kotlin.text.t.X0(r1)
            if (r1 == 0) goto L_0x0018
            int r1 = r1.intValue()
            goto L_0x0019
        L_0x0018:
            r1 = r2
        L_0x0019:
            java.lang.String r3 = r0.getBand5G()
            if (r3 == 0) goto L_0x002a
            java.lang.Integer r3 = kotlin.text.t.X0(r3)
            if (r3 == 0) goto L_0x002a
            int r3 = r3.intValue()
            goto L_0x002b
        L_0x002a:
            r3 = r2
        L_0x002b:
            int r1 = java.lang.Math.max(r3, r1)
            java.lang.String r3 = r0.getBand5G1()
            if (r3 == 0) goto L_0x0040
            java.lang.Integer r3 = kotlin.text.t.X0(r3)
            if (r3 == 0) goto L_0x0040
            int r3 = r3.intValue()
            goto L_0x0041
        L_0x0040:
            r3 = r2
        L_0x0041:
            int r1 = java.lang.Math.max(r3, r1)
            java.lang.String r3 = r0.getBand5G2()
            if (r3 == 0) goto L_0x0056
            java.lang.Integer r3 = kotlin.text.t.X0(r3)
            if (r3 == 0) goto L_0x0056
            int r3 = r3.intValue()
            goto L_0x0057
        L_0x0056:
            r3 = r2
        L_0x0057:
            int r1 = java.lang.Math.max(r3, r1)
            java.lang.String r3 = r0.getBand6G()
            if (r3 == 0) goto L_0x006c
            java.lang.Integer r3 = kotlin.text.t.X0(r3)
            if (r3 == 0) goto L_0x006c
            int r3 = r3.intValue()
            goto L_0x006d
        L_0x006c:
            r3 = r2
        L_0x006d:
            int r1 = java.lang.Math.max(r3, r1)
            java.lang.String r0 = r0.getBand6G2()
            if (r0 == 0) goto L_0x0081
            java.lang.Integer r0 = kotlin.text.t.X0(r0)
            if (r0 == 0) goto L_0x0081
            int r2 = r0.intValue()
        L_0x0081:
            int r0 = java.lang.Math.max(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.UniformTmpDevice.getSignalWirelessLevel():int");
    }

    public final int getSignalWirelessValue() {
        DeviceSignalBean deviceSignalBean = this.signalStrength;
        int i10 = -100;
        if (deviceSignalBean == null) {
            return -100;
        }
        String band2G4 = deviceSignalBean.getBand2G4();
        f0.o(band2G4, "deviceSignalBean.band2G4");
        Integer X0 = t.X0(band2G4);
        int intValue = X0 != null ? X0.intValue() : -100;
        String band5G = deviceSignalBean.getBand5G();
        f0.o(band5G, "deviceSignalBean.band5G");
        Integer X02 = t.X0(band5G);
        int max = Math.max(X02 != null ? X02.intValue() : -100, intValue);
        String band5G1 = deviceSignalBean.getBand5G1();
        f0.o(band5G1, "deviceSignalBean.band5G1");
        Integer X03 = t.X0(band5G1);
        int max2 = Math.max(X03 != null ? X03.intValue() : -100, max);
        String band5G2 = deviceSignalBean.getBand5G2();
        f0.o(band5G2, "deviceSignalBean.band5G2");
        Integer X04 = t.X0(band5G2);
        int max3 = Math.max(X04 != null ? X04.intValue() : -100, max2);
        String band6G = deviceSignalBean.getBand6G();
        f0.o(band6G, "deviceSignalBean.band6G");
        Integer X05 = t.X0(band6G);
        int max4 = Math.max(X05 != null ? X05.intValue() : -100, max3);
        String band6G2 = deviceSignalBean.getBand6G2();
        f0.o(band6G2, "deviceSignalBean.band6G2");
        Integer X06 = t.X0(band6G2);
        if (X06 != null) {
            i10 = X06.intValue();
        }
        return Math.max(i10, max4);
    }

    @Nullable
    public final WlanCertInfoBean getWlanCertInfo() {
        return this.wlanCertInfo;
    }

    public boolean isEasyMeshAgent() {
        return this.easyMeshRole == EnumEasyMeshRole.ROLE_AGENT;
    }

    public boolean isEasyMeshController() {
        return this.easyMeshRole == EnumEasyMeshRole.ROLE_CONTROLLER;
    }

    public boolean isGroupConnected() {
        return EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE == this.inetStatus;
    }

    public boolean isInetAvailable() {
        return EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE == this.inetStatus;
    }

    public boolean isInetBackupOnline() {
        return false;
    }

    public boolean isInetLoop() {
        return false;
    }

    public boolean isInetOffline() {
        return this.inetStatus == EnumDeviceInetStatus.DEVICE_INET_STATUS_OFFLINE;
    }

    public boolean isInetReBackupOnline() {
        return false;
    }

    public boolean isInetWeak() {
        return false;
    }

    public boolean isInetWell() {
        return isInetAvailable();
    }

    public boolean isNetworkStateCpeError() {
        return false;
    }

    public final void setInetErrorMsg(@Nullable EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        this.inetErrorMsg = enumDeviceInternetErrorType;
    }

    public final void setInetStatus(@NotNull EnumDeviceInetStatus enumDeviceInetStatus) {
        f0.p(enumDeviceInetStatus, "<set-?>");
        this.inetStatus = enumDeviceInetStatus;
    }
}

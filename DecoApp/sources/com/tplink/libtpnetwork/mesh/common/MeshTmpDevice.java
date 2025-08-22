package com.tplink.libtpnetwork.mesh.common;

import androidx.core.view.e0;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumNetworkWarningMsg;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\u0018\u00002\u00020\u0001B\u0005\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u000f\u0012\b\b\u0002\u0010,\u001a\u00020\u000f\u0012\b\b\u0002\u0010-\u001a\u00020\u000f\u0012\b\b\u0002\u0010.\u001a\u00020\u000f\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00100\u001a\u00020\u000f\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00102\u001a\u000203\u0012\b\b\u0002\u00104\u001a\u000205\u0012\b\b\u0002\u00106\u001a\u000207\u0012\b\b\u0002\u00108\u001a\u000209\u0012\b\b\u0002\u0010:\u001a\u00020\u000f\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@\u0012\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010&\u0012\b\b\u0002\u0010B\u001a\u00020\u000f\u0012\b\b\u0002\u0010C\u001a\u00020D\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010J\u0012\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010&¢\u0006\u0002\u0010MJ\b\u0010w\u001a\u00020\u000fH\u0016J\b\u0010x\u001a\u00020\u000fH\u0016J\b\u0010y\u001a\u00020\u000fH\u0016J\b\u0010z\u001a\u00020\u000fH\u0016J\b\u0010{\u001a\u00020\u000fH\u0016J\b\u0010|\u001a\u00020\u000fH\u0016J\b\u0010}\u001a\u00020\u000fH\u0016J\b\u0010~\u001a\u00020\u000fH\u0016J\b\u0010\u001a\u00020\u000fH\u0016J\u0007\u0010\u0001\u001a\u00020\u000fJ\u0007\u0010\u0001\u001a\u00020\u000fR\u0011\u0010:\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0013\u0010?\u001a\u0004\u0018\u00010@¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0011\u0010C\u001a\u00020D¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0013\u0010/\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0013\u0010;\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010UR\u0019\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0011\u0010B\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bY\u0010OR\u0015\u0010>\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010\\\u001a\u0004\bZ\u0010[R\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0013\u00101\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010UR\u0011\u00108\u001a\u000209¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u0013\u0010I\u001a\u0004\u0018\u00010J¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0011\u0010.\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bd\u0010OR\u0011\u0010-\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\be\u0010OR\u0011\u0010+\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bf\u0010OR\u0015\u0010=\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010\\\u001a\u0004\bg\u0010[R\u0011\u00102\u001a\u000203¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u0015\u0010H\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010\\\u001a\u0004\bj\u0010[R\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010UR\u0015\u0010<\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010n\u001a\u0004\bl\u0010mR\u0011\u0010,\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bo\u0010OR\u0013\u0010E\u001a\u0004\u0018\u00010F¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u0015\u0010G\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010\\\u001a\u0004\br\u0010[R\u0019\u0010K\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bs\u0010XR\u0011\u00100\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bt\u0010OR\u0011\u00104\u001a\u000205¢\u0006\b\n\u0000\u001a\u0004\bu\u0010v¨\u0006\u0001"}, d2 = {"Lcom/tplink/libtpnetwork/mesh/common/MeshTmpDevice;", "Lcom/tplink/libtpnetwork/mesh/common/UniformTmpDevice;", "deviceId", "", "deviceModel", "mac", "ip", "nickName", "hwId", "oemId", "hardwareVer", "softwareVer", "masterDeviceId", "parentDeviceId", "easyMeshSupport", "", "gatewayEnableFeature", "gatewaySupport", "defaultSsid", "defaultPassword", "resourceSupport", "resourceInterval", "", "runtime", "onlineTime", "lastOnlineTimestamp", "", "easyMeshRole", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;", "customNickname", "inetStatus", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInetStatus;", "inetErrorMsg", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInternetErrorType;", "signalLevel", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceSignalBean;", "signalStrength", "connectionTypes", "", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumConnectionType;", "wlanCertInfo", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/WlanCertInfoBean;", "secondParentDeviceId", "plcSupport", "speedSupport", "ownerTransferSupport", "oversizeFirmware", "deviceColor", "wired", "imei", "role", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceRole;", "zigbeeRole", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumZigbeeRole;", "groupStatus", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumGroupStatus;", "inetConnectionType", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumInetConnectionType;", "backup", "dnsModeState", "speedDiagnose", "portCount", "fixedWanPort", "comboPort", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceComboBean;", "ethernetBackhaulPorts", "ethernetPortInfoSupport", "detail", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceDetailBean;", "topology", "Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceTopologyBean;", "txRate", "rxRate", "ispExtra", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;", "warningMsgList", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumNetworkWarningMsg;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;Ljava/lang/String;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInetStatus;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceInternetErrorType;Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceSignalBean;Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceSignalBean;Ljava/util/List;Lcom/tplink/libtpnetwork/mesh/repository/bo/device/WlanCertInfoBean;Ljava/lang/String;ZZZZLjava/lang/String;ZLjava/lang/String;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceRole;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumZigbeeRole;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumGroupStatus;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumInetConnectionType;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceComboBean;Ljava/util/List;ZLcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceDetailBean;Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceTopologyBean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;Ljava/util/List;)V", "getBackup", "()Z", "getComboPort", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceComboBean;", "getDetail", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceDetailBean;", "getDeviceColor", "()Ljava/lang/String;", "getDnsModeState", "getEthernetBackhaulPorts", "()Ljava/util/List;", "getEthernetPortInfoSupport", "getFixedWanPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGroupStatus", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumGroupStatus;", "getImei", "getInetConnectionType", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumInetConnectionType;", "getIspExtra", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;", "getOversizeFirmware", "getOwnerTransferSupport", "getPlcSupport", "getPortCount", "getRole", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumDeviceRole;", "getRxRate", "getSecondParentDeviceId", "getSpeedDiagnose", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSpeedSupport", "getTopology", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/device/DeviceTopologyBean;", "getTxRate", "getWarningMsgList", "getWired", "getZigbeeRole", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumZigbeeRole;", "isGroupConnected", "isInetAvailable", "isInetBackupOnline", "isInetLoop", "isInetReBackupOnline", "isInetWeak", "isInetWell", "isMaster", "isNetworkStateCpeError", "isWanIPErrorWithISP", "isZigbeeMaster", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MeshTmpDevice extends UniformTmpDevice {
    private final boolean backup;
    @Nullable
    private final DeviceComboBean comboPort;
    @NotNull
    private final DeviceDetailBean detail;
    @Nullable
    private final String deviceColor;
    @Nullable
    private final String dnsModeState;
    @Nullable
    private final List<Integer> ethernetBackhaulPorts;
    private final boolean ethernetPortInfoSupport;
    @Nullable
    private final Integer fixedWanPort;
    @NotNull
    private final EnumGroupStatus groupStatus;
    @Nullable
    private final String imei;
    @NotNull
    private final EnumInetConnectionType inetConnectionType;
    @Nullable
    private final ProviderExtraBean ispExtra;
    private final boolean oversizeFirmware;
    private final boolean ownerTransferSupport;
    private final boolean plcSupport;
    @Nullable
    private final Integer portCount;
    @NotNull
    private final EnumDeviceRole role;
    @Nullable
    private final Integer rxRate;
    @Nullable
    private final String secondParentDeviceId;
    @Nullable
    private final Boolean speedDiagnose;
    private final boolean speedSupport;
    @Nullable
    private final DeviceTopologyBean topology;
    @Nullable
    private final Integer txRate;
    @Nullable
    private final List<EnumNetworkWarningMsg> warningMsgList;
    private final boolean wired;
    @NotNull
    private final EnumZigbeeRole zigbeeRole;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -4, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -8, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -16, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -32, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(str, str2, str3, str4, str5, str6, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -64, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, str6, str7, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -128, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, str6, str7, str8, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, e0.f9840u, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (String) null, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -512, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (String) null, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -1024, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, false, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -2048, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, boolean z10) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, z10, false, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -4096, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, boolean z10, boolean z11) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, z10, z11, false, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -8192, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MeshTmpDevice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, boolean z10, boolean z11, boolean z12) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, z10, z11, z12, (String) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Long) null, (EnumEasyMeshRole) null, (String) null, (EnumDeviceInetStatus) null, (EnumDeviceInternetErrorType) null, (DeviceSignalBean) null, (DeviceSignalBean) null, (List) null, (WlanCertInfoBean) null, (String) null, false, false, false, false, (String) null, false, (String) null, (EnumDeviceRole) null, (EnumZigbeeRole) null, (EnumGroupStatus) null, (EnumInetConnectionType) null, false, (String) null, (Boolean) null, (Integer) null, (Integer) null, (DeviceComboBean) null, (List) null, false, (DeviceDetailBean) null, (DeviceTopologyBean) null, (Integer) null, (Integer) null, (ProviderExtraBean) null, (List) null, -16384, 8388607, (u) null);
        f0.p(str, "deviceId");
        f0.p(str2, "deviceModel");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -32768(0xffffffffffff8000, float:NaN)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -65536(0xffffffffffff0000, float:NaN)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -131072(0xfffffffffffe0000, float:NaN)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -262144(0xfffffffffffc0000, float:NaN)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -524288(0xfffffffffff80000, float:NaN)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -1048576(0xfffffffffff00000, float:NaN)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -2097152(0xffffffffffe00000, float:NaN)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -4194304(0xffffffffffc00000, float:NaN)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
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
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -8388608(0xffffffffff800000, float:-Infinity)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -33554432(0xfffffffffe000000, float:-4.2535296E37)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -67108864(0xfffffffffc000000, float:-2.658456E36)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -134217728(0xfffffffff8000000, float:-1.0384594E34)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -268435456(0xfffffffff0000000, float:-1.58456325E29)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -536870912(0xffffffffe0000000, float:-3.6893488E19)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -1073741824(0xffffffffc0000000, float:-2.0)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = -2147483648(0xffffffff80000000, float:-0.0)
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388607(0x7fffff, float:1.1754942E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388606(0x7ffffe, float:1.1754941E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388604(0x7ffffc, float:1.1754938E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388600(0x7ffff8, float:1.1754932E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388592(0x7ffff0, float:1.1754921E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388576(0x7fffe0, float:1.1754899E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388544(0x7fffc0, float:1.1754854E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388480(0x7fff80, float:1.1754764E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388352(0x7fff00, float:1.1754585E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8388096(0x7ffe00, float:1.1754226E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8387584(0x7ffc00, float:1.1753509E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8386560(0x7ff800, float:1.1752074E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8384512(0x7ff000, float:1.1749204E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8380416(0x7fe000, float:1.1743464E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8372224(0x7fc000, float:1.1731985E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r108) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r47 = r108
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8355840(0x7f8000, float:1.1709026E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r108, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r109) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r47 = r108
            r48 = r109
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8323072(0x7f0000, float:1.1663108E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r108, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r109, boolean r110) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r47 = r108
            r48 = r109
            r49 = r110
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8257536(0x7e0000, float:1.1571273E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r108, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r109, boolean r110, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean r111) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r47 = r108
            r48 = r109
            r49 = r110
            r50 = r111
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "detail"
            r1 = r111
            kotlin.jvm.internal.f0.p(r1, r0)
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 8126464(0x7c0000, float:1.1387602E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List, boolean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r108, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r109, boolean r110, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean r111, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean r112) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r47 = r108
            r48 = r109
            r49 = r110
            r50 = r111
            r51 = r112
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "detail"
            r1 = r111
            kotlin.jvm.internal.f0.p(r1, r0)
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 7864320(0x780000, float:1.102026E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List, boolean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r108, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r109, boolean r110, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean r111, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean r112, @org.jetbrains.annotations.Nullable java.lang.Integer r113) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r47 = r108
            r48 = r109
            r49 = r110
            r50 = r111
            r51 = r112
            r52 = r113
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "detail"
            r1 = r111
            kotlin.jvm.internal.f0.p(r1, r0)
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 7340032(0x700000, float:1.0285576E-38)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List, boolean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r108, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r109, boolean r110, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean r111, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean r112, @org.jetbrains.annotations.Nullable java.lang.Integer r113, @org.jetbrains.annotations.Nullable java.lang.Integer r114) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r47 = r108
            r48 = r109
            r49 = r110
            r50 = r111
            r51 = r112
            r52 = r113
            r53 = r114
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "detail"
            r1 = r111
            kotlin.jvm.internal.f0.p(r1, r0)
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 6291456(0x600000, float:8.816208E-39)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List, boolean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean, java.lang.Integer, java.lang.Integer):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull java.lang.String r63, @org.jetbrains.annotations.Nullable java.lang.String r64, @org.jetbrains.annotations.Nullable java.lang.String r65, @org.jetbrains.annotations.Nullable java.lang.String r66, @org.jetbrains.annotations.Nullable java.lang.String r67, @org.jetbrains.annotations.Nullable java.lang.String r68, @org.jetbrains.annotations.Nullable java.lang.String r69, @org.jetbrains.annotations.Nullable java.lang.String r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.Nullable java.lang.String r72, boolean r73, boolean r74, boolean r75, @org.jetbrains.annotations.Nullable java.lang.String r76, @org.jetbrains.annotations.Nullable java.lang.String r77, boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable java.lang.Integer r81, @org.jetbrains.annotations.Nullable java.lang.Long r82, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r83, @org.jetbrains.annotations.Nullable java.lang.String r84, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r85, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r86, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r89, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r90, @org.jetbrains.annotations.Nullable java.lang.String r91, boolean r92, boolean r93, boolean r94, boolean r95, @org.jetbrains.annotations.Nullable java.lang.String r96, boolean r97, @org.jetbrains.annotations.Nullable java.lang.String r98, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r99, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r100, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r101, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r102, boolean r103, @org.jetbrains.annotations.Nullable java.lang.String r104, @org.jetbrains.annotations.Nullable java.lang.Boolean r105, @org.jetbrains.annotations.Nullable java.lang.Integer r106, @org.jetbrains.annotations.Nullable java.lang.Integer r107, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r108, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r109, boolean r110, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean r111, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean r112, @org.jetbrains.annotations.Nullable java.lang.Integer r113, @org.jetbrains.annotations.Nullable java.lang.Integer r114, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean r115) {
        /*
            r61 = this;
            r0 = r61
            r1 = r62
            r2 = r63
            r3 = r64
            r4 = r65
            r5 = r66
            r6 = r67
            r7 = r68
            r8 = r69
            r9 = r70
            r10 = r71
            r11 = r72
            r12 = r73
            r13 = r74
            r14 = r75
            r15 = r76
            r16 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r20 = r81
            r21 = r82
            r22 = r83
            r23 = r84
            r24 = r85
            r25 = r86
            r26 = r87
            r27 = r88
            r28 = r89
            r29 = r90
            r30 = r91
            r31 = r92
            r32 = r93
            r33 = r94
            r34 = r95
            r35 = r96
            r36 = r97
            r37 = r98
            r38 = r99
            r39 = r100
            r40 = r101
            r41 = r102
            r42 = r103
            r43 = r104
            r44 = r105
            r45 = r106
            r46 = r107
            r47 = r108
            r48 = r109
            r49 = r110
            r50 = r111
            r51 = r112
            r52 = r113
            r53 = r114
            r54 = r115
            r59 = r0
            java.lang.String r0 = "deviceId"
            r60 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r63
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetStatus"
            r1 = r85
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "role"
            r1 = r99
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "zigbeeRole"
            r1 = r100
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "groupStatus"
            r1 = r101
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "inetConnectionType"
            r1 = r102
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "detail"
            r1 = r111
            kotlin.jvm.internal.f0.p(r1, r0)
            r55 = 0
            r56 = 0
            r57 = 4194304(0x400000, float:5.877472E-39)
            r58 = 0
            r0 = r59
            r1 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List, boolean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MeshTmpDevice(@org.jetbrains.annotations.NotNull java.lang.String r35, @org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.lang.String r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.lang.String r45, boolean r46, boolean r47, boolean r48, @org.jetbrains.annotations.Nullable java.lang.String r49, @org.jetbrains.annotations.Nullable java.lang.String r50, boolean r51, @org.jetbrains.annotations.Nullable java.lang.Integer r52, @org.jetbrains.annotations.Nullable java.lang.Integer r53, @org.jetbrains.annotations.Nullable java.lang.Integer r54, @org.jetbrains.annotations.Nullable java.lang.Long r55, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r56, @org.jetbrains.annotations.Nullable java.lang.String r57, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r58, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r59, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r60, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r61, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r62, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r63, @org.jetbrains.annotations.Nullable java.lang.String r64, boolean r65, boolean r66, boolean r67, boolean r68, @org.jetbrains.annotations.Nullable java.lang.String r69, boolean r70, @org.jetbrains.annotations.Nullable java.lang.String r71, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r72, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r73, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r74, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r75, boolean r76, @org.jetbrains.annotations.Nullable java.lang.String r77, @org.jetbrains.annotations.Nullable java.lang.Boolean r78, @org.jetbrains.annotations.Nullable java.lang.Integer r79, @org.jetbrains.annotations.Nullable java.lang.Integer r80, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r81, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r82, boolean r83, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean r84, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean r85, @org.jetbrains.annotations.Nullable java.lang.Integer r86, @org.jetbrains.annotations.Nullable java.lang.Integer r87, @org.jetbrains.annotations.Nullable com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean r88, @org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumNetworkWarningMsg> r89) {
        /*
            r34 = this;
            r2 = r34
            r15 = r72
            r14 = r73
            r13 = r74
            r12 = r75
            r11 = r84
            r0 = r34
            r1 = r35
            r3 = r36
            r4 = r37
            r5 = r38
            r6 = r39
            r7 = r40
            r8 = r41
            r9 = r42
            r10 = r43
            r31 = r0
            r0 = r11
            r11 = r44
            r32 = r1
            r1 = r12
            r12 = r45
            r33 = r3
            r3 = r13
            r13 = r46
            r4 = r14
            r14 = r47
            r5 = r15
            r15 = r48
            r16 = r49
            r17 = r50
            r19 = r52
            r20 = r53
            r21 = r54
            r22 = r55
            r23 = r56
            r24 = r57
            r25 = r58
            r26 = r59
            r27 = r60
            r28 = r61
            r29 = r62
            r30 = r63
            java.lang.String r2 = "deviceId"
            r6 = r35
            kotlin.jvm.internal.f0.p(r6, r2)
            java.lang.String r2 = "deviceModel"
            r6 = r36
            kotlin.jvm.internal.f0.p(r6, r2)
            java.lang.String r2 = "inetStatus"
            r6 = r58
            kotlin.jvm.internal.f0.p(r6, r2)
            java.lang.String r2 = "role"
            kotlin.jvm.internal.f0.p(r5, r2)
            java.lang.String r2 = "zigbeeRole"
            kotlin.jvm.internal.f0.p(r4, r2)
            java.lang.String r2 = "groupStatus"
            kotlin.jvm.internal.f0.p(r3, r2)
            java.lang.String r2 = "inetConnectionType"
            kotlin.jvm.internal.f0.p(r1, r2)
            java.lang.String r2 = "detail"
            kotlin.jvm.internal.f0.p(r0, r2)
            java.lang.String r2 = "HOMEWIFISYSTEM"
            r6 = r34
            java.lang.Boolean r18 = java.lang.Boolean.valueOf(r51)
            r4 = r37
            r5 = r38
            r6 = r39
            r0 = r31
            r1 = r32
            r3 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r0 = r34
            r1 = r64
            r0.secondParentDeviceId = r1
            r1 = r65
            r0.plcSupport = r1
            r1 = r66
            r0.speedSupport = r1
            r1 = r67
            r0.ownerTransferSupport = r1
            r1 = r68
            r0.oversizeFirmware = r1
            r1 = r69
            r0.deviceColor = r1
            r1 = r70
            r0.wired = r1
            r1 = r71
            r0.imei = r1
            r1 = r72
            r0.role = r1
            r1 = r73
            r0.zigbeeRole = r1
            r1 = r74
            r0.groupStatus = r1
            r1 = r75
            r0.inetConnectionType = r1
            r1 = r76
            r0.backup = r1
            r1 = r77
            r0.dnsModeState = r1
            r1 = r78
            r0.speedDiagnose = r1
            r1 = r79
            r0.portCount = r1
            r1 = r80
            r0.fixedWanPort = r1
            r1 = r81
            r0.comboPort = r1
            r1 = r82
            r0.ethernetBackhaulPorts = r1
            r1 = r83
            r0.ethernetPortInfoSupport = r1
            r1 = r84
            r0.detail = r1
            r1 = r85
            r0.topology = r1
            r1 = r86
            r0.txRate = r1
            r1 = r87
            r0.rxRate = r1
            r1 = r88
            r0.ispExtra = r1
            r1 = r89
            r0.warningMsgList = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List, boolean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean, java.util.List):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MeshTmpDevice(java.lang.String r54, java.lang.String r55, java.lang.String r56, java.lang.String r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, java.lang.String r61, java.lang.String r62, java.lang.String r63, java.lang.String r64, boolean r65, boolean r66, boolean r67, java.lang.String r68, java.lang.String r69, boolean r70, java.lang.Integer r71, java.lang.Integer r72, java.lang.Integer r73, java.lang.Long r74, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r75, java.lang.String r76, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r77, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r78, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r79, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean r80, java.util.List r81, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean r82, java.lang.String r83, boolean r84, boolean r85, boolean r86, boolean r87, java.lang.String r88, boolean r89, java.lang.String r90, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r91, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r92, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r93, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r94, boolean r95, java.lang.String r96, java.lang.Boolean r97, java.lang.Integer r98, java.lang.Integer r99, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean r100, java.util.List r101, boolean r102, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean r103, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean r104, java.lang.Integer r105, java.lang.Integer r106, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean r107, java.util.List r108, int r109, int r110, kotlin.jvm.internal.u r111) {
        /*
            r53 = this;
            r0 = r109
            r1 = r110
            r2 = r0 & 4
            if (r2 == 0) goto L_0x000a
            r2 = 0
            goto L_0x000c
        L_0x000a:
            r2 = r56
        L_0x000c:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0012
            r4 = 0
            goto L_0x0014
        L_0x0012:
            r4 = r57
        L_0x0014:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x001a
            r5 = 0
            goto L_0x001c
        L_0x001a:
            r5 = r58
        L_0x001c:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0022
            r6 = 0
            goto L_0x0024
        L_0x0022:
            r6 = r59
        L_0x0024:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x002a
            r7 = 0
            goto L_0x002c
        L_0x002a:
            r7 = r60
        L_0x002c:
            r8 = r0 & 128(0x80, float:1.794E-43)
            if (r8 == 0) goto L_0x0032
            r8 = 0
            goto L_0x0034
        L_0x0032:
            r8 = r61
        L_0x0034:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x003a
            r9 = 0
            goto L_0x003c
        L_0x003a:
            r9 = r62
        L_0x003c:
            r10 = r0 & 512(0x200, float:7.175E-43)
            if (r10 == 0) goto L_0x0042
            r10 = 0
            goto L_0x0044
        L_0x0042:
            r10 = r63
        L_0x0044:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x004a
            r11 = 0
            goto L_0x004c
        L_0x004a:
            r11 = r64
        L_0x004c:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L_0x0052
            r12 = 0
            goto L_0x0054
        L_0x0052:
            r12 = r65
        L_0x0054:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            r15 = 1
            if (r14 == 0) goto L_0x005b
            r14 = r15
            goto L_0x005d
        L_0x005b:
            r14 = r66
        L_0x005d:
            r3 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r3 == 0) goto L_0x0062
            goto L_0x0064
        L_0x0062:
            r15 = r67
        L_0x0064:
            r3 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L_0x006a
            r3 = 0
            goto L_0x006c
        L_0x006a:
            r3 = r68
        L_0x006c:
            r16 = 32768(0x8000, float:4.5918E-41)
            r17 = r0 & r16
            if (r17 == 0) goto L_0x0076
            r17 = 0
            goto L_0x0078
        L_0x0076:
            r17 = r69
        L_0x0078:
            r18 = 65536(0x10000, float:9.18355E-41)
            r19 = r0 & r18
            if (r19 == 0) goto L_0x0081
            r19 = 0
            goto L_0x0083
        L_0x0081:
            r19 = r70
        L_0x0083:
            r20 = 131072(0x20000, float:1.83671E-40)
            r21 = r0 & r20
            if (r21 == 0) goto L_0x008c
            r21 = 0
            goto L_0x008e
        L_0x008c:
            r21 = r71
        L_0x008e:
            r22 = 262144(0x40000, float:3.67342E-40)
            r23 = r0 & r22
            if (r23 == 0) goto L_0x0097
            r23 = 0
            goto L_0x0099
        L_0x0097:
            r23 = r72
        L_0x0099:
            r24 = 524288(0x80000, float:7.34684E-40)
            r25 = r0 & r24
            if (r25 == 0) goto L_0x00a2
            r25 = 0
            goto L_0x00a4
        L_0x00a2:
            r25 = r73
        L_0x00a4:
            r26 = 1048576(0x100000, float:1.469368E-39)
            r27 = r0 & r26
            if (r27 == 0) goto L_0x00ad
            r27 = 0
            goto L_0x00af
        L_0x00ad:
            r27 = r74
        L_0x00af:
            r28 = 2097152(0x200000, float:2.938736E-39)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x00b8
            r28 = 0
            goto L_0x00ba
        L_0x00b8:
            r28 = r75
        L_0x00ba:
            r29 = 4194304(0x400000, float:5.877472E-39)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x00c3
            r29 = 0
            goto L_0x00c5
        L_0x00c3:
            r29 = r76
        L_0x00c5:
            r30 = 8388608(0x800000, float:1.17549435E-38)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x00ce
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus r30 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE
            goto L_0x00d0
        L_0x00ce:
            r30 = r77
        L_0x00d0:
            r31 = 16777216(0x1000000, float:2.3509887E-38)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x00d9
            r31 = 0
            goto L_0x00db
        L_0x00d9:
            r31 = r78
        L_0x00db:
            r32 = 33554432(0x2000000, float:9.403955E-38)
            r32 = r0 & r32
            if (r32 == 0) goto L_0x00e4
            r32 = 0
            goto L_0x00e6
        L_0x00e4:
            r32 = r79
        L_0x00e6:
            r33 = 67108864(0x4000000, float:1.5046328E-36)
            r33 = r0 & r33
            if (r33 == 0) goto L_0x00ef
            r33 = 0
            goto L_0x00f1
        L_0x00ef:
            r33 = r80
        L_0x00f1:
            r34 = 134217728(0x8000000, float:3.85186E-34)
            r34 = r0 & r34
            if (r34 == 0) goto L_0x00fa
            r34 = 0
            goto L_0x00fc
        L_0x00fa:
            r34 = r81
        L_0x00fc:
            r35 = 268435456(0x10000000, float:2.5243549E-29)
            r35 = r0 & r35
            if (r35 == 0) goto L_0x0105
            r35 = 0
            goto L_0x0107
        L_0x0105:
            r35 = r82
        L_0x0107:
            r36 = 536870912(0x20000000, float:1.0842022E-19)
            r36 = r0 & r36
            if (r36 == 0) goto L_0x0110
            r36 = 0
            goto L_0x0112
        L_0x0110:
            r36 = r83
        L_0x0112:
            r37 = 1073741824(0x40000000, float:2.0)
            r37 = r0 & r37
            if (r37 == 0) goto L_0x011b
            r37 = 0
            goto L_0x011d
        L_0x011b:
            r37 = r84
        L_0x011d:
            r38 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r38
            if (r0 == 0) goto L_0x0125
            r0 = 0
            goto L_0x0127
        L_0x0125:
            r0 = r85
        L_0x0127:
            r38 = r1 & 1
            if (r38 == 0) goto L_0x012e
            r38 = 0
            goto L_0x0130
        L_0x012e:
            r38 = r86
        L_0x0130:
            r39 = r1 & 2
            if (r39 == 0) goto L_0x0137
            r39 = 0
            goto L_0x0139
        L_0x0137:
            r39 = r87
        L_0x0139:
            r40 = r1 & 4
            if (r40 == 0) goto L_0x0140
            r40 = 0
            goto L_0x0142
        L_0x0140:
            r40 = r88
        L_0x0142:
            r41 = r1 & 8
            if (r41 == 0) goto L_0x0149
            r41 = 0
            goto L_0x014b
        L_0x0149:
            r41 = r89
        L_0x014b:
            r42 = r1 & 16
            if (r42 == 0) goto L_0x0152
            r42 = 0
            goto L_0x0154
        L_0x0152:
            r42 = r90
        L_0x0154:
            r43 = r1 & 32
            if (r43 == 0) goto L_0x015b
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole r43 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole.ROLE_MASTER
            goto L_0x015d
        L_0x015b:
            r43 = r91
        L_0x015d:
            r44 = r1 & 64
            if (r44 == 0) goto L_0x0164
            com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole r44 = com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole.ZIGBEE_NONE
            goto L_0x0166
        L_0x0164:
            r44 = r92
        L_0x0166:
            r13 = r1 & 128(0x80, float:1.794E-43)
            if (r13 == 0) goto L_0x016d
            com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus r13 = com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus.CONNECTED
            goto L_0x016f
        L_0x016d:
            r13 = r93
        L_0x016f:
            r109 = r13
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L_0x0178
            com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType r13 = com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType.EWAN
            goto L_0x017a
        L_0x0178:
            r13 = r94
        L_0x017a:
            r45 = r13
            r13 = r1 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L_0x0182
            r13 = 0
            goto L_0x0184
        L_0x0182:
            r13 = r95
        L_0x0184:
            r46 = r13
            r13 = r1 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x018c
            r13 = 0
            goto L_0x018e
        L_0x018c:
            r13 = r96
        L_0x018e:
            r47 = r13
            r13 = r1 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0196
            r13 = 0
            goto L_0x0198
        L_0x0196:
            r13 = r97
        L_0x0198:
            r48 = r13
            r13 = r1 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto L_0x01a0
            r13 = 0
            goto L_0x01a2
        L_0x01a0:
            r13 = r98
        L_0x01a2:
            r49 = r13
            r13 = r1 & 8192(0x2000, float:1.14794E-41)
            if (r13 == 0) goto L_0x01aa
            r13 = 0
            goto L_0x01ac
        L_0x01aa:
            r13 = r99
        L_0x01ac:
            r50 = r13
            r13 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r13 == 0) goto L_0x01b4
            r13 = 0
            goto L_0x01b6
        L_0x01b4:
            r13 = r100
        L_0x01b6:
            r16 = r1 & r16
            if (r16 == 0) goto L_0x01bd
            r16 = 0
            goto L_0x01bf
        L_0x01bd:
            r16 = r101
        L_0x01bf:
            r18 = r1 & r18
            if (r18 == 0) goto L_0x01c6
            r18 = 0
            goto L_0x01c8
        L_0x01c6:
            r18 = r102
        L_0x01c8:
            r20 = r1 & r20
            if (r20 == 0) goto L_0x01d2
            com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean r20 = new com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean
            r20.<init>()
            goto L_0x01d4
        L_0x01d2:
            r20 = r103
        L_0x01d4:
            r22 = r1 & r22
            if (r22 == 0) goto L_0x01db
            r22 = 0
            goto L_0x01dd
        L_0x01db:
            r22 = r104
        L_0x01dd:
            r24 = r1 & r24
            if (r24 == 0) goto L_0x01e4
            r24 = 0
            goto L_0x01e6
        L_0x01e4:
            r24 = r105
        L_0x01e6:
            r26 = r1 & r26
            if (r26 == 0) goto L_0x01ed
            r26 = 0
            goto L_0x01ef
        L_0x01ed:
            r26 = r106
        L_0x01ef:
            r51 = 2097152(0x200000, float:2.938736E-39)
            r51 = r1 & r51
            if (r51 == 0) goto L_0x01f8
            r51 = 0
            goto L_0x01fa
        L_0x01f8:
            r51 = r107
        L_0x01fa:
            r52 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r52
            if (r1 == 0) goto L_0x0202
            r1 = 0
            goto L_0x0204
        L_0x0202:
            r1 = r108
        L_0x0204:
            r56 = r53
            r57 = r54
            r58 = r55
            r59 = r2
            r60 = r4
            r61 = r5
            r62 = r6
            r63 = r7
            r64 = r8
            r65 = r9
            r66 = r10
            r67 = r11
            r68 = r12
            r69 = r14
            r70 = r15
            r71 = r3
            r72 = r17
            r73 = r19
            r74 = r21
            r75 = r23
            r76 = r25
            r77 = r27
            r78 = r28
            r79 = r29
            r80 = r30
            r81 = r31
            r82 = r32
            r83 = r33
            r84 = r34
            r85 = r35
            r86 = r36
            r87 = r37
            r88 = r0
            r89 = r38
            r90 = r39
            r91 = r40
            r92 = r41
            r93 = r42
            r94 = r43
            r95 = r44
            r96 = r109
            r97 = r45
            r98 = r46
            r99 = r47
            r100 = r48
            r101 = r49
            r102 = r50
            r103 = r13
            r104 = r16
            r105 = r18
            r106 = r20
            r107 = r22
            r108 = r24
            r109 = r26
            r110 = r51
            r111 = r1
            r56.<init>(r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.common.MeshTmpDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean, java.util.List, com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType, boolean, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean, java.util.List, boolean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceDetailBean, com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean, java.lang.Integer, java.lang.Integer, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean, java.util.List, int, int, kotlin.jvm.internal.u):void");
    }

    public final boolean getBackup() {
        return this.backup;
    }

    @Nullable
    public final DeviceComboBean getComboPort() {
        return this.comboPort;
    }

    @NotNull
    public final DeviceDetailBean getDetail() {
        return this.detail;
    }

    @Nullable
    public final String getDeviceColor() {
        return this.deviceColor;
    }

    @Nullable
    public final String getDnsModeState() {
        return this.dnsModeState;
    }

    @Nullable
    public final List<Integer> getEthernetBackhaulPorts() {
        return this.ethernetBackhaulPorts;
    }

    public final boolean getEthernetPortInfoSupport() {
        return this.ethernetPortInfoSupport;
    }

    @Nullable
    public final Integer getFixedWanPort() {
        return this.fixedWanPort;
    }

    @NotNull
    public final EnumGroupStatus getGroupStatus() {
        return this.groupStatus;
    }

    @Nullable
    public final String getImei() {
        return this.imei;
    }

    @NotNull
    public final EnumInetConnectionType getInetConnectionType() {
        return this.inetConnectionType;
    }

    @Nullable
    public final ProviderExtraBean getIspExtra() {
        return this.ispExtra;
    }

    public final boolean getOversizeFirmware() {
        return this.oversizeFirmware;
    }

    public final boolean getOwnerTransferSupport() {
        return this.ownerTransferSupport;
    }

    public final boolean getPlcSupport() {
        return this.plcSupport;
    }

    @Nullable
    public final Integer getPortCount() {
        return this.portCount;
    }

    @NotNull
    public final EnumDeviceRole getRole() {
        return this.role;
    }

    @Nullable
    public final Integer getRxRate() {
        return this.rxRate;
    }

    @Nullable
    public final String getSecondParentDeviceId() {
        return this.secondParentDeviceId;
    }

    @Nullable
    public final Boolean getSpeedDiagnose() {
        return this.speedDiagnose;
    }

    public final boolean getSpeedSupport() {
        return this.speedSupport;
    }

    @Nullable
    public final DeviceTopologyBean getTopology() {
        return this.topology;
    }

    @Nullable
    public final Integer getTxRate() {
        return this.txRate;
    }

    @Nullable
    public final List<EnumNetworkWarningMsg> getWarningMsgList() {
        return this.warningMsgList;
    }

    public final boolean getWired() {
        return this.wired;
    }

    @NotNull
    public final EnumZigbeeRole getZigbeeRole() {
        return this.zigbeeRole;
    }

    public boolean isGroupConnected() {
        return this.groupStatus == EnumGroupStatus.CONNECTED;
    }

    public boolean isInetAvailable() {
        return EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE == getInetStatus() || EnumDeviceInternetErrorType.INTERNET_WELL == getInetErrorMsg();
    }

    public boolean isInetBackupOnline() {
        return EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE == getInetErrorMsg() || EnumDeviceInternetErrorType.MOBILE_5G_BACKUP_ONLINE == getInetErrorMsg();
    }

    public boolean isInetLoop() {
        return getInetErrorMsg() == EnumDeviceInternetErrorType.LOOP;
    }

    public boolean isInetReBackupOnline() {
        return EnumDeviceInternetErrorType.RE_LTE_BACKUP_ONLINE == getInetErrorMsg() || EnumDeviceInternetErrorType.RE_NR_BACKUP_ONLINE == getInetErrorMsg();
    }

    public boolean isInetWeak() {
        return getInetErrorMsg() == EnumDeviceInternetErrorType.LOW_CONNECTION || getInetErrorMsg() == EnumDeviceInternetErrorType.INTERNET_WEAK;
    }

    public boolean isInetWell() {
        return getInetErrorMsg() == EnumDeviceInternetErrorType.INTERNET_WELL;
    }

    public boolean isMaster() {
        return this.role == EnumDeviceRole.ROLE_MASTER;
    }

    public boolean isNetworkStateCpeError() {
        return EnumDeviceInternetErrorType.SIM_PIN_LOCK == getInetErrorMsg() || EnumDeviceInternetErrorType.SIM_PUK_LOCK == getInetErrorMsg() || EnumDeviceInternetErrorType.SIM_UNPLUGGED == getInetErrorMsg() || EnumDeviceInternetErrorType.SIM_BLOCKED == getInetErrorMsg() || EnumDeviceInternetErrorType.SIM_NO_SERVICE == getInetErrorMsg() || EnumDeviceInternetErrorType.CPE_DATA_DISABLE == getInetErrorMsg();
    }

    public final boolean isWanIPErrorWithISP() {
        List<EnumNetworkWarningMsg> list = this.warningMsgList;
        if (list != null) {
            return list.contains(EnumNetworkWarningMsg.INDIAN_CPE_LOCKING);
        }
        return false;
    }

    public final boolean isZigbeeMaster() {
        return EnumZigbeeRole.ZIGBEE_MASTER == this.zigbeeRole;
    }
}

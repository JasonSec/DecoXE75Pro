package com.tplink.apps.network.manager.model;

import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B-\b\u0007\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bG\u0010HJ(\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0002J\u0006\u0010\b\u001a\u00020\u0003J\u0006\u0010\t\u001a\u00020\u0003J\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003J\b\u0010\f\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\r\u001a\u00020\u0003J\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0011\u001a\u00020\u0003J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\u0003J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u0003J\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\u001fJ\u0006\u0010\"\u001a\u00020\u001bJ\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010$\u001a\u00020\u001bJ\u0006\u0010%\u001a\u00020\u001bJ\u0006\u0010&\u001a\u00020\u001bJ\u0006\u0010'\u001a\u00020\u001bJ\u0010\u0010)\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u0003J\u0012\u0010+\u001a\u0004\u0018\u00010*2\b\u0010(\u001a\u0004\u0018\u00010\u0003J\u0006\u0010,\u001a\u00020\u001bJ\u0010\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0000J\u0011\u00101\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u0000H\u0002R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010A\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lcom/tplink/apps/network/manager/model/GenericDevice;", "Ljava/io/Serializable;", "", "", "tmpValue", "cloudValue", "defaultValue", "getSuitableValue", "getDeviceId", "getDeviceIdMd5", "getMasterDeviceId", "getMasterDeviceIdMD5", "getDeviceType", "getDeviceModel", "getDeviceIp", "getDeviceMac", "getDeviceNickname", "getDeviceParentId", "getHwId", "getOemId", "getHardwareVersion", "getFirmwareVersion", "getGroupId", "getGroupKey", "getGroupName", "getGroupIdMD5", "getAppServerUrl", "", "isSameRegion", "isOwner", "getDeviceLocalIp", "", "getDeviceLocalPort", "getDeviceLocalBannerType", "isFeatureInfoEmpty", "isMasterDevice", "isAgentDevice", "hasTdpData", "hasTmpData", "hasCloudData", "componentId", "isTargetComponentSupport", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "getTargetComponent", "isComponentEmpty", "that", "Lkotlin/d1;", "merge", "other", "compareTo", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "tdpDevice", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "getTdpDevice", "()Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "setTdpDevice", "(Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;)V", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "tmpDevice", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "getTmpDevice", "()Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "setTmpDevice", "(Lcom/tplink/apps/network/manager/model/TmpGenericDevice;)V", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "cloudDevice", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "getCloudDevice", "()Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "setCloudDevice", "(Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;)V", "<init>", "(Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;Lcom/tplink/apps/network/manager/model/TmpGenericDevice;Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public final class GenericDevice implements Serializable, Comparable<GenericDevice> {
    @Nullable
    private TCGenericDevice cloudDevice;
    @Nullable
    private TDPGenericDevice tdpDevice;
    @Nullable
    private TmpGenericDevice tmpDevice;

    @JvmOverloads
    public GenericDevice() {
        this((TDPGenericDevice) null, (TmpGenericDevice) null, (TCGenericDevice) null, 7, (u) null);
    }

    @JvmOverloads
    public GenericDevice(@Nullable TDPGenericDevice tDPGenericDevice) {
        this(tDPGenericDevice, (TmpGenericDevice) null, (TCGenericDevice) null, 6, (u) null);
    }

    @JvmOverloads
    public GenericDevice(@Nullable TDPGenericDevice tDPGenericDevice, @Nullable TmpGenericDevice tmpGenericDevice) {
        this(tDPGenericDevice, tmpGenericDevice, (TCGenericDevice) null, 4, (u) null);
    }

    @JvmOverloads
    public GenericDevice(@Nullable TDPGenericDevice tDPGenericDevice, @Nullable TmpGenericDevice tmpGenericDevice, @Nullable TCGenericDevice tCGenericDevice) {
        this.tdpDevice = tDPGenericDevice;
        this.tmpDevice = tmpGenericDevice;
        this.cloudDevice = tCGenericDevice;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GenericDevice(TDPGenericDevice tDPGenericDevice, TmpGenericDevice tmpGenericDevice, TCGenericDevice tCGenericDevice, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : tDPGenericDevice, (i10 & 2) != 0 ? null : tmpGenericDevice, (i10 & 4) != 0 ? null : tCGenericDevice);
    }

    private final String getSuitableValue(String str, String str2, String str3) {
        boolean z10 = false;
        if (!(str == null || str.length() == 0)) {
            return str;
        }
        if (str2 == null || str2.length() == 0) {
            z10 = true;
        }
        return !z10 ? str2 : str3;
    }

    public int compareTo(@NotNull GenericDevice genericDevice) {
        f0.p(genericDevice, "other");
        if (isMasterDevice() != genericDevice.isMasterDevice()) {
            return isMasterDevice() ? -1 : 1;
        }
        String deviceNickname = getDeviceNickname();
        String deviceNickname2 = genericDevice.getDeviceNickname();
        if (deviceNickname == null && deviceNickname2 == null) {
            return 0;
        }
        if (deviceNickname2 == null) {
            return 1;
        }
        if (deviceNickname != null) {
            return u.r1(deviceNickname, deviceNickname2, true);
        }
        return -1;
    }

    @Nullable
    public final String getAppServerUrl() {
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            return tCGenericDevice.getAppServerUrl();
        }
        return null;
    }

    @Nullable
    public final TCGenericDevice getCloudDevice() {
        return this.cloudDevice;
    }

    @NotNull
    public final String getDeviceId() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String str = null;
        String deviceId = tmpGenericDevice != null ? tmpGenericDevice.getDeviceId() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            str = tCGenericDevice.getDeviceId();
        }
        String suitableValue = getSuitableValue(deviceId, str, "");
        f0.m(suitableValue);
        return suitableValue;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x005d, code lost:
        if ((r0.length() > 0) == true) goto L_0x0061;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004a  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getDeviceIdMd5() {
        /*
            r3 = this;
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r3.tdpDevice
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0019
            java.lang.String r0 = r0.getDeviceId()
            if (r0 == 0) goto L_0x0019
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0014
            r0 = r1
            goto L_0x0015
        L_0x0014:
            r0 = r2
        L_0x0015:
            if (r0 != r1) goto L_0x0019
            r0 = r1
            goto L_0x001a
        L_0x0019:
            r0 = r2
        L_0x001a:
            if (r0 == 0) goto L_0x0026
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r3.tdpDevice
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getDeviceId()
            goto L_0x006f
        L_0x0026:
            com.tplink.apps.network.manager.model.TmpGenericDevice r0 = r3.tmpDevice
            if (r0 == 0) goto L_0x003d
            java.lang.String r0 = r0.getDeviceId()
            if (r0 == 0) goto L_0x003d
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0038
            r0 = r1
            goto L_0x0039
        L_0x0038:
            r0 = r2
        L_0x0039:
            if (r0 != r1) goto L_0x003d
            r0 = r1
            goto L_0x003e
        L_0x003d:
            r0 = r2
        L_0x003e:
            if (r0 == 0) goto L_0x004a
            com.tplink.apps.network.manager.model.TmpGenericDevice r0 = r3.tmpDevice
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getDeviceIdMd5()
            goto L_0x006f
        L_0x004a:
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r3.cloudDevice
            if (r0 == 0) goto L_0x0060
            java.lang.String r0 = r0.getDeviceId()
            if (r0 == 0) goto L_0x0060
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x005c
            r0 = r1
            goto L_0x005d
        L_0x005c:
            r0 = r2
        L_0x005d:
            if (r0 != r1) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r1 = r2
        L_0x0061:
            if (r1 == 0) goto L_0x006d
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r3.cloudDevice
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getDeviceIdMd5()
            goto L_0x006f
        L_0x006d:
            java.lang.String r0 = ""
        L_0x006f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericDevice.getDeviceIdMd5():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r3.tmpDevice;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getDeviceIp() {
        /*
            r3 = this;
            boolean r0 = r3.hasTmpData()
            r1 = 0
            if (r0 == 0) goto L_0x0010
            com.tplink.apps.network.manager.model.TmpGenericDevice r0 = r3.tmpDevice
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.getDeviceIp()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r2 = r3.tdpDevice
            if (r2 == 0) goto L_0x0019
            java.lang.String r1 = r2.getIp()
        L_0x0019:
            java.lang.String r2 = ""
            java.lang.String r0 = r3.getSuitableValue(r0, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericDevice.getDeviceIp():java.lang.String");
    }

    public final int getDeviceLocalBannerType() {
        TDPGenericDevice tDPGenericDevice = this.tdpDevice;
        if (tDPGenericDevice != null) {
            return tDPGenericDevice.getSsh2BannerType();
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getIp();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getDeviceLocalIp() {
        /*
            r1 = this;
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r1.tdpDevice
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getIp()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericDevice.getDeviceLocalIp():java.lang.String");
    }

    public final int getDeviceLocalPort() {
        TDPGenericDevice tDPGenericDevice = this.tdpDevice;
        if (tDPGenericDevice != null) {
            return tDPGenericDevice.getLocalAccessPort();
        }
        return 22;
    }

    @Nullable
    public final String getDeviceMac() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String str = null;
        String deviceMac = tmpGenericDevice != null ? tmpGenericDevice.getDeviceMac() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        String suitableValue = getSuitableValue(deviceMac, tCGenericDevice != null ? tCGenericDevice.getDeviceMac() : null, "");
        if (!(suitableValue == null || suitableValue.length() == 0)) {
            return suitableValue;
        }
        TDPGenericDevice tDPGenericDevice = this.tdpDevice;
        if (tDPGenericDevice != null) {
            str = tDPGenericDevice.getMac();
        }
        if (str == null) {
            return suitableValue;
        }
        TDPGenericDevice tDPGenericDevice2 = this.tdpDevice;
        f0.m(tDPGenericDevice2);
        return new Regex(":").replace((CharSequence) tDPGenericDevice2.getMac(), "-");
    }

    @NotNull
    public final String getDeviceModel() {
        String str;
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String str2 = null;
        String deviceModel = tmpGenericDevice != null ? tmpGenericDevice.getDeviceModel() : null;
        TDPGenericDevice tDPGenericDevice = this.tdpDevice;
        if (tDPGenericDevice != null) {
            str2 = tDPGenericDevice.getDeviceModel();
        }
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice == null || (str = tCGenericDevice.getDeviceModel()) == null) {
            str = "";
        }
        String suitableValue = getSuitableValue(deviceModel, str2, str);
        return suitableValue == null ? "" : suitableValue;
    }

    @Nullable
    public final String getDeviceNickname() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String deviceNickName = tmpGenericDevice != null ? tmpGenericDevice.getDeviceNickName() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        return getSuitableValue(deviceNickName, tCGenericDevice != null ? tCGenericDevice.getDisplayName() : null, (String) null);
    }

    @NotNull
    public final String getDeviceParentId() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String suitableValue = getSuitableValue(tmpGenericDevice != null ? tmpGenericDevice.parentDeviceId : null, (String) null, (String) null);
        return suitableValue == null ? "" : suitableValue;
    }

    @Nullable
    public final String getDeviceType() {
        String str;
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String str2 = null;
        String deviceType = tmpGenericDevice != null ? tmpGenericDevice.getDeviceType() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            str2 = tCGenericDevice.getDeviceType();
        }
        TDPGenericDevice tDPGenericDevice = this.tdpDevice;
        if (tDPGenericDevice == null || (str = tDPGenericDevice.getDeviceType()) == null) {
            str = "";
        }
        return getSuitableValue(deviceType, str2, str);
    }

    @Nullable
    public final String getFirmwareVersion() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String str = null;
        String deviceSoftwareVer = tmpGenericDevice != null ? tmpGenericDevice.getDeviceSoftwareVer() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            str = tCGenericDevice.getFwVer();
        }
        return getSuitableValue(deviceSoftwareVer, str, "");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getGroupId();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getGroupId() {
        /*
            r1 = this;
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r1.cloudDevice
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getGroupId()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericDevice.getGroupId():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.getGroupId();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getGroupIdMD5() {
        /*
            r3 = this;
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r3.tdpDevice
            r1 = 0
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto L_0x0010
            int r0 = r0.length()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            r2 = 1
            if (r0 <= r2) goto L_0x001e
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r3.tdpDevice
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getGroupId()
            goto L_0x0046
        L_0x001e:
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r3.cloudDevice
            if (r0 == 0) goto L_0x0034
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto L_0x0034
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0030
            r0 = r2
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            if (r0 != r2) goto L_0x0034
            r1 = r2
        L_0x0034:
            if (r1 == 0) goto L_0x0044
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r3.cloudDevice
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getGroupId()
            java.lang.String r0 = xd.a.r(r0)
            goto L_0x0046
        L_0x0044:
            java.lang.String r0 = ""
        L_0x0046:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericDevice.getGroupIdMD5():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getGroupKey();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getGroupKey() {
        /*
            r1 = this;
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r1.cloudDevice
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getGroupKey()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericDevice.getGroupKey():java.lang.String");
    }

    @Nullable
    public final String getGroupName() {
        TDPGenericDevice tDPGenericDevice = this.tdpDevice;
        String str = null;
        String groupName = tDPGenericDevice != null ? tDPGenericDevice.getGroupName() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            str = tCGenericDevice.getGroupName();
        }
        return getSuitableValue(groupName, str, "");
    }

    @Nullable
    public final String getHardwareVersion() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String str = null;
        String deviceHardwareVer = tmpGenericDevice != null ? tmpGenericDevice.getDeviceHardwareVer() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            str = tCGenericDevice.getDeviceHwVer();
        }
        return getSuitableValue(deviceHardwareVer, str, "");
    }

    @Nullable
    public final String getHwId() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String deviceHwId = tmpGenericDevice != null ? tmpGenericDevice.getDeviceHwId() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        return getSuitableValue(deviceHwId, tCGenericDevice != null ? tCGenericDevice.getHwId() : null, (String) null);
    }

    @Nullable
    public final String getMasterDeviceId() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String str = null;
        String str2 = tmpGenericDevice != null ? tmpGenericDevice.masterDeviceId : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            str = tCGenericDevice.getMasterDeviceId();
        }
        return getSuitableValue(str2, str, "");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x005d, code lost:
        if ((r0.length() > 0) == true) goto L_0x0061;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004a  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getMasterDeviceIdMD5() {
        /*
            r3 = this;
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r3.tdpDevice
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0019
            java.lang.String r0 = r0.getMasterDeviceIdMd5()
            if (r0 == 0) goto L_0x0019
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0014
            r0 = r1
            goto L_0x0015
        L_0x0014:
            r0 = r2
        L_0x0015:
            if (r0 != r1) goto L_0x0019
            r0 = r1
            goto L_0x001a
        L_0x0019:
            r0 = r2
        L_0x001a:
            if (r0 == 0) goto L_0x0026
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r3.tdpDevice
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getMasterDeviceIdMd5()
            goto L_0x006f
        L_0x0026:
            com.tplink.apps.network.manager.model.TmpGenericDevice r0 = r3.tmpDevice
            if (r0 == 0) goto L_0x003b
            java.lang.String r0 = r0.masterDeviceId
            if (r0 == 0) goto L_0x003b
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0036
            r0 = r1
            goto L_0x0037
        L_0x0036:
            r0 = r2
        L_0x0037:
            if (r0 != r1) goto L_0x003b
            r0 = r1
            goto L_0x003c
        L_0x003b:
            r0 = r2
        L_0x003c:
            if (r0 == 0) goto L_0x004a
            com.tplink.apps.network.manager.model.TmpGenericDevice r0 = r3.tmpDevice
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.masterDeviceId
        L_0x0045:
            java.lang.String r0 = xd.a.r(r0)
            goto L_0x006f
        L_0x004a:
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r3.cloudDevice
            if (r0 == 0) goto L_0x0060
            java.lang.String r0 = r0.getMasterDeviceId()
            if (r0 == 0) goto L_0x0060
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x005c
            r0 = r1
            goto L_0x005d
        L_0x005c:
            r0 = r2
        L_0x005d:
            if (r0 != r1) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r1 = r2
        L_0x0061:
            if (r1 == 0) goto L_0x006d
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r3.cloudDevice
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getMasterDeviceId()
            goto L_0x0045
        L_0x006d:
            java.lang.String r0 = ""
        L_0x006f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericDevice.getMasterDeviceIdMD5():java.lang.String");
    }

    @Nullable
    public final String getOemId() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        String deviceOemId = tmpGenericDevice != null ? tmpGenericDevice.getDeviceOemId() : null;
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        return getSuitableValue(deviceOemId, tCGenericDevice != null ? tCGenericDevice.getOemId() : null, (String) null);
    }

    @Nullable
    public final NegotiationComponent getTargetComponent(@Nullable String str) {
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            return tCGenericDevice.getTargetComponent(str);
        }
        return null;
    }

    @Nullable
    public final TDPGenericDevice getTdpDevice() {
        return this.tdpDevice;
    }

    @Nullable
    public final TmpGenericDevice getTmpDevice() {
        return this.tmpDevice;
    }

    public final boolean hasCloudData() {
        return this.cloudDevice != null;
    }

    public final boolean hasTdpData() {
        return this.tdpDevice != null;
    }

    public final boolean hasTmpData() {
        return this.tmpDevice != null;
    }

    public final boolean isAgentDevice() {
        TmpGenericDevice tmpGenericDevice = this.tmpDevice;
        if (tmpGenericDevice != null) {
            return tmpGenericDevice.isAgent();
        }
        return false;
    }

    public final boolean isComponentEmpty() {
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            f0.m(tCGenericDevice);
            return tCGenericDevice.isComponentEmpty();
        }
    }

    public final boolean isFeatureInfoEmpty() {
        if (this.tdpDevice != null) {
            return false;
        }
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        return tCGenericDevice != null && tCGenericDevice.isFeatureInfoEmpty();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
        if ((r0.length() > 0) == true) goto L_0x002f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isMasterDevice() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.model.TmpGenericDevice r0 = r3.tmpDevice
            r1 = 0
            if (r0 == 0) goto L_0x000c
            if (r0 == 0) goto L_0x003e
            boolean r1 = r0.isMaster()
            goto L_0x003e
        L_0x000c:
            com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r0 = r3.cloudDevice
            if (r0 == 0) goto L_0x0017
            if (r0 == 0) goto L_0x003e
            boolean r1 = r0.isMaster()
            goto L_0x003e
        L_0x0017:
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r3.tdpDevice
            if (r0 == 0) goto L_0x002e
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto L_0x002e
            int r0 = r0.length()
            r2 = 1
            if (r0 <= 0) goto L_0x002a
            r0 = r2
            goto L_0x002b
        L_0x002a:
            r0 = r1
        L_0x002b:
            if (r0 != r2) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r2 = r1
        L_0x002f:
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r3.tdpDevice
            if (r2 == 0) goto L_0x003b
            kotlin.jvm.internal.f0.m(r0)
        L_0x0036:
            boolean r1 = r0.isMaster()
            goto L_0x003e
        L_0x003b:
            if (r0 == 0) goto L_0x003e
            goto L_0x0036
        L_0x003e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericDevice.isMasterDevice():boolean");
    }

    public final boolean isOwner() {
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            return tCGenericDevice.isOwner();
        }
        return true;
    }

    public final boolean isSameRegion() {
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            return tCGenericDevice.isSameRegion();
        }
        return false;
    }

    public final boolean isTargetComponentSupport(@Nullable String str) {
        TCGenericDevice tCGenericDevice = this.cloudDevice;
        if (tCGenericDevice != null) {
            return tCGenericDevice.isTargetComponentSupport(str);
        }
        return false;
    }

    public final void merge(@Nullable GenericDevice genericDevice) {
        if (this.tmpDevice == null) {
            if ((genericDevice != null ? genericDevice.tmpDevice : null) != null) {
                this.tmpDevice = genericDevice.tmpDevice;
            }
        }
    }

    public final void setCloudDevice(@Nullable TCGenericDevice tCGenericDevice) {
        this.cloudDevice = tCGenericDevice;
    }

    public final void setTdpDevice(@Nullable TDPGenericDevice tDPGenericDevice) {
        this.tdpDevice = tDPGenericDevice;
    }

    public final void setTmpDevice(@Nullable TmpGenericDevice tmpGenericDevice) {
        this.tmpDevice = tmpGenericDevice;
    }
}

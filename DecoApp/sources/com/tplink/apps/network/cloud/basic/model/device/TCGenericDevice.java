package com.tplink.apps.network.cloud.basic.model.device;

import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.tpm5.component.quicksetup.view.common.c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010*\u001a\u00020)\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b+\u0010,J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\u000e\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u0002J\u0006\u0010\u0010\u001a\u00020\u0002J\u0006\u0010\u0011\u001a\u00020\u000bJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012J\u0010\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0016\u001a\u00020\u000bJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceBean;", "", "getDeviceNickname", "getDeviceIdMd5", "getDisplayName", "nickname", "Lkotlin/d1;", "setDisplayName", "device", "mergeFromDevice", "", "isFeatureInfoEmpty", "getGroupId", "getGroupKey", "getGroupName", "getMasterDeviceId", "isMaster", "", "getSlaveDeviceList", "componentId", "isTargetComponentSupport", "isComponentEmpty", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "getTargetComponent", "Lcom/tplink/apps/network/cloud/basic/model/device/a;", "featureInfo", "Lcom/tplink/apps/network/cloud/basic/model/device/a;", "getFeatureInfo", "()Lcom/tplink/apps/network/cloud/basic/model/device/a;", "setFeatureInfo", "(Lcom/tplink/apps/network/cloud/basic/model/device/a;)V", "Lcom/tplink/apps/network/cloud/basic/model/device/b;", "extraInfo", "Lcom/tplink/apps/network/cloud/basic/model/device/b;", "getExtraInfo", "()Lcom/tplink/apps/network/cloud/basic/model/device/b;", "setExtraInfo", "(Lcom/tplink/apps/network/cloud/basic/model/device/b;)V", "displayNickname", "Ljava/lang/String;", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "deviceInfo", "<init>", "(Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;Lcom/tplink/apps/network/cloud/basic/model/device/a;Lcom/tplink/apps/network/cloud/basic/model/device/b;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class TCGenericDevice extends TCDeviceBean {
    @Nullable
    private String displayNickname;
    @Nullable
    private b extraInfo;
    @Nullable
    private a featureInfo;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCGenericDevice(@NotNull DeviceInfoResult deviceInfoResult) {
        this(deviceInfoResult, (a) null, (b) null, 6, (u) null);
        f0.p(deviceInfoResult, "deviceInfo");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCGenericDevice(@NotNull DeviceInfoResult deviceInfoResult, @Nullable a aVar) {
        this(deviceInfoResult, aVar, (b) null, 4, (u) null);
        f0.p(deviceInfoResult, "deviceInfo");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCGenericDevice(@NotNull DeviceInfoResult deviceInfoResult, @Nullable a aVar, @Nullable b bVar) {
        super(deviceInfoResult);
        f0.p(deviceInfoResult, "deviceInfo");
        this.featureInfo = aVar;
        this.extraInfo = bVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TCGenericDevice(DeviceInfoResult deviceInfoResult, a aVar, b bVar, int i10, u uVar) {
        this(deviceInfoResult, (i10 & 2) != 0 ? null : aVar, (i10 & 4) != 0 ? null : bVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getDeviceIdMd5();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getDeviceIdMd5() {
        /*
            r1 = this;
            com.tplink.apps.network.cloud.basic.model.device.b r0 = r1.extraInfo
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getDeviceIdMd5()
            if (r0 != 0) goto L_0x000e
        L_0x000a:
            java.lang.String r0 = super.getDeviceIdMd5()
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice.getDeviceIdMd5():java.lang.String");
    }

    @Nullable
    public String getDeviceNickname() {
        a aVar = this.featureInfo;
        String deviceNickname = aVar != null ? aVar.getDeviceNickname() : null;
        return deviceNickname == null || deviceNickname.length() == 0 ? super.getDeviceNickname() : deviceNickname;
    }

    @Nullable
    public final String getDisplayName() {
        String str = this.displayNickname;
        return str == null ? getDeviceNickname() : str;
    }

    @Nullable
    public final b getExtraInfo() {
        return this.extraInfo;
    }

    @Nullable
    public final a getFeatureInfo() {
        return this.featureInfo;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getGroupId();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getGroupId() {
        /*
            r1 = this;
            com.tplink.apps.network.cloud.basic.model.device.a r0 = r1.featureInfo
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getGroupId()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice.getGroupId():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getGroupKey();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getGroupKey() {
        /*
            r1 = this;
            com.tplink.apps.network.cloud.basic.model.device.a r0 = r1.featureInfo
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getGroupKey()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice.getGroupKey():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getGroupName();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getGroupName() {
        /*
            r1 = this;
            com.tplink.apps.network.cloud.basic.model.device.a r0 = r1.featureInfo
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getGroupName()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice.getGroupName():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getMasterDeviceId();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getMasterDeviceId() {
        /*
            r1 = this;
            com.tplink.apps.network.cloud.basic.model.device.a r0 = r1.featureInfo
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getMasterDeviceId()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice.getMasterDeviceId():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getSlaveDeviceList();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice> getSlaveDeviceList() {
        /*
            r1 = this;
            com.tplink.apps.network.cloud.basic.model.device.a r0 = r1.featureInfo
            if (r0 == 0) goto L_0x000a
            java.util.List r0 = r0.getSlaveDeviceList()
            if (r0 != 0) goto L_0x000f
        L_0x000a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x000f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice.getSlaveDeviceList():java.util.List");
    }

    @Nullable
    public final NegotiationComponent getTargetComponent(@Nullable String str) {
        Map<String, NegotiationComponent> map;
        if (str == null) {
            return null;
        }
        if (isOwner()) {
            a aVar = this.featureInfo;
            if (aVar == null || (map = aVar.getOwnerComponents()) == null) {
                return null;
            }
        } else {
            a aVar2 = this.featureInfo;
            if (aVar2 == null || (map = aVar2.getUserComponents()) == null) {
                return null;
            }
        }
        return map.get(str);
    }

    public final boolean isComponentEmpty() {
        Map<String, NegotiationComponent> map;
        if (isOwner()) {
            a aVar = this.featureInfo;
            if (aVar == null || (map = aVar.getOwnerComponents()) == null) {
                return true;
            }
        } else {
            a aVar2 = this.featureInfo;
            if (aVar2 == null || (map = aVar2.getUserComponents()) == null) {
                return true;
            }
        }
        return map.isEmpty();
    }

    public final boolean isFeatureInfoEmpty() {
        a aVar = this.featureInfo;
        if (aVar != null) {
            return aVar.isFeatureInfoEmpty();
        }
        return true;
    }

    public final boolean isMaster() {
        a aVar = this.featureInfo;
        if (aVar != null) {
            return aVar.isMasterDevice();
        }
        return false;
    }

    public final boolean isTargetComponentSupport(@Nullable String str) {
        Map<String, NegotiationComponent> map;
        a aVar;
        a aVar2;
        if (str != null) {
            Boolean bool = null;
            if (!isOwner() ? !((aVar = this.featureInfo) == null || (map = aVar.getUserComponents()) == null) : !((aVar2 = this.featureInfo) == null || (map = aVar2.getOwnerComponents()) == null)) {
                bool = Boolean.valueOf(map.containsKey(str));
            }
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }

    public final void mergeFromDevice(@NotNull TCGenericDevice tCGenericDevice) {
        a aVar;
        f0.p(tCGenericDevice, c.N);
        setDeviceId(tCGenericDevice.getDeviceId());
        setDeviceModel(tCGenericDevice.getDeviceModel());
        setDeviceMac(tCGenericDevice.getDeviceMac());
        if (tCGenericDevice.getAlias() != null) {
            setAlias(tCGenericDevice.getAlias());
        }
        String str = tCGenericDevice.displayNickname;
        if (str != null) {
            this.displayNickname = str;
        }
        a aVar2 = this.featureInfo;
        if ((aVar2 != null ? aVar2.getGroupId() : null) == null && (aVar = tCGenericDevice.featureInfo) != null) {
            this.featureInfo = aVar;
        }
    }

    public final void setDisplayName(@Nullable String str) {
        this.displayNickname = str;
    }

    public final void setExtraInfo(@Nullable b bVar) {
        this.extraInfo = bVar;
    }

    public final void setFeatureInfo(@Nullable a aVar) {
        this.featureInfo = aVar;
    }
}

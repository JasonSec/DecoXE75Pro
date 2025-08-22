package com.tplink.apps.network.cloud.basic.model.device.mesh;

import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.model.device.a;
import com.tplink.apps.network.cloud.basic.model.device.b;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureComponentBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureDataBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReDataBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReExtraInfoBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureTMPDataBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.NegotiationComponentBean;
import com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010e\u001a\u00020\u0005\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bf\u0010gJ.\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002J*\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0002J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010 \u001a\u00020\u0016H\u0016J\u0010\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007H\u0016J\u0016\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\"H\u0016J\u0016\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\"H\u0016J\u0006\u0010%\u001a\u00020\u0016J\u0006\u0010&\u001a\u00020\u0016J\u0006\u0010'\u001a\u00020\u0005R\u0016\u0010(\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010+R0\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R0\u00105\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u001e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b8\u00109R*\u0010:\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b:\u0010+\u0012\u0004\b?\u0010@\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010A\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u0010+\u001a\u0004\bB\u0010<\"\u0004\bC\u0010>R*\u0010D\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bD\u0010+\u0012\u0004\bG\u0010@\u001a\u0004\bE\u0010<\"\u0004\bF\u0010>R*\u0010H\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bH\u0010+\u0012\u0004\bK\u0010@\u001a\u0004\bI\u0010<\"\u0004\bJ\u0010>R$\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010Y\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bY\u0010+\u001a\u0004\bZ\u0010<\"\u0004\b[\u0010>R$\u0010\\\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\\\u0010+\u001a\u0004\b]\u0010<\"\u0004\b^\u0010>R\"\u0010_\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010d¨\u0006h"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/mesh/TCMeshDeviceFeatureInfoBean;", "Lcom/tplink/apps/network/cloud/basic/model/device/a;", "Ljava/io/Serializable;", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "ownerDevice", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureBean;", "ownerDeviceFeature", "", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureReDataBean;", "reList", "extractSlaveDeviceData", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "componentMap", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/NegotiationComponentBean;", "componentList", "Lkotlin/d1;", "extractComponentData", "reverseComponentBeanData", "device", "reverseDeviceFeatureReDataBean", "", "isFeatureInfoEmpty", "isGatewaySupport", "", "getVersion", "getGroupId", "getGroupName", "getGroupKey", "getDeviceNickname", "getMasterDeviceId", "isMasterDevice", "getSlaveDeviceList", "", "getOwnerComponents", "getUserComponents", "isZigbeeMaster", "isTopologyLimit", "getDeviceFeature", "version", "I", "groupId", "Ljava/lang/String;", "groupName", "groupKey", "masterDeviceId", "ownerComponentMap", "Ljava/util/Map;", "getOwnerComponentMap", "()Ljava/util/Map;", "setOwnerComponentMap", "(Ljava/util/Map;)V", "userComponentMap", "getUserComponentMap", "setUserComponentMap", "slaveDeviceList", "Ljava/util/List;", "role", "getRole", "()Ljava/lang/String;", "setRole", "(Ljava/lang/String;)V", "getRole$annotations", "()V", "location", "getLocation", "setLocation", "operationMode", "getOperationMode", "setOperationMode", "getOperationMode$annotations", "zigbeeRole", "getZigbeeRole", "setZigbeeRole", "getZigbeeRole$annotations", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;", "extraISP", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;", "getExtraISP", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;", "setExtraISP", "(Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;)V", "topologyLimit", "Ljava/lang/Boolean;", "getTopologyLimit", "()Ljava/lang/Boolean;", "setTopologyLimit", "(Ljava/lang/Boolean;)V", "deviceColor", "getDeviceColor", "setDeviceColor", "groupInfo", "getGroupInfo", "setGroupInfo", "gatewaySupport", "Z", "getGatewaySupport", "()Z", "setGatewaySupport", "(Z)V", "deviceFeature", "<init>", "(Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureBean;Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class TCMeshDeviceFeatureInfoBean implements a, Serializable {
    @Nullable
    private String deviceColor;
    @Nullable
    private ProviderExtraBean extraISP;
    private boolean gatewaySupport = true;
    @Nullable
    @JvmField
    public String groupId;
    @Nullable
    private String groupInfo;
    @Nullable
    @JvmField
    public String groupKey;
    @Nullable
    @JvmField
    public String groupName;
    @Nullable
    private String location;
    @Nullable
    @JvmField
    public String masterDeviceId;
    @Nullable
    private String operationMode;
    @Nullable
    private Map<String, NegotiationComponent> ownerComponentMap;
    @Nullable
    private String role;
    @Nullable
    @JvmField
    public List<TCGenericDevice> slaveDeviceList;
    @Nullable
    private Boolean topologyLimit;
    @Nullable
    private Map<String, NegotiationComponent> userComponentMap;
    @JvmField
    public int version;
    @Nullable
    private String zigbeeRole = "none";

    public TCMeshDeviceFeatureInfoBean(@NotNull DeviceFeatureBean deviceFeatureBean, @NotNull TCGenericDevice tCGenericDevice) {
        String str;
        f0.p(deviceFeatureBean, "deviceFeature");
        f0.p(tCGenericDevice, "ownerDevice");
        this.version = deviceFeatureBean.getVersion();
        DeviceFeatureDataBean data = deviceFeatureBean.getData();
        DeviceFeatureComponentBean deviceFeatureComponentBean = null;
        this.groupId = data != null ? data.getGroupId() : null;
        DeviceFeatureDataBean data2 = deviceFeatureBean.getData();
        this.groupKey = data2 != null ? data2.getGroupKey() : null;
        DeviceFeatureDataBean data3 = deviceFeatureBean.getData();
        this.groupName = data3 != null ? data3.getGroupName() : null;
        DeviceFeatureDataBean data4 = deviceFeatureBean.getData();
        this.groupInfo = data4 != null ? data4.getGroupInfo() : null;
        DeviceFeatureDataBean data5 = deviceFeatureBean.getData();
        this.location = data5 != null ? data5.getLocation() : null;
        DeviceFeatureDataBean data6 = deviceFeatureBean.getData();
        this.masterDeviceId = data6 != null ? data6.getMasterDeviceId() : null;
        DeviceFeatureDataBean data7 = deviceFeatureBean.getData();
        this.role = data7 != null ? data7.getRole() : null;
        DeviceFeatureDataBean data8 = deviceFeatureBean.getData();
        this.zigbeeRole = data8 != null ? data8.getZigBeeRole() : null;
        DeviceFeatureDataBean data9 = deviceFeatureBean.getData();
        this.extraISP = data9 != null ? data9.getExtraISP() : null;
        DeviceFeatureDataBean data10 = deviceFeatureBean.getData();
        this.topologyLimit = data10 != null ? data10.getTopologyLimit() : null;
        DeviceFeatureDataBean data11 = deviceFeatureBean.getData();
        this.deviceColor = data11 != null ? data11.getDeviceColor() : null;
        DeviceFeatureDataBean data12 = deviceFeatureBean.getData();
        this.slaveDeviceList = extractSlaveDeviceData(tCGenericDevice, deviceFeatureBean, data12 != null ? data12.getReList() : null);
        DeviceFeatureTMPDataBean tmpData = deviceFeatureBean.getTmpData();
        this.operationMode = (tmpData == null || (str = tmpData.getOperationMode()) == null) ? "Router" : str;
        DeviceFeatureTMPDataBean tmpData2 = deviceFeatureBean.getTmpData();
        deviceFeatureComponentBean = tmpData2 != null ? tmpData2.getComponentNegotiation() : deviceFeatureComponentBean;
        if (deviceFeatureComponentBean != null) {
            this.ownerComponentMap = new HashMap();
            this.userComponentMap = new HashMap();
            Map<String, NegotiationComponent> map = this.ownerComponentMap;
            f0.m(map);
            extractComponentData(map, deviceFeatureComponentBean.getOwnerComponentList());
            Map<String, NegotiationComponent> map2 = this.userComponentMap;
            f0.m(map2);
            extractComponentData(map2, deviceFeatureComponentBean.getUserComponentList());
        }
    }

    private final void extractComponentData(Map<String, NegotiationComponent> map, List<NegotiationComponentBean> list) {
        for (NegotiationComponentBean next : list) {
            if (next.getComponentId() != null) {
                NegotiationComponent negotiationComponent = map.get(next.getComponentId());
                if (negotiationComponent == null) {
                    negotiationComponent = new NegotiationComponent(next.getComponentId(), new HashMap());
                    map.put(next.getComponentId(), negotiationComponent);
                }
                Map<Integer, Integer> versionDetails = negotiationComponent.getVersionDetails();
                Integer valueOf = Integer.valueOf(next.getVerCode());
                Integer lock = next.getLock();
                versionDetails.put(valueOf, Integer.valueOf(lock != null ? lock.intValue() : 0));
            }
        }
    }

    private final List<TCGenericDevice> extractSlaveDeviceData(TCGenericDevice tCGenericDevice, DeviceFeatureBean deviceFeatureBean, List<DeviceFeatureReDataBean> list) {
        if (list == null) {
            return new ArrayList();
        }
        Iterable<DeviceFeatureReDataBean> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (DeviceFeatureReDataBean deviceFeatureReDataBean : iterable) {
            TCGenericDevice tCGenericDevice2 = new TCGenericDevice(deviceFeatureReDataBean.toDeviceInfo(tCGenericDevice.toDeviceInfo()), (a) null, (b) null, 4, (u) null);
            TCMeshDeviceFeatureInfoBean tCMeshDeviceFeatureInfoBean = new TCMeshDeviceFeatureInfoBean(deviceFeatureReDataBean.toDeviceFeature(deviceFeatureBean), tCGenericDevice2);
            tCMeshDeviceFeatureInfoBean.gatewaySupport = deviceFeatureReDataBean.isGatewaySupport();
            tCGenericDevice2.setFeatureInfo(tCMeshDeviceFeatureInfoBean);
            arrayList.add(tCGenericDevice2);
        }
        return arrayList;
    }

    public static /* synthetic */ void getOperationMode$annotations() {
    }

    public static /* synthetic */ void getRole$annotations() {
    }

    public static /* synthetic */ void getZigbeeRole$annotations() {
    }

    private final List<NegotiationComponentBean> reverseComponentBeanData(Map<String, NegotiationComponent> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                for (Map.Entry next2 : ((NegotiationComponent) next.getValue()).getVersionDetails().entrySet()) {
                    arrayList.add(new NegotiationComponentBean((String) next.getKey(), ((Number) next2.getKey()).intValue(), (Integer) next2.getValue()));
                }
            }
        }
        return arrayList;
    }

    private final DeviceFeatureReDataBean reverseDeviceFeatureReDataBean(TCGenericDevice tCGenericDevice) {
        DeviceFeatureReExtraInfoBean deviceFeatureReExtraInfoBean;
        String deviceId = tCGenericDevice.getDeviceId();
        String deviceMac = tCGenericDevice.getDeviceMac();
        a featureInfo = tCGenericDevice.getFeatureInfo();
        String deviceNickname = featureInfo != null ? featureInfo.getDeviceNickname() : null;
        String displayName = tCGenericDevice.getDisplayName();
        String deviceModel = tCGenericDevice.getDeviceModel();
        a featureInfo2 = tCGenericDevice.getFeatureInfo();
        boolean isGatewaySupport = featureInfo2 != null ? featureInfo2.isGatewaySupport() : false;
        if (tCGenericDevice.getFeatureInfo() instanceof TCMeshDeviceFeatureInfoBean) {
            a featureInfo3 = tCGenericDevice.getFeatureInfo();
            f0.n(featureInfo3, "null cannot be cast to non-null type com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean");
            deviceFeatureReExtraInfoBean = new DeviceFeatureReExtraInfoBean(((TCMeshDeviceFeatureInfoBean) featureInfo3).deviceColor);
        } else {
            deviceFeatureReExtraInfoBean = null;
        }
        return new DeviceFeatureReDataBean(deviceId, deviceMac, deviceNickname, displayName, deviceModel, isGatewaySupport, deviceFeatureReExtraInfoBean);
    }

    @Nullable
    public final String getDeviceColor() {
        return this.deviceColor;
    }

    @NotNull
    public final DeviceFeatureBean getDeviceFeature() {
        DeviceFeatureDataBean deviceFeatureDataBean;
        DeviceFeatureTMPDataBean deviceFeatureTMPDataBean;
        ArrayList arrayList;
        int i10 = this.version;
        String str = this.groupId;
        if (str == null) {
            deviceFeatureDataBean = null;
        } else {
            String str2 = this.groupKey;
            String str3 = this.groupName;
            String str4 = this.groupInfo;
            String str5 = this.location;
            String str6 = this.masterDeviceId;
            String str7 = this.role;
            String str8 = this.zigbeeRole;
            List<TCGenericDevice> list = this.slaveDeviceList;
            if (list != null) {
                Iterable<TCGenericDevice> iterable = list;
                arrayList = new ArrayList(v.Z(iterable, 10));
                for (TCGenericDevice reverseDeviceFeatureReDataBean : iterable) {
                    arrayList.add(reverseDeviceFeatureReDataBean(reverseDeviceFeatureReDataBean));
                }
            } else {
                arrayList = new ArrayList();
            }
            deviceFeatureDataBean = new DeviceFeatureDataBean(str, str2, str3, str4, str5, str6, str7, str8, arrayList, this.extraISP, this.deviceColor, (Boolean) null, 2048, (u) null);
        }
        String str9 = this.operationMode;
        if (str9 == null) {
            deviceFeatureTMPDataBean = null;
        } else {
            f0.m(str9);
            deviceFeatureTMPDataBean = new DeviceFeatureTMPDataBean(str9, new DeviceFeatureComponentBean(reverseComponentBeanData(this.ownerComponentMap), reverseComponentBeanData(this.userComponentMap)));
        }
        return new DeviceFeatureBean(i10, deviceFeatureDataBean, deviceFeatureTMPDataBean);
    }

    @Nullable
    public String getDeviceNickname() {
        return this.location;
    }

    @Nullable
    public final ProviderExtraBean getExtraISP() {
        return this.extraISP;
    }

    public final boolean getGatewaySupport() {
        return this.gatewaySupport;
    }

    @Nullable
    public String getGroupId() {
        return this.groupId;
    }

    @Nullable
    public final String getGroupInfo() {
        return this.groupInfo;
    }

    @Nullable
    public String getGroupKey() {
        return this.groupKey;
    }

    @Nullable
    public String getGroupName() {
        return this.groupName;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public String getMasterDeviceId() {
        return this.masterDeviceId;
    }

    @Nullable
    public final String getOperationMode() {
        return this.operationMode;
    }

    @Nullable
    public final Map<String, NegotiationComponent> getOwnerComponentMap() {
        return this.ownerComponentMap;
    }

    @Nullable
    public Map<String, NegotiationComponent> getOwnerComponents() {
        return this.ownerComponentMap;
    }

    @Nullable
    public final String getRole() {
        return this.role;
    }

    @Nullable
    public List<TCGenericDevice> getSlaveDeviceList() {
        return this.slaveDeviceList;
    }

    @Nullable
    public final Boolean getTopologyLimit() {
        return this.topologyLimit;
    }

    @Nullable
    public final Map<String, NegotiationComponent> getUserComponentMap() {
        return this.userComponentMap;
    }

    @Nullable
    public Map<String, NegotiationComponent> getUserComponents() {
        return this.userComponentMap;
    }

    public int getVersion() {
        return this.version;
    }

    @Nullable
    public final String getZigbeeRole() {
        return this.zigbeeRole;
    }

    public boolean isFeatureInfoEmpty() {
        return (this.groupId == null && this.groupName == null && this.groupKey == null && this.role == null) || (this.ownerComponentMap == null && this.userComponentMap == null);
    }

    public boolean isGatewaySupport() {
        return this.gatewaySupport;
    }

    public boolean isMasterDevice() {
        return f0.g("master", this.role);
    }

    public final boolean isTopologyLimit() {
        return f0.g(this.topologyLimit, Boolean.TRUE);
    }

    public final boolean isZigbeeMaster() {
        return "master" == this.zigbeeRole;
    }

    public final void setDeviceColor(@Nullable String str) {
        this.deviceColor = str;
    }

    public final void setExtraISP(@Nullable ProviderExtraBean providerExtraBean) {
        this.extraISP = providerExtraBean;
    }

    public final void setGatewaySupport(boolean z10) {
        this.gatewaySupport = z10;
    }

    public final void setGroupInfo(@Nullable String str) {
        this.groupInfo = str;
    }

    public final void setLocation(@Nullable String str) {
        this.location = str;
    }

    public final void setOperationMode(@Nullable String str) {
        this.operationMode = str;
    }

    public final void setOwnerComponentMap(@Nullable Map<String, NegotiationComponent> map) {
        this.ownerComponentMap = map;
    }

    public final void setRole(@Nullable String str) {
        this.role = str;
    }

    public final void setTopologyLimit(@Nullable Boolean bool) {
        this.topologyLimit = bool;
    }

    public final void setUserComponentMap(@Nullable Map<String, NegotiationComponent> map) {
        this.userComponentMap = map;
    }

    public final void setZigbeeRole(@Nullable String str) {
        this.zigbeeRole = str;
    }
}

package com.tplink.libtpnetwork.cloud.basic.device;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureBean;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureComponentBean;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureDataBean;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureReDataBean;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureTMPDataBean;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class TCDeviceFeatureInfoBean implements Serializable {
    @SerializedName("device_color")
    private String deviceColor;
    private ProviderExtraBean extraISP;
    private String groupId;
    private JSONObject groupInfo;
    private String groupKey;
    private String groupName;
    private String location;
    private String masterDeviceId;
    private EnumOperationMode operationMode;
    private Map<EnumComponent, List<NegotiationComponentBean>> ownerComponentMap;
    private Map<EnumComponent, List<Integer>> ownerComponentVersionMap;
    private EnumDeviceRole role;
    private List<TCMeshDeviceBean> slaveDeviceList = new ArrayList();
    private Boolean topologyLimit;
    private Map<EnumComponent, List<NegotiationComponentBean>> userComponentMap;
    private Map<EnumComponent, List<Integer>> userComponentVersionMap;
    private int version;
    private EnumZigbeeRole zigbeeRole = EnumZigbeeRole.ZIGBEE_NONE;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f55997a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f55997a = r0
                com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole.ROLE_OWNER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f55997a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole.ROLE_USER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.device.TCDeviceFeatureInfoBean.a.<clinit>():void");
        }
    }

    public TCDeviceFeatureInfoBean() {
    }

    public TCDeviceFeatureInfoBean(int i10, String str, String str2, String str3, EnumDeviceRole enumDeviceRole, String str4) {
        this.version = i10;
        this.groupId = str;
        this.groupName = str2;
        this.groupKey = str3;
        this.role = enumDeviceRole;
        this.masterDeviceId = str4;
    }

    public TCDeviceFeatureInfoBean(DeviceFeatureBean deviceFeatureBean, DeviceFeatureReDataBean deviceFeatureReDataBean) {
        this.version = deviceFeatureBean.getVersion();
        DeviceFeatureDataBean data = deviceFeatureBean.getData();
        if (data != null) {
            this.groupId = data.getGroupId();
            this.groupKey = data.getGroupKey();
            this.groupName = data.getGroupName();
            try {
                if (data.getGroupInfo() != null) {
                    this.groupInfo = new JSONObject(data.getGroupInfo());
                }
            } catch (JSONException e10) {
                td.a.f(e10.toString());
            }
            this.location = (deviceFeatureReDataBean.getNickname() == null || deviceFeatureReDataBean.getNickname() == EnumDeviceNicknameType.CUSTOM) ? deviceFeatureReDataBean.getCustomNickname() : deviceFeatureReDataBean.getNickname().getName();
            this.masterDeviceId = data.getMasterDeviceId();
            this.role = EnumDeviceRole.ROLE_SLAVE;
            this.deviceColor = deviceFeatureReDataBean.getExtraInfo() == null ? null : deviceFeatureReDataBean.getExtraInfo().getDeviceColor();
        }
        DeviceFeatureTMPDataBean tmpData = deviceFeatureBean.getTmpData();
        if (tmpData != null) {
            this.operationMode = tmpData.getOperationMode();
            DeviceFeatureComponentBean componentNegotiation = tmpData.getComponentNegotiation();
            if (componentNegotiation != null) {
                this.ownerComponentVersionMap = new HashMap();
                this.ownerComponentMap = new HashMap();
                this.userComponentVersionMap = new HashMap();
                this.userComponentMap = new HashMap();
                extractComponentData(this.ownerComponentVersionMap, this.ownerComponentMap, componentNegotiation.getOwnerComponentList());
                extractComponentData(this.userComponentVersionMap, this.userComponentMap, componentNegotiation.getUserComponentList());
                return;
            }
            return;
        }
        this.operationMode = EnumOperationMode.MODE_ROUTER;
    }

    public TCDeviceFeatureInfoBean(DeviceFeatureBean deviceFeatureBean, TCMeshDeviceBean tCMeshDeviceBean) {
        this.version = deviceFeatureBean.getVersion();
        DeviceFeatureDataBean data = deviceFeatureBean.getData();
        if (data != null) {
            this.groupId = data.getGroupId();
            this.groupKey = data.getGroupKey();
            this.groupName = data.getGroupName();
            try {
                if (data.getGroupInfo() != null) {
                    this.groupInfo = new JSONObject(data.getGroupInfo());
                }
            } catch (JSONException e10) {
                td.a.f(e10.toString());
            }
            this.location = data.getLocation();
            this.masterDeviceId = data.getMasterDeviceId();
            this.role = data.getRole();
            this.zigbeeRole = data.getZigBeeRole();
            this.slaveDeviceList = extractSlaveDeviceData(tCMeshDeviceBean, deviceFeatureBean, data.getReList());
            this.extraISP = data.getExtraISP();
            this.deviceColor = data.getDeviceColor();
        }
        DeviceFeatureTMPDataBean tmpData = deviceFeatureBean.getTmpData();
        if (tmpData != null) {
            this.operationMode = tmpData.getOperationMode();
            DeviceFeatureComponentBean componentNegotiation = tmpData.getComponentNegotiation();
            if (componentNegotiation != null) {
                this.ownerComponentVersionMap = new HashMap();
                this.ownerComponentMap = new HashMap();
                this.userComponentVersionMap = new HashMap();
                this.userComponentMap = new HashMap();
                extractComponentData(this.ownerComponentVersionMap, this.ownerComponentMap, componentNegotiation.getOwnerComponentList());
                extractComponentData(this.userComponentVersionMap, this.userComponentMap, componentNegotiation.getUserComponentList());
                return;
            }
            return;
        }
        this.operationMode = EnumOperationMode.MODE_ROUTER;
    }

    private void extractComponentData(Map<EnumComponent, List<Integer>> map, Map<EnumComponent, List<NegotiationComponentBean>> map2, List<NegotiationComponentBean> list) {
        for (NegotiationComponentBean next : list) {
            if (!(next.getComponentId() == null || next.getComponentId() == EnumComponent.UNKNOWN)) {
                List list2 = map.get(next.getComponentId());
                if (list2 == null) {
                    list2 = new ArrayList();
                    map.put(next.getComponentId(), list2);
                }
                list2.add(Integer.valueOf(next.getVerCode()));
                List list3 = map2.get(next.getComponentId());
                if (list3 == null) {
                    list3 = new ArrayList();
                    map2.put(next.getComponentId(), list3);
                }
                list3.add(next);
            }
        }
        for (List<Integer> sort : map.values()) {
            Collections.sort(sort);
        }
    }

    private List<TCMeshDeviceBean> extractSlaveDeviceData(TCMeshDeviceBean tCMeshDeviceBean, DeviceFeatureBean deviceFeatureBean, List<DeviceFeatureReDataBean> list) {
        ArrayList arrayList = new ArrayList();
        for (DeviceFeatureReDataBean next : list) {
            TCMeshDeviceBean tCMeshDeviceBean2 = new TCMeshDeviceBean(tCMeshDeviceBean, next);
            tCMeshDeviceBean2.setFeatureInfo(new TCDeviceFeatureInfoBean(deviceFeatureBean, next));
            arrayList.add(tCMeshDeviceBean2);
        }
        return arrayList;
    }

    public String getDeviceColor() {
        return this.deviceColor;
    }

    public ProviderExtraBean getExtraISP() {
        return this.extraISP;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public JSONObject getGroupInfo() {
        return this.groupInfo;
    }

    public String getGroupKey() {
        return this.groupKey;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public String getLocation() {
        return this.location;
    }

    public String getMasterDeviceId() {
        return this.masterDeviceId;
    }

    public EnumOperationMode getOperationMode() {
        return this.operationMode;
    }

    public Map<EnumComponent, List<Integer>> getOwnerComponentVersionMap() {
        return this.ownerComponentVersionMap;
    }

    public EnumDeviceRole getRole() {
        return this.role;
    }

    public List<TCMeshDeviceBean> getSlaveDeviceList() {
        return this.slaveDeviceList;
    }

    public List<NegotiationComponentBean> getTargetComponentSupportList(EnumUserRole enumUserRole, EnumComponent enumComponent) {
        int i10 = a.f55997a[enumUserRole.ordinal()];
        if (i10 == 1) {
            Map<EnumComponent, List<NegotiationComponentBean>> map = this.ownerComponentMap;
            return (map == null || !map.containsKey(enumComponent)) ? new ArrayList() : this.ownerComponentMap.get(enumComponent);
        } else if (i10 != 2) {
            return new ArrayList();
        } else {
            Map<EnumComponent, List<NegotiationComponentBean>> map2 = this.userComponentMap;
            return (map2 == null || !map2.containsKey(enumComponent)) ? new ArrayList() : this.userComponentMap.get(enumComponent);
        }
    }

    public List<Integer> getTargetComponentSupportVersion(EnumUserRole enumUserRole, EnumComponent enumComponent) {
        int i10 = a.f55997a[enumUserRole.ordinal()];
        if (i10 == 1) {
            Map<EnumComponent, List<Integer>> map = this.ownerComponentVersionMap;
            return (map == null || !map.containsKey(enumComponent)) ? new ArrayList() : this.ownerComponentVersionMap.get(enumComponent);
        } else if (i10 != 2) {
            return new ArrayList();
        } else {
            Map<EnumComponent, List<Integer>> map2 = this.userComponentVersionMap;
            return (map2 == null || !map2.containsKey(enumComponent)) ? new ArrayList() : this.userComponentVersionMap.get(enumComponent);
        }
    }

    public Boolean getTopologyLimit() {
        return this.topologyLimit;
    }

    public Map<EnumComponent, List<Integer>> getUserComponentVersionMap() {
        return this.userComponentVersionMap;
    }

    public int getVersion() {
        return this.version;
    }

    public EnumZigbeeRole getZigbeeRole() {
        return this.zigbeeRole;
    }

    public boolean isComponentListEmpty(EnumUserRole enumUserRole) {
        int i10 = a.f55997a[enumUserRole.ordinal()];
        if (i10 == 1) {
            Map<EnumComponent, List<Integer>> map = this.ownerComponentVersionMap;
            return map != null && map.isEmpty();
        } else if (i10 != 2) {
            return true;
        } else {
            Map<EnumComponent, List<Integer>> map2 = this.userComponentVersionMap;
            return map2 != null && map2.isEmpty();
        }
    }

    public boolean isFeatureInfoEmpty() {
        return (this.groupId == null && this.groupName == null && this.groupKey == null && this.role == null) || (this.ownerComponentMap == null && this.userComponentMap == null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0010, code lost:
        r4 = r3.userComponentVersionMap;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isTargetComponentSupport(com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole r4, com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent r5) {
        /*
            r3 = this;
            int[] r0 = com.tplink.libtpnetwork.cloud.basic.device.TCDeviceFeatureInfoBean.a.f55997a
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L_0x001c
            r2 = 2
            if (r4 == r2) goto L_0x0010
            return r0
        L_0x0010:
            java.util.Map<com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent, java.util.List<java.lang.Integer>> r4 = r3.userComponentVersionMap
            if (r4 == 0) goto L_0x001b
            boolean r4 = r4.containsKey(r5)
            if (r4 == 0) goto L_0x001b
            r0 = r1
        L_0x001b:
            return r0
        L_0x001c:
            java.util.Map<com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent, java.util.List<java.lang.Integer>> r4 = r3.ownerComponentVersionMap
            if (r4 == 0) goto L_0x0027
            boolean r4 = r4.containsKey(r5)
            if (r4 == 0) goto L_0x0027
            r0 = r1
        L_0x0027:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.cloud.basic.device.TCDeviceFeatureInfoBean.isTargetComponentSupport(com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole, com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent):boolean");
    }

    public boolean isZigbeeMaster() {
        return EnumZigbeeRole.ZIGBEE_MASTER == this.zigbeeRole;
    }

    public void setDeviceColor(String str) {
        this.deviceColor = str;
    }

    public void setExtraISP(ProviderExtraBean providerExtraBean) {
        this.extraISP = providerExtraBean;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGroupInfo(JSONObject jSONObject) {
        this.groupInfo = jSONObject;
    }

    public void setGroupKey(String str) {
        this.groupKey = str;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setMasterDeviceId(String str) {
        this.masterDeviceId = str;
    }

    public void setOperationMode(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }

    public void setOwnerComponentVersionMap(Map<EnumComponent, List<Integer>> map) {
        this.ownerComponentVersionMap = map;
    }

    public void setRole(EnumDeviceRole enumDeviceRole) {
        this.role = enumDeviceRole;
    }

    public void setSlaveDeviceList(List<TCMeshDeviceBean> list) {
        this.slaveDeviceList = list;
    }

    public void setTopologyLimit(Boolean bool) {
        this.topologyLimit = bool;
    }

    public void setUserComponentVersionMap(Map<EnumComponent, List<Integer>> map) {
        this.userComponentVersionMap = map;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }

    public void setZigbeeRole(EnumZigbeeRole enumZigbeeRole) {
        this.zigbeeRole = enumZigbeeRole;
    }
}

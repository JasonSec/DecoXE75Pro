package com.tplink.tpm5.component.more.hybridmesh.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HybridMeshDeviceBean {
    @SerializedName("component_list")
    private List<NegotiationComponentBean> componentList = new ArrayList();
    @SerializedName("device_id")
    private String deviceId;

    public Set<EnumComponent> getBackupComponentSet() {
        HashSet hashSet = new HashSet();
        List<NegotiationComponentBean> list = this.componentList;
        if (list != null && !list.isEmpty()) {
            for (NegotiationComponentBean componentId : this.componentList) {
                hashSet.add(componentId.getComponentId());
            }
        }
        return hashSet;
    }

    public Map<EnumComponent, Integer> getBackupComponentVersionMap() {
        EnumMap enumMap = new EnumMap(EnumComponent.class);
        List<NegotiationComponentBean> list = this.componentList;
        if (list != null && !list.isEmpty()) {
            for (NegotiationComponentBean next : this.componentList) {
                enumMap.put(next.getComponentId(), Integer.valueOf(next.getVerCode()));
            }
        }
        return enumMap;
    }

    public List<NegotiationComponentBean> getComponentList() {
        return this.componentList;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setComponentList(List<NegotiationComponentBean> list) {
        this.componentList = list;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}

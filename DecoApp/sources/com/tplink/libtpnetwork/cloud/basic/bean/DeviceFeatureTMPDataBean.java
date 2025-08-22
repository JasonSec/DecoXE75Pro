package com.tplink.libtpnetwork.cloud.basic.bean;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;

public class DeviceFeatureTMPDataBean {
    @SerializedName("component_nego")
    @JsonAdapter(DeviceFeatureComponentDeserializer.class)
    private DeviceFeatureComponentBean componentNegotiation;
    @SerializedName("operation_mode")
    private EnumOperationMode operationMode = EnumOperationMode.MODE_ROUTER;

    public DeviceFeatureComponentBean getComponentNegotiation() {
        return this.componentNegotiation;
    }

    public EnumOperationMode getOperationMode() {
        return this.operationMode;
    }

    public void setComponentNegotiation(DeviceFeatureComponentBean deviceFeatureComponentBean) {
        this.componentNegotiation = deviceFeatureComponentBean;
    }

    public void setOperationMode(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }
}

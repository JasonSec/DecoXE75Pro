package com.tplink.tpm5.component.network.client.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

public class ClientFingBean {
    @SerializedName("extend_client_type_list")
    private Map<String, List<ClientFingTypeBean>> fingTypeMap;

    public Map<String, List<ClientFingTypeBean>> getFingTypeMap() {
        return this.fingTypeMap;
    }

    public void setFingTypeMap(Map<String, List<ClientFingTypeBean>> map) {
        this.fingTypeMap = map;
    }
}

package com.tplink.apps.data.iot.client.model.iotfunction.zigbee;

import java.io.Serializable;

public class ZigbeeClientFunction implements Serializable, Cloneable {
    private String cluster_num_list;
    private String dev_id_list;
    private String end_pt_list;
    private String nwk_id;
    private String profile_list;

    public ZigbeeClientFunction clone() {
        try {
            return (ZigbeeClientFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getCluster_num_list() {
        return this.cluster_num_list;
    }

    public String getDev_id_list() {
        return this.dev_id_list;
    }

    public String getEnd_pt_list() {
        return this.end_pt_list;
    }

    public String getNwk_id() {
        return this.nwk_id;
    }

    public String getProfile_list() {
        return this.profile_list;
    }

    public void setCluster_num_list(String str) {
        this.cluster_num_list = str;
    }

    public void setDev_id_list(String str) {
        this.dev_id_list = str;
    }

    public void setEnd_pt_list(String str) {
        this.end_pt_list = str;
    }

    public void setNwk_id(String str) {
        this.nwk_id = str;
    }

    public void setProfile_list(String str) {
        this.profile_list = str;
    }
}

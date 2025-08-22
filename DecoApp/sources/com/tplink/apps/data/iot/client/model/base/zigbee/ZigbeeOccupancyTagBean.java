package com.tplink.apps.data.iot.client.model.base.zigbee;

import b5.a;
import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.base.IotOccupancyTagBean;
import java.io.Serializable;

public class ZigbeeOccupancyTagBean extends IotOccupancyTagBean implements Serializable, a, Cloneable {
    private String cluster_num_list;
    private String dev_id_list;
    private String end_pt_list;
    private String nwk_id;
    private String profile_list;

    public ZigbeeOccupancyTagBean() {
    }

    public ZigbeeOccupancyTagBean(i iVar) {
        super(iVar);
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("end_pt_list")) {
                this.end_pt_list = t10.Z("end_pt_list").G();
            }
            if (t10.d0("profile_list")) {
                this.profile_list = t10.Z("profile_list").G();
            }
            if (t10.d0("dev_id_list")) {
                this.dev_id_list = t10.Z("dev_id_list").G();
            }
            if (t10.d0("cluster_num_list")) {
                this.cluster_num_list = t10.Z("cluster_num_list").G();
            }
            if (t10.d0("nwk_id")) {
                this.nwk_id = t10.Z("nwk_id").G();
            }
        }
    }

    public ZigbeeOccupancyTagBean clone() {
        return (ZigbeeOccupancyTagBean) super.clone();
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

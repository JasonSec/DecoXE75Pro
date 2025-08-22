package com.tplink.apps.data.iot.client.model.space;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SpaceBean implements Serializable, Cloneable {
    @SerializedName("avatar")
    private String avatar;
    @SerializedName("iot_list")
    @Expose(deserialize = false)
    private List<IotInfoBean> iotInfoList = new ArrayList();
    @SerializedName("is_default")
    @Expose(serialize = false)
    private boolean isDefaultAvatar;
    private String name;
    @SerializedName("space_id")
    private String spaceId;

    public SpaceBean clone() {
        try {
            return (SpaceBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getAvatar() {
        return this.avatar;
    }

    public List<IotInfoBean> getIotInfoList() {
        return this.iotInfoList;
    }

    public String getName() {
        return this.name;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public boolean isDefaultAvatar() {
        return this.isDefaultAvatar;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setDefaultAvatar(boolean z10) {
        this.isDefaultAvatar = z10;
    }

    public void setIotInfoList(List<IotInfoBean> list) {
        this.iotInfoList = list;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }
}

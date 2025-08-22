package com.tplink.nbu.bean.provider;

import java.util.List;

public class IspSpeedTestConfigResult {
    private Boolean enable;
    private Integer serverType;
    private List<SpeedTestProfile> speedTestProfileList;

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getServerType() {
        return this.serverType;
    }

    public List<SpeedTestProfile> getSpeedTestProfileList() {
        return this.speedTestProfileList;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setServerType(Integer num) {
        this.serverType = num;
    }

    public void setSpeedTestProfileList(List<SpeedTestProfile> list) {
        this.speedTestProfileList = list;
    }
}

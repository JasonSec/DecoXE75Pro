package com.tplink.apps.network.tapo.bean.quicksetup.result;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class QuickSetupComponentResult implements Serializable {
    @SerializedName("component_list")
    private List<QuickSetupComponentBean> componentList;
    @SerializedName("extra_info")
    private QuickSetupComponentExtraInfoBean extraInfo;

    public List<QuickSetupComponentBean> getComponentList() {
        return this.componentList;
    }

    public QuickSetupComponentExtraInfoBean getExtraInfo() {
        return this.extraInfo;
    }

    public void setComponentList(List<QuickSetupComponentBean> list) {
        this.componentList = list;
    }

    public void setExtraInfo(QuickSetupComponentExtraInfoBean quickSetupComponentExtraInfoBean) {
        this.extraInfo = quickSetupComponentExtraInfoBean;
    }
}

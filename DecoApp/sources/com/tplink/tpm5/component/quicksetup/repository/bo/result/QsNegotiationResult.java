package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.ComponentExtraInfoBean;
import java.util.List;

public class QsNegotiationResult {
    @SerializedName("component_list")
    private List<NegotiationComponentBean> componentList;
    @SerializedName("extra_info")
    private ComponentExtraInfoBean extraInfo;

    public List<NegotiationComponentBean> getComponentList() {
        return this.componentList;
    }

    public int getComponentVersion(EnumComponent enumComponent) {
        List<NegotiationComponentBean> list;
        int i10 = 0;
        if (!(enumComponent == null || (list = this.componentList) == null)) {
            for (NegotiationComponentBean next : list) {
                if (next != null && next.getComponentId() == enumComponent && next.getVerCode() > i10) {
                    i10 = next.getVerCode();
                }
            }
        }
        return i10;
    }

    public ComponentExtraInfoBean getExtraInfo() {
        return this.extraInfo;
    }

    public void setComponentList(List<NegotiationComponentBean> list) {
        this.componentList = list;
    }

    public void setExtraInfo(ComponentExtraInfoBean componentExtraInfoBean) {
        this.extraInfo = componentExtraInfoBean;
    }
}

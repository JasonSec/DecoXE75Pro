package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class CallForwardingBean {
    @SerializedName("device_list")
    private List<DevicePhoneBean> deviceList;
    @SerializedName("max_count")
    private int maxCount;
    @SerializedName("number_list")
    private List<NumberIdBean> numberList;
    @SerializedName("rule_list")
    private List<RuleBean> ruleList;

    public List<DevicePhoneBean> getDeviceList() {
        return this.deviceList;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public List<NumberIdBean> getNumberList() {
        return this.numberList;
    }

    public List<RuleBean> getRuleList() {
        return this.ruleList;
    }

    public void setDeviceList(List<DevicePhoneBean> list) {
        this.deviceList = list;
    }

    public void setMaxCount(int i10) {
        this.maxCount = i10;
    }

    public void setNumberList(List<NumberIdBean> list) {
        this.numberList = list;
    }

    public void setRuleList(List<RuleBean> list) {
        this.ruleList = list;
    }
}

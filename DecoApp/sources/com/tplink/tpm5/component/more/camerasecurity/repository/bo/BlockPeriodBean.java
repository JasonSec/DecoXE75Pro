package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BlockPeriodBean {
    @SerializedName("blocked_period")
    private List<TimeIntervalBean> blockPeriod;

    public List<TimeIntervalBean> getBlockPeriod() {
        return this.blockPeriod;
    }

    public void setBlockPeriod(List<TimeIntervalBean> list) {
        this.blockPeriod = list;
    }
}

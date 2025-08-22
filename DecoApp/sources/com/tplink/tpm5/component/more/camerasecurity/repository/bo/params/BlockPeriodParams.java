package com.tplink.tpm5.component.more.camerasecurity.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class BlockPeriodParams {
    @SerializedName("end_time_offset")
    private Integer endTimeOffset;

    public BlockPeriodParams() {
    }

    public BlockPeriodParams(Integer num) {
        this.endTimeOffset = num;
    }

    public Integer getEndTimeOffset() {
        return this.endTimeOffset;
    }

    public void setEndTimeOffset(Integer num) {
        this.endTimeOffset = num;
    }
}

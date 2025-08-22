package com.tplink.tpm5.component.more.camerasecurity.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BlockPeriodResult {
    @SerializedName("blocked_period")
    private List<TimeIntervalBean> blockPeriod;

    public static class TimeIntervalBean {
        private int from;

        /* renamed from: to  reason: collision with root package name */
        private int f61496to;

        public TimeIntervalBean() {
        }

        public TimeIntervalBean(int i10, int i11) {
            this.from = i10;
            this.f61496to = i11;
        }

        public int getFrom() {
            return this.from;
        }

        public int getTo() {
            return this.f61496to;
        }

        public void setFrom(int i10) {
            this.from = i10;
        }

        public void setTo(int i10) {
            this.f61496to = i10;
        }
    }

    public BlockPeriodResult() {
    }

    public BlockPeriodResult(List<TimeIntervalBean> list) {
        this.blockPeriod = list;
    }

    public List<TimeIntervalBean> getBlockPeriod() {
        return this.blockPeriod;
    }

    public void setBlockPeriod(List<TimeIntervalBean> list) {
        this.blockPeriod = list;
    }
}

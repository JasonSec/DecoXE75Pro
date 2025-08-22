package com.tplink.cloud.bean.device.result;

public class DeviceListPageResult extends DeviceListResult {
    private int currentIndex;
    private int totalNum;

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public int getTotalNum() {
        return this.totalNum;
    }

    public void setCurrentIndex(int i10) {
        this.currentIndex = i10;
    }

    public void setTotalNum(int i10) {
        this.totalNum = i10;
    }
}

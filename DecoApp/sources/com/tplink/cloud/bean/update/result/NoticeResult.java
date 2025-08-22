package com.tplink.cloud.bean.update.result;

public class NoticeResult {
    private String href;
    private int show;
    private int upgradeLevel;

    public String getHref() {
        return this.href;
    }

    public int getShow() {
        return this.show;
    }

    public int getUpgradeLevel() {
        return this.upgradeLevel;
    }

    public void setHref(String str) {
        this.href = str;
    }

    public void setShow(int i10) {
        this.show = i10;
    }

    public void setUpgradeLevel(int i10) {
        this.upgradeLevel = i10;
    }
}

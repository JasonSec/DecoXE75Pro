package com.tplink.cloud.bean.share.params;

public class ShareBlacklistParams {
    private int index;
    private int limit;

    public ShareBlacklistParams() {
    }

    public ShareBlacklistParams(int i10, int i11) {
        this.index = i10;
        this.limit = i11;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLimit() {
        return this.limit;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setLimit(int i10) {
        this.limit = i10;
    }
}

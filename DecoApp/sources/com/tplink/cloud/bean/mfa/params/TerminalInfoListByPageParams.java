package com.tplink.cloud.bean.mfa.params;

public class TerminalInfoListByPageParams {
    private int index;
    private int limit;
    private String queryType;

    public TerminalInfoListByPageParams() {
    }

    public TerminalInfoListByPageParams(int i10, int i11, String str) {
        this.index = i10;
        this.limit = i11;
        this.queryType = str;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLimit() {
        return this.limit;
    }

    public String getQueryType() {
        return this.queryType;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setLimit(int i10) {
        this.limit = i10;
    }

    public void setQueryType(String str) {
        this.queryType = str;
    }
}

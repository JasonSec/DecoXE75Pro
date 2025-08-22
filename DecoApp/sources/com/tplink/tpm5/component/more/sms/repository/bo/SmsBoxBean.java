package com.tplink.tpm5.component.more.sms.repository.bo;

import java.util.ArrayList;
import java.util.List;

public class SmsBoxBean {
    private boolean isMore;
    private boolean isUpdateMore;
    private int positionIndex;
    private List<SmsBean> smsList;
    private int startId = -1;

    public int getPositionIndex() {
        return this.positionIndex;
    }

    public List<SmsBean> getSmsList() {
        if (this.smsList == null) {
            this.smsList = new ArrayList();
        }
        return this.smsList;
    }

    public int getStartId() {
        return this.startId;
    }

    public boolean isMore() {
        return this.isMore;
    }

    public boolean isUpdateMore() {
        return this.isUpdateMore;
    }

    public void setMore(boolean z10) {
        this.isMore = z10;
    }

    public void setPositionIncrease() {
        if (this.isUpdateMore) {
            this.positionIndex++;
        }
    }

    public void setPositionIndex(int i10) {
        this.positionIndex = i10;
    }

    public void setSmsList(List<SmsBean> list) {
        this.smsList = list;
    }

    public void setStartId(int i10) {
        this.startId = i10;
    }

    public void setUpdateMore(boolean z10) {
        this.isUpdateMore = z10;
    }
}

package com.tplink.tpm5.component.analysis.bean;

import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import rd.b;

public class LanIPAnalysisBean {

    /* renamed from: ip  reason: collision with root package name */
    private String f59645ip;
    private String mask;
    private SaveResultType saveResult;

    public LanIPAnalysisBean() {
    }

    public LanIPAnalysisBean(LanIPBean lanIPBean, SaveResultType saveResultType) {
        this.f59645ip = lanIPBean.getIp();
        this.mask = lanIPBean.getMask();
        this.saveResult = saveResultType;
    }

    public String getIp() {
        return this.f59645ip;
    }

    public String getMask() {
        return this.mask;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setIp(String str) {
        this.f59645ip = str;
    }

    public void setMask(String str) {
        this.mask = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public String toString() {
        return b.a().z(this);
    }
}

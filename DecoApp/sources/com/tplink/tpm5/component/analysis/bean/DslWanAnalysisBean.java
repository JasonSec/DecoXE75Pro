package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import rd.b;

public class DslWanAnalysisBean {
    private String ISP;
    private String country;
    private String dialType;
    private SaveResultType saveResult;
    private boolean vlanEnable;
    private String xdslMode;

    public DslWanAnalysisBean() {
    }

    public DslWanAnalysisBean(QsDslWanBean qsDslWanBean, boolean z10) {
        if (qsDslWanBean != null) {
            if (qsDslWanBean.getIsp() != null) {
                QsIspBean isp = qsDslWanBean.getIsp();
                this.country = isp.getCountry();
                this.ISP = "isp".equals(isp.getType()) ? isp.getName() : "custom";
            }
            this.xdslMode = qsDslWanBean.getMode();
            if (qsDslWanBean.getIpv4() != null) {
                if (qsDslWanBean.getIpv4().getVlan() != null) {
                    this.vlanEnable = qsDslWanBean.getIpv4().getVlan().isEnable();
                }
                this.dialType = qsDslWanBean.getIpv4().getDialType();
            }
        }
        this.saveResult = z10 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
    }

    public String getCountry() {
        return this.country;
    }

    public String getDialType() {
        return this.dialType;
    }

    public String getISP() {
        return this.ISP;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public String getXdslMode() {
        return this.xdslMode;
    }

    public boolean isVlanEnable() {
        return this.vlanEnable;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setISP(String str) {
        this.ISP = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setVlanEnable(boolean z10) {
        this.vlanEnable = z10;
    }

    public void setXdslMode(String str) {
        this.xdslMode = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}

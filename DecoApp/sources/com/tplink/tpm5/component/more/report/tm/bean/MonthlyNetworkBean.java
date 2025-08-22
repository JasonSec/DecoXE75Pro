package com.tplink.tpm5.component.more.report.tm.bean;

import com.tplink.tpm5.component.more.report.tm.repository.bo.DailyClientsBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.DailyFlowBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.NetworkOptimizationBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.SecurityBean;
import java.io.Serializable;

public class MonthlyNetworkBean implements Serializable {
    private DailyClientsBean dailyClientsBean;
    public DailyFlowBean dailyFlowBean;
    private NetworkOptimizationBean networkOptimizationBean;
    private SecurityBean securityBean;

    public DailyClientsBean getDailyClientsBean() {
        return this.dailyClientsBean;
    }

    public DailyFlowBean getDailyFlowBean() {
        return this.dailyFlowBean;
    }

    public NetworkOptimizationBean getNetworkOptimizationBean() {
        return this.networkOptimizationBean;
    }

    public SecurityBean getSecurityBean() {
        return this.securityBean;
    }

    public void setDailyClientsBean(DailyClientsBean dailyClientsBean2) {
        this.dailyClientsBean = dailyClientsBean2;
    }

    public void setDailyFlowBean(DailyFlowBean dailyFlowBean2) {
        this.dailyFlowBean = dailyFlowBean2;
    }

    public void setNetworkOptimizationBean(NetworkOptimizationBean networkOptimizationBean2) {
        this.networkOptimizationBean = networkOptimizationBean2;
    }

    public void setSecurityBean(SecurityBean securityBean2) {
        this.securityBean = securityBean2;
    }
}

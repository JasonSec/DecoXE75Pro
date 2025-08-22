package com.tplink.tpm5.component.analysis.bean;

import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;

public class QosModeAnalysisBean extends QosBean {
    private static final long serialVersionUID = 4428591558213260425L;
    private String version;

    public QosModeAnalysisBean() {
    }

    public QosModeAnalysisBean(EnumQosMode enumQosMode) {
        super(enumQosMode);
    }

    public QosModeAnalysisBean(QosBean qosBean) {
        setQosMode(qosBean.getQosMode());
        setCustomDetail(qosBean.getCustomDetail());
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}

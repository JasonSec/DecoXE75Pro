package com.tplink.tpm5.component.more.cpe.repository.bo;

import java.io.Serializable;

public class NetworkSelection implements Serializable {
    private boolean auto;
    private OperatorBean operator;

    public OperatorBean getOperator() {
        return this.operator;
    }

    public boolean isAuto() {
        return this.auto;
    }

    public void setAuto(boolean z10) {
        this.auto = z10;
    }

    public void setOperator(OperatorBean operatorBean) {
        this.operator = operatorBean;
    }
}

package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;

public class QsMasterTryParams {
    private QsWanBean wan;

    public QsMasterTryParams() {
    }

    public QsMasterTryParams(QsWanBean qsWanBean) {
        this.wan = qsWanBean;
    }

    public QsWanBean getWan() {
        return this.wan;
    }

    public void setWan(QsWanBean qsWanBean) {
        this.wan = qsWanBean;
    }
}

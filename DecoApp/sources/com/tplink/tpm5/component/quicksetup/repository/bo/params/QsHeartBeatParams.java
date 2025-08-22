package com.tplink.tpm5.component.quicksetup.repository.bo.params;

public class QsHeartBeatParams {
    public static final String TYPE_AGENT = "agent_onboarding";
    public static final String TYPE_TSS = "tss_ap_white_list";
    private String type;

    public QsHeartBeatParams() {
    }

    public QsHeartBeatParams(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }
}

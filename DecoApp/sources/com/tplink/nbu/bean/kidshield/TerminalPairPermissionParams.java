package com.tplink.nbu.bean.kidshield;

public class TerminalPairPermissionParams {
    private String terminalId;

    public TerminalPairPermissionParams() {
    }

    public TerminalPairPermissionParams(String str) {
        this.terminalId = str;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}

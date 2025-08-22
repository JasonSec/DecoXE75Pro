package com.tplink.tpm5.component.analysis.bean.functionusage;

public class ClientPriorityUsageLabel extends BaseUsageLabel {
    private boolean priority;

    public ClientPriorityUsageLabel(String str, String str2, UserRole userRole, boolean z10) {
        super(str, str2, userRole);
        this.priority = z10;
    }

    public boolean isPriority() {
        return this.priority;
    }

    public void setPriority(boolean z10) {
        this.priority = z10;
    }
}

package com.tplink.tpm5.component.more.report.tm.repository.bo;

import java.io.Serializable;

public class ShortcutAutomationBean implements Serializable {
    private AutomationBean automation;
    private ShortcutBean shortcut;

    public AutomationBean getAutomation() {
        return this.automation;
    }

    public ShortcutBean getShortcut() {
        return this.shortcut;
    }

    public void setAutomation(AutomationBean automationBean) {
        this.automation = automationBean;
    }

    public void setShortcut(ShortcutBean shortcutBean) {
        this.shortcut = shortcutBean;
    }
}

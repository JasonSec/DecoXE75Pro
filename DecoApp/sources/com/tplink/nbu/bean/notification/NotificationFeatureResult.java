package com.tplink.nbu.bean.notification;

public class NotificationFeatureResult {
    private boolean enable;
    private int notificationType;

    public int getNotificationType() {
        return this.notificationType;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setNotificationType(int i10) {
        this.notificationType = i10;
    }
}

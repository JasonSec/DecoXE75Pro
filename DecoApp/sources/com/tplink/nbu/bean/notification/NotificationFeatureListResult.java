package com.tplink.nbu.bean.notification;

import java.util.List;

public class NotificationFeatureListResult {
    private List<NotificationFeatureResult> featureList;

    public NotificationFeatureListResult() {
    }

    public NotificationFeatureListResult(List<NotificationFeatureResult> list) {
        this.featureList = list;
    }

    public List<NotificationFeatureResult> getFeatureList() {
        return this.featureList;
    }

    public boolean isNotificationFeatureEnable() {
        List<NotificationFeatureResult> list = this.featureList;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (NotificationFeatureResult isEnable : this.featureList) {
            if (!isEnable.isEnable()) {
                return false;
            }
        }
        return true;
    }

    public void setFeatureList(List<NotificationFeatureResult> list) {
        this.featureList = list;
    }
}

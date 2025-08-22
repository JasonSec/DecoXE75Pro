package com.tplink.tpm5.component.analysis.bean;

import com.tplink.tpm5.component.network.message.bean.MessageType;
import io.netty.util.internal.StringUtil;
import rd.b;

public class MessageCenterAnalysisBean {
    private String messageTitle;

    public MessageCenterAnalysisBean(String str) {
        this.messageTitle = messageType2Title(str);
    }

    private String messageType2Title(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1981252875:
                if (str.equals("Deco.RenewalFail")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1808932303:
                if (str.equals("network_security")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1806217835:
                if (str.equals(MessageType.SMART_HOME)) {
                    c10 = 2;
                    break;
                }
                break;
            case -934521548:
                if (str.equals("report")) {
                    c10 = 3;
                    break;
                }
                break;
            case -290017821:
                if (str.equals("SUBSCRIPTION_EXPIRED")) {
                    c10 = 4;
                    break;
                }
                break;
            case 104011:
                if (str.equals("iac")) {
                    c10 = 5;
                    break;
                }
                break;
            case 124165914:
                if (str.equals("camera_security")) {
                    c10 = 6;
                    break;
                }
                break;
            case 303390165:
                if (str.equals(MessageType.NEW_DEVICE)) {
                    c10 = 7;
                    break;
                }
                break;
            case 641967053:
                if (str.equals(MessageType.FIRMWARE_UPDATE)) {
                    c10 = 8;
                    break;
                }
                break;
            case 953529696:
                if (str.equals(MessageType.PARENTAL_CONTROLS)) {
                    c10 = 9;
                    break;
                }
                break;
            case 1091043329:
                if (str.equals("abnormalLogin")) {
                    c10 = 10;
                    break;
                }
                break;
            case 1233513790:
                if (str.equals(MessageType.USAGE_ALERT)) {
                    c10 = 11;
                    break;
                }
                break;
            case 1337476263:
                if (str.equals("app_update")) {
                    c10 = 12;
                    break;
                }
                break;
            case 1519883433:
                if (str.equals(MessageType.LOW_CONNECTION)) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 1843485230:
                if (str.equals("network")) {
                    c10 = 14;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "renewalFail";
            case 1:
                return "networkSecurity";
            case 2:
                return "smartHome";
            case 3:
                return "usageReport";
            case 4:
                return "subscriptionExpired";
            case 5:
                return "iac";
            case 6:
                return "cameraSecurity";
            case 7:
                return "newDeviceDetected";
            case 8:
                return "firmwareUpdate";
            case 9:
                return "parentalControls";
            case 10:
                return "newDeviceLogin";
            case 11:
                return "dataUsageAlerts";
            case 12:
                return "appUpdate";
            case 13:
                return "lowConnection";
            case 14:
                return "networkBackupReminder";
            default:
                return null;
        }
    }

    public String getMessageTitle() {
        return this.messageTitle;
    }

    public void setMessageTitle(String str) {
        this.messageTitle = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}

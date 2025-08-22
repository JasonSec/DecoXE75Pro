package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class NotificationAnalysisBean {
    @SerializedName("antivirus_alerts")
    private Boolean antivirusAlerts;
    @SerializedName("camera_security")
    private Boolean cameraSecurity;
    @SerializedName("device_alerts")
    private Boolean deviceAlert;
    @SerializedName("enable")
    private Boolean enable;
    @SerializedName("firmware_updates")
    private Boolean firmwareUpdates;
    @SerializedName("monthly_reports")
    private Boolean monthlyReports;
    @SerializedName("new_device_detected")
    private Boolean newDeviceDetected;
    @SerializedName("parental_controls")
    private Boolean parentalControls;
    @SerializedName("promotional_messages")
    private Boolean promotionalMessages;
    @SerializedName("security_database_updated")
    private Boolean securityDatabaseUpdated;
    @SerializedName("security_events")
    private Boolean securityEvents;
    @SerializedName("usage_alerts")
    private Boolean usageAlerts;
    @SerializedName("white_access_client")
    private Boolean whiteAccessClient;

    public NotificationAnalysisBean(Boolean bool, Boolean bool2, Boolean bool3) {
        this.enable = bool;
        this.deviceAlert = bool2;
        this.promotionalMessages = bool3;
    }

    public Boolean getAntivirusAlerts() {
        return this.antivirusAlerts;
    }

    public Boolean getCameraSecurity() {
        return this.cameraSecurity;
    }

    public Boolean getDeviceAlert() {
        return this.deviceAlert;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Boolean getFirmwareUpdates() {
        return this.firmwareUpdates;
    }

    public Boolean getMonthlyReports() {
        return this.monthlyReports;
    }

    public Boolean getNewDeviceDetected() {
        return this.newDeviceDetected;
    }

    public Boolean getParentalControls() {
        return this.parentalControls;
    }

    public Boolean getPromotionalMessages() {
        return this.promotionalMessages;
    }

    public Boolean getSecurityDatabaseUpdated() {
        return this.securityDatabaseUpdated;
    }

    public Boolean getSecurityEvents() {
        return this.securityEvents;
    }

    public Boolean getUsageAlerts() {
        return this.usageAlerts;
    }

    public Boolean getWhiteAccessClient() {
        return this.whiteAccessClient;
    }

    public void setAntivirusAlerts(Boolean bool) {
        this.antivirusAlerts = bool;
    }

    public void setCameraSecurity(Boolean bool) {
        this.cameraSecurity = bool;
    }

    public void setDeviceAlert(Boolean bool) {
        this.deviceAlert = bool;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setFirmwareUpdates(Boolean bool) {
        this.firmwareUpdates = bool;
    }

    public void setMonthlyReports(Boolean bool) {
        this.monthlyReports = bool;
    }

    public void setNewDeviceDetected(Boolean bool) {
        this.newDeviceDetected = bool;
    }

    public void setParentalControls(Boolean bool) {
        this.parentalControls = bool;
    }

    public void setPromotionalMessages(Boolean bool) {
        this.promotionalMessages = bool;
    }

    public void setSecurityDatabaseUpdated(Boolean bool) {
        this.securityDatabaseUpdated = bool;
    }

    public void setSecurityEvents(Boolean bool) {
        this.securityEvents = bool;
    }

    public void setUsageAlerts(Boolean bool) {
        this.usageAlerts = bool;
    }

    public void setWhiteAccessClient(Boolean bool) {
        this.whiteAccessClient = bool;
    }

    public String toString() {
        return b.a().z(this);
    }
}

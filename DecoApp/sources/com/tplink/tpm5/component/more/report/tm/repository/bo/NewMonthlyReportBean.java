package com.tplink.tpm5.component.more.report.tm.repository.bo;

import androidx.annotation.NonNull;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import jk.a;

public class NewMonthlyReportBean implements Serializable, Comparable<NewMonthlyReportBean> {
    @SerializedName("calculat_daily_clients")
    private DailyClientsBean calculateDailyClients;
    @SerializedName("calculate_daily_flow")
    private DailyFlowBean calculateDailyFlow;
    @SerializedName("iot_device_status")
    private IotDeviceStatusBean iotDeviceStatus;
    private int month;
    @SerializedName("network_optimization")
    private NetworkOptimizationBean networkOptimization;
    @SerializedName("parental_control")
    private ParentalControlBean parentalControl;
    private SecurityBean security;
    @SerializedName("shortcut_automation")
    private ShortcutAutomationBean shortcutAutomation;
    @Expose(deserialize = false, serialize = false)
    private Date trulyDate;
    private int year;

    private void timeTransformer() {
        Calendar L = a.L();
        L.set(this.year, this.month - 1, 1);
        this.trulyDate = L.getTime();
    }

    public int compareTo(@NonNull NewMonthlyReportBean newMonthlyReportBean) {
        timeTransformer();
        if (this.trulyDate == null) {
            return 1;
        }
        if (newMonthlyReportBean.getTrulyDate() == null) {
            return -1;
        }
        if (this.trulyDate.getTime() == newMonthlyReportBean.getTrulyDate().getTime()) {
            return 0;
        }
        return this.trulyDate.getTime() > newMonthlyReportBean.getTrulyDate().getTime() ? -1 : 1;
    }

    public DailyClientsBean getCalculateDailyClients() {
        return this.calculateDailyClients;
    }

    public DailyFlowBean getCalculateDailyFlow() {
        return this.calculateDailyFlow;
    }

    public IotDeviceStatusBean getIotDeviceStatus() {
        return this.iotDeviceStatus;
    }

    public int getMonth() {
        return this.month;
    }

    public NetworkOptimizationBean getNetworkOptimization() {
        return this.networkOptimization;
    }

    public ParentalControlBean getParentalControl() {
        return this.parentalControl;
    }

    public SecurityBean getSecurity() {
        return this.security;
    }

    public ShortcutAutomationBean getShortcutAutomation() {
        return this.shortcutAutomation;
    }

    public Date getTrulyDate() {
        timeTransformer();
        return this.trulyDate;
    }

    public int getYear() {
        return this.year;
    }

    public void setCalculateDailyClients(DailyClientsBean dailyClientsBean) {
        this.calculateDailyClients = dailyClientsBean;
    }

    public void setCalculateDailyFlow(DailyFlowBean dailyFlowBean) {
        this.calculateDailyFlow = dailyFlowBean;
    }

    public void setIotDeviceStatus(IotDeviceStatusBean iotDeviceStatusBean) {
        this.iotDeviceStatus = iotDeviceStatusBean;
    }

    public void setMonth(int i10) {
        this.month = i10;
    }

    public void setNetworkOptimization(NetworkOptimizationBean networkOptimizationBean) {
        this.networkOptimization = networkOptimizationBean;
    }

    public void setParentalControl(ParentalControlBean parentalControlBean) {
        this.parentalControl = parentalControlBean;
    }

    public void setSecurity(SecurityBean securityBean) {
        this.security = securityBean;
    }

    public void setShortcutAutomation(ShortcutAutomationBean shortcutAutomationBean) {
        this.shortcutAutomation = shortcutAutomationBean;
    }

    public void setTrulyDate(Date date) {
        this.trulyDate = date;
    }

    public void setYear(int i10) {
        this.year = i10;
    }
}

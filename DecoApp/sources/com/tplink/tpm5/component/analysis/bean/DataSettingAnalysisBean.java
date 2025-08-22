package com.tplink.tpm5.component.analysis.bean;

import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import rd.b;

public class DataSettingAnalysisBean {
    private Double dataAllowance;
    private boolean dataLimit;
    private double dataUsage;
    private String limitMode;
    private SaveResultType saveResult;
    private Integer startDate;
    private long timestamp;
    private String userAlertMode;
    private Integer userAlertThreshold;

    public DataSettingAnalysisBean(DataSettingBean dataSettingBean, long j10) {
        this.timestamp = j10;
        this.limitMode = dataSettingBean.getLimitMode();
        this.dataUsage = dataSettingBean.getDataUsage().doubleValue();
        this.dataLimit = dataSettingBean.getEnable().booleanValue();
        this.startDate = dataSettingBean.getDateStart();
        this.dataAllowance = dataSettingBean.getDataAllowance();
        if (dataSettingBean.getAlert() != null) {
            DataSettingBean.Alert alert = dataSettingBean.getAlert();
            Boolean bool = Boolean.TRUE;
            this.userAlertMode = bool.equals(alert.getNotification()) ? bool.equals(alert.getSms()) ? DataAlertModeType.PUSH_SMS : DataAlertModeType.PUSH : bool.equals(alert.getSms()) ? "sms" : "none";
            this.userAlertThreshold = alert.getThreshold();
        }
    }

    public Double getDataAllowance() {
        return this.dataAllowance;
    }

    public double getDataUsage() {
        return this.dataUsage;
    }

    public String getLimitMode() {
        return this.limitMode;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public Integer getStartDate() {
        return this.startDate;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getUserAlertMode() {
        return this.userAlertMode;
    }

    public Integer getUserAlertThreshold() {
        return this.userAlertThreshold;
    }

    public boolean isDataLimit() {
        return this.dataLimit;
    }

    public void setDataAllowance(Double d10) {
        this.dataAllowance = d10;
    }

    public void setDataLimit(boolean z10) {
        this.dataLimit = z10;
    }

    public void setDataUsage(double d10) {
        this.dataUsage = d10;
    }

    public void setLimitMode(String str) {
        this.limitMode = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setStartDate(Integer num) {
        this.startDate = num;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setUserAlertMode(String str) {
        this.userAlertMode = str;
    }

    public void setUserAlertThreshold(Integer num) {
        this.userAlertThreshold = num;
    }

    public String toString() {
        return b.a().z(this);
    }
}

package com.tplink.base.entity.wireless.acceptance;

public class ReportEntity {
    private Long createTime;
    private String reportName;
    private String reportPath;
    private Long reportSize;
    private String reportType;

    public ReportEntity(String str, String str2, String str3, Long l10, Long l11) {
        this.reportType = str;
        this.reportName = str2;
        this.reportPath = str3;
        this.createTime = l10;
        this.reportSize = l11;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public String getReportName() {
        return this.reportName;
    }

    public String getReportPath() {
        return this.reportPath;
    }

    public Long getReportSize() {
        return this.reportSize;
    }

    public String getReportType() {
        return this.reportType;
    }

    public void setCreateTime(Long l10) {
        this.createTime = l10;
    }

    public void setReportName(String str) {
        this.reportName = str;
    }

    public void setReportPath(String str) {
        this.reportPath = str;
    }

    public void setReportSize(Long l10) {
        this.reportSize = l10;
    }

    public void setReportType(String str) {
        this.reportType = str;
    }
}

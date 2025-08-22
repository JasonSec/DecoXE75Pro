package com.tplink.nbu.bean.homecare;

import java.io.Serializable;
import java.util.List;

public class DpiMonthlyReportResult implements Serializable {

    /* renamed from: ad  reason: collision with root package name */
    private AdFilteringBean f57369ad;
    private AntivirusAnalysisBean antivirusAnalysis;
    private List<DpiProfileReportBean> profileReportList;
    private SmartAnalysisBean smart;

    public AdFilteringBean getAd() {
        return this.f57369ad;
    }

    public AntivirusAnalysisBean getAntivirusAnalysis() {
        return this.antivirusAnalysis;
    }

    public List<DpiProfileReportBean> getDpiProfileReportList() {
        return this.profileReportList;
    }

    public List<DpiProfileReportBean> getProfileReportList() {
        return this.profileReportList;
    }

    public SmartAnalysisBean getSmart() {
        return this.smart;
    }

    public void setAd(AdFilteringBean adFilteringBean) {
        this.f57369ad = adFilteringBean;
    }

    public void setAntivirusAnalysis(AntivirusAnalysisBean antivirusAnalysisBean) {
        this.antivirusAnalysis = antivirusAnalysisBean;
    }

    public void setProfileReportList(List<DpiProfileReportBean> list) {
        this.profileReportList = list;
    }

    public void setSmart(SmartAnalysisBean smartAnalysisBean) {
        this.smart = smartAnalysisBean;
    }
}

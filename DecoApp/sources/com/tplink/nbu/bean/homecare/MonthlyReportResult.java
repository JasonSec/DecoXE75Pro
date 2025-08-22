package com.tplink.nbu.bean.homecare;

import java.io.Serializable;

public class MonthlyReportResult implements Serializable {

    /* renamed from: ad  reason: collision with root package name */
    private AdFilteringBean f57371ad;
    private AntivirusAnalysisBean antivirusAnalysis;
    private FamilyCareAnalysisBean familyCareAnalysis;
    private SmartAnalysisBean smart;

    public AdFilteringBean getAd() {
        return this.f57371ad;
    }

    public AntivirusAnalysisBean getAntivirusAnalysis() {
        return this.antivirusAnalysis;
    }

    public FamilyCareAnalysisBean getFamilyCareAnalysis() {
        return this.familyCareAnalysis;
    }

    public SmartAnalysisBean getSmart() {
        return this.smart;
    }

    public void setAd(AdFilteringBean adFilteringBean) {
        this.f57371ad = adFilteringBean;
    }

    public void setAntivirusAnalysis(AntivirusAnalysisBean antivirusAnalysisBean) {
        this.antivirusAnalysis = antivirusAnalysisBean;
    }

    public void setFamilyCareAnalysis(FamilyCareAnalysisBean familyCareAnalysisBean) {
        this.familyCareAnalysis = familyCareAnalysisBean;
    }

    public void setSmart(SmartAnalysisBean smartAnalysisBean) {
        this.smart = smartAnalysisBean;
    }
}

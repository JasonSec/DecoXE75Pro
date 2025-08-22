package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import rd.b;

public class ParentalControlInsightAnalysisBean {
    private InsightData hasData;
    private long time;
    private String version;

    public static class InsightData {
        private boolean blockWebsite;
        private boolean onlineTime;
        private boolean visitWebsite;

        public InsightData() {
        }

        public InsightData(ProfileInsightsInfo profileInsightsInfo) {
            boolean z10 = true;
            this.onlineTime = profileInsightsInfo.getElapsedTimeList() != null && !profileInsightsInfo.getElapsedTimeList().isEmpty();
            this.blockWebsite = profileInsightsInfo.getFilterWebsiteList() != null && !profileInsightsInfo.getFilterWebsiteList().isEmpty();
            this.visitWebsite = (profileInsightsInfo.getVisitWebsiteList() == null || profileInsightsInfo.getVisitWebsiteList().isEmpty()) ? false : z10;
        }

        public InsightData(boolean z10) {
            this.onlineTime = false;
            this.blockWebsite = false;
            this.visitWebsite = z10;
        }

        public boolean isBlockWebsite() {
            return this.blockWebsite;
        }

        public boolean isOnlineTime() {
            return this.onlineTime;
        }

        public boolean isVisitWebsite() {
            return this.visitWebsite;
        }

        public void setBlockWebsite(boolean z10) {
            this.blockWebsite = z10;
        }

        public void setOnlineTime(boolean z10) {
            this.onlineTime = z10;
        }

        public void setVisitWebsite(boolean z10) {
            this.visitWebsite = z10;
        }
    }

    public ParentalControlInsightAnalysisBean() {
    }

    public ParentalControlInsightAnalysisBean(ProfileInsightsInfo profileInsightsInfo, long j10) {
        this.hasData = new InsightData(profileInsightsInfo);
        this.time = j10;
    }

    public ParentalControlInsightAnalysisBean(boolean z10, long j10) {
        this.hasData = new InsightData(z10);
        this.time = j10;
    }

    public InsightData getHasData() {
        return this.hasData;
    }

    public long getTime() {
        return this.time;
    }

    public String getVersion() {
        return this.version;
    }

    public void setHasData(InsightData insightData) {
        this.hasData = insightData;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}

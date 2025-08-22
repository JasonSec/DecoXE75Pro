package com.tplink.apps.feature.parentalcontrols.athome.bean.analysis;

import androidx.annotation.NonNull;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import rd.b;

public class ParentalControlInsightAnalysisBean {
    private InsightData hasData;
    private long time;
    private String version;

    public static class InsightData {
        private boolean blockWebsite;
        private Boolean mostUsedApp;
        private boolean onlineTime;
        private boolean visitWebsite;

        public InsightData() {
        }

        public InsightData(ProfileInsights profileInsights, boolean z10) {
            boolean z11 = true;
            this.onlineTime = profileInsights.getElapsedTimeList() != null && !profileInsights.getElapsedTimeList().isEmpty();
            this.blockWebsite = profileInsights.getFilterWebsiteList() != null && !profileInsights.getFilterWebsiteList().isEmpty();
            this.visitWebsite = profileInsights.getVisitWebsiteList() != null && !profileInsights.getVisitWebsiteList().isEmpty();
            if (z10) {
                if ((profileInsights.getMostUsedAppList() == null || profileInsights.getMostUsedAppList().isEmpty()) && (profileInsights.getMostUsedCategoryList() == null || profileInsights.getMostUsedCategoryList().isEmpty())) {
                    z11 = false;
                }
                this.mostUsedApp = Boolean.valueOf(z11);
            }
        }

        public InsightData(boolean z10) {
            this.onlineTime = false;
            this.blockWebsite = false;
            this.visitWebsite = z10;
        }

        public Boolean getMostUsedApp() {
            return this.mostUsedApp;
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

        public void setMostUsedApp(Boolean bool) {
            this.mostUsedApp = bool;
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

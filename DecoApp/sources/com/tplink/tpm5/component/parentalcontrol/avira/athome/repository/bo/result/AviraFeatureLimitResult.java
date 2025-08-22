package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class AviraFeatureLimitResult {
    private static final int INDEX_FEATURE_CUSTOM_FREE = 4;
    private static final int INDEX_FEATURE_DAILY_FREE = 2;
    private static final int INDEX_FEATURE_FREE = 2;
    private static final int INDEX_FEATURE_FREE_VISIBLE = 1;
    private static final int INDEX_FEATURE_SUPPORT = 0;
    private static final int INDEX_FEATURE_WORKDAY_FREE = 3;
    @SerializedName("family_care")
    private FamilyCareFeature familyCare;
    private String provider;

    public static class FamilyCareFeature {
        @SerializedName("bedtime")
        private int bedtimeFeatureFlag;
        @SerializedName("family_time")
        private int familyTimeFeatureFlag;
        @SerializedName("insight_date")
        private int insightDateFeatureFlag;
        @SerializedName("off_time")
        private int offtimeFeatureFlag;
        @SerializedName("reward")
        private int rewardFeatureFlag;
        @SerializedName("subscription")
        private int subscriptionFeatureFlag;
        @SerializedName("time_limits")
        private int timeLimitsFeatureFlag;

        public int getBedtimeFeatureFlag() {
            return this.bedtimeFeatureFlag;
        }

        public int getFamilyTimeFeatureFlag() {
            return this.familyTimeFeatureFlag;
        }

        public int getInsightDateFeatureFlag() {
            return this.insightDateFeatureFlag;
        }

        public int getOfftimeFeatureFlag() {
            return this.offtimeFeatureFlag;
        }

        public int getRewardFeatureFlag() {
            return this.rewardFeatureFlag;
        }

        public int getSubscriptionFeatureFlag() {
            return this.subscriptionFeatureFlag;
        }

        public int getTimeLimitsFeatureFlag() {
            return this.timeLimitsFeatureFlag;
        }

        public void setBedtimeFeatureFlag(int i10) {
            this.bedtimeFeatureFlag = i10;
        }

        public void setFamilyTimeFeatureFlag(int i10) {
            this.familyTimeFeatureFlag = i10;
        }

        public void setInsightDateFeatureFlag(int i10) {
            this.insightDateFeatureFlag = i10;
        }

        public void setOfftimeFeatureFlag(int i10) {
            this.offtimeFeatureFlag = i10;
        }

        public void setRewardFeatureFlag(int i10) {
            this.rewardFeatureFlag = i10;
        }

        public void setSubscriptionFeatureFlag(int i10) {
            this.subscriptionFeatureFlag = i10;
        }

        public void setTimeLimitsFeatureFlag(int i10) {
            this.timeLimitsFeatureFlag = i10;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Provider {
        public static final String ISP_NZVDF = "nzvdf";
        public static final String TPG = "tpg";
    }

    public static boolean isFeatureCustomFree(int i10) {
        return ((i10 >> 4) & 1) == 1;
    }

    public static boolean isFeatureDailyFree(int i10) {
        return ((i10 >> 2) & 1) == 1;
    }

    public static boolean isFeatureFree(int i10) {
        return ((i10 >> 2) & 1) == 1;
    }

    public static boolean isFeatureFreeVisible(int i10) {
        return ((i10 >> 1) & 1) == 1;
    }

    public static boolean isFeatureSupport(int i10) {
        return ((i10 >> 0) & 1) == 1;
    }

    public static boolean isFeatureWorkdayFree(int i10) {
        return ((i10 >> 3) & 1) == 1;
    }

    public FamilyCareFeature getFamilyCare() {
        return this.familyCare;
    }

    public String getProvider() {
        return this.provider;
    }

    public void setFamilyCare(FamilyCareFeature familyCareFeature) {
        this.familyCare = familyCareFeature;
    }

    public void setProvider(String str) {
        this.provider = str;
    }
}

package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class WlanCertInfoBean {
    public static final String BAND_B1_80 = "b1_80";
    public static final String BAND_B1_B2_160 = "b1b2_160";
    public static final String BAND_B4_B5_160 = "b4b5_160";
    @SerializedName("outdoor_5g_limited")
    private Outdoor5GLimitedBean outdoor5GLimited;

    public static class Outdoor5GLimitedBean {
        @SerializedName("country_code")
        private String countryCode;
        /* access modifiers changed from: private */
        @SerializedName("limited_band_list")
        public List<String> limitedBandList;
        /* access modifiers changed from: private */
        @SerializedName("limited_chanlist_160m")
        public List<Integer> limitedChannelList160m;
        /* access modifiers changed from: private */
        @SerializedName("limited_chanlist_80m")
        public List<Integer> limitedChannelList80m;
        @SerializedName("recommend_band")
        private Integer recommendBand;
        @SerializedName("recommend_bw")
        private Integer recommendBw;
        /* access modifiers changed from: private */
        @SerializedName("recommend_channels")
        public List<Integer> recommendChannels;
        /* access modifiers changed from: private */
        @SerializedName("support_list")
        public List<String> supportList;

        public String getCountryCode() {
            return this.countryCode;
        }

        public List<String> getLimitedBandList() {
            return this.limitedBandList;
        }

        public List<Integer> getLimitedChannelList160m() {
            return this.limitedChannelList160m;
        }

        public List<Integer> getLimitedChannelList80m() {
            return this.limitedChannelList80m;
        }

        public Integer getRecommendBand() {
            return this.recommendBand;
        }

        public Integer getRecommendBw() {
            return this.recommendBw;
        }

        public List<Integer> getRecommendChannels() {
            return this.recommendChannels;
        }

        public List<String> getSupportList() {
            return this.supportList;
        }

        public void setCountryCode(String str) {
            this.countryCode = str;
        }

        public void setLimitedBandList(List<String> list) {
            this.limitedBandList = list;
        }

        public void setLimitedChannelList160m(List<Integer> list) {
            this.limitedChannelList160m = list;
        }

        public void setLimitedChannelList80m(List<Integer> list) {
            this.limitedChannelList80m = list;
        }

        public void setRecommendBand(Integer num) {
            this.recommendBand = num;
        }

        public void setRecommendBw(Integer num) {
            this.recommendBw = num;
        }

        public void setRecommendChannels(List<Integer> list) {
            this.recommendChannels = list;
        }

        public void setSupportList(List<String> list) {
            this.supportList = list;
        }
    }

    public Outdoor5GLimitedBean getOutdoor5GLimited() {
        return this.outdoor5GLimited;
    }

    public Integer getRecommendChannel() {
        Outdoor5GLimitedBean outdoor5GLimitedBean = this.outdoor5GLimited;
        if (outdoor5GLimitedBean == null || outdoor5GLimitedBean.recommendChannels == null || this.outdoor5GLimited.recommendChannels.isEmpty()) {
            return 0;
        }
        return (Integer) this.outdoor5GLimited.recommendChannels.get(0);
    }

    public List<Integer> getRecommendChannelList() {
        Outdoor5GLimitedBean outdoor5GLimitedBean = this.outdoor5GLimited;
        return (outdoor5GLimitedBean == null || outdoor5GLimitedBean.recommendChannels == null) ? new ArrayList() : this.outdoor5GLimited.recommendChannels;
    }

    public boolean isTargetBandwidthLimited(String str) {
        Outdoor5GLimitedBean outdoor5GLimitedBean;
        if (str == null || (outdoor5GLimitedBean = this.outdoor5GLimited) == null || outdoor5GLimitedBean.limitedBandList == null) {
            return false;
        }
        return this.outdoor5GLimited.limitedBandList.contains(str);
    }

    public boolean isTargetBandwidthSupport(String str) {
        Outdoor5GLimitedBean outdoor5GLimitedBean;
        if (str == null || (outdoor5GLimitedBean = this.outdoor5GLimited) == null || outdoor5GLimitedBean.supportList == null) {
            return false;
        }
        return this.outdoor5GLimited.supportList.contains(str);
    }

    public boolean isTargetChannelInLimited160M(Integer num) {
        Outdoor5GLimitedBean outdoor5GLimitedBean;
        if (num == null || (outdoor5GLimitedBean = this.outdoor5GLimited) == null || outdoor5GLimitedBean.limitedChannelList160m == null) {
            return false;
        }
        return this.outdoor5GLimited.limitedChannelList160m.contains(num);
    }

    public boolean isTargetChannelInLimited80M(Integer num) {
        Outdoor5GLimitedBean outdoor5GLimitedBean;
        if (num == null || (outdoor5GLimitedBean = this.outdoor5GLimited) == null || outdoor5GLimitedBean.limitedChannelList80m == null) {
            return false;
        }
        return this.outdoor5GLimited.limitedChannelList80m.contains(num);
    }

    public boolean isTargetChannelInRecommend(Integer num) {
        Outdoor5GLimitedBean outdoor5GLimitedBean;
        if (num == null || (outdoor5GLimitedBean = this.outdoor5GLimited) == null || outdoor5GLimitedBean.recommendChannels == null) {
            return false;
        }
        return this.outdoor5GLimited.recommendChannels.contains(num);
    }

    public void setOutdoor5GLimited(Outdoor5GLimitedBean outdoor5GLimitedBean) {
        this.outdoor5GLimited = outdoor5GLimitedBean;
    }
}

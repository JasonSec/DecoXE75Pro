package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import rd.b;

public class ChannelWidthAnalysisBean {
    @SerializedName("wireless_channel_width")
    private List<ChannelWidthBandBean> channelWidth;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BandType {
        public static final String BAND2 = "band2";
        public static final String BAND5 = "band5";
        public static final String BAND6 = "band6";
    }

    public static class ChannelWidthBandBean {
        private String band;
        private Integer channel;
        @SerializedName("channel_width")
        private Integer channelWidth;
        @SerializedName("notice_type")
        private String noticeType;

        public ChannelWidthBandBean() {
        }

        public ChannelWidthBandBean(String str, WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
            this.band = str;
            this.channelWidth = wirelessBandwidthSwitchBean.getBandwidth();
            this.channel = wirelessBandwidthSwitchBean.getChannel();
        }

        public ChannelWidthBandBean(String str, String str2) {
            this.band = str;
            this.noticeType = str2;
        }

        public String getBand() {
            return this.band;
        }

        public Integer getChannel() {
            return this.channel;
        }

        public Integer getChannelWidth() {
            return this.channelWidth;
        }

        public String getNoticeType() {
            return this.noticeType;
        }

        public void setBand(String str) {
            this.band = str;
        }

        public void setChannel(Integer num) {
            this.channel = num;
        }

        public void setChannelWidth(Integer num) {
            this.channelWidth = num;
        }

        public void setNoticeType(String str) {
            this.noticeType = str;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface NoticeType {
        public static final String MESH = "mesh";
        public static final String RADAR = "radar";
    }

    public ChannelWidthAnalysisBean() {
    }

    public ChannelWidthAnalysisBean(List<ChannelWidthBandBean> list) {
        this.channelWidth = list;
    }

    public List<ChannelWidthBandBean> getChannelWidth() {
        return this.channelWidth;
    }

    public void setChannelWidth(List<ChannelWidthBandBean> list) {
        this.channelWidth = list;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}

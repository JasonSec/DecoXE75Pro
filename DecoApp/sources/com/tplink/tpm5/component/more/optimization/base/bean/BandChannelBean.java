package com.tplink.tpm5.component.more.optimization.base.bean;

import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class BandChannelBean implements Serializable {
    private String band;
    private int channel;
    private String channelStatus;
    private String content;
    private String contentDescription;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BandChannelStatus {
        public static final String DETECTING = "detecting";
        public static final String OPTIMIZED = "optimized";
        public static final String OPTIMIZING = "optimizing";
        public static final String PERFECT = "perfect";
        public static final String TO_BE_OPTIMIZED = "to_be_optimized";
        public static final String WAITING = "waiting";
    }

    public BandChannelBean() {
    }

    public BandChannelBean(BandChannelBean bandChannelBean) {
        this.band = bandChannelBean.band;
        this.content = bandChannelBean.content;
        this.channel = bandChannelBean.channel;
        this.channelStatus = bandChannelBean.channelStatus;
    }

    public BandChannelBean(String str, String str2, int i10, String str3) {
        this.band = str;
        this.content = str2;
        this.channel = i10;
        this.channelStatus = str3;
    }

    public String getBand() {
        return this.band;
    }

    public int getChannel() {
        return this.channel;
    }

    public String getChannelStatus() {
        return this.channelStatus;
    }

    public String getContent() {
        return this.content;
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public void setBand(String str) {
        this.band = str;
    }

    public void setChannel(int i10) {
        this.channel = i10;
    }

    public void setChannelStatus(String str) {
        this.channelStatus = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }
}

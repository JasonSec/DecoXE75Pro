package com.tplink.tpm5.component.more.wireless.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class WirelessBandwidthSwitchBean implements Serializable {
    @SerializedName("auto_bandwidth")
    private Boolean autoBandwidth;
    @SerializedName("auto_channel")
    private Boolean autoChannel;
    @SerializedName("auto_switch")
    private Boolean autoSwitch;
    private Integer bandwidth;
    @SerializedName("bandwidth240_status")
    private String bandwidth240Status;
    @SerializedName("channel")
    private Integer channel;
    @SerializedName("band2_4")
    private WirelessBandwidthSwitchBean channelWidth2G4;
    @SerializedName("band5")
    private WirelessBandwidthSwitchBean channelWidth5G;
    @SerializedName("band5_2")
    private WirelessBandwidthSwitchBean channelWidth5G2;
    @SerializedName("band6")
    private WirelessBandwidthSwitchBean channelWidth6G;
    @SerializedName("band6_2")
    private WirelessBandwidthSwitchBean channelWidth6G2;
    @SerializedName("configured_bandwidth")
    private Integer configuredBandwidth;
    @SerializedName("notice")
    private Boolean notice;
    @SerializedName("recommend_bandwidth")
    private Integer recommendBandwidth;
    @SerializedName("support_bandwidth")
    private List<SupportChannelWidthBean> supportBandwidth;
    @SerializedName("switch_limit")
    private Boolean switchLimit;

    public static class SupportChannelWidthBean implements Serializable {
        private static final long serialVersionUID = 8564533918212879681L;
        @SerializedName("afc_channel")
        private List<Integer> afcChannel;
        @SerializedName("bandwidth")
        private Integer bandwidth;
        @SerializedName("support_channel")
        private List<Integer> supportChannel;

        public List<Integer> getAfcChannel() {
            return this.afcChannel;
        }

        public Integer getBandwidth() {
            return this.bandwidth;
        }

        public List<Integer> getSupportChannel() {
            return this.supportChannel;
        }

        public void setAfcChannel(List<Integer> list) {
            this.afcChannel = list;
        }

        public void setBandwidth(Integer num) {
            this.bandwidth = num;
        }

        public void setSupportChannel(List<Integer> list) {
            this.supportChannel = list;
        }
    }

    public WirelessBandwidthSwitchBean() {
    }

    public WirelessBandwidthSwitchBean(Boolean bool) {
        this.notice = bool;
    }

    public WirelessBandwidthSwitchBean(Boolean bool, Integer num) {
        this.autoSwitch = bool;
        this.bandwidth = num;
    }

    public WirelessBandwidthSwitchBean(Integer num) {
        this.bandwidth = num;
    }

    public List<Integer> generateSupportChannelWidth() {
        ArrayList arrayList = new ArrayList();
        List<SupportChannelWidthBean> list = this.supportBandwidth;
        if (list != null && !list.isEmpty()) {
            for (SupportChannelWidthBean bandwidth2 : this.supportBandwidth) {
                arrayList.add(bandwidth2.getBandwidth());
            }
            Collections.sort(arrayList, Collections.reverseOrder());
        }
        return arrayList;
    }

    public Boolean getAutoBandwidth() {
        return this.autoBandwidth;
    }

    public Boolean getAutoChannel() {
        return this.autoChannel;
    }

    public Boolean getAutoSwitch() {
        return this.autoSwitch;
    }

    public Integer getBandwidth() {
        return this.bandwidth;
    }

    public String getBandwidth240Status() {
        return this.bandwidth240Status;
    }

    public Integer getChannel() {
        return this.channel;
    }

    public WirelessBandwidthSwitchBean getChannelWidth2G4() {
        return this.channelWidth2G4;
    }

    public WirelessBandwidthSwitchBean getChannelWidth5G() {
        return this.channelWidth5G;
    }

    public WirelessBandwidthSwitchBean getChannelWidth5G2() {
        return this.channelWidth5G2;
    }

    public WirelessBandwidthSwitchBean getChannelWidth6G() {
        return this.channelWidth6G;
    }

    public WirelessBandwidthSwitchBean getChannelWidth6G2() {
        return this.channelWidth6G2;
    }

    public int getChannelWidthDown5GNotice() {
        List<Integer> generateSupportChannelWidth;
        if (!Boolean.TRUE.equals(this.notice) || (generateSupportChannelWidth = generateSupportChannelWidth()) == null || generateSupportChannelWidth.isEmpty()) {
            return 0;
        }
        return Objects.equals((Integer) Collections.max(generateSupportChannelWidth), this.bandwidth) ? 1 : -1;
    }

    public Integer getConfiguredBandwidth() {
        return this.configuredBandwidth;
    }

    public Boolean getNotice() {
        return this.notice;
    }

    public Integer getRecommendBandwidth() {
        return this.recommendBandwidth;
    }

    public List<SupportChannelWidthBean> getSupportBandwidth() {
        return this.supportBandwidth;
    }

    public Boolean getSwitchLimit() {
        return this.switchLimit;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0030, code lost:
        r0 = r2.channelWidth6G;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0040, code lost:
        r0 = r2.channelWidth6G2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r0 = r2.channelWidth5G;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        r0 = r2.channelWidth5G2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean hasAnyManuallyChannel() {
        /*
            r2 = this;
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r2.channelWidth2G4
            if (r0 == 0) goto L_0x0010
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.getAutoChannel()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0050
        L_0x0010:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r2.channelWidth5G
            if (r0 == 0) goto L_0x0020
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.getAutoChannel()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0050
        L_0x0020:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r2.channelWidth5G2
            if (r0 == 0) goto L_0x0030
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.getAutoChannel()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0050
        L_0x0030:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r2.channelWidth6G
            if (r0 == 0) goto L_0x0040
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.getAutoChannel()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0050
        L_0x0040:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r2.channelWidth6G2
            if (r0 == 0) goto L_0x0052
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.getAutoChannel()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0052
        L_0x0050:
            r0 = 1
            goto L_0x0053
        L_0x0052:
            r0 = 0
        L_0x0053:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean.hasAnyManuallyChannel():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = r2.configuredBandwidth;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isBandwidthUnselectableAdjustNotice() {
        /*
            r2 = this;
            java.lang.Integer r0 = r2.bandwidth
            if (r0 == 0) goto L_0x0022
            int r0 = r0.intValue()
            r1 = 240(0xf0, float:3.36E-43)
            if (r0 == r1) goto L_0x0022
            java.lang.Integer r0 = r2.configuredBandwidth
            if (r0 == 0) goto L_0x0022
            int r0 = r0.intValue()
            if (r0 != r1) goto L_0x0022
            java.lang.String r0 = "unselectable"
            java.lang.String r1 = r2.bandwidth240Status
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0022
            r0 = 1
            goto L_0x0023
        L_0x0022:
            r0 = 0
        L_0x0023:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean.isBandwidthUnselectableAdjustNotice():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = r2.autoSwitch;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        r0 = r2.switchLimit;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isShowAutoSwitch() {
        /*
            r2 = this;
            java.lang.Integer r0 = r2.bandwidth
            if (r0 == 0) goto L_0x0022
            int r0 = r0.intValue()
            r1 = 80
            if (r0 != r1) goto L_0x0022
            java.lang.Boolean r0 = r2.autoSwitch
            if (r0 == 0) goto L_0x0022
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0022
            java.lang.Boolean r0 = r2.switchLimit
            if (r0 == 0) goto L_0x0020
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0022
        L_0x0020:
            r0 = 1
            goto L_0x0023
        L_0x0022:
            r0 = 0
        L_0x0023:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean.isShowAutoSwitch():boolean");
    }

    public void setAutoBandwidth(Boolean bool) {
        this.autoBandwidth = bool;
    }

    public void setAutoChannel(Boolean bool) {
        this.autoChannel = bool;
    }

    public void setAutoSwitch(Boolean bool) {
        this.autoSwitch = bool;
    }

    public void setBandwidth(Integer num) {
        this.bandwidth = num;
    }

    public void setBandwidth240Status(String str) {
        this.bandwidth240Status = str;
    }

    public void setChannel(Integer num) {
        this.channel = num;
    }

    public void setChannelWidth2G4(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        this.channelWidth2G4 = wirelessBandwidthSwitchBean;
    }

    public void setChannelWidth5G(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        this.channelWidth5G = wirelessBandwidthSwitchBean;
    }

    public void setChannelWidth5G2(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        this.channelWidth5G2 = wirelessBandwidthSwitchBean;
    }

    public void setChannelWidth6G(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        this.channelWidth6G = wirelessBandwidthSwitchBean;
    }

    public void setChannelWidth6G2(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        this.channelWidth6G2 = wirelessBandwidthSwitchBean;
    }

    public void setConfiguredBandwidth(Integer num) {
        this.configuredBandwidth = num;
    }

    public void setNotice(Boolean bool) {
        this.notice = bool;
    }

    public void setRecommendBandwidth(Integer num) {
        this.recommendBandwidth = num;
    }

    public void setSupportBandwidth(List<SupportChannelWidthBean> list) {
        this.supportBandwidth = list;
    }

    public void setSwitchLimit(Boolean bool) {
        this.switchLimit = bool;
    }
}

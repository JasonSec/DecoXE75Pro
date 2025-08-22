package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class BackhaulBean implements Serializable {
    @SerializedName("band2_4")
    private ChannelBean band2G4;
    @SerializedName("band5_1")
    private ChannelBean band5G1;
    @SerializedName("band5_2")
    private ChannelBean band5G2;
    @SerializedName("band60")
    private ChannelBean band60G;
    @SerializedName("band6")
    private ChannelBean band6G;
    @SerializedName("band6_2")
    private ChannelBean band6G2;

    public BackhaulBean() {
    }

    public BackhaulBean(ChannelBean channelBean, ChannelBean channelBean2, ChannelBean channelBean3, ChannelBean channelBean4, ChannelBean channelBean5) {
        this.band2G4 = channelBean;
        this.band5G1 = channelBean2;
        this.band5G2 = channelBean3;
        this.band60G = channelBean4;
        this.band6G = channelBean5;
    }

    public ChannelBean getBand2G4() {
        return this.band2G4;
    }

    public ChannelBean getBand5G1() {
        return this.band5G1;
    }

    public ChannelBean getBand5G2() {
        return this.band5G2;
    }

    public ChannelBean getBand60G() {
        return this.band60G;
    }

    public ChannelBean getBand6G() {
        return this.band6G;
    }

    public ChannelBean getBand6G2() {
        return this.band6G2;
    }

    public void setBand2G4(ChannelBean channelBean) {
        this.band2G4 = channelBean;
    }

    public void setBand5G1(ChannelBean channelBean) {
        this.band5G1 = channelBean;
    }

    public void setBand5G2(ChannelBean channelBean) {
        this.band5G2 = channelBean;
    }

    public void setBand60G(ChannelBean channelBean) {
        this.band60G = channelBean;
    }

    public void setBand6G(ChannelBean channelBean) {
        this.band6G = channelBean;
    }

    public void setBand6G2(ChannelBean channelBean) {
        this.band6G2 = channelBean;
    }
}

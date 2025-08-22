package com.tplink.tpm5.component.more.wireless.bean;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class WirelessBandCardBean implements Serializable {
    private static final long serialVersionUID = 1;
    private List<Integer> bands;
    private WirelessHostBean hostBean;
    private String title;

    @Retention(RetentionPolicy.SOURCE)
    public @interface WirelessBandType {
        public static final int BAND2 = 1;
        public static final int BAND5_1 = 2;
        public static final int BAND5_2 = 3;
        public static final int BAND6 = 4;
        public static final int BAND6_2 = 5;
    }

    public WirelessBandCardBean() {
    }

    public WirelessBandCardBean(WirelessHostBean wirelessHostBean) {
        this.hostBean = wirelessHostBean;
    }

    public boolean containsBandFrom(WirelessHostBean wirelessHostBean) {
        return this.hostBean.equals(wirelessHostBean);
    }

    public List<Integer> getBands() {
        return this.bands;
    }

    public WirelessHostBean getHostBean() {
        return this.hostBean;
    }

    public String getTitle() {
        return this.title;
    }

    public void setBands(List<Integer> list) {
        this.bands = list;
    }

    public void setHostBean(WirelessHostBean wirelessHostBean) {
        this.hostBean = wirelessHostBean;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}

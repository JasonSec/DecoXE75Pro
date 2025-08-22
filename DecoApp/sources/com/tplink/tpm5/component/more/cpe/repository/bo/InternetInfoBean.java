package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class InternetInfoBean implements Serializable {
    private String TitleNumber;
    @SerializedName("band")
    private List<String> bandList;
    @SerializedName("dial_setting")
    private CpeProfileBean cpeProfile;
    @SerializedName("local_phone_number")
    private String localPhoneNumber;
    private String location;
    @SerializedName("network_type")
    private String networkType;
    private OperatorBean operator;
    private Integer rsrp;
    private Integer rsrq;
    @SerializedName("signal_strength")
    private Integer signalStrength;
    private Float snr;
    private Long testTime;

    public InternetInfoBean() {
    }

    public InternetInfoBean(String str) {
        this.TitleNumber = str;
    }

    public void copyInternetInfo(CpeInternetInfoBean cpeInternetInfoBean) {
        if (cpeInternetInfoBean != null) {
            if (cpeInternetInfoBean.getLocalPhoneNumber() != null) {
                this.localPhoneNumber = cpeInternetInfoBean.getLocalPhoneNumber();
            }
            if (cpeInternetInfoBean.getNetworkType() != null) {
                this.networkType = cpeInternetInfoBean.getNetworkType();
            }
            if (cpeInternetInfoBean.getBandList() != null) {
                this.bandList = cpeInternetInfoBean.getBandList();
            }
            if (cpeInternetInfoBean.getRsrp() != null) {
                this.rsrp = cpeInternetInfoBean.getRsrp();
            }
            if (cpeInternetInfoBean.getRsrq() != null) {
                this.rsrq = cpeInternetInfoBean.getRsrq();
            }
            if (cpeInternetInfoBean.getSnr() != null) {
                this.snr = cpeInternetInfoBean.getSnr();
            }
            if (cpeInternetInfoBean.getSignalStrength() != null) {
                this.signalStrength = cpeInternetInfoBean.getSignalStrength();
            }
            if (cpeInternetInfoBean.getCpeProfile() != null) {
                this.cpeProfile = cpeInternetInfoBean.getCpeProfile();
            }
            if (cpeInternetInfoBean.getOperator() != null) {
                this.operator = cpeInternetInfoBean.getOperator();
            }
        }
    }

    public List<String> getBandList() {
        return this.bandList;
    }

    public CpeProfileBean getCpeProfile() {
        return this.cpeProfile;
    }

    public String getLocalPhoneNumber() {
        return this.localPhoneNumber;
    }

    public String getLocation() {
        return this.location;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public OperatorBean getOperator() {
        return this.operator;
    }

    public Integer getRsrp() {
        return this.rsrp;
    }

    public Integer getRsrq() {
        return this.rsrq;
    }

    public Integer getSignalStrength() {
        return this.signalStrength;
    }

    public Float getSnr() {
        return this.snr;
    }

    public Long getTestTime() {
        return this.testTime;
    }

    public String getTitleNumber() {
        return this.TitleNumber;
    }

    public void setBandList(List<String> list) {
        this.bandList = list;
    }

    public void setCpeProfile(CpeProfileBean cpeProfileBean) {
        this.cpeProfile = cpeProfileBean;
    }

    public void setLocalPhoneNumber(String str) {
        this.localPhoneNumber = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setOperator(OperatorBean operatorBean) {
        this.operator = operatorBean;
    }

    public void setRsrp(Integer num) {
        this.rsrp = num;
    }

    public void setRsrq(Integer num) {
        this.rsrq = num;
    }

    public void setSignalStrength(Integer num) {
        this.signalStrength = num;
    }

    public void setSnr(Float f10) {
        this.snr = f10;
    }

    public void setTestTime(Long l10) {
        this.testTime = l10;
    }

    public void setTitleNumber(String str) {
        this.TitleNumber = str;
    }
}

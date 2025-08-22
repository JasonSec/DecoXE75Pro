package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbSettingBean;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult;
import java.util.ArrayList;
import java.util.List;
import rd.b;

public class UsbStorageAnalysisBean {
    @SerializedName("authentication_enable")
    private Boolean authenticationEnable;
    @SerializedName("server_list")
    private List<ServerBean> serverList;
    @SerializedName("time_machine_enable")
    private Boolean timeMachineEnable;
    @SerializedName("time_machine_list")
    private List<TimeMachineAnalysisBean> timeMachineList;
    @SerializedName("usb_device_count")
    private Integer usbDeviceCount;

    private static class ServerBean {
        @SerializedName("device_id")
        private String deviceId;
        @SerializedName("ftp_internet_enable")
        private Boolean ftpInternetEnable;
        @SerializedName("ftp_local_enable")
        private Boolean ftpLocalEnable;
        @SerializedName("interference_reduction_enable")
        private Boolean interferenceReductionEnable;
        @SerializedName("media_server_enable")
        private Boolean mediaServerEnable;
        @SerializedName("network_neighbour_enable")
        private Boolean networkNeighbourEnable;

        private ServerBean() {
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public Boolean getFtpInternetEnable() {
            return this.ftpInternetEnable;
        }

        public Boolean getFtpLocalEnable() {
            return this.ftpLocalEnable;
        }

        public Boolean getInterferenceReductionEnable() {
            return this.interferenceReductionEnable;
        }

        public Boolean getMediaServerEnable() {
            return this.mediaServerEnable;
        }

        public Boolean getNetworkNeighbourEnable() {
            return this.networkNeighbourEnable;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setFtpInternetEnable(Boolean bool) {
            this.ftpInternetEnable = bool;
        }

        public void setFtpLocalEnable(Boolean bool) {
            this.ftpLocalEnable = bool;
        }

        public void setInterferenceReductionEnable(Boolean bool) {
            this.interferenceReductionEnable = bool;
        }

        public void setMediaServerEnable(Boolean bool) {
            this.mediaServerEnable = bool;
        }

        public void setNetworkNeighbourEnable(Boolean bool) {
            this.networkNeighbourEnable = bool;
        }

        @NonNull
        public String toString() {
            return b.a().z(this);
        }
    }

    public static class TimeMachineAnalysisBean {
        @SerializedName("device_id")
        private String deviceId;
        private boolean enable;

        public String getDeviceId() {
            return this.deviceId;
        }

        public boolean isEnable() {
            return this.enable;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setEnable(boolean z10) {
            this.enable = z10;
        }

        @NonNull
        public String toString() {
            return b.a().z(this);
        }
    }

    public UsbStorageAnalysisBean() {
    }

    public UsbStorageAnalysisBean(UsbDeviceListResult usbDeviceListResult, UsbServerInfoBean usbServerInfoBean) {
        this.usbDeviceCount = Integer.valueOf((usbDeviceListResult == null || usbDeviceListResult.getUsbDeviceList() == null) ? 0 : usbDeviceListResult.getUsbDeviceList().size());
        getUsbV1Setting(usbServerInfoBean);
    }

    public UsbStorageAnalysisBean(UsbDeviceListResult usbDeviceListResult, UsbSettingBean usbSettingBean, TimeMachineListResult timeMachineListResult) {
        this.usbDeviceCount = Integer.valueOf((usbDeviceListResult == null || usbDeviceListResult.getUsbDeviceList() == null) ? 0 : usbDeviceListResult.getUsbDeviceList().size());
        getUsbV2Settings(usbSettingBean);
        getTimeMachineInfo(timeMachineListResult);
    }

    private ServerBean getServerInfo(UsbServerInfoBean usbServerInfoBean) {
        ServerBean serverBean = new ServerBean();
        serverBean.setDeviceId(usbServerInfoBean.getDeviceId());
        if (usbServerInfoBean.getMediaServer() != null) {
            serverBean.setMediaServerEnable(Boolean.valueOf(usbServerInfoBean.getMediaServer().isEnable()));
        }
        if (usbServerInfoBean.getNetworkNeighbor() != null) {
            serverBean.setNetworkNeighbourEnable(Boolean.valueOf(usbServerInfoBean.getNetworkNeighbor().isEnable()));
        }
        if (usbServerInfoBean.getFtpLocal() != null) {
            serverBean.setFtpLocalEnable(Boolean.valueOf(usbServerInfoBean.getFtpLocal().isEnable()));
        }
        if (usbServerInfoBean.getFtpInternet() != null) {
            serverBean.setFtpInternetEnable(Boolean.valueOf(usbServerInfoBean.getFtpInternet().isEnable()));
        }
        if (usbServerInfoBean.getInterferenceReduction() != null) {
            serverBean.setInterferenceReductionEnable(Boolean.valueOf(usbServerInfoBean.getInterferenceReduction().isEnable()));
        }
        return serverBean;
    }

    private void getTimeMachineInfo(TimeMachineListResult timeMachineListResult) {
        if (timeMachineListResult != null) {
            this.timeMachineEnable = Boolean.valueOf(timeMachineListResult.isEnable());
            if (timeMachineListResult.getTimeMachineList() != null && !timeMachineListResult.getTimeMachineList().isEmpty()) {
                this.timeMachineList = new ArrayList();
                for (TimeMachineBean next : timeMachineListResult.getTimeMachineList()) {
                    TimeMachineAnalysisBean timeMachineAnalysisBean = new TimeMachineAnalysisBean();
                    timeMachineAnalysisBean.setDeviceId(next.getDeviceId());
                    timeMachineAnalysisBean.setEnable(next.isEnable());
                    this.timeMachineList.add(timeMachineAnalysisBean);
                }
            }
        }
    }

    private void getUsbV1Setting(UsbServerInfoBean usbServerInfoBean) {
        if (usbServerInfoBean != null) {
            if (usbServerInfoBean.getAuthentication() != null) {
                this.authenticationEnable = Boolean.valueOf(usbServerInfoBean.getAuthentication().isEnable());
            }
            if (this.serverList == null) {
                this.serverList = new ArrayList();
            }
            this.serverList.add(getServerInfo(usbServerInfoBean));
        }
    }

    private void getUsbV2Settings(UsbSettingBean usbSettingBean) {
        if (usbSettingBean != null) {
            if (usbSettingBean.getAuthenticationBean() != null) {
                this.authenticationEnable = Boolean.valueOf(usbSettingBean.getAuthenticationBean().isEnable());
            }
            if (usbSettingBean.getServerList() != null && !usbSettingBean.getServerList().isEmpty()) {
                for (UsbServerInfoBean next : usbSettingBean.getServerList()) {
                    if (next != null) {
                        if (this.serverList == null) {
                            this.serverList = new ArrayList();
                        }
                        this.serverList.add(getServerInfo(next));
                    }
                }
            }
        }
    }

    public Boolean getAuthenticationEnable() {
        return this.authenticationEnable;
    }

    public List<ServerBean> getServerList() {
        return this.serverList;
    }

    public Boolean getTimeMachineEnable() {
        return this.timeMachineEnable;
    }

    public Integer getUsbDeviceCount() {
        return this.usbDeviceCount;
    }

    public void setAuthenticationEnable(Boolean bool) {
        this.authenticationEnable = bool;
    }

    public void setServerList(List<ServerBean> list) {
        this.serverList = list;
    }

    public void setTimeMachineEnable(Boolean bool) {
        this.timeMachineEnable = bool;
    }

    public void setUsbDeviceCount(Integer num) {
        this.usbDeviceCount = num;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}

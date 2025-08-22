package com.tplink.tpm5.component.more.usb.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class UsbServerInfoBean implements Serializable {
    private AuthenticationBean authentication;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("ftp_internet")
    private UsbServerBean ftpInternet;
    @SerializedName("ftp_local")
    private UsbServerBean ftpLocal;
    @SerializedName("interference_reduction")
    private InterferenceReductionBean interferenceReduction;
    @SerializedName("media_server")
    private UsbServerBean mediaServer;
    @SerializedName("network_neighbour")
    private UsbServerBean networkNeighbor;
    @SerializedName("server_name")
    private String serverName;

    public UsbServerInfoBean() {
    }

    public UsbServerInfoBean(AuthenticationBean authenticationBean) {
        this.authentication = authenticationBean;
    }

    public AuthenticationBean getAuthentication() {
        return this.authentication;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public UsbServerBean getFtpInternet() {
        return this.ftpInternet;
    }

    public UsbServerBean getFtpLocal() {
        return this.ftpLocal;
    }

    public InterferenceReductionBean getInterferenceReduction() {
        return this.interferenceReduction;
    }

    public UsbServerBean getMediaServer() {
        return this.mediaServer;
    }

    public UsbServerBean getNetworkNeighbor() {
        return this.networkNeighbor;
    }

    public String getServerName() {
        return this.serverName;
    }

    public void merge(UsbServerInfoBean usbServerInfoBean) {
        if (usbServerInfoBean != null) {
            AuthenticationBean authenticationBean = this.authentication;
            if (authenticationBean != null) {
                authenticationBean.merge(usbServerInfoBean.authentication);
            } else {
                this.authentication = usbServerInfoBean.authentication;
            }
            String str = usbServerInfoBean.serverName;
            if (str != null) {
                this.serverName = str;
            }
            UsbServerBean usbServerBean = this.mediaServer;
            if (usbServerBean != null) {
                usbServerBean.merge(usbServerInfoBean.mediaServer);
            } else {
                this.mediaServer = usbServerInfoBean.mediaServer;
            }
            UsbServerBean usbServerBean2 = this.networkNeighbor;
            if (usbServerBean2 != null) {
                usbServerBean2.merge(usbServerInfoBean.networkNeighbor);
            } else {
                this.networkNeighbor = usbServerInfoBean.networkNeighbor;
            }
            UsbServerBean usbServerBean3 = this.ftpLocal;
            if (usbServerBean3 != null) {
                usbServerBean3.merge(usbServerInfoBean.ftpLocal);
            } else {
                this.ftpLocal = usbServerInfoBean.ftpLocal;
            }
            UsbServerBean usbServerBean4 = this.ftpInternet;
            if (usbServerBean4 != null) {
                usbServerBean4.merge(usbServerInfoBean.ftpInternet);
            } else {
                this.ftpInternet = usbServerInfoBean.ftpInternet;
            }
            InterferenceReductionBean interferenceReductionBean = usbServerInfoBean.interferenceReduction;
            if (interferenceReductionBean != null) {
                this.interferenceReduction = interferenceReductionBean;
            }
            String str2 = usbServerInfoBean.deviceId;
            if (str2 != null) {
                this.deviceId = str2;
            }
        }
    }

    public void setAuthentication(AuthenticationBean authenticationBean) {
        this.authentication = authenticationBean;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setFtpInternet(UsbServerBean usbServerBean) {
        this.ftpInternet = usbServerBean;
    }

    public void setFtpLocal(UsbServerBean usbServerBean) {
        this.ftpLocal = usbServerBean;
    }

    public void setInterferenceReduction(InterferenceReductionBean interferenceReductionBean) {
        this.interferenceReduction = interferenceReductionBean;
    }

    public void setMediaServer(UsbServerBean usbServerBean) {
        this.mediaServer = usbServerBean;
    }

    public void setNetworkNeighbor(UsbServerBean usbServerBean) {
        this.networkNeighbor = usbServerBean;
    }

    public void setServerName(String str) {
        this.serverName = str;
    }
}

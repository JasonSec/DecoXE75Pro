package com.tplink.tpm5.component.analysis.bean.functionusage;

import androidx.annotation.NonNull;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import java.util.List;
import rd.b;

public class CpeInternetInfoAnalysisBean {
    private String ISP;
    private String bandSelect;
    private String mobileData;
    private String networkMode;
    private String networkType;

    public CpeInternetInfoAnalysisBean() {
    }

    public CpeInternetInfoAnalysisBean(CpeInternetInfoBean cpeInternetInfoBean) {
        this.ISP = cpeInternetInfoBean.getCpeProfile() == null ? "" : cpeInternetInfoBean.getCpeProfile().getName();
        this.mobileData = (cpeInternetInfoBean.getMobileData() == null || !cpeInternetInfoBean.getMobileData().booleanValue()) ? "off" : "on";
        this.networkMode = cpeInternetInfoBean.getNetworkMode();
        if (cpeInternetInfoBean.getBandSelection() != null) {
            this.bandSelect = (cpeInternetInfoBean.getBandSelection().getAuto() == null || !cpeInternetInfoBean.getBandSelection().getAuto().booleanValue()) ? generateBand(cpeInternetInfoBean.getBandSelection().getSelectedList()) : "auto";
        } else {
            this.bandSelect = "";
        }
        this.networkType = cpeInternetInfoBean.getNetworkType();
    }

    private String generateBand(List<String> list) {
        String str;
        if (list == null || list.size() == 0) {
            return "None";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 < list.size() - 1) {
                sb2.append(list.get(i10));
                str = AppInfo.f17638o;
            } else {
                str = list.get(i10);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public String getBandSelect() {
        return this.bandSelect;
    }

    public String getISP() {
        return this.ISP;
    }

    public String getMobileData() {
        return this.mobileData;
    }

    public String getNetworkMode() {
        return this.networkMode;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public void setBandSelect(String str) {
        this.bandSelect = str;
    }

    public void setISP(String str) {
        this.ISP = str;
    }

    public void setMobileData(String str) {
        this.mobileData = str;
    }

    public void setNetworkMode(String str) {
        this.networkMode = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}

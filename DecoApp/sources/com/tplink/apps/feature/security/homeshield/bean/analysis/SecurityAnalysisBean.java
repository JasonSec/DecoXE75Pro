package com.tplink.apps.feature.security.homeshield.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.p;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.tpm5.component.analysis.a;
import java.util.List;
import n8.c;

public class SecurityAnalysisBean {
    private AntivirusAnalysisBean antivirus;
    private Boolean isAuto;
    private Boolean isComplete;
    private NetworkSecurityAnalysisBean networkSecurity;
    private String riskCount;
    private long time;
    private String tipsCount;

    public static class AntivirusAnalysisBean {
        @SerializedName("intrusion_prevention")
        private ProtectionBean intrusionPrevention;
        @SerializedName("iot_protection")
        private ProtectionBean iotProtection;
        @SerializedName("web_protection")
        private ProtectionBean webProtection;

        public AntivirusAnalysisBean() {
        }

        public AntivirusAnalysisBean(boolean z10, AntivirusModel antivirusModel) {
            if (z10) {
                String str = a.c.f59362f1;
                if (antivirusModel != null) {
                    this.webProtection = new ProtectionBean((antivirusModel.getWebProtection() == null || !antivirusModel.getWebProtection().getEnabled()) ? str : a.c.f59356e1);
                    this.iotProtection = new ProtectionBean((antivirusModel.getIotPrevention() == null || !antivirusModel.getIotPrevention().getEnabled()) ? str : a.c.f59356e1);
                    if (antivirusModel.getIntrusionPrevention() != null && antivirusModel.getIntrusionPrevention().getEnabled()) {
                        str = a.c.f59356e1;
                    }
                    this.intrusionPrevention = new ProtectionBean(str);
                    return;
                }
                this.webProtection = new ProtectionBean(str);
                this.iotProtection = new ProtectionBean(str);
                this.intrusionPrevention = new ProtectionBean(str);
                return;
            }
            this.webProtection = new ProtectionBean(a.c.f59344c1);
            this.iotProtection = new ProtectionBean(a.c.f59344c1);
            this.intrusionPrevention = new ProtectionBean(a.c.f59344c1);
        }

        public ProtectionBean getIntrusionPrevention() {
            return this.intrusionPrevention;
        }

        public ProtectionBean getIotProtection() {
            return this.iotProtection;
        }

        public ProtectionBean getWebProtection() {
            return this.webProtection;
        }

        public void setIntrusionPrevention(ProtectionBean protectionBean) {
            this.intrusionPrevention = protectionBean;
        }

        public void setIotProtection(ProtectionBean protectionBean) {
            this.iotProtection = protectionBean;
        }

        public void setWebProtection(ProtectionBean protectionBean) {
            this.webProtection = protectionBean;
        }
    }

    public static class NetworkSecurityAnalysisBean {
        private String firmwareVer;
        private String guestNetwork;
        private String guestNetwork6g;
        private String iotEncryption;
        private String iotPassword;
        private String mloEncryption;
        private String mloPassword;
        private String multiSSID;
        private String portForwarding;
        private String wifiEncryption;
        private String wifiEncryption6g;
        private String wifiPassword;
        private String wifiPassword6g;

        public NetworkSecurityAnalysisBean() {
        }

        public NetworkSecurityAnalysisBean(List<c> list, List<c> list2) {
            for (c next : list) {
                if ("port_forwarding".equals(next.w()) || "virtual_server".equals(next.w())) {
                    this.portForwarding = getSafeState(next.v());
                } else if ("firmware_ver".equals(next.w())) {
                    this.firmwareVer = getSafeState(next.v());
                }
            }
            for (c next2 : list2) {
                if ("wifi_password".equals(next2.w())) {
                    this.wifiPassword = getWirelessEncryptionStrength(next2.q());
                } else if ("guest_network".equals(next2.w())) {
                    this.guestNetwork = getSafeState(next2.v());
                } else if ("wireless_encryption".equals(next2.w())) {
                    this.wifiEncryption = next2.B();
                } else if ("wifi_password_6g".equals(next2.w())) {
                    this.wifiPassword6g = getWirelessEncryptionStrength(next2.q());
                } else if ("wireless_encryption_6g".equals(next2.w())) {
                    this.wifiEncryption6g = getSafeState(next2.v());
                } else if ("guest_network_6g".equals(next2.w())) {
                    this.guestNetwork6g = getSafeState(next2.v());
                } else if ("wifi_password_mlo".equals(next2.w())) {
                    this.mloPassword = getWirelessEncryptionStrength(next2.q());
                } else if ("wireless_encryption_mlo".equals(next2.w())) {
                    this.mloEncryption = next2.B();
                } else if ("wifi_password_iot".equals(next2.w())) {
                    this.iotPassword = getWirelessEncryptionStrength(next2.q());
                } else if ("wireless_encryption_iot".equals(next2.w())) {
                    this.iotEncryption = next2.B();
                } else if ("multi_ssid".equals(next2.w())) {
                    this.multiSSID = getSafeState(next2.v());
                }
            }
        }

        private int getMinScore(List<p> list) {
            if (list == null || list.isEmpty()) {
                return -1;
            }
            int i10 = -1;
            for (p k10 : list) {
                int k11 = k10.k();
                if (i10 == -1 || i10 > k11) {
                    i10 = k11;
                }
            }
            return i10;
        }

        private String getSafeState(String str) {
            return "safe".equals(str) ? "safe" : "unsafe";
        }

        private String getWirelessEncryptionStrength(List<p> list) {
            int minScore = getMinScore(list);
            return minScore <= 20 ? DeviceTopologyBean.PlcSignal.WEAK : minScore <= 40 ? "medium" : DeviceTopologyBean.PlcSignal.STRONG;
        }

        public String getFirmwareVer() {
            return this.firmwareVer;
        }

        public String getGuestNetwork() {
            return this.guestNetwork;
        }

        public String getGuestNetwork6g() {
            return this.guestNetwork6g;
        }

        public String getIotEncryption() {
            return this.iotEncryption;
        }

        public String getIotPassword() {
            return this.iotPassword;
        }

        public String getMloEncryption() {
            return this.mloEncryption;
        }

        public String getMloPassword() {
            return this.mloPassword;
        }

        public String getMultiSSID() {
            return this.multiSSID;
        }

        public String getPortForwarding() {
            return this.portForwarding;
        }

        public String getWifiEncryption() {
            return this.wifiEncryption;
        }

        public String getWifiEncryption6g() {
            return this.wifiEncryption6g;
        }

        public String getWifiPassword() {
            return this.wifiPassword;
        }

        public String getWifiPassword6g() {
            return this.wifiPassword6g;
        }

        public void setFirmwareVer(String str) {
            this.firmwareVer = str;
        }

        public void setGuestNetwork(String str) {
            this.guestNetwork = str;
        }

        public void setGuestNetwork6g(String str) {
            this.guestNetwork6g = str;
        }

        public void setIotEncryption(String str) {
            this.iotEncryption = str;
        }

        public void setIotPassword(String str) {
            this.iotPassword = str;
        }

        public void setMloEncryption(String str) {
            this.mloEncryption = str;
        }

        public void setMloPassword(String str) {
            this.mloPassword = str;
        }

        public void setMultiSSID(String str) {
            this.multiSSID = str;
        }

        public void setPortForwarding(String str) {
            this.portForwarding = str;
        }

        public void setWifiEncryption(String str) {
            this.wifiEncryption = str;
        }

        public void setWifiEncryption6g(String str) {
            this.wifiEncryption6g = str;
        }

        public void setWifiPassword(String str) {
            this.wifiPassword = str;
        }

        public void setWifiPassword6g(String str) {
            this.wifiPassword6g = str;
        }
    }

    public static class ProtectionBean {
        private String status;

        public ProtectionBean() {
        }

        public ProtectionBean(String str) {
            this.status = str;
        }

        public String getStatus() {
            return this.status;
        }

        public void setStatus(String str) {
            this.status = str;
        }
    }

    public AntivirusAnalysisBean getAntivirus() {
        return this.antivirus;
    }

    public Boolean getAutoScan() {
        return this.isAuto;
    }

    public Boolean getComplete() {
        return this.isComplete;
    }

    public NetworkSecurityAnalysisBean getNetworkSecurity() {
        return this.networkSecurity;
    }

    public String getRiskCount() {
        return this.riskCount;
    }

    public long getTime() {
        return this.time;
    }

    public String getTipsCount() {
        return this.tipsCount;
    }

    public void setAntivirus(AntivirusAnalysisBean antivirusAnalysisBean) {
        this.antivirus = antivirusAnalysisBean;
    }

    public void setAutoScan(Boolean bool) {
        this.isAuto = bool;
    }

    public void setComplete(Boolean bool) {
        this.isComplete = bool;
    }

    public void setNetworkSecurity(NetworkSecurityAnalysisBean networkSecurityAnalysisBean) {
        this.networkSecurity = networkSecurityAnalysisBean;
    }

    public void setRiskCount(String str) {
        this.riskCount = str;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setTipsCount(String str) {
        this.tipsCount = str;
    }
}

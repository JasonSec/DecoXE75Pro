package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class AppLaunchLoadingAnalysisBean {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("fail_reason")
    private String failReason;
    @SerializedName("fw_ver")
    private String firmwareVersion;
    @SerializedName("timestamp_record")
    private TimestampRecord timestampRecord;

    public static class TimestampRecord {
        private Long dashboard;
        private Long launch;
        @SerializedName("manual_login")
        private Long manualLogin;
        private Long network;
        @SerializedName("network_list")
        private Long networkList;
        private Long tmp;

        private void clearEvent(String str) {
            if (!"tmp".equals(str)) {
                if (AppLaunchTrace.EVENT_LAUNCH.equals(str)) {
                    setManualLogin((Long) null);
                } else if (!AppLaunchTrace.EVENT_LOGIN.equals(str)) {
                    if (!AppLaunchTrace.EVENT_NETWORK_LIST.equals(str)) {
                        if (!"dashboard".equals(str)) {
                            if (!"network".equals(str)) {
                                return;
                            }
                            setTmp((Long) null);
                        }
                        setNetwork((Long) null);
                        setTmp((Long) null);
                    }
                    setDashboard((Long) null);
                    setNetwork((Long) null);
                    setTmp((Long) null);
                }
                setNetworkList((Long) null);
                setDashboard((Long) null);
                setNetwork((Long) null);
                setTmp((Long) null);
            }
        }

        public void addEvent(String str, long j10) {
            clearEvent(str);
            if (AppLaunchTrace.EVENT_LAUNCH.equals(str)) {
                this.launch = Long.valueOf(j10);
            } else if (AppLaunchTrace.EVENT_LOGIN.equals(str)) {
                this.manualLogin = Long.valueOf(j10);
            } else if (AppLaunchTrace.EVENT_NETWORK_LIST.equals(str)) {
                this.networkList = Long.valueOf(j10);
            } else if ("dashboard".equals(str)) {
                this.dashboard = Long.valueOf(j10);
            } else if ("network".equals(str)) {
                this.network = Long.valueOf(j10);
            } else if ("tmp".equals(str)) {
                this.tmp = Long.valueOf(j10);
            }
        }

        public TimestampRecord copy() {
            TimestampRecord timestampRecord = new TimestampRecord();
            timestampRecord.setLaunch(this.launch);
            timestampRecord.setManualLogin(this.manualLogin);
            timestampRecord.setNetworkList(this.networkList);
            timestampRecord.setDashboard(this.dashboard);
            timestampRecord.setNetwork(this.network);
            timestampRecord.setTmp(this.tmp);
            return timestampRecord;
        }

        public Long getDashboard() {
            return this.dashboard;
        }

        public Long getLaunch() {
            return this.launch;
        }

        public Long getManualLogin() {
            return this.manualLogin;
        }

        public Long getNetwork() {
            return this.network;
        }

        public Long getNetworkList() {
            return this.networkList;
        }

        public Long getTmp() {
            return this.tmp;
        }

        public boolean isContainEvent(String str) {
            if (AppLaunchTrace.EVENT_LAUNCH.equals(str)) {
                return this.launch == null;
            }
            if (AppLaunchTrace.EVENT_LOGIN.equals(str)) {
                return this.manualLogin == null;
            }
            if (AppLaunchTrace.EVENT_NETWORK_LIST.equals(str)) {
                return this.networkList == null;
            }
            if ("dashboard".equals(str)) {
                return this.dashboard == null;
            }
            if ("network".equals(str)) {
                return this.network == null;
            }
            if ("tmp".equals(str)) {
                return this.tmp == null;
            }
            return false;
        }

        public void setDashboard(Long l10) {
            this.dashboard = l10;
        }

        public void setLaunch(Long l10) {
            this.launch = l10;
        }

        public void setManualLogin(Long l10) {
            this.manualLogin = l10;
        }

        public void setNetwork(Long l10) {
            this.network = l10;
        }

        public void setNetworkList(Long l10) {
            this.networkList = l10;
        }

        public void setTmp(Long l10) {
            this.tmp = l10;
        }
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getFailReason() {
        return this.failReason;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public TimestampRecord getTimestampRecord() {
        return this.timestampRecord;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setFirmwareVersion(String str) {
        this.firmwareVersion = str;
    }

    public void setTimestampRecord(TimestampRecord timestampRecord2) {
        this.timestampRecord = timestampRecord2;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}

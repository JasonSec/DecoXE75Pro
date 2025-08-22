package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.SerializedName;

public class SystemLocationBean {
    @SerializedName("set_dev_location")
    private DeviceLocationBean deviceLocationBean;

    public static class DeviceLocationBean {
        @SerializedName("is_support_int")
        private boolean isSupportInt;
        private Double latitude;
        @SerializedName("latitude_i")
        private int latitudeInt;
        private Double longitude;
        @SerializedName("longitude_i")
        private int longitudeInt;

        public DeviceLocationBean() {
            this.latitudeInt = 0;
            this.longitudeInt = 0;
            Double valueOf = Double.valueOf(0.0d);
            this.latitude = valueOf;
            this.longitude = valueOf;
        }

        public DeviceLocationBean(int i10, int i11) {
            this.latitudeInt = i10;
            this.longitudeInt = i11;
        }

        public DeviceLocationBean(Double d10, Double d11) {
            this.latitude = d10;
            this.longitude = d11;
        }

        public Double getLatitude() {
            return this.latitude;
        }

        public int getLatitudeInt() {
            return this.latitudeInt;
        }

        public Double getLongitude() {
            return this.longitude;
        }

        public int getLongitudeInt() {
            return this.longitudeInt;
        }

        public boolean isSupportInt() {
            return this.isSupportInt;
        }

        public void setLatitude(Double d10) {
            this.latitude = d10;
        }

        public void setLatitudeInt(int i10) {
            this.latitudeInt = i10;
        }

        public void setLongitude(Double d10) {
            this.longitude = d10;
        }

        public void setLongitudeInt(int i10) {
            this.longitudeInt = i10;
        }

        public void setSupportInt(boolean z10) {
            this.isSupportInt = z10;
        }
    }

    public SystemLocationBean() {
    }

    public SystemLocationBean(DeviceLocationBean deviceLocationBean2) {
        this.deviceLocationBean = deviceLocationBean2;
    }

    public DeviceLocationBean getDeviceLocationBean() {
        return this.deviceLocationBean;
    }

    public void setDeviceLocationBean(DeviceLocationBean deviceLocationBean2) {
        this.deviceLocationBean = deviceLocationBean2;
    }
}

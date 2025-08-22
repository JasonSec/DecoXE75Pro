package com.tplink.apps.data.iot.client.model.base;

import com.google.gson.annotations.SerializedName;

public class SystemLocationBean {
    @SerializedName("set_dev_location")
    private ClientLocationBean clientLocationBean;

    public static class ClientLocationBean {
        @SerializedName("is_support_int")
        private boolean isSupportInt;
        private Double latitude;
        @SerializedName("latitude_i")
        private int latitudeInt;
        private Double longitude;
        @SerializedName("longitude_i")
        private int longitudeInt;

        public ClientLocationBean() {
            this.latitudeInt = 0;
            this.longitudeInt = 0;
            Double valueOf = Double.valueOf(0.0d);
            this.latitude = valueOf;
            this.longitude = valueOf;
        }

        public ClientLocationBean(int i10, int i11) {
            this.latitudeInt = i10;
            this.longitudeInt = i11;
        }

        public ClientLocationBean(Double d10, Double d11) {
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

    public SystemLocationBean(ClientLocationBean clientLocationBean2) {
        this.clientLocationBean = clientLocationBean2;
    }

    public ClientLocationBean getClientLocationBean() {
        return this.clientLocationBean;
    }

    public void setClientLocationBean(ClientLocationBean clientLocationBean2) {
        this.clientLocationBean = clientLocationBean2;
    }
}

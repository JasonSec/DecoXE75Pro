package com.tplink.apps.network.kasa.bean;

import java.io.Serializable;

public class Geolocation implements Serializable {
    private Double lat;
    private Double lng;

    public static final class Builder {
        private Double lat;
        private Double lng;

        private Builder() {
        }

        public Geolocation build() {
            Geolocation geolocation = new Geolocation();
            geolocation.setLat(this.lat);
            geolocation.setLng(this.lng);
            return geolocation;
        }

        public Builder lat(Double d10) {
            this.lat = d10;
            return this;
        }

        public Builder lng(Double d10) {
            this.lng = d10;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Double getLat() {
        return this.lat;
    }

    public Double getLng() {
        return this.lng;
    }

    public void setLat(Double d10) {
        this.lat = d10;
    }

    public void setLng(Double d10) {
        this.lng = d10;
    }
}

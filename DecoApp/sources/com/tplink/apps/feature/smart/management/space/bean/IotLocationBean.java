package com.tplink.apps.feature.smart.management.space.bean;

import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import java.io.Serializable;

public class IotLocationBean implements Serializable {
    private boolean isAddLocation;
    private SpaceBean locationInfo;
    private boolean locationSelected;

    public IotLocationBean() {
        this.locationSelected = false;
    }

    public IotLocationBean(SpaceBean spaceBean, boolean z10) {
        this.locationSelected = z10;
        this.locationInfo = spaceBean;
    }

    public IotLocationBean(SpaceBean spaceBean, boolean z10, boolean z11) {
        this.locationInfo = spaceBean;
        this.locationSelected = z10;
        this.isAddLocation = z11;
    }

    public SpaceBean getLocationInfo() {
        return this.locationInfo;
    }

    public boolean getLocationSelected() {
        return this.locationSelected;
    }

    public boolean isAddLocation() {
        return this.isAddLocation;
    }

    public boolean isLocationSelected() {
        return this.locationSelected;
    }

    public void setAddLocation(boolean z10) {
        this.isAddLocation = z10;
    }

    public void setLocationInfo(SpaceBean spaceBean) {
        this.locationInfo = spaceBean;
    }

    public void setLocationSelected(boolean z10) {
        this.locationSelected = z10;
    }
}

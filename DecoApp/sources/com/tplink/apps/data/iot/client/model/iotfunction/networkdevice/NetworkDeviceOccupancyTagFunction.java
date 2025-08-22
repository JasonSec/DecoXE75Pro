package com.tplink.apps.data.iot.client.model.iotfunction.networkdevice;

import android.text.TextUtils;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotOccupancyTagStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class NetworkDeviceOccupancyTagFunction implements Serializable, Cloneable {
    private Double home_latitude;
    private Double home_longitude;
    private EnumIotOccupancyTagStatus home_state;
    private Integer home_yard;
    private Boolean is_arrival;
    private String mac;

    public NetworkDeviceOccupancyTagFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("is_arrival")) {
                this.is_arrival = Boolean.valueOf(kVar.Z("is_arrival").f());
            }
            this.home_longitude = kVar.d0("home_longitude") ? Double.valueOf(kVar.Z("home_longitude").m()) : Double.valueOf(0.0d);
            this.home_latitude = kVar.d0("home_latitude") ? Double.valueOf(kVar.Z("home_latitude").m()) : Double.valueOf(0.0d);
            this.home_yard = Integer.valueOf(kVar.d0("home_yard") ? kVar.Z("home_yard").o() : 0);
            if (kVar.d0("home_state")) {
                String G = kVar.Z("home_state").G();
                if (!TextUtils.isEmpty(G)) {
                    this.home_state = EnumIotOccupancyTagStatus.fromString(G);
                }
            }
            if (kVar.d0("mac")) {
                this.mac = kVar.Z("mac").G();
            }
        }
    }

    public NetworkDeviceOccupancyTagFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.is_arrival = Boolean.valueOf(jSONObject.optBoolean("is_arrival"));
            this.home_longitude = Double.valueOf(jSONObject.optDouble("home_longitude", 0.0d));
            this.home_latitude = Double.valueOf(jSONObject.optDouble("home_latitude", 0.0d));
            this.home_yard = Integer.valueOf(jSONObject.optInt("home_yard", 0));
            this.home_state = EnumIotOccupancyTagStatus.fromString(jSONObject.optString("home_state"));
            this.mac = jSONObject.optString("mac");
        }
    }

    public NetworkDeviceOccupancyTagFunction clone() {
        try {
            return (NetworkDeviceOccupancyTagFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NetworkDeviceOccupancyTagFunction)) {
            return false;
        }
        NetworkDeviceOccupancyTagFunction networkDeviceOccupancyTagFunction = (NetworkDeviceOccupancyTagFunction) obj;
        return c.a(this.is_arrival, networkDeviceOccupancyTagFunction.is_arrival()) && c.a(this.home_longitude, networkDeviceOccupancyTagFunction.getHome_longitude()) && c.a(this.home_latitude, networkDeviceOccupancyTagFunction.getHome_latitude()) && c.a(this.home_yard, networkDeviceOccupancyTagFunction.getHome_yard()) && c.a(this.home_state, networkDeviceOccupancyTagFunction.getHome_state()) && c.a(this.mac, networkDeviceOccupancyTagFunction.getMac());
    }

    public Double getHome_latitude() {
        return this.home_latitude;
    }

    public Double getHome_longitude() {
        return this.home_longitude;
    }

    public EnumIotOccupancyTagStatus getHome_state() {
        return this.home_state;
    }

    public Integer getHome_yard() {
        return this.home_yard;
    }

    public String getMac() {
        return this.mac;
    }

    public Boolean is_arrival() {
        return this.is_arrival;
    }

    public void setHome_latitude(double d10) {
        this.home_latitude = Double.valueOf(d10);
    }

    public void setHome_longitude(double d10) {
        this.home_longitude = Double.valueOf(d10);
    }

    public void setHome_state(EnumIotOccupancyTagStatus enumIotOccupancyTagStatus) {
        this.home_state = enumIotOccupancyTagStatus;
    }

    public void setHome_yard(int i10) {
        this.home_yard = Integer.valueOf(i10);
    }

    public void setIs_arrival(boolean z10) {
        this.is_arrival = Boolean.valueOf(z10);
    }

    public void setMac(String str) {
        this.mac = str;
    }
}

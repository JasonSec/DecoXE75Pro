package com.tplink.base.entity.wireless.wirelessdata;

import java.io.Serializable;

public class SpeedRealtimeData implements Serializable {
    public Boolean downloadComplete;
    public float speed;

    public SpeedRealtimeData() {
    }

    public SpeedRealtimeData(float f10, boolean z10) {
        this.speed = f10;
        this.downloadComplete = Boolean.valueOf(z10);
    }
}

package com.tplink.base.entity.speed;

import androidx.annotation.NonNull;
import java.io.Serializable;

public class SpeedResult implements Serializable {
    public String errorMessage;
    public SpeedTestStatue speedTestStatue;
    public Float speedValue;

    public SpeedResult(SpeedTestStatue speedTestStatue2, Float f10, String str) {
        this.speedTestStatue = speedTestStatue2;
        this.speedValue = f10;
        this.errorMessage = str;
    }

    @NonNull
    public String toString() {
        return "speedTestStatue is:" + this.speedTestStatue.toString() + ", speedValue is:" + this.speedValue + ",errorMessage is:" + this.errorMessage;
    }
}

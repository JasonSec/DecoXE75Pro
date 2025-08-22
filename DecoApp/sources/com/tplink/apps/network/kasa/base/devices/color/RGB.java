package com.tplink.apps.network.kasa.base.devices.color;

public class RGB {
    private Integer blue;
    private Integer green;
    private Integer red;

    public RGB(Integer num, Integer num2, Integer num3) {
        this.red = num;
        this.green = num2;
        this.blue = num3;
    }

    public Integer getBlue() {
        return this.blue;
    }

    public Integer getGreen() {
        return this.green;
    }

    public Integer getRed() {
        return this.red;
    }

    public void setBlue(Integer num) {
        this.blue = num;
    }

    public void setGreen(Integer num) {
        this.green = num;
    }

    public void setRed(Integer num) {
        this.red = num;
    }
}

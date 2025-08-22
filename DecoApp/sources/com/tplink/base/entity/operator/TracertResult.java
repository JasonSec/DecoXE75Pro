package com.tplink.base.entity.operator;

import java.io.Serializable;

public class TracertResult implements Serializable {
    public Boolean isFinish;
    public String respondIp;
    public Float[] rtt;
    public Integer ttl;

    public TracertResult(String str, Float[] fArr, Integer num, Boolean bool) {
        this.respondIp = str;
        this.rtt = fArr;
        this.ttl = num;
        this.isFinish = bool;
    }
}

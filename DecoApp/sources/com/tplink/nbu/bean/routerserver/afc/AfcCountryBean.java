package com.tplink.nbu.bean.routerserver.afc;

import java.util.List;

public class AfcCountryBean {
    private long nextQueryInterval;
    private List<String> supportCountries;

    public AfcCountryBean() {
    }

    public AfcCountryBean(List<String> list, long j10) {
        this.supportCountries = list;
        this.nextQueryInterval = j10;
    }

    public long getNextQueryInterval() {
        return this.nextQueryInterval;
    }

    public List<String> getSupportCountries() {
        return this.supportCountries;
    }

    public void setNextQueryInterval(long j10) {
        this.nextQueryInterval = j10;
    }

    public void setSupportCountries(List<String> list) {
        this.supportCountries = list;
    }
}

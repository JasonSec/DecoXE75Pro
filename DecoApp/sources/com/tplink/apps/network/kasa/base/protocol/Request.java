package com.tplink.apps.network.kasa.base.protocol;

public abstract class Request {
    private String uri = getClass().getName();

    public abstract String getMethod();
}

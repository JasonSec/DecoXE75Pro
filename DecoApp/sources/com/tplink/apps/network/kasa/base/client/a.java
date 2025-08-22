package com.tplink.apps.network.kasa.base.client;

import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.bean.IOTContext;

public abstract class a implements c<TPDeviceResponse> {

    /* renamed from: a  reason: collision with root package name */
    protected IOTRequest f44089a;

    /* renamed from: b  reason: collision with root package name */
    protected IOTContext f44090b = null;

    /* renamed from: c  reason: collision with root package name */
    protected Object f44091c;

    public a(IOTRequest iOTRequest, Object obj) {
        this.f44089a = iOTRequest;
        this.f44090b = iOTRequest.getIotContext();
        this.f44091c = obj;
    }

    /* renamed from: a */
    public TPDeviceResponse call() {
        return (TPDeviceResponse) e();
    }
}

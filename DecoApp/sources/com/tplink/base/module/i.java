package com.tplink.base.module;

import com.tplink.base.module.m;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f45197a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConnectionIpInfoResult f45198b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ m.e f45199c;

    public /* synthetic */ i(m mVar, ConnectionIpInfoResult connectionIpInfoResult, m.e eVar) {
        this.f45197a = mVar;
        this.f45198b = connectionIpInfoResult;
        this.f45199c = eVar;
    }

    public final void run() {
        this.f45197a.t(this.f45198b, this.f45199c);
    }
}

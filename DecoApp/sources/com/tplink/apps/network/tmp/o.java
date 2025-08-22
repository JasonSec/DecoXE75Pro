package com.tplink.apps.network.tmp;

import com.tplink.apps.network.tmp.bean.AppRequest;
import java.util.concurrent.Callable;

public final /* synthetic */ class o implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppClient f44988a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppRequest f44989b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Class f44990c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f44991d;

    public /* synthetic */ o(AppClient appClient, AppRequest appRequest, Class cls, long j10) {
        this.f44988a = appClient;
        this.f44989b = appRequest;
        this.f44990c = cls;
        this.f44991d = j10;
    }

    public final Object call() {
        return AppClient.o0(this.f44988a, this.f44989b, this.f44990c, this.f44991d);
    }
}

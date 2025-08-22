package com.tplink.apps.network.tapo.transport.http;

import com.tplink.apps.network.tapo.transport.http.cookie.CookieStore;
import com.tplink.cloud.core.https.c;
import java.io.InputStream;
import retrofit2.adapter.rxjava2.g;
import retrofit2.converter.gson.a;
import retrofit2.t;

public class IotRetrofitFactory implements c.a {
    private CookieStore cookieStore;
    private String hostUrl;

    public IotRetrofitFactory(CookieStore cookieStore2, String str) {
        this.cookieStore = cookieStore2;
        this.hostUrl = str;
    }

    public t create() {
        return new t.b().c(this.hostUrl).j(new RetrofitFactory((InputStream) null).create(this.hostUrl, this.cookieStore)).b(a.f()).a(g.d()).f();
    }
}

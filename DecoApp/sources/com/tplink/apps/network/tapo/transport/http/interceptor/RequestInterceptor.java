package com.tplink.apps.network.tapo.transport.http.interceptor;

import androidx.annotation.NonNull;
import java.io.IOException;
import ok.a;
import okhttp3.d0;
import okhttp3.w;

public class RequestInterceptor implements w {
    private static final String ACCEPT_FIELD_NAME = "Accept";
    private static final String ACCEPT_FIELD_VALUE = "application/json";
    private static final String REFERER_FIELD_NAME = "Referer";
    private static final String REQUEST_BY_APP_FIELD_NAME = "requestByApp";
    private final String baseUrl;

    public RequestInterceptor(String str) {
        this.baseUrl = str;
    }

    @NonNull
    public d0 intercept(@NonNull w.a aVar) throws IOException {
        return aVar.c(aVar.m().h().a("Referer", this.baseUrl).a("Accept", "application/json").a(REQUEST_BY_APP_FIELD_NAME, a.f87262g).b());
    }
}

package com.tplink.cloud.https;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

public final /* synthetic */ class s implements HostnameVerifier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f45970a;

    public /* synthetic */ s(u uVar) {
        this.f45970a = uVar;
    }

    public final boolean verify(String str, SSLSession sSLSession) {
        return this.f45970a.c(str, sSLSession);
    }
}

package com.tplink.tpm5.util.glide;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

public final /* synthetic */ class e implements HostnameVerifier {
    public final boolean verify(String str, SSLSession sSLSession) {
        return HttpsUrlGlideModule.f(str, sSLSession);
    }
}

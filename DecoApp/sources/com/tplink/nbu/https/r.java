package com.tplink.nbu.https;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

public final /* synthetic */ class r implements HostnameVerifier {
    public final boolean verify(String str, SSLSession sSLSession) {
        return s.o(str, sSLSession);
    }
}

package io.netty.handler.codec.http;

import androidx.webkit.ProxyConfig;
import io.netty.util.AsciiString;
import jcifs.https.a;

public final class HttpScheme {
    public static final HttpScheme HTTP = new HttpScheme(80, ProxyConfig.f15134c);
    public static final HttpScheme HTTPS = new HttpScheme(a.f91020h, "https");
    private final AsciiString name;
    private final int port;

    private HttpScheme(int i10, String str) {
        this.port = i10;
        this.name = AsciiString.cached(str);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpScheme)) {
            return false;
        }
        HttpScheme httpScheme = (HttpScheme) obj;
        return httpScheme.port() == this.port && httpScheme.name().equals(this.name);
    }

    public int hashCode() {
        return (this.port * 31) + this.name.hashCode();
    }

    public AsciiString name() {
        return this.name;
    }

    public int port() {
        return this.port;
    }

    public String toString() {
        return this.name.toString();
    }
}

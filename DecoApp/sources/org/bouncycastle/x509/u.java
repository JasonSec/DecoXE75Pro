package org.bouncycastle.x509;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Collection;
import org.bouncycastle.x509.util.StreamParsingException;
import org.bouncycastle.x509.util.b;
import org.bouncycastle.x509.w;

public class u implements b {

    /* renamed from: a  reason: collision with root package name */
    private Provider f102537a;

    /* renamed from: b  reason: collision with root package name */
    private v f102538b;

    private u(Provider provider, v vVar) {
        this.f102537a = provider;
        this.f102538b = vVar;
    }

    private static u b(w.a aVar) {
        return new u(aVar.b(), (v) aVar.a());
    }

    public static u c(String str) throws NoSuchParserException {
        try {
            return b(w.g("X509StreamParser", str));
        } catch (NoSuchAlgorithmException e10) {
            throw new NoSuchParserException(e10.getMessage());
        }
    }

    public static u d(String str, String str2) throws NoSuchParserException, NoSuchProviderException {
        return e(str, w.i(str2));
    }

    public static u e(String str, Provider provider) throws NoSuchParserException {
        try {
            return b(w.h("X509StreamParser", str, provider));
        } catch (NoSuchAlgorithmException e10) {
            throw new NoSuchParserException(e10.getMessage());
        }
    }

    public Collection a() throws StreamParsingException {
        return this.f102538b.c();
    }

    public Provider f() {
        return this.f102537a;
    }

    public void g(InputStream inputStream) {
        this.f102538b.a(inputStream);
    }

    public void h(byte[] bArr) {
        this.f102538b.a(new ByteArrayInputStream(bArr));
    }

    public Object read() throws StreamParsingException {
        return this.f102538b.b();
    }
}

package org.bouncycastle.jcajce;

import java.io.OutputStream;
import java.security.KeyStore;
import org.bouncycastle.crypto.util.j;

public class a implements KeyStore.LoadStoreParameter {

    /* renamed from: a  reason: collision with root package name */
    private final KeyStore.ProtectionParameter f22258a;

    /* renamed from: b  reason: collision with root package name */
    private final j f22259b;

    /* renamed from: c  reason: collision with root package name */
    private OutputStream f22260c;

    public a(OutputStream outputStream, j jVar, KeyStore.ProtectionParameter protectionParameter) {
        this.f22260c = outputStream;
        this.f22259b = jVar;
        this.f22258a = protectionParameter;
    }

    public a(OutputStream outputStream, j jVar, char[] cArr) {
        this(outputStream, jVar, (KeyStore.ProtectionParameter) new KeyStore.PasswordProtection(cArr));
    }

    public OutputStream a() {
        return this.f22260c;
    }

    public j b() {
        return this.f22259b;
    }

    public KeyStore.ProtectionParameter getProtectionParameter() {
        return this.f22258a;
    }
}

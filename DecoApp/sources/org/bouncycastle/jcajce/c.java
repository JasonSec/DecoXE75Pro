package org.bouncycastle.jcajce;

import java.io.OutputStream;
import java.security.KeyStore;

public class c implements KeyStore.LoadStoreParameter {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f22264a;

    /* renamed from: b  reason: collision with root package name */
    private final KeyStore.ProtectionParameter f22265b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f22266c;

    public c(OutputStream outputStream, KeyStore.ProtectionParameter protectionParameter) {
        this(outputStream, protectionParameter, false);
    }

    public c(OutputStream outputStream, KeyStore.ProtectionParameter protectionParameter, boolean z10) {
        this.f22264a = outputStream;
        this.f22265b = protectionParameter;
        this.f22266c = z10;
    }

    public c(OutputStream outputStream, char[] cArr) {
        this(outputStream, cArr, false);
    }

    public c(OutputStream outputStream, char[] cArr, boolean z10) {
        this(outputStream, (KeyStore.ProtectionParameter) new KeyStore.PasswordProtection(cArr), z10);
    }

    public OutputStream a() {
        return this.f22264a;
    }

    public boolean b() {
        return this.f22266c;
    }

    public KeyStore.ProtectionParameter getProtectionParameter() {
        return this.f22265b;
    }
}

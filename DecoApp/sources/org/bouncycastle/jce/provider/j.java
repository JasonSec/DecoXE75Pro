package org.bouncycastle.jce.provider;

import java.io.OutputStream;
import java.security.KeyStore;

public class j implements KeyStore.LoadStoreParameter {

    /* renamed from: a  reason: collision with root package name */
    private OutputStream f99718a;

    /* renamed from: b  reason: collision with root package name */
    private KeyStore.ProtectionParameter f99719b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f99720c;

    public OutputStream a() {
        return this.f99718a;
    }

    public boolean b() {
        return this.f99720c;
    }

    public void c(OutputStream outputStream) {
        this.f99718a = outputStream;
    }

    public void d(char[] cArr) {
        this.f99719b = new KeyStore.PasswordProtection(cArr);
    }

    public void e(KeyStore.ProtectionParameter protectionParameter) {
        this.f99719b = protectionParameter;
    }

    public void f(boolean z10) {
        this.f99720c = z10;
    }

    public KeyStore.ProtectionParameter getProtectionParameter() {
        return this.f99719b;
    }
}

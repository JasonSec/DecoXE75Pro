package org.bouncycastle.jcajce;

import java.io.InputStream;
import java.io.OutputStream;
import java.security.KeyStore;

public class b implements KeyStore.LoadStoreParameter {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f22261a;

    /* renamed from: b  reason: collision with root package name */
    private final OutputStream f22262b;

    /* renamed from: c  reason: collision with root package name */
    private final KeyStore.ProtectionParameter f22263c;

    b(InputStream inputStream, OutputStream outputStream, KeyStore.ProtectionParameter protectionParameter) {
        this.f22261a = inputStream;
        this.f22262b = outputStream;
        this.f22263c = protectionParameter;
    }

    public b(InputStream inputStream, KeyStore.ProtectionParameter protectionParameter) {
        this(inputStream, (OutputStream) null, protectionParameter);
    }

    public b(InputStream inputStream, char[] cArr) {
        this(inputStream, (KeyStore.ProtectionParameter) new KeyStore.PasswordProtection(cArr));
    }

    public b(OutputStream outputStream, KeyStore.ProtectionParameter protectionParameter) {
        this((InputStream) null, outputStream, protectionParameter);
    }

    public b(OutputStream outputStream, char[] cArr) {
        this(outputStream, (KeyStore.ProtectionParameter) new KeyStore.PasswordProtection(cArr));
    }

    public InputStream a() {
        if (this.f22262b == null) {
            return this.f22261a;
        }
        throw new UnsupportedOperationException("parameter configured for storage OutputStream present");
    }

    public OutputStream b() {
        OutputStream outputStream = this.f22262b;
        if (outputStream != null) {
            return outputStream;
        }
        throw new UnsupportedOperationException("parameter not configured for storage - no OutputStream");
    }

    public KeyStore.ProtectionParameter getProtectionParameter() {
        return this.f22263c;
    }
}

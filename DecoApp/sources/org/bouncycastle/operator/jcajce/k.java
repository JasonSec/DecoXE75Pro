package org.bouncycastle.operator.jcajce;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.h0;
import org.bouncycastle.operator.q;

public class k extends h0 {

    /* renamed from: b  reason: collision with root package name */
    private OperatorHelper f101133b = new OperatorHelper(new c());

    /* renamed from: c  reason: collision with root package name */
    private SecretKey f101134c;

    public k(b bVar, SecretKey secretKey) {
        super(bVar);
        this.f101134c = secretKey;
    }

    public q b(b bVar, byte[] bArr) throws OperatorException {
        try {
            Cipher k10 = this.f101133b.k(a().J());
            k10.init(4, this.f101134c);
            return new g(bVar, k10.unwrap(bArr, this.f101133b.m(bVar.J()), 3));
        } catch (InvalidKeyException e10) {
            throw new OperatorException("key invalid in message.", e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new OperatorException("can't find algorithm.", e11);
        }
    }

    public k c(String str) {
        this.f101133b = new OperatorHelper(new g(str));
        return this;
    }

    public k d(Provider provider) {
        this.f101133b = new OperatorHelper(new i(provider));
        return this;
    }
}

package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

class j3 implements Enumeration {

    /* renamed from: j0  reason: collision with root package name */
    private s f96494j0;

    /* renamed from: k0  reason: collision with root package name */
    private Object f96495k0 = a();

    public j3(byte[] bArr) {
        this.f96494j0 = new s(bArr, true);
    }

    private Object a() {
        try {
            return this.f96494j0.r();
        } catch (IOException e10) {
            throw new ASN1ParsingException("malformed ASN.1: " + e10, e10);
        }
    }

    public boolean hasMoreElements() {
        return this.f96495k0 != null;
    }

    public Object nextElement() {
        Object obj = this.f96495k0;
        if (obj != null) {
            this.f96495k0 = a();
            return obj;
        }
        throw new NoSuchElementException();
    }
}

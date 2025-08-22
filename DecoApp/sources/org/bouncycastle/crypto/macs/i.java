package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.modes.n;
import org.bouncycastle.crypto.params.a;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class i implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private final n f50544a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50545b;

    public i(n nVar) {
        this.f50544a = nVar;
        this.f50545b = 128;
    }

    public i(n nVar, int i10) {
        this.f50544a = nVar;
        this.f50545b = i10;
    }

    public void a(k kVar) throws IllegalArgumentException {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50544a.a(true, new a((n1) v1Var.b(), this.f50545b, v1Var.a()));
            return;
        }
        throw new IllegalArgumentException("GMAC requires ParametersWithIV");
    }

    public String b() {
        return this.f50544a.f().b() + "-GMAC";
    }

    public int c() {
        return this.f50545b / 8;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        try {
            return this.f50544a.doFinal(bArr, i10);
        } catch (InvalidCipherTextException e10) {
            throw new IllegalStateException(e10.toString());
        }
    }

    public void reset() {
        this.f50544a.reset();
    }

    public void update(byte b10) throws IllegalStateException {
        this.f50544a.h(b10);
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        this.f50544a.i(bArr, i10, i11);
    }
}

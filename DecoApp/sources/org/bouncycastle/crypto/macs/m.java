package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.modes.t;
import org.bouncycastle.crypto.params.a;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class m implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private final t f50573a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50574b;

    public m(t tVar) {
        this.f50573a = tVar;
        this.f50574b = tVar.f().getBlockSize() * 8;
    }

    public m(t tVar, int i10) {
        this.f50573a = tVar;
        this.f50574b = i10;
    }

    public void a(k kVar) throws IllegalArgumentException {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50573a.a(true, new a((n1) v1Var.b(), this.f50574b, v1Var.a()));
            return;
        }
        throw new IllegalArgumentException("KGMAC requires ParametersWithIV");
    }

    public String b() {
        return this.f50573a.f().b() + "-KGMAC";
    }

    public int c() {
        return this.f50574b / 8;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        try {
            return this.f50573a.doFinal(bArr, i10);
        } catch (InvalidCipherTextException e10) {
            throw new IllegalStateException(e10.toString());
        }
    }

    public void reset() {
        this.f50573a.reset();
    }

    public void update(byte b10) throws IllegalStateException {
        this.f50573a.h(b10);
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        this.f50573a.i(bArr, i10, i11);
    }
}

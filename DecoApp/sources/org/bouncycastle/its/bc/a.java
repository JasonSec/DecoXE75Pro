package org.bouncycastle.its.bc;

import java.io.IOException;
import java.io.OutputStream;
import oo.b;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.signers.f;
import org.bouncycastle.crypto.v;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.bc.j;

public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final l0 f16365a;

    /* renamed from: b  reason: collision with root package name */
    private final org.bouncycastle.its.a f16366b;

    /* renamed from: c  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f16367c;

    /* renamed from: d  reason: collision with root package name */
    private final s f16368d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f16369e;

    /* renamed from: f  reason: collision with root package name */
    private final y f16370f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f16371g;

    public a(l0 l0Var) {
        this(l0Var, (org.bouncycastle.its.a) null);
    }

    public a(l0 l0Var, org.bouncycastle.its.a aVar) {
        org.bouncycastle.asn1.x509.b bVar;
        this.f16365a = l0Var;
        y j10 = ((k0) l0Var.f()).j();
        this.f16370f = j10;
        this.f16366b = aVar;
        if (j10.T(d.H)) {
            bVar = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96586c);
        } else if (j10.T(org.bouncycastle.asn1.teletrust.b.f97027u)) {
            bVar = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96586c);
        } else if (j10.T(org.bouncycastle.asn1.teletrust.b.f97031y)) {
            bVar = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96588d);
        } else {
            throw new IllegalArgumentException("unknown key type");
        }
        this.f16367c = bVar;
        try {
            v a10 = j.f101034b.a(this.f16367c);
            this.f16368d = a10;
            if (aVar != null) {
                try {
                    byte[] encoded = aVar.getEncoded();
                    this.f16369e = encoded;
                    byte[] bArr = new byte[a10.e()];
                    this.f16371g = bArr;
                    a10.update(encoded, 0, encoded.length);
                    a10.doFinal(bArr, 0);
                } catch (IOException e10) {
                    throw new IllegalStateException("signer certificate encoding failed: " + e10.getMessage());
                }
            } else {
                this.f16369e = null;
                byte[] bArr2 = new byte[a10.e()];
                this.f16371g = bArr2;
                a10.doFinal(bArr2, 0);
            }
        } catch (OperatorCreationException unused) {
            throw new IllegalStateException("cannot recognise digest type: " + this.f16367c.J());
        }
    }

    public org.bouncycastle.its.a b() {
        return this.f16366b;
    }

    public org.bouncycastle.asn1.x509.b c() {
        return this.f16367c;
    }

    public byte[] d() {
        return org.bouncycastle.util.a.p(this.f16371g);
    }

    public boolean e() {
        return this.f16369e == null;
    }

    public OutputStream getOutputStream() {
        return new org.bouncycastle.crypto.io.d(this.f16368d);
    }

    public byte[] getSignature() {
        int e10 = this.f16368d.e();
        byte[] bArr = new byte[e10];
        this.f16368d.doFinal(bArr, 0);
        org.bouncycastle.crypto.signers.a aVar = new org.bouncycastle.crypto.signers.a(new f(), this.f16368d);
        aVar.a(true, this.f16365a);
        aVar.update(bArr, 0, e10);
        byte[] bArr2 = this.f16371g;
        aVar.update(bArr2, 0, bArr2.length);
        return aVar.c();
    }
}

package org.bouncycastle.openssl;

import ep.c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.j;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.d0;
import org.bouncycastle.util.io.pem.PemGenerationException;

public class k implements c {

    /* renamed from: c  reason: collision with root package name */
    public static final y f100987c = d.f96619y;

    /* renamed from: d  reason: collision with root package name */
    public static final y f100988d = d.G;

    /* renamed from: e  reason: collision with root package name */
    public static final y f100989e = d.O;

    /* renamed from: f  reason: collision with root package name */
    public static final y f100990f = s.B5;

    /* renamed from: g  reason: collision with root package name */
    public static final y f100991g = s.N7;

    /* renamed from: h  reason: collision with root package name */
    public static final y f100992h = s.O7;

    /* renamed from: i  reason: collision with root package name */
    public static final y f100993i = s.Q7;

    /* renamed from: j  reason: collision with root package name */
    public static final y f100994j = s.R7;

    /* renamed from: k  reason: collision with root package name */
    public static final y f100995k = s.T7;

    /* renamed from: l  reason: collision with root package name */
    public static final y f100996l = s.U7;

    /* renamed from: m  reason: collision with root package name */
    public static final b f100997m;

    /* renamed from: n  reason: collision with root package name */
    public static final b f100998n;

    /* renamed from: o  reason: collision with root package name */
    public static final b f100999o;

    /* renamed from: p  reason: collision with root package name */
    public static final b f101000p;

    /* renamed from: q  reason: collision with root package name */
    public static final b f101001q;

    /* renamed from: r  reason: collision with root package name */
    public static final b f101002r;

    /* renamed from: s  reason: collision with root package name */
    public static final b f101003s;

    /* renamed from: t  reason: collision with root package name */
    public static final b f101004t;

    /* renamed from: u  reason: collision with root package name */
    public static final b f101005u;

    /* renamed from: v  reason: collision with root package name */
    public static final b f101006v;

    /* renamed from: a  reason: collision with root package name */
    private u f101007a;

    /* renamed from: b  reason: collision with root package name */
    private d0 f101008b;

    static {
        y yVar = s.J5;
        d2 d2Var = d2.f96091b;
        f100997m = new b(yVar, d2Var);
        f100998n = new b(s.K5, d2Var);
        f100999o = new b(s.L5, d2Var);
        f101000p = new b(s.N5, d2Var);
        f101001q = new b(s.O5, d2Var);
        f101002r = new b(a.f96025c, d2Var);
        f101003s = new b(d.f96609o, d2Var);
        f101004t = new b(d.f96610p, d2Var);
        f101005u = new b(d.f96611q, d2Var);
        f101006v = new b(d.f96612r, d2Var);
    }

    public k(u uVar, d0 d0Var) {
        this.f101007a = uVar;
        this.f101008b = d0Var;
    }

    private ep.b b(u uVar, d0 d0Var) throws PemGenerationException {
        try {
            byte[] encoded = uVar.getEncoded();
            if (d0Var == null) {
                return new ep.b(i.f100914t, encoded);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            OutputStream b10 = d0Var.b(byteArrayOutputStream);
            b10.write(uVar.getEncoded());
            b10.close();
            return new ep.b(i.f100913s, new j(d0Var.a(), byteArrayOutputStream.toByteArray()).getEncoded());
        } catch (IOException e10) {
            throw new PemGenerationException("unable to process encoded key data: " + e10.getMessage(), e10);
        }
    }

    public ep.b a() throws PemGenerationException {
        d0 d0Var = this.f101008b;
        return d0Var != null ? b(this.f101007a, d0Var) : b(this.f101007a, (d0) null);
    }
}

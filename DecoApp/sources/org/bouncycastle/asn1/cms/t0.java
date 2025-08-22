package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i0;
import org.bouncycastle.asn1.o0;
import org.bouncycastle.asn1.t;

public class t0 {

    /* renamed from: a  reason: collision with root package name */
    private g0 f95985a;

    /* renamed from: b  reason: collision with root package name */
    private t f95986b;

    /* renamed from: c  reason: collision with root package name */
    private Object f95987c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f95988d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f95989e;

    private t0(g0 g0Var) throws IOException {
        this.f95985a = g0Var;
        this.f95986b = (t) g0Var.readObject();
    }

    public static t0 e(Object obj) throws IOException {
        if (obj instanceof f0) {
            return new t0(((f0) obj).e0());
        }
        if (obj instanceof g0) {
            return new t0((g0) obj);
        }
        throw new IOException("unknown object encountered: " + obj.getClass().getName());
    }

    public i0 a() throws IOException {
        this.f95988d = true;
        h readObject = this.f95985a.readObject();
        this.f95987c = readObject;
        if (readObject instanceof o0) {
            o0 o0Var = (o0) readObject;
            if (o0Var.v(0)) {
                i0 i0Var = (i0) o0Var.m(false, 17);
                this.f95987c = null;
                return i0Var;
            }
        }
        return null;
    }

    public i0 b() throws IOException {
        if (this.f95988d) {
            this.f95989e = true;
            if (this.f95987c == null) {
                this.f95987c = this.f95985a.readObject();
            }
            Object obj = this.f95987c;
            if (obj instanceof o0) {
                o0 o0Var = (o0) obj;
                if (o0Var.v(1)) {
                    i0 i0Var = (i0) o0Var.m(false, 17);
                    this.f95987c = null;
                    return i0Var;
                }
            }
            return null;
        }
        throw new IOException("getCerts() has not been called.");
    }

    public i0 c() throws IOException {
        h readObject = this.f95985a.readObject();
        return readObject instanceof h0 ? ((h0) readObject).e0() : (i0) readObject;
    }

    public o d() throws IOException {
        return new o((g0) this.f95985a.readObject());
    }

    public i0 f() throws IOException {
        if (!this.f95988d || !this.f95989e) {
            throw new IOException("getCerts() and/or getCrls() has not been called.");
        }
        if (this.f95987c == null) {
            this.f95987c = this.f95985a.readObject();
        }
        return (i0) this.f95987c;
    }

    public t g() {
        return this.f95986b;
    }
}

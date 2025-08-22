package org.bouncycastle.asn1.x500;

import java.util.Vector;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.x500.style.c;
import org.bouncycastle.asn1.y;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private f f97150a;

    /* renamed from: b  reason: collision with root package name */
    private Vector f97151b;

    public e() {
        this(c.Q);
    }

    public e(f fVar) {
        this.f97151b = new Vector();
        this.f97150a = fVar;
    }

    public e a(y[] yVarArr, String[] strArr) {
        int length = strArr.length;
        h[] hVarArr = new h[length];
        for (int i10 = 0; i10 != length; i10++) {
            hVarArr[i10] = this.f97150a.e(yVarArr[i10], strArr[i10]);
        }
        return b(yVarArr, hVarArr);
    }

    public e b(y[] yVarArr, h[] hVarArr) {
        a[] aVarArr = new a[yVarArr.length];
        for (int i10 = 0; i10 != yVarArr.length; i10++) {
            aVarArr[i10] = new a(yVarArr[i10], hVarArr[i10]);
        }
        return c(aVarArr);
    }

    public e c(a[] aVarArr) {
        this.f97151b.addElement(new c(aVarArr));
        return this;
    }

    public e d(y yVar, String str) {
        e(yVar, this.f97150a.e(yVar, str));
        return this;
    }

    public e e(y yVar, h hVar) {
        this.f97151b.addElement(new c(yVar, hVar));
        return this;
    }

    public e f(a aVar) {
        this.f97151b.addElement(new c(aVar));
        return this;
    }

    public d g() {
        int size = this.f97151b.size();
        c[] cVarArr = new c[size];
        for (int i10 = 0; i10 != size; i10++) {
            cVarArr[i10] = (c) this.f97151b.elementAt(i10);
        }
        return new d(this.f97150a, cVarArr);
    }
}

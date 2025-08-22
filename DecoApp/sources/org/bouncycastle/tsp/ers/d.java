package org.bouncycastle.tsp.ers;

import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.tsp.b;
import org.bouncycastle.asn1.tsp.i;
import org.bouncycastle.asn1.tsp.j;
import org.bouncycastle.operator.o;
import org.bouncycastle.tsp.TSPException;
import org.bouncycastle.tsp.e;
import org.bouncycastle.tsp.f;
import org.bouncycastle.util.a;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final o f102317a;

    /* renamed from: b  reason: collision with root package name */
    private List<g> f102318b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private n f102319c = new a();

    public d(o oVar) {
        this.f102317a = oVar;
    }

    private i[] f() {
        h hVar;
        List<byte[]> a10 = o.a(this.f102317a, this.f102318b);
        i[] iVarArr = new i[a10.size()];
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 != this.f102318b.size(); i10++) {
            if (this.f102318b.get(i10) instanceof h) {
                hashSet.add((h) this.f102318b.get(i10));
            }
        }
        for (int i11 = 0; i11 != a10.size(); i11++) {
            byte[] bArr = a10.get(i11);
            Iterator it2 = hashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    hVar = null;
                    break;
                }
                hVar = (h) it2.next();
                if (a.g(hVar.a(this.f102317a), bArr)) {
                    List<byte[]> c10 = hVar.c(this.f102317a);
                    iVarArr[i11] = new i((byte[][]) c10.toArray(new byte[c10.size()][]));
                    break;
                }
            }
            if (hVar == null) {
                iVarArr[i11] = new i(bArr);
            } else {
                hashSet.remove(hVar);
            }
        }
        return iVarArr;
    }

    public void a(List<g> list) {
        this.f102318b.addAll(list);
    }

    public void b(g gVar) {
        this.f102318b.add(gVar);
    }

    public c c(f fVar) throws TSPException, ERSException {
        i[] f10 = f();
        byte[] a10 = this.f102319c.a(this.f102317a, f10);
        j n10 = fVar.f().i().n();
        if (!n10.S().J().equals(this.f102317a.a())) {
            throw new ERSException("time stamp imprint for wrong algorithm");
        } else if (a.g(n10.S().K(), a10)) {
            return new c(f10.length == 1 ? new b((org.bouncycastle.asn1.x509.b) null, (i[]) null, fVar.f().l().q()) : new b(this.f102317a.a(), f10, fVar.f().l().q()), this.f102317a, this.f102319c);
        } else {
            throw new ERSException("time stamp imprint for wrong root hash");
        }
    }

    public org.bouncycastle.tsp.d d(e eVar) throws TSPException, IOException {
        return eVar.i(this.f102317a.a(), this.f102319c.a(this.f102317a, f()));
    }

    public org.bouncycastle.tsp.d e(e eVar, BigInteger bigInteger) throws TSPException, IOException {
        return eVar.j(this.f102317a.a(), this.f102319c.a(this.f102317a, f()), bigInteger);
    }
}

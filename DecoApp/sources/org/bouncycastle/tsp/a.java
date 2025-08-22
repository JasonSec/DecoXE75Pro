package org.bouncycastle.tsp;

import com.alibaba.android.arouter.utils.b;
import org.bouncycastle.asn1.t;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.tsp.a f102278a;

    public a(org.bouncycastle.asn1.tsp.a aVar) {
        this.f102278a = aVar;
    }

    private String a(int i10) {
        StringBuilder sb2;
        String str;
        if (i10 < 10) {
            sb2 = new StringBuilder();
            str = "00";
        } else if (i10 >= 100) {
            return Integer.toString(i10);
        } else {
            sb2 = new StringBuilder();
            str = "0";
        }
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }

    private int e(t tVar) {
        if (tVar != null) {
            return tVar.i0();
        }
        return 0;
    }

    public int b() {
        return e(this.f102278a.K());
    }

    public int c() {
        return e(this.f102278a.L());
    }

    public int d() {
        return e(this.f102278a.Q());
    }

    public String toString() {
        return d() + b.f17338h + a(c()) + a(b());
    }
}

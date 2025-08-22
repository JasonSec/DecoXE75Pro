package wn;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.a;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.a0;

public class b extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final y f98469b = s.f96859w6;

    /* renamed from: c  reason: collision with root package name */
    public static final y f98470c = s.f96862x6;

    /* renamed from: d  reason: collision with root package name */
    public static final y f98471d = s.f96865y6;

    /* renamed from: e  reason: collision with root package name */
    public static final y f98472e = d.O;

    /* renamed from: f  reason: collision with root package name */
    public static final y f98473f = d.G;

    /* renamed from: g  reason: collision with root package name */
    public static final y f98474g = d.f96619y;

    /* renamed from: h  reason: collision with root package name */
    public static final y f98475h = new y(a0.f21710f);

    /* renamed from: i  reason: collision with root package name */
    public static final y f98476i = new y(a0.f21711g);

    /* renamed from: j  reason: collision with root package name */
    public static final y f98477j = new y("1.3.14.3.2.7");

    /* renamed from: k  reason: collision with root package name */
    public static final y f98478k = s.B5;

    /* renamed from: l  reason: collision with root package name */
    public static final y f98479l = s.C5;

    /* renamed from: a  reason: collision with root package name */
    private f0 f98480a;

    public b(f0 f0Var) {
        this.f98480a = f0Var;
    }

    public static b K(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof f0) {
            return new b((f0) obj);
        }
        if (obj instanceof a) {
            return new b((f0) ((a) obj).K().b0(0));
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public Vector J(y yVar) {
        Enumeration d02 = this.f98480a.d0();
        Vector vector = new Vector();
        if (yVar == null) {
            while (d02.hasMoreElements()) {
                vector.addElement(d.K(d02.nextElement()));
            }
        } else {
            while (d02.hasMoreElements()) {
                d K = d.K(d02.nextElement());
                if (yVar.T(K.J())) {
                    vector.addElement(K);
                }
            }
        }
        return vector;
    }

    public c0 o() {
        return this.f98480a;
    }
}

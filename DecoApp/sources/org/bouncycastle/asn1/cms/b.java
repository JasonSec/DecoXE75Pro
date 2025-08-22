package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.y;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private Hashtable f95856a;

    public b(Hashtable hashtable) {
        this.f95856a = new Hashtable();
        this.f95856a = c(hashtable);
    }

    public b(a aVar) {
        this.f95856a = new Hashtable();
        b(aVar.J(), aVar);
    }

    public b(c cVar) {
        this(h0.Z(cVar.o()));
    }

    public b(h0 h0Var) {
        this.f95856a = new Hashtable();
        for (int i10 = 0; i10 != h0Var.size(); i10++) {
            a Q = a.Q(h0Var.b0(i10));
            b(Q.J(), Q);
        }
    }

    public b(i iVar) {
        this.f95856a = new Hashtable();
        for (int i10 = 0; i10 != iVar.i(); i10++) {
            a Q = a.Q(iVar.g(i10));
            b(Q.J(), Q);
        }
    }

    private void b(y yVar, a aVar) {
        Vector vector;
        Object obj = this.f95856a.get(yVar);
        if (obj == null) {
            this.f95856a.put(yVar, aVar);
            return;
        }
        if (obj instanceof a) {
            vector = new Vector();
            vector.addElement(obj);
        } else {
            vector = (Vector) obj;
        }
        vector.addElement(aVar);
        this.f95856a.put(yVar, vector);
    }

    private Hashtable c(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            hashtable2.put(nextElement, hashtable.get(nextElement));
        }
        return hashtable2;
    }

    public b a(y yVar, h hVar) {
        b bVar = new b(this.f95856a);
        bVar.b(yVar, new a(yVar, new l2(hVar)));
        return bVar;
    }

    public a d(y yVar) {
        Object obj = this.f95856a.get(yVar);
        return obj instanceof Vector ? (a) ((Vector) obj).elementAt(0) : (a) obj;
    }

    public i e(y yVar) {
        i iVar = new i();
        Object obj = this.f95856a.get(yVar);
        if (obj instanceof Vector) {
            Enumeration elements = ((Vector) obj).elements();
            while (elements.hasMoreElements()) {
                iVar.a((a) elements.nextElement());
            }
        } else if (obj != null) {
            iVar.a((a) obj);
        }
        return iVar;
    }

    public b f(y yVar) {
        b bVar = new b(this.f95856a);
        bVar.f95856a.remove(yVar);
        return bVar;
    }

    public int g() {
        Enumeration elements = this.f95856a.elements();
        int i10 = 0;
        while (elements.hasMoreElements()) {
            Object nextElement = elements.nextElement();
            i10 = nextElement instanceof Vector ? i10 + ((Vector) nextElement).size() : i10 + 1;
        }
        return i10;
    }

    public i h() {
        i iVar = new i();
        Enumeration elements = this.f95856a.elements();
        while (elements.hasMoreElements()) {
            Object nextElement = elements.nextElement();
            if (nextElement instanceof Vector) {
                Enumeration elements2 = ((Vector) nextElement).elements();
                while (elements2.hasMoreElements()) {
                    iVar.a(a.Q(elements2.nextElement()));
                }
            } else {
                iVar.a(a.Q(nextElement));
            }
        }
        return iVar;
    }

    public c i() {
        return new c(h());
    }

    public Hashtable j() {
        return c(this.f95856a);
    }
}

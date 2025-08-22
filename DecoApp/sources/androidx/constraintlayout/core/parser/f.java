package androidx.constraintlayout.core.parser;

import java.util.Iterator;

public class f extends b implements Iterable<d> {

    private class a implements Iterator {

        /* renamed from: a  reason: collision with root package name */
        f f6343a;

        /* renamed from: b  reason: collision with root package name */
        int f6344b = 0;

        public a(f fVar) {
            this.f6343a = fVar;
        }

        public boolean hasNext() {
            return this.f6344b < this.f6343a.size();
        }

        public Object next() {
            d dVar = (d) this.f6343a.f6333h.get(this.f6344b);
            this.f6344b++;
            return dVar;
        }
    }

    public f(char[] cArr) {
        super(cArr);
    }

    public static f p0(char[] cArr) {
        return new f(cArr);
    }

    public String H(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(f());
        sb2.append("{\n");
        Iterator<c> it2 = this.f6333h.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            c next = it2.next();
            if (!z10) {
                sb2.append(",\n");
            } else {
                z10 = false;
            }
            sb2.append(next.H(c.f6335g + i10, i11 - 1));
        }
        sb2.append("\n");
        b(sb2, i10);
        sb2.append("}");
        return sb2.toString();
    }

    public String J() {
        StringBuilder sb2 = new StringBuilder(f() + "{ ");
        Iterator<c> it2 = this.f6333h.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            c next = it2.next();
            if (!z10) {
                sb2.append(", ");
            } else {
                z10 = false;
            }
            sb2.append(next.J());
        }
        sb2.append(" }");
        return sb2.toString();
    }

    public Iterator iterator() {
        return new a(this);
    }

    public String q0() {
        return H(0, 0);
    }
}

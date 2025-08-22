package androidx.constraintlayout.core.parser;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;

public class b extends c {

    /* renamed from: h  reason: collision with root package name */
    ArrayList<c> f6333h = new ArrayList<>();

    public b(char[] cArr) {
        super(cArr);
    }

    public static c L(char[] cArr) {
        return new b(cArr);
    }

    public void K(c cVar) {
        this.f6333h.add(cVar);
        if (CLParser.f6322d) {
            PrintStream printStream = System.out;
            printStream.println("added element " + cVar + " to " + this);
        }
    }

    public c Q(int i10) throws CLParsingException {
        if (i10 >= 0 && i10 < this.f6333h.size()) {
            return this.f6333h.get(i10);
        }
        throw new CLParsingException("no element at index " + i10, this);
    }

    public c S(String str) throws CLParsingException {
        Iterator<c> it2 = this.f6333h.iterator();
        while (it2.hasNext()) {
            d dVar = (d) it2.next();
            if (dVar.c().equals(str)) {
                return dVar.r0();
            }
        }
        throw new CLParsingException("no element for key <" + str + ">", this);
    }

    public a T(int i10) throws CLParsingException {
        c Q = Q(i10);
        if (Q instanceof a) {
            return (a) Q;
        }
        throw new CLParsingException("no array at index " + i10, this);
    }

    public a V(String str) throws CLParsingException {
        c S = S(str);
        if (S instanceof a) {
            return (a) S;
        }
        throw new CLParsingException("no array found for key <" + str + ">, found [" + S.p() + "] : " + S, this);
    }

    public a W(String str) {
        c f02 = f0(str);
        if (f02 instanceof a) {
            return (a) f02;
        }
        return null;
    }

    public boolean X(String str) throws CLParsingException {
        c S = S(str);
        if (S instanceof CLToken) {
            return ((CLToken) S).L();
        }
        throw new CLParsingException("no boolean found for key <" + str + ">, found [" + S.p() + "] : " + S, this);
    }

    public float Y(String str) throws CLParsingException {
        c S = S(str);
        if (S != null) {
            return S.k();
        }
        throw new CLParsingException("no float found for key <" + str + ">, found [" + S.p() + "] : " + S, this);
    }

    public float Z(String str) {
        c f02 = f0(str);
        if (f02 instanceof e) {
            return f02.k();
        }
        return Float.NaN;
    }

    public int a0(String str) throws CLParsingException {
        c S = S(str);
        if (S != null) {
            return S.m();
        }
        throw new CLParsingException("no int found for key <" + str + ">, found [" + S.p() + "] : " + S, this);
    }

    public f b0(int i10) throws CLParsingException {
        c Q = Q(i10);
        if (Q instanceof f) {
            return (f) Q;
        }
        throw new CLParsingException("no object at index " + i10, this);
    }

    public f c0(String str) throws CLParsingException {
        c S = S(str);
        if (S instanceof f) {
            return (f) S;
        }
        throw new CLParsingException("no object found for key <" + str + ">, found [" + S.p() + "] : " + S, this);
    }

    public f d0(String str) {
        c f02 = f0(str);
        if (f02 instanceof f) {
            return (f) f02;
        }
        return null;
    }

    public c e0(int i10) {
        if (i10 < 0 || i10 >= this.f6333h.size()) {
            return null;
        }
        return this.f6333h.get(i10);
    }

    public c f0(String str) {
        Iterator<c> it2 = this.f6333h.iterator();
        while (it2.hasNext()) {
            d dVar = (d) it2.next();
            if (dVar.c().equals(str)) {
                return dVar.r0();
            }
        }
        return null;
    }

    public String g0(int i10) throws CLParsingException {
        c Q = Q(i10);
        if (Q instanceof g) {
            return Q.c();
        }
        throw new CLParsingException("no string at index " + i10, this);
    }

    public boolean getBoolean(int i10) throws CLParsingException {
        c Q = Q(i10);
        if (Q instanceof CLToken) {
            return ((CLToken) Q).L();
        }
        throw new CLParsingException("no boolean at index " + i10, this);
    }

    public float getFloat(int i10) throws CLParsingException {
        c Q = Q(i10);
        if (Q != null) {
            return Q.k();
        }
        throw new CLParsingException("no float at index " + i10, this);
    }

    public int getInt(int i10) throws CLParsingException {
        c Q = Q(i10);
        if (Q != null) {
            return Q.m();
        }
        throw new CLParsingException("no int at index " + i10, this);
    }

    public String h0(String str) throws CLParsingException {
        c S = S(str);
        if (S instanceof g) {
            return S.c();
        }
        String p10 = S != null ? S.p() : null;
        throw new CLParsingException("no string found for key <" + str + ">, found [" + p10 + "] : " + S, this);
    }

    public String i0(int i10) {
        c e02 = e0(i10);
        if (e02 instanceof g) {
            return e02.c();
        }
        return null;
    }

    public String j0(String str) {
        c f02 = f0(str);
        if (f02 instanceof g) {
            return f02.c();
        }
        return null;
    }

    public boolean k0(String str) {
        Iterator<c> it2 = this.f6333h.iterator();
        while (it2.hasNext()) {
            c next = it2.next();
            if ((next instanceof d) && ((d) next).c().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> l0() {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<c> it2 = this.f6333h.iterator();
        while (it2.hasNext()) {
            c next = it2.next();
            if (next instanceof d) {
                arrayList.add(((d) next).c());
            }
        }
        return arrayList;
    }

    public void m0(String str, c cVar) {
        Iterator<c> it2 = this.f6333h.iterator();
        while (it2.hasNext()) {
            d dVar = (d) it2.next();
            if (dVar.c().equals(str)) {
                dVar.s0(cVar);
                return;
            }
        }
        this.f6333h.add((d) d.p0(str, cVar));
    }

    public void n0(String str, float f10) {
        m0(str, new e(f10));
    }

    public void o0(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<c> it2 = this.f6333h.iterator();
        while (it2.hasNext()) {
            c next = it2.next();
            if (((d) next).c().equals(str)) {
                arrayList.add(next);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            this.f6333h.remove((c) it3.next());
        }
    }

    public int size() {
        return this.f6333h.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<c> it2 = this.f6333h.iterator();
        while (it2.hasNext()) {
            c next = it2.next();
            if (sb2.length() > 0) {
                sb2.append("; ");
            }
            sb2.append(next);
        }
        return super.toString() + " = <" + sb2 + " >";
    }
}

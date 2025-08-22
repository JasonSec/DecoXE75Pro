package androidx.constraintlayout.core.parser;

import androidx.constraintlayout.core.motion.utils.v;
import java.util.ArrayList;
import kl.a;

public class d extends b {

    /* renamed from: i  reason: collision with root package name */
    private static ArrayList<String> f6341i;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f6341i = arrayList;
        arrayList.add("ConstraintSets");
        f6341i.add("Variables");
        f6341i.add("Generate");
        f6341i.add(v.h.f6265a);
        f6341i.add("KeyFrames");
        f6341i.add(v.a.f6123a);
        f6341i.add("KeyPositions");
        f6341i.add("KeyCycles");
    }

    public d(char[] cArr) {
        super(cArr);
    }

    public static c L(char[] cArr) {
        return new d(cArr);
    }

    public static c p0(String str, c cVar) {
        d dVar = new d(str.toCharArray());
        dVar.G(0);
        dVar.w((long) (str.length() - 1));
        dVar.s0(cVar);
        return dVar;
    }

    /* access modifiers changed from: protected */
    public String H(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(f());
        b(sb2, i10);
        String c10 = c();
        if (this.f6333h.size() > 0) {
            sb2.append(c10);
            sb2.append(a.f87086c);
            if (f6341i.contains(c10)) {
                i11 = 3;
            }
            if (i11 <= 0) {
                String J = this.f6333h.get(0).J();
                if (J.length() + i10 < c.f6334f) {
                    sb2.append(J);
                    return sb2.toString();
                }
            }
            sb2.append(this.f6333h.get(0).H(i10, i11 - 1));
            return sb2.toString();
        }
        return c10 + ": <> ";
    }

    /* access modifiers changed from: protected */
    public String J() {
        StringBuilder sb2;
        String str;
        if (this.f6333h.size() > 0) {
            sb2 = new StringBuilder();
            sb2.append(f());
            sb2.append(c());
            sb2.append(a.f87086c);
            str = this.f6333h.get(0).J();
        } else {
            sb2 = new StringBuilder();
            sb2.append(f());
            sb2.append(c());
            str = ": <> ";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public String q0() {
        return c();
    }

    public c r0() {
        if (this.f6333h.size() > 0) {
            return this.f6333h.get(0);
        }
        return null;
    }

    public void s0(c cVar) {
        if (this.f6333h.size() > 0) {
            this.f6333h.set(0, cVar);
        } else {
            this.f6333h.add(cVar);
        }
    }
}

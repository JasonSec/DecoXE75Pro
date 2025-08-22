package androidx.constraintlayout.core.parser;

import java.util.Iterator;

public class a extends b {
    public a(char[] cArr) {
        super(cArr);
    }

    public static c L(char[] cArr) {
        return new a(cArr);
    }

    /* access modifiers changed from: protected */
    public String H(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        String J = J();
        if (i11 > 0 || J.length() + i10 >= c.f6334f) {
            sb2.append("[\n");
            Iterator<c> it2 = this.f6333h.iterator();
            boolean z10 = true;
            while (it2.hasNext()) {
                c next = it2.next();
                if (!z10) {
                    sb2.append(",\n");
                } else {
                    z10 = false;
                }
                b(sb2, c.f6335g + i10);
                sb2.append(next.H(c.f6335g + i10, i11 - 1));
            }
            sb2.append("\n");
            b(sb2, i10);
            sb2.append("]");
        } else {
            sb2.append(J);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public String J() {
        StringBuilder sb2 = new StringBuilder(f() + "[");
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f6333h.size(); i10++) {
            if (!z10) {
                sb2.append(", ");
            } else {
                z10 = false;
            }
            sb2.append(this.f6333h.get(i10).J());
        }
        return sb2 + "]";
    }
}

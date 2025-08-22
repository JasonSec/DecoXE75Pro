package org.jsoup.nodes;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jsoup.SerializationException;
import org.jsoup.helper.c;
import org.jsoup.nodes.Document;

public class b implements Iterable<a>, Cloneable {

    /* renamed from: d  reason: collision with root package name */
    protected static final String f103006d = "data-";

    /* renamed from: e  reason: collision with root package name */
    private static final int f103007e = 4;

    /* renamed from: f  reason: collision with root package name */
    private static final int f103008f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f103009g = new String[0];

    /* renamed from: h  reason: collision with root package name */
    static final int f103010h = -1;

    /* renamed from: i  reason: collision with root package name */
    private static final String f103011i = "";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f103012a = 0;

    /* renamed from: b  reason: collision with root package name */
    String[] f103013b;

    /* renamed from: c  reason: collision with root package name */
    String[] f103014c;

    class a implements Iterator<a> {

        /* renamed from: a  reason: collision with root package name */
        int f103015a = 0;

        a() {
        }

        /* renamed from: a */
        public a next() {
            b bVar = b.this;
            String[] strArr = bVar.f103013b;
            int i10 = this.f103015a;
            a aVar = new a(strArr[i10], bVar.f103014c[i10], bVar);
            this.f103015a++;
            return aVar;
        }

        public boolean hasNext() {
            return this.f103015a < b.this.f103012a;
        }

        public void remove() {
            b bVar = b.this;
            int i10 = this.f103015a - 1;
            this.f103015a = i10;
            bVar.Y(i10);
        }
    }

    /* renamed from: org.jsoup.nodes.b$b  reason: collision with other inner class name */
    private static class C0704b extends AbstractMap<String, String> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final b f103017a;

        /* renamed from: org.jsoup.nodes.b$b$a */
        private class a implements Iterator<Map.Entry<String, String>> {

            /* renamed from: a  reason: collision with root package name */
            private Iterator<a> f103018a;

            /* renamed from: b  reason: collision with root package name */
            private a f103019b;

            private a() {
                this.f103018a = C0704b.this.f103017a.iterator();
            }

            /* synthetic */ a(C0704b bVar, a aVar) {
                this();
            }

            /* renamed from: a */
            public Map.Entry<String, String> next() {
                return new a(this.f103019b.getKey().substring(5), this.f103019b.getValue());
            }

            public boolean hasNext() {
                while (this.f103018a.hasNext()) {
                    a next = this.f103018a.next();
                    this.f103019b = next;
                    if (next.k()) {
                        return true;
                    }
                }
                return false;
            }

            public void remove() {
                C0704b.this.f103017a.Z(this.f103019b.getKey());
            }
        }

        /* renamed from: org.jsoup.nodes.b$b$b  reason: collision with other inner class name */
        private class C0705b extends AbstractSet<Map.Entry<String, String>> {
            private C0705b() {
            }

            /* synthetic */ C0705b(C0704b bVar, a aVar) {
                this();
            }

            public Iterator<Map.Entry<String, String>> iterator() {
                return new a(C0704b.this, (a) null);
            }

            public int size() {
                int i10 = 0;
                while (new a(C0704b.this, (a) null).hasNext()) {
                    i10++;
                }
                return i10;
            }
        }

        private C0704b(b bVar) {
            this.f103017a = bVar;
        }

        /* synthetic */ C0704b(b bVar, a aVar) {
            this(bVar);
        }

        /* renamed from: d */
        public String put(String str, String str2) {
            String f10 = b.u(str);
            String w10 = this.f103017a.G(f10) ? this.f103017a.w(f10) : null;
            this.f103017a.T(f10, str2);
            return w10;
        }

        public Set<Map.Entry<String, String>> entrySet() {
            return new C0705b(this, (a) null);
        }
    }

    public b() {
        String[] strArr = f103009g;
        this.f103013b = strArr;
        this.f103014c = strArr;
    }

    private int Q(String str) {
        c.j(str);
        for (int i10 = 0; i10 < this.f103012a; i10++) {
            if (str.equalsIgnoreCase(this.f103013b[i10])) {
                return i10;
            }
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public void Y(int i10) {
        c.b(i10 >= this.f103012a);
        int i11 = (this.f103012a - i10) - 1;
        if (i11 > 0) {
            String[] strArr = this.f103013b;
            int i12 = i10 + 1;
            System.arraycopy(strArr, i12, strArr, i10, i11);
            String[] strArr2 = this.f103014c;
            System.arraycopy(strArr2, i12, strArr2, i10, i11);
        }
        int i13 = this.f103012a - 1;
        this.f103012a = i13;
        this.f103013b[i13] = null;
        this.f103014c[i13] = null;
    }

    private void i(String str, String str2) {
        o(this.f103012a + 1);
        String[] strArr = this.f103013b;
        int i10 = this.f103012a;
        strArr[i10] = str;
        this.f103014c[i10] = str2;
        this.f103012a = i10 + 1;
    }

    private void o(int i10) {
        c.d(i10 >= this.f103012a);
        String[] strArr = this.f103013b;
        int length = strArr.length;
        if (length < i10) {
            int i11 = 4;
            if (length >= 4) {
                i11 = this.f103012a * 2;
            }
            if (i10 <= i11) {
                i10 = i11;
            }
            this.f103013b = t(strArr, i10);
            this.f103014c = t(this.f103014c, i10);
        }
    }

    static String p(String str) {
        return str == null ? "" : str;
    }

    private static String[] t(String[] strArr, int i10) {
        String[] strArr2 = new String[i10];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i10));
        return strArr2;
    }

    /* access modifiers changed from: private */
    public static String u(String str) {
        return f103006d + str;
    }

    public String E(String str) {
        int Q = Q(str);
        return Q == -1 ? "" : p(this.f103014c[Q]);
    }

    public boolean G(String str) {
        return L(str) != -1;
    }

    public boolean H(String str) {
        return Q(str) != -1;
    }

    public String J() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        try {
            K(b10, new Document("").z2());
            return org.jsoup.internal.c.o(b10);
        } catch (IOException e10) {
            throw new SerializationException((Throwable) e10);
        }
    }

    /* access modifiers changed from: package-private */
    public final void K(Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        int i10 = this.f103012a;
        for (int i11 = 0; i11 < i10; i11++) {
            String str = this.f103013b[i11];
            String str2 = this.f103014c[i11];
            appendable.append(' ').append(str);
            if (!a.p(str, str2, outputSettings)) {
                appendable.append("=\"");
                if (str2 == null) {
                    str2 = "";
                }
                Entities.g(appendable, str2, outputSettings, true, false, false);
                appendable.append('\"');
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int L(String str) {
        c.j(str);
        for (int i10 = 0; i10 < this.f103012a; i10++) {
            if (str.equals(this.f103013b[i10])) {
                return i10;
            }
        }
        return -1;
    }

    public void S() {
        for (int i10 = 0; i10 < this.f103012a; i10++) {
            String[] strArr = this.f103013b;
            strArr[i10] = org.jsoup.internal.b.a(strArr[i10]);
        }
    }

    public b T(String str, String str2) {
        int L = L(str);
        if (L != -1) {
            this.f103014c[L] = str2;
        } else {
            i(str, str2);
        }
        return this;
    }

    public b V(String str, boolean z10) {
        if (z10) {
            X(str, (String) null);
        } else {
            Z(str);
        }
        return this;
    }

    public b W(a aVar) {
        c.j(aVar);
        T(aVar.getKey(), aVar.getValue());
        aVar.f103005c = this;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void X(String str, String str2) {
        int Q = Q(str);
        if (Q != -1) {
            this.f103014c[Q] = str2;
            if (!this.f103013b[Q].equals(str)) {
                this.f103013b[Q] = str;
                return;
            }
            return;
        }
        i(str, str2);
    }

    public void Z(String str) {
        int L = L(str);
        if (L != -1) {
            Y(L);
        }
    }

    public void a0(String str) {
        int Q = Q(str);
        if (Q != -1) {
            Y(Q);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f103012a == bVar.f103012a && Arrays.equals(this.f103013b, bVar.f103013b)) {
            return Arrays.equals(this.f103014c, bVar.f103014c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f103012a * 31) + Arrays.hashCode(this.f103013b)) * 31) + Arrays.hashCode(this.f103014c);
    }

    public Iterator<a> iterator() {
        return new a();
    }

    public void k(b bVar) {
        if (bVar.size() != 0) {
            o(this.f103012a + bVar.f103012a);
            Iterator<a> it2 = bVar.iterator();
            while (it2.hasNext()) {
                W(it2.next());
            }
        }
    }

    public List<a> n() {
        ArrayList arrayList = new ArrayList(this.f103012a);
        for (int i10 = 0; i10 < this.f103012a; i10++) {
            arrayList.add(this.f103014c[i10] == null ? new c(this.f103013b[i10]) : new a(this.f103013b[i10], this.f103014c[i10], this));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: s */
    public b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.f103012a = this.f103012a;
            this.f103013b = t(this.f103013b, this.f103012a);
            this.f103014c = t(this.f103014c, this.f103012a);
            return bVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public int size() {
        return this.f103012a;
    }

    public String toString() {
        return J();
    }

    public Map<String, String> v() {
        return new C0704b(this, (a) null);
    }

    public String w(String str) {
        int L = L(str);
        return L == -1 ? "" : p(this.f103014c[L]);
    }
}

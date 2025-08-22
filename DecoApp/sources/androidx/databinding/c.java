package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

public class c<C, T, A> implements Cloneable {

    /* renamed from: f  reason: collision with root package name */
    private static final String f10318f = "CallbackRegistry";

    /* renamed from: a  reason: collision with root package name */
    private List<C> f10319a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private long f10320b = 0;

    /* renamed from: c  reason: collision with root package name */
    private long[] f10321c;

    /* renamed from: d  reason: collision with root package name */
    private int f10322d;

    /* renamed from: e  reason: collision with root package name */
    private final a<C, T, A> f10323e;

    public static abstract class a<C, T, A> {
        public abstract void a(C c10, T t10, int i10, A a10);
    }

    public c(a<C, T, A> aVar) {
        this.f10323e = aVar;
    }

    private boolean h(int i10) {
        int i11;
        if (i10 < 64) {
            return ((1 << i10) & this.f10320b) != 0;
        }
        long[] jArr = this.f10321c;
        if (jArr == null || (i11 = (i10 / 64) - 1) >= jArr.length) {
            return false;
        }
        return ((1 << (i10 % 64)) & jArr[i11]) != 0;
    }

    private void j(T t10, int i10, A a10, int i11, int i12, long j10) {
        long j11 = 1;
        while (i11 < i12) {
            if ((j10 & j11) == 0) {
                this.f10323e.a(this.f10319a.get(i11), t10, i10, a10);
            }
            j11 <<= 1;
            i11++;
        }
    }

    private void k(T t10, int i10, A a10) {
        j(t10, i10, a10, 0, Math.min(64, this.f10319a.size()), this.f10320b);
    }

    private void l(T t10, int i10, A a10) {
        int size = this.f10319a.size();
        long[] jArr = this.f10321c;
        int length = jArr == null ? -1 : jArr.length - 1;
        n(t10, i10, a10, length);
        j(t10, i10, a10, (length + 2) * 64, size, 0);
    }

    private void n(T t10, int i10, A a10, int i11) {
        if (i11 < 0) {
            k(t10, i10, a10);
            return;
        }
        long j10 = this.f10321c[i11];
        int i12 = (i11 + 1) * 64;
        int min = Math.min(this.f10319a.size(), i12 + 64);
        n(t10, i10, a10, i11 - 1);
        j(t10, i10, a10, i12, min, j10);
    }

    private void p(int i10, long j10) {
        long j11 = Long.MIN_VALUE;
        for (int i11 = (i10 + 64) - 1; i11 >= i10; i11--) {
            if ((j10 & j11) != 0) {
                this.f10319a.remove(i11);
            }
            j11 >>>= 1;
        }
    }

    private void q(int i10) {
        if (i10 < 64) {
            this.f10320b = (1 << i10) | this.f10320b;
            return;
        }
        int i11 = (i10 / 64) - 1;
        long[] jArr = this.f10321c;
        if (jArr == null) {
            this.f10321c = new long[(this.f10319a.size() / 64)];
        } else if (jArr.length <= i11) {
            long[] jArr2 = new long[(this.f10319a.size() / 64)];
            long[] jArr3 = this.f10321c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f10321c = jArr2;
        }
        long j10 = 1 << (i10 % 64);
        long[] jArr4 = this.f10321c;
        jArr4[i11] = j10 | jArr4[i11];
    }

    public synchronized void a(C c10) {
        if (c10 != null) {
            int lastIndexOf = this.f10319a.lastIndexOf(c10);
            if (lastIndexOf < 0 || h(lastIndexOf)) {
                this.f10319a.add(c10);
            }
        } else {
            throw new IllegalArgumentException("callback cannot be null");
        }
    }

    public synchronized void b() {
        if (this.f10322d == 0) {
            this.f10319a.clear();
        } else if (!this.f10319a.isEmpty()) {
            for (int size = this.f10319a.size() - 1; size >= 0; size--) {
                q(size);
            }
        }
    }

    /* renamed from: d */
    public synchronized c<C, T, A> clone() {
        c<C, T, A> cVar;
        CloneNotSupportedException e10;
        try {
            cVar = (c) super.clone();
            try {
                cVar.f10320b = 0;
                cVar.f10321c = null;
                cVar.f10322d = 0;
                cVar.f10319a = new ArrayList();
                int size = this.f10319a.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (!h(i10)) {
                        cVar.f10319a.add(this.f10319a.get(i10));
                    }
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return cVar;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            cVar = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return cVar;
        }
        return cVar;
    }

    public synchronized ArrayList<C> e() {
        ArrayList<C> arrayList;
        arrayList = new ArrayList<>(this.f10319a.size());
        int size = this.f10319a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!h(i10)) {
                arrayList.add(this.f10319a.get(i10));
            }
        }
        return arrayList;
    }

    public synchronized void f(List<C> list) {
        list.clear();
        int size = this.f10319a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!h(i10)) {
                list.add(this.f10319a.get(i10));
            }
        }
    }

    public synchronized boolean g() {
        if (this.f10319a.isEmpty()) {
            return true;
        }
        if (this.f10322d == 0) {
            return false;
        }
        int size = this.f10319a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!h(i10)) {
                return false;
            }
        }
        return true;
    }

    public synchronized void i(T t10, int i10, A a10) {
        this.f10322d++;
        l(t10, i10, a10);
        int i11 = this.f10322d - 1;
        this.f10322d = i11;
        if (i11 == 0) {
            long[] jArr = this.f10321c;
            if (jArr != null) {
                for (int length = jArr.length - 1; length >= 0; length--) {
                    long j10 = this.f10321c[length];
                    if (j10 != 0) {
                        p((length + 1) * 64, j10);
                        this.f10321c[length] = 0;
                    }
                }
            }
            long j11 = this.f10320b;
            if (j11 != 0) {
                p(0, j11);
                this.f10320b = 0;
            }
        }
    }

    public synchronized void o(C c10) {
        if (this.f10322d == 0) {
            this.f10319a.remove(c10);
        } else {
            int lastIndexOf = this.f10319a.lastIndexOf(c10);
            if (lastIndexOf >= 0) {
                q(lastIndexOf);
            }
        }
    }
}

package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class q1 extends c<Long> implements h1.i, RandomAccess, p2 {

    /* renamed from: e  reason: collision with root package name */
    private static final q1 f10734e;

    /* renamed from: c  reason: collision with root package name */
    private long[] f10735c;

    /* renamed from: d  reason: collision with root package name */
    private int f10736d;

    static {
        q1 q1Var = new q1(new long[0], 0);
        f10734e = q1Var;
        q1Var.r();
    }

    q1() {
        this(new long[10], 0);
    }

    private q1(long[] jArr, int i10) {
        this.f10735c = jArr;
        this.f10736d = i10;
    }

    private void f(int i10, long j10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f10736d)) {
            throw new IndexOutOfBoundsException(n(i10));
        }
        long[] jArr = this.f10735c;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[(((i11 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f10735c, i10, jArr2, i10 + 1, this.f10736d - i10);
            this.f10735c = jArr2;
        }
        this.f10735c[i10] = j10;
        this.f10736d++;
        this.modCount++;
    }

    public static q1 i() {
        return f10734e;
    }

    private void k(int i10) {
        if (i10 < 0 || i10 >= this.f10736d) {
            throw new IndexOutOfBoundsException(n(i10));
        }
    }

    private String n(int i10) {
        return "Index:" + i10 + ", Size:" + this.f10736d;
    }

    public void M(long j10) {
        b();
        int i10 = this.f10736d;
        long[] jArr = this.f10735c;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[(((i10 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f10735c = jArr2;
        }
        long[] jArr3 = this.f10735c;
        int i11 = this.f10736d;
        this.f10736d = i11 + 1;
        jArr3[i11] = j10;
    }

    public h1.i a(int i10) {
        if (i10 >= this.f10736d) {
            return new q1(Arrays.copyOf(this.f10735c, i10), this.f10736d);
        }
        throw new IllegalArgumentException();
    }

    public boolean addAll(Collection<? extends Long> collection) {
        b();
        h1.d(collection);
        if (!(collection instanceof q1)) {
            return super.addAll(collection);
        }
        q1 q1Var = (q1) collection;
        int i10 = q1Var.f10736d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10736d;
        if (Integer.MAX_VALUE - i11 >= i10) {
            int i12 = i11 + i10;
            long[] jArr = this.f10735c;
            if (i12 > jArr.length) {
                this.f10735c = Arrays.copyOf(jArr, i12);
            }
            System.arraycopy(q1Var.f10735c, 0, this.f10735c, this.f10736d, q1Var.f10736d);
            this.f10736d = i12;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: c */
    public void add(int i10, Long l10) {
        f(i10, l10.longValue());
    }

    /* renamed from: d */
    public boolean add(Long l10) {
        M(l10.longValue());
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return super.equals(obj);
        }
        q1 q1Var = (q1) obj;
        if (this.f10736d != q1Var.f10736d) {
            return false;
        }
        long[] jArr = q1Var.f10735c;
        for (int i10 = 0; i10 < this.f10736d; i10++) {
            if (this.f10735c[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public long getLong(int i10) {
        k(i10);
        return this.f10735c[i10];
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10736d; i11++) {
            i10 = (i10 * 31) + h1.s(this.f10735c[i11]);
        }
        return i10;
    }

    public long l(int i10, long j10) {
        b();
        k(i10);
        long[] jArr = this.f10735c;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    /* renamed from: m */
    public Long get(int i10) {
        return Long.valueOf(getLong(i10));
    }

    /* renamed from: o */
    public Long remove(int i10) {
        b();
        k(i10);
        long[] jArr = this.f10735c;
        long j10 = jArr[i10];
        int i11 = this.f10736d;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f10736d--;
        this.modCount++;
        return Long.valueOf(j10);
    }

    /* renamed from: p */
    public Long set(int i10, Long l10) {
        return Long.valueOf(l(i10, l10.longValue()));
    }

    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f10736d; i10++) {
            if (obj.equals(Long.valueOf(this.f10735c[i10]))) {
                long[] jArr = this.f10735c;
                System.arraycopy(jArr, i10 + 1, jArr, i10, (this.f10736d - i10) - 1);
                this.f10736d--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        b();
        if (i11 >= i10) {
            long[] jArr = this.f10735c;
            System.arraycopy(jArr, i11, jArr, i10, this.f10736d - i11);
            this.f10736d -= i11 - i10;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public int size() {
        return this.f10736d;
    }
}

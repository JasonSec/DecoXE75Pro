package androidx.collection;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private int[] f5443a;

    /* renamed from: b  reason: collision with root package name */
    private int f5444b;

    /* renamed from: c  reason: collision with root package name */
    private int f5445c;

    /* renamed from: d  reason: collision with root package name */
    private int f5446d;

    public f() {
        this(8);
    }

    public f(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        } else if (i10 <= 1073741824) {
            i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
            this.f5446d = i10 - 1;
            this.f5443a = new int[i10];
        } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
    }

    private void d() {
        int[] iArr = this.f5443a;
        int length = iArr.length;
        int i10 = this.f5444b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 >= 0) {
            int[] iArr2 = new int[i12];
            System.arraycopy(iArr, i10, iArr2, 0, i11);
            System.arraycopy(this.f5443a, 0, iArr2, i11, this.f5444b);
            this.f5443a = iArr2;
            this.f5444b = 0;
            this.f5445c = length;
            this.f5446d = i12 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public void a(int i10) {
        int i11 = (this.f5444b - 1) & this.f5446d;
        this.f5444b = i11;
        this.f5443a[i11] = i10;
        if (i11 == this.f5445c) {
            d();
        }
    }

    public void b(int i10) {
        int[] iArr = this.f5443a;
        int i11 = this.f5445c;
        iArr[i11] = i10;
        int i12 = this.f5446d & (i11 + 1);
        this.f5445c = i12;
        if (i12 == this.f5444b) {
            d();
        }
    }

    public void c() {
        this.f5445c = this.f5444b;
    }

    public int e(int i10) {
        if (i10 < 0 || i10 >= m()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f5443a[this.f5446d & (this.f5444b + i10)];
    }

    public int f() {
        int i10 = this.f5444b;
        if (i10 != this.f5445c) {
            return this.f5443a[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int g() {
        int i10 = this.f5444b;
        int i11 = this.f5445c;
        if (i10 != i11) {
            return this.f5443a[(i11 - 1) & this.f5446d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public boolean h() {
        return this.f5444b == this.f5445c;
    }

    public int i() {
        int i10 = this.f5444b;
        if (i10 != this.f5445c) {
            int i11 = this.f5443a[i10];
            this.f5444b = (i10 + 1) & this.f5446d;
            return i11;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int j() {
        int i10 = this.f5444b;
        int i11 = this.f5445c;
        if (i10 != i11) {
            int i12 = this.f5446d & (i11 - 1);
            int i13 = this.f5443a[i12];
            this.f5445c = i12;
            return i13;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void k(int i10) {
        if (i10 > 0) {
            if (i10 <= m()) {
                this.f5445c = this.f5446d & (this.f5445c - i10);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public void l(int i10) {
        if (i10 > 0) {
            if (i10 <= m()) {
                this.f5444b = this.f5446d & (this.f5444b + i10);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public int m() {
        return (this.f5445c - this.f5444b) & this.f5446d;
    }
}

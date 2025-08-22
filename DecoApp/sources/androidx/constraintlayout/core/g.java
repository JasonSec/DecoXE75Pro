package androidx.constraintlayout.core;

final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f5631a = false;

    interface a<T> {
        boolean a(T t10);

        T acquire();

        void b(T[] tArr, int i10);
    }

    static class b<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Object[] f5632a;

        /* renamed from: b  reason: collision with root package name */
        private int f5633b;

        b(int i10) {
            if (i10 > 0) {
                this.f5632a = new Object[i10];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        private boolean c(T t10) {
            for (int i10 = 0; i10 < this.f5633b; i10++) {
                if (this.f5632a[i10] == t10) {
                    return true;
                }
            }
            return false;
        }

        public boolean a(T t10) {
            int i10 = this.f5633b;
            Object[] objArr = this.f5632a;
            if (i10 >= objArr.length) {
                return false;
            }
            objArr[i10] = t10;
            this.f5633b = i10 + 1;
            return true;
        }

        public T acquire() {
            int i10 = this.f5633b;
            if (i10 <= 0) {
                return null;
            }
            int i11 = i10 - 1;
            T[] tArr = this.f5632a;
            T t10 = tArr[i11];
            tArr[i11] = null;
            this.f5633b = i10 - 1;
            return t10;
        }

        public void b(T[] tArr, int i10) {
            if (i10 > tArr.length) {
                i10 = tArr.length;
            }
            for (int i11 = 0; i11 < i10; i11++) {
                T t10 = tArr[i11];
                int i12 = this.f5633b;
                Object[] objArr = this.f5632a;
                if (i12 < objArr.length) {
                    objArr[i12] = t10;
                    this.f5633b = i12 + 1;
                }
            }
        }
    }

    private g() {
    }
}

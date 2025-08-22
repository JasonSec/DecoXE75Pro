package androidx.core.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class q {

    public interface a<T> {
        boolean a(@NonNull T t10);

        @Nullable
        T acquire();
    }

    public static class b<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Object[] f9480a;

        /* renamed from: b  reason: collision with root package name */
        private int f9481b;

        public b(int i10) {
            if (i10 > 0) {
                this.f9480a = new Object[i10];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        private boolean b(@NonNull T t10) {
            for (int i10 = 0; i10 < this.f9481b; i10++) {
                if (this.f9480a[i10] == t10) {
                    return true;
                }
            }
            return false;
        }

        public boolean a(@NonNull T t10) {
            if (!b(t10)) {
                int i10 = this.f9481b;
                Object[] objArr = this.f9480a;
                if (i10 >= objArr.length) {
                    return false;
                }
                objArr[i10] = t10;
                this.f9481b = i10 + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }

        public T acquire() {
            int i10 = this.f9481b;
            if (i10 <= 0) {
                return null;
            }
            int i11 = i10 - 1;
            T[] tArr = this.f9480a;
            T t10 = tArr[i11];
            tArr[i11] = null;
            this.f9481b = i10 - 1;
            return t10;
        }
    }

    public static class c<T> extends b<T> {

        /* renamed from: c  reason: collision with root package name */
        private final Object f9482c = new Object();

        public c(int i10) {
            super(i10);
        }

        public boolean a(@NonNull T t10) {
            boolean a10;
            synchronized (this.f9482c) {
                a10 = super.a(t10);
            }
            return a10;
        }

        public T acquire() {
            T acquire;
            synchronized (this.f9482c) {
                acquire = super.acquire();
            }
            return acquire;
        }
    }

    private q() {
    }
}

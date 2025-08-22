package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

interface k0 {

    public static class a implements k0 {

        /* renamed from: a  reason: collision with root package name */
        SparseArray<w> f13566a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        int f13567b = 0;

        /* renamed from: androidx.recyclerview.widget.k0$a$a  reason: collision with other inner class name */
        class C0129a implements c {

            /* renamed from: a  reason: collision with root package name */
            private SparseIntArray f13568a = new SparseIntArray(1);

            /* renamed from: b  reason: collision with root package name */
            private SparseIntArray f13569b = new SparseIntArray(1);

            /* renamed from: c  reason: collision with root package name */
            final w f13570c;

            C0129a(w wVar) {
                this.f13570c = wVar;
            }

            public int a(int i10) {
                int indexOfKey = this.f13569b.indexOfKey(i10);
                if (indexOfKey >= 0) {
                    return this.f13569b.valueAt(indexOfKey);
                }
                throw new IllegalStateException("requested global type " + i10 + " does not belong to the adapter:" + this.f13570c.f13752c);
            }

            public int b(int i10) {
                int indexOfKey = this.f13568a.indexOfKey(i10);
                if (indexOfKey > -1) {
                    return this.f13568a.valueAt(indexOfKey);
                }
                int c10 = a.this.c(this.f13570c);
                this.f13568a.put(i10, c10);
                this.f13569b.put(c10, i10);
                return c10;
            }

            public void dispose() {
                a.this.d(this.f13570c);
            }
        }

        @NonNull
        public w a(int i10) {
            w wVar = this.f13566a.get(i10);
            if (wVar != null) {
                return wVar;
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i10);
        }

        @NonNull
        public c b(@NonNull w wVar) {
            return new C0129a(wVar);
        }

        /* access modifiers changed from: package-private */
        public int c(w wVar) {
            int i10 = this.f13567b;
            this.f13567b = i10 + 1;
            this.f13566a.put(i10, wVar);
            return i10;
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull w wVar) {
            for (int size = this.f13566a.size() - 1; size >= 0; size--) {
                if (this.f13566a.valueAt(size) == wVar) {
                    this.f13566a.removeAt(size);
                }
            }
        }
    }

    public static class b implements k0 {

        /* renamed from: a  reason: collision with root package name */
        SparseArray<List<w>> f13572a = new SparseArray<>();

        class a implements c {

            /* renamed from: a  reason: collision with root package name */
            final w f13573a;

            a(w wVar) {
                this.f13573a = wVar;
            }

            public int a(int i10) {
                return i10;
            }

            public int b(int i10) {
                List list = b.this.f13572a.get(i10);
                if (list == null) {
                    list = new ArrayList();
                    b.this.f13572a.put(i10, list);
                }
                if (!list.contains(this.f13573a)) {
                    list.add(this.f13573a);
                }
                return i10;
            }

            public void dispose() {
                b.this.c(this.f13573a);
            }
        }

        @NonNull
        public w a(int i10) {
            List list = this.f13572a.get(i10);
            if (list != null && !list.isEmpty()) {
                return (w) list.get(0);
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i10);
        }

        @NonNull
        public c b(@NonNull w wVar) {
            return new a(wVar);
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull w wVar) {
            for (int size = this.f13572a.size() - 1; size >= 0; size--) {
                List valueAt = this.f13572a.valueAt(size);
                if (valueAt.remove(wVar) && valueAt.isEmpty()) {
                    this.f13572a.removeAt(size);
                }
            }
        }
    }

    public interface c {
        int a(int i10);

        int b(int i10);

        void dispose();
    }

    @NonNull
    w a(int i10);

    @NonNull
    c b(@NonNull w wVar);
}

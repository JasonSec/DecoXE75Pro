package androidx.recyclerview.widget;

import androidx.recyclerview.widget.i0;

interface h0<T> {

    public interface a<T> {
        void a(int i10, int i11, int i12, int i13, int i14);

        void b(int i10, int i11);

        void c(int i10);

        void d(i0.a<T> aVar);
    }

    public interface b<T> {
        void a(int i10, int i11);

        void b(int i10, i0.a<T> aVar);

        void c(int i10, int i11);
    }

    a<T> a(a<T> aVar);

    b<T> b(b<T> bVar);
}

package androidx.databinding;

import java.util.List;

public interface m<T> extends List<T> {

    public static abstract class a<T extends m> {
        public abstract void a(T t10);

        public abstract void f(T t10, int i10, int i11);

        public abstract void g(T t10, int i10, int i11);

        public abstract void h(T t10, int i10, int i11, int i12);

        public abstract void i(T t10, int i10, int i11);
    }

    void addOnListChangedCallback(a<? extends m<T>> aVar);

    void removeOnListChangedCallback(a<? extends m<T>> aVar);
}

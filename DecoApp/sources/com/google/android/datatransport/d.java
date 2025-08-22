package com.google.android.datatransport;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class d<T> {
    public static <T> d<T> d(int i10, T t10) {
        return new a(Integer.valueOf(i10), t10, Priority.DEFAULT);
    }

    public static <T> d<T> e(T t10) {
        return new a((Integer) null, t10, Priority.DEFAULT);
    }

    public static <T> d<T> f(int i10, T t10) {
        return new a(Integer.valueOf(i10), t10, Priority.VERY_LOW);
    }

    public static <T> d<T> g(T t10) {
        return new a((Integer) null, t10, Priority.VERY_LOW);
    }

    public static <T> d<T> h(int i10, T t10) {
        return new a(Integer.valueOf(i10), t10, Priority.HIGHEST);
    }

    public static <T> d<T> i(T t10) {
        return new a((Integer) null, t10, Priority.HIGHEST);
    }

    @Nullable
    public abstract Integer a();

    public abstract T b();

    public abstract Priority c();
}

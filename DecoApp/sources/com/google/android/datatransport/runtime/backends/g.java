package com.google.android.datatransport.runtime.backends;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.backends.a;
import com.google.android.datatransport.runtime.j;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class g {

    @AutoValue.Builder
    public static abstract class a {
        public abstract g a();

        public abstract a b(Iterable<j> iterable);

        public abstract a c(@Nullable byte[] bArr);
    }

    public static a a() {
        return new a.b();
    }

    public static g b(Iterable<j> iterable) {
        return a().b(iterable).a();
    }

    public abstract Iterable<j> c();

    @Nullable
    public abstract byte[] d();
}

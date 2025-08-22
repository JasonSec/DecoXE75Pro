package androidx.loader.app;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.x;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public abstract class a {

    /* renamed from: androidx.loader.app.a$a  reason: collision with other inner class name */
    public interface C0106a<D> {
        @MainThread
        void a(@NonNull c<D> cVar, D d10);

        @MainThread
        @NonNull
        c<D> b(int i10, @Nullable Bundle bundle);

        @MainThread
        void c(@NonNull c<D> cVar);
    }

    public static void c(boolean z10) {
        b.f12080d = z10;
    }

    @NonNull
    public static <T extends x & a1> a d(@NonNull T t10) {
        return new b(t10, ((a1) t10).getViewModelStore());
    }

    @MainThread
    public abstract void a(int i10);

    @Deprecated
    public abstract void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @Nullable
    public abstract <D> c<D> e(int i10);

    public boolean f() {
        return false;
    }

    @MainThread
    @NonNull
    public abstract <D> c<D> g(int i10, @Nullable Bundle bundle, @NonNull C0106a<D> aVar);

    public abstract void h();

    @MainThread
    @NonNull
    public abstract <D> c<D> i(int i10, @Nullable Bundle bundle, @NonNull C0106a<D> aVar);
}

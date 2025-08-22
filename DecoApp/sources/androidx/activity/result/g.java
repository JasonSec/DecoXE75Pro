package androidx.activity.result;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.i;
import b.a;

public abstract class g<I> {
    @NonNull
    public abstract a<I, ?> a();

    public void b(@SuppressLint({"UnknownNullness"}) I i10) {
        c(i10, (i) null);
    }

    public abstract void c(@SuppressLint({"UnknownNullness"}) I i10, @Nullable i iVar);

    @MainThread
    public abstract void d();
}

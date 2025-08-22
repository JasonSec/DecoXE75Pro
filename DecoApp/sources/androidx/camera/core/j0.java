package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.q1;
import java.util.HashSet;
import java.util.Set;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class j0 implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f4605a = new Object();

    /* renamed from: b  reason: collision with root package name */
    protected final q1 f4606b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private final Set<a> f4607c = new HashSet();

    public interface a {
        void a(@NonNull q1 q1Var);
    }

    protected j0(@NonNull q1 q1Var) {
        this.f4606b = q1Var;
    }

    @NonNull
    public q1.a[] U1() {
        return this.f4606b.U1();
    }

    public void V0(@Nullable Rect rect) {
        this.f4606b.V0(rect);
    }

    public void a(@NonNull a aVar) {
        synchronized (this.f4605a) {
            this.f4607c.add(aVar);
        }
    }

    /* access modifiers changed from: protected */
    public void c() {
        HashSet<a> hashSet;
        synchronized (this.f4605a) {
            hashSet = new HashSet<>(this.f4607c);
        }
        for (a a10 : hashSet) {
            a10.a(this);
        }
    }

    public void close() {
        this.f4606b.close();
        c();
    }

    @NonNull
    public m1 e3() {
        return this.f4606b.e3();
    }

    public int getFormat() {
        return this.f4606b.getFormat();
    }

    public int getHeight() {
        return this.f4606b.getHeight();
    }

    public int getWidth() {
        return this.f4606b.getWidth();
    }

    @NonNull
    public Rect t2() {
        return this.f4606b.t2();
    }

    @ExperimentalGetImage
    @Nullable
    public Image v3() {
        return this.f4606b.v3();
    }
}

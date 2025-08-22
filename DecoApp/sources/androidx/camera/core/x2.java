package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.f1;
import androidx.camera.core.j0;
import java.util.concurrent.Executor;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class x2 implements f1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f4943a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private int f4944b = 0;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private boolean f4945c = false;
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private final f1 f4946d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final Surface f4947e;

    /* renamed from: f  reason: collision with root package name */
    private j0.a f4948f;

    /* renamed from: g  reason: collision with root package name */
    private final j0.a f4949g = new v2(this);

    public x2(@NonNull f1 f1Var) {
        this.f4946d = f1Var;
        this.f4947e = f1Var.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(q1 q1Var) {
        j0.a aVar;
        synchronized (this.f4943a) {
            int i10 = this.f4944b - 1;
            this.f4944b = i10;
            if (this.f4945c && i10 == 0) {
                close();
            }
            aVar = this.f4948f;
        }
        if (aVar != null) {
            aVar.a(q1Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(f1.a aVar, f1 f1Var) {
        aVar.a(this);
    }

    @GuardedBy("mLock")
    @Nullable
    private q1 o(@Nullable q1 q1Var) {
        if (q1Var == null) {
            return null;
        }
        this.f4944b++;
        a3 a3Var = new a3(q1Var);
        a3Var.a(this.f4949g);
        return a3Var;
    }

    @Nullable
    public q1 b() {
        q1 o10;
        synchronized (this.f4943a) {
            o10 = o(this.f4946d.b());
        }
        return o10;
    }

    @Nullable
    public Surface c() {
        Surface c10;
        synchronized (this.f4943a) {
            c10 = this.f4946d.c();
        }
        return c10;
    }

    public void close() {
        synchronized (this.f4943a) {
            Surface surface = this.f4947e;
            if (surface != null) {
                surface.release();
            }
            this.f4946d.close();
        }
    }

    public int d() {
        int d10;
        synchronized (this.f4943a) {
            d10 = this.f4946d.d();
        }
        return d10;
    }

    public void e() {
        synchronized (this.f4943a) {
            this.f4946d.e();
        }
    }

    public int f() {
        int f10;
        synchronized (this.f4943a) {
            f10 = this.f4946d.f();
        }
        return f10;
    }

    public void g(@NonNull f1.a aVar, @NonNull Executor executor) {
        synchronized (this.f4943a) {
            this.f4946d.g(new w2(this, aVar), executor);
        }
    }

    public int getHeight() {
        int height;
        synchronized (this.f4943a) {
            height = this.f4946d.getHeight();
        }
        return height;
    }

    public int getWidth() {
        int width;
        synchronized (this.f4943a) {
            width = this.f4946d.getWidth();
        }
        return width;
    }

    @Nullable
    public q1 h() {
        q1 o10;
        synchronized (this.f4943a) {
            o10 = o(this.f4946d.h());
        }
        return o10;
    }

    public int j() {
        int f10;
        synchronized (this.f4943a) {
            f10 = this.f4946d.f() - this.f4944b;
        }
        return f10;
    }

    public void m() {
        synchronized (this.f4943a) {
            this.f4945c = true;
            this.f4946d.e();
            if (this.f4944b == 0) {
                close();
            }
        }
    }

    public void n(@NonNull j0.a aVar) {
        synchronized (this.f4943a) {
            this.f4948f = aVar;
        }
    }
}

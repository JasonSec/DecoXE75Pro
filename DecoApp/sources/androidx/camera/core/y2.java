package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class y2 extends j0 {

    /* renamed from: d  reason: collision with root package name */
    private final Object f4955d;

    /* renamed from: e  reason: collision with root package name */
    private final m1 f4956e;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Rect f4957f;

    /* renamed from: g  reason: collision with root package name */
    private final int f4958g;

    /* renamed from: h  reason: collision with root package name */
    private final int f4959h;

    public y2(@NonNull q1 q1Var, @Nullable Size size, @NonNull m1 m1Var) {
        super(q1Var);
        int i10;
        this.f4955d = new Object();
        if (size == null) {
            this.f4958g = super.getWidth();
            i10 = super.getHeight();
        } else {
            this.f4958g = size.getWidth();
            i10 = size.getHeight();
        }
        this.f4959h = i10;
        this.f4956e = m1Var;
    }

    y2(q1 q1Var, m1 m1Var) {
        this(q1Var, (Size) null, m1Var);
    }

    public void V0(@Nullable Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f4955d) {
            this.f4957f = rect;
        }
    }

    @NonNull
    public m1 e3() {
        return this.f4956e;
    }

    public int getHeight() {
        return this.f4959h;
    }

    public int getWidth() {
        return this.f4958g;
    }

    @NonNull
    public Rect t2() {
        synchronized (this.f4955d) {
            if (this.f4957f == null) {
                Rect rect = new Rect(0, 0, getWidth(), getHeight());
                return rect;
            }
            Rect rect2 = new Rect(this.f4957f);
            return rect2;
        }
    }
}

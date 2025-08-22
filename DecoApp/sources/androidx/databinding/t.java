package androidx.databinding;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.x;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
class t<T> extends WeakReference<ViewDataBinding> {

    /* renamed from: a  reason: collision with root package name */
    private final o<T> f10354a;

    /* renamed from: b  reason: collision with root package name */
    protected final int f10355b;

    /* renamed from: c  reason: collision with root package name */
    private T f10356c;

    public t(ViewDataBinding viewDataBinding, int i10, o<T> oVar, ReferenceQueue<ViewDataBinding> referenceQueue) {
        super(viewDataBinding, referenceQueue);
        this.f10355b = i10;
        this.f10354a = oVar;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public ViewDataBinding a() {
        ViewDataBinding viewDataBinding = (ViewDataBinding) get();
        if (viewDataBinding == null) {
            e();
        }
        return viewDataBinding;
    }

    public T b() {
        return this.f10356c;
    }

    public void c(x xVar) {
        this.f10354a.b(xVar);
    }

    public void d(T t10) {
        e();
        this.f10356c = t10;
        if (t10 != null) {
            this.f10354a.e(t10);
        }
    }

    public boolean e() {
        boolean z10;
        T t10 = this.f10356c;
        if (t10 != null) {
            this.f10354a.d(t10);
            z10 = true;
        } else {
            z10 = false;
        }
        this.f10356c = null;
        return z10;
    }
}

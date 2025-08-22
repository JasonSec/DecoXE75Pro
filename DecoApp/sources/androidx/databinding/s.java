package androidx.databinding;

import android.view.View;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class s {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public ViewStub f10347a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public ViewDataBinding f10348b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public View f10349c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ViewStub.OnInflateListener f10350d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ViewDataBinding f10351e;

    /* renamed from: f  reason: collision with root package name */
    private ViewStub.OnInflateListener f10352f;

    class a implements ViewStub.OnInflateListener {
        a() {
        }

        public void onInflate(ViewStub viewStub, View view) {
            View unused = s.this.f10349c = view;
            s sVar = s.this;
            ViewDataBinding unused2 = sVar.f10348b = g.c(sVar.f10351e.f10230k, view, viewStub.getLayoutResource());
            ViewStub unused3 = s.this.f10347a = null;
            if (s.this.f10350d != null) {
                s.this.f10350d.onInflate(viewStub, view);
                ViewStub.OnInflateListener unused4 = s.this.f10350d = null;
            }
            s.this.f10351e.q0();
            s.this.f10351e.G();
        }
    }

    public s(@NonNull ViewStub viewStub) {
        a aVar = new a();
        this.f10352f = aVar;
        this.f10347a = viewStub;
        viewStub.setOnInflateListener(aVar);
    }

    @Nullable
    public ViewDataBinding g() {
        return this.f10348b;
    }

    public View h() {
        return this.f10349c;
    }

    @Nullable
    public ViewStub i() {
        return this.f10347a;
    }

    public boolean j() {
        return this.f10349c != null;
    }

    public void k(@NonNull ViewDataBinding viewDataBinding) {
        this.f10351e = viewDataBinding;
    }

    public void l(@Nullable ViewStub.OnInflateListener onInflateListener) {
        if (this.f10347a != null) {
            this.f10350d = onInflateListener;
        }
    }
}

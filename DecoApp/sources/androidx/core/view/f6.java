package androidx.core.view;

import android.view.WindowInsetsController;
import androidx.core.view.u5;

public final /* synthetic */ class f6 implements WindowInsetsController.OnControllableInsetsChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u5.d f9874a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u5.f f9875b;

    public /* synthetic */ f6(u5.d dVar, u5.f fVar) {
        this.f9874a = dVar;
        this.f9875b = fVar;
    }

    public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i10) {
        this.f9874a.m(this.f9875b, windowInsetsController, i10);
    }
}

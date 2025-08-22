package androidx.activity;

import android.window.OnBackInvokedCallback;

public final /* synthetic */ class o implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f114a;

    public /* synthetic */ o(Runnable runnable) {
        this.f114a = runnable;
    }

    public final void onBackInvoked() {
        this.f114a.run();
    }
}

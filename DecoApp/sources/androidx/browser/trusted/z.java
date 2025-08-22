package androidx.browser.trusted;

import android.net.Uri;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f2811a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f2812b;

    public /* synthetic */ z(a0 a0Var, Uri uri) {
        this.f2811a = a0Var;
        this.f2812b = uri;
    }

    public final void run() {
        this.f2811a.e(this.f2812b);
    }
}

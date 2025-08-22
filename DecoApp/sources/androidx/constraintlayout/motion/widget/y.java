package androidx.constraintlayout.motion.widget;

import android.view.View;

public final /* synthetic */ class y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f7374a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View[] f7375b;

    public /* synthetic */ y(z zVar, View[] viewArr) {
        this.f7374a = zVar;
        this.f7375b = viewArr;
    }

    public final void run() {
        this.f7374a.l(this.f7375b);
    }
}

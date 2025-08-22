package com.tplink.lib.networktoolsbox.ui.terminal.view;

import android.animation.ValueAnimator;

public final /* synthetic */ class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TerminalSearchActivity f54810a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54811b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f54812c;

    public /* synthetic */ f(TerminalSearchActivity terminalSearchActivity, int i10, int i11) {
        this.f54810a = terminalSearchActivity;
        this.f54811b = i10;
        this.f54812c = i11;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TerminalSearchActivity.X3(this.f54810a, this.f54811b, this.f54812c, valueAnimator);
    }
}

package com.tplink.lib.networktoolsbox.ui.speedTest;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class d implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54643a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54644b;

    public /* synthetic */ d(Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        this.f54643a = floatRef;
        this.f54644b = floatRef2;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return SpeedTestHistoryListAdapter.l(this.f54643a, this.f54644b, view, motionEvent);
    }
}

package com.tplink.lib.networktoolsbox.ui.pingTest;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class b implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54483a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54484b;

    public /* synthetic */ b(Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        this.f54483a = floatRef;
        this.f54484b = floatRef2;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return PingTestHistoryListAdapter.i(this.f54483a, this.f54484b, view, motionEvent);
    }
}

package com.tplink.lib.networktoolsbox.ui.port_checker;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54568a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54569b;

    public /* synthetic */ a(Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        this.f54568a = floatRef;
        this.f54569b = floatRef2;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return PortCheckerHistoryListAdapter.i(this.f54568a, this.f54569b, view, motionEvent);
    }
}

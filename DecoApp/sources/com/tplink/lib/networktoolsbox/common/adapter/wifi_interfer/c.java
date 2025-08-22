package com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class c implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f53929a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f53930b;

    public /* synthetic */ c(Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        this.f53929a = floatRef;
        this.f53930b = floatRef2;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return InterferHistoryListAdapter.m(this.f53929a, this.f53930b, view, motionEvent);
    }
}

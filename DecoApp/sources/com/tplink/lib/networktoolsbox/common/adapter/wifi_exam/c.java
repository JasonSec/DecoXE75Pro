package com.tplink.lib.networktoolsbox.common.adapter.wifi_exam;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class c implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f53917a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f53918b;

    public /* synthetic */ c(Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        this.f53917a = floatRef;
        this.f53918b = floatRef2;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return ExamHistoryListAdapter.l(this.f53917a, this.f53918b, view, motionEvent);
    }
}

package com.tplink.lib.networktoolsbox.ui.macLookup;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54373a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54374b;

    public /* synthetic */ a(Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        this.f54373a = floatRef;
        this.f54374b = floatRef2;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return MacLookupHistoryListAdapter.h(this.f54373a, this.f54374b, view, motionEvent);
    }
}

package com.tplink.lib.networktoolsbox.ui.ipLookUp;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54345a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54346b;

    public /* synthetic */ a(Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        this.f54345a = floatRef;
        this.f54346b = floatRef2;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return PublicIpLookupListAdapter.h(this.f54345a, this.f54346b, view, motionEvent);
    }
}

package com.tplink.tpm5.component.network.qos.adpater;

import android.view.MotionEvent;
import android.view.View;
import com.tplink.tpm5.component.network.qos.adpater.g;

public final /* synthetic */ class e implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f74286a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g.d f74287b;

    public /* synthetic */ e(g gVar, g.d dVar) {
        this.f74286a = gVar;
        this.f74287b = dVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f74286a.p(this.f74287b, view, motionEvent);
    }
}

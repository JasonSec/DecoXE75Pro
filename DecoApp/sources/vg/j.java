package vg;

import android.view.MotionEvent;
import android.view.View;
import com.tplink.design.list.e;

public final /* synthetic */ class j implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f68213a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f68214b;

    public /* synthetic */ j(k kVar, e eVar) {
        this.f68213a = kVar;
        this.f68214b = eVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f68213a.H(this.f68214b, view, motionEvent);
    }
}

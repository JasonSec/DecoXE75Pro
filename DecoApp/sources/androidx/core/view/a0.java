package androidx.core.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class a0 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f9649a;

    public /* synthetic */ a0(b0 b0Var) {
        this.f9649a = b0Var;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f9649a.e(view, motionEvent);
    }
}

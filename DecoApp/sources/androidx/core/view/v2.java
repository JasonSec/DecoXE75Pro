package androidx.core.view;

import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.ViewCompat;

public final /* synthetic */ class v2 implements View.OnUnhandledKeyEventListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewCompat.v f10010a;

    public /* synthetic */ v2(ViewCompat.v vVar) {
        this.f10010a = vVar;
    }

    public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
        return this.f10010a.onUnhandledKeyEvent(view, keyEvent);
    }
}

package androidx.core.view;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

public final /* synthetic */ class t5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f9996a;

    public /* synthetic */ t5(View view) {
        this.f9996a = view;
    }

    public final void run() {
        ((InputMethodManager) this.f9996a.getContext().getSystemService("input_method")).showSoftInput(this.f9996a, 0);
    }
}

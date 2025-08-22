package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.widget.TextView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SpeedTestActivity$subscribeToViewModel$4 extends FunctionReferenceImpl implements l<CharSequence, d1> {
    SpeedTestActivity$subscribeToViewModel$4(Object obj) {
        super(1, obj, TextView.class, "setText", "setText(Ljava/lang/CharSequence;)V", 0);
    }

    public final void i(CharSequence charSequence) {
        ((TextView) this.receiver).setText(charSequence);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((CharSequence) obj);
        return d1.f92397a;
    }
}

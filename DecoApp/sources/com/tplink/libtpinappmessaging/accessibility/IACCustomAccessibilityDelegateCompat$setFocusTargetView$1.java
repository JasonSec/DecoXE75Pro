package com.tplink.libtpinappmessaging.accessibility;

import android.view.View;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class IACCustomAccessibilityDelegateCompat$setFocusTargetView$1 extends Lambda implements a<d1> {
    final /* synthetic */ int $lastViewId;
    final /* synthetic */ View $targetView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IACCustomAccessibilityDelegateCompat$setFocusTargetView$1(View view, int i10) {
        super(0);
        this.$targetView = view;
        this.$lastViewId = i10;
    }

    public final void invoke() {
        this.$targetView.setAccessibilityTraversalBefore(this.$lastViewId);
    }
}

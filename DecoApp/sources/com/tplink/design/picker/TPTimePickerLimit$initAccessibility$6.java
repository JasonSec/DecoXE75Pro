package com.tplink.design.picker;

import com.tplink.design.picker.internal.TPLoopView;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TPTimePickerLimit$initAccessibility$6 extends Lambda implements a<d1> {
    final /* synthetic */ TPTimePickerLimit this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPTimePickerLimit$initAccessibility$6(TPTimePickerLimit tPTimePickerLimit) {
        super(0);
        this.this$0 = tPTimePickerLimit;
    }

    public final void invoke() {
        TPLoopView l10 = this.this$0.f46487c;
        TPLoopView tPLoopView = null;
        if (l10 == null) {
            f0.S("minuteLoopView");
            l10 = null;
        }
        TPLoopView l11 = this.this$0.f46487c;
        if (l11 == null) {
            f0.S("minuteLoopView");
        } else {
            tPLoopView = l11;
        }
        l10.setCurrentPosition(tPLoopView.getSelectedItemPosition() - 1);
        this.this$0.o();
    }
}

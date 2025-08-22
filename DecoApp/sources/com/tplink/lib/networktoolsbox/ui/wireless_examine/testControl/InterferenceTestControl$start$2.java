package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import com.tplink.base.module.w;
import gm.a;
import java.math.BigDecimal;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class InterferenceTestControl$start$2 extends Lambda implements a<d1> {
    final /* synthetic */ InterferenceTestControl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InterferenceTestControl$start$2(InterferenceTestControl interferenceTestControl) {
        super(0);
        this.this$0 = interferenceTestControl;
    }

    public final void invoke() {
        Iterator it2 = this.this$0.f54926j.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            f0.o(num, "item");
            i10 += num.intValue();
        }
        InterferenceTestControl interferenceTestControl = this.this$0;
        interferenceTestControl.f54925i = Float.parseFloat(String.valueOf(new BigDecimal((double) (((float) i10) / ((float) interferenceTestControl.f54926j.size()))).setScale(1, 4).floatValue()));
        w wVar = (w) this.this$0.f54922f.get();
        if (wVar != null) {
            wVar.t();
        }
    }
}

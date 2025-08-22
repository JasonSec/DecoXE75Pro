package com.zyyoona7.wheel;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WheelView$initAccessibility$1 extends Lambda implements a<d1> {
    final /* synthetic */ WheelView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WheelView$initAccessibility$1(WheelView wheelView) {
        super(0);
        this.this$0 = wheelView;
    }

    public final void invoke() {
        int i10;
        WheelView wheelView;
        if (this.this$0.isCyclic() && this.this$0.wheelAdapter != null) {
            int access$getCurrentPosition = this.this$0.getCurrentPosition() + 1;
            com.zyyoona7.wheel.adapter.a access$getWheelAdapter$p = this.this$0.wheelAdapter;
            f0.m(access$getWheelAdapter$p);
            if (access$getCurrentPosition >= access$getWheelAdapter$p.b()) {
                wheelView = this.this$0;
                i10 = 0;
                wheelView.postSelectedPosition(i10);
            }
        }
        wheelView = this.this$0;
        i10 = wheelView.getCurrentPosition() + 1;
        wheelView.postSelectedPosition(i10);
    }
}

package com.tplink.apps.feature.lan.ip.lanip.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class LanSettingsFragment$subscribeToViewModel$4 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ LanSettingsFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanSettingsFragment$subscribeToViewModel$4(LanSettingsFragment lanSettingsFragment) {
        super(1);
        this.this$0 = lanSettingsFragment;
    }

    public final void a(Integer num) {
        if (num == null || num.intValue() != 2) {
            if (num != null && num.intValue() == 1) {
                LanSettingsFragment.F1(this.this$0).f34918f.setContentText(this.this$0.S1().H());
                this.this$0.O1();
            } else {
                return;
            }
        }
        this.this$0.P1();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}

package com.tplink.apps.feature.advanced.more.operationmode.view;

import android.os.Bundle;
import android.view.MenuItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.lan.ip.lanip.view.LanIpFragment;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Z)V"}, k = 3, mv = {1, 7, 1})
final class OperationModeActivity$subscribeViewModel$3 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ OperationModeActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OperationModeActivity$subscribeViewModel$3(OperationModeActivity operationModeActivity) {
        super(1);
        this.this$0 = operationModeActivity;
    }

    public final void a(boolean z10) {
        MenuItem q22 = this.this$0.W;
        if (q22 != null) {
            this.this$0.I2(q22);
        }
        if (z10) {
            Bundle bundle = new Bundle();
            bundle.putString(LanIpFragment.f32109t, LanIpFragment.f32110u);
            this.this$0.S1("tplink://modular.platform/feature/dashboard", bundle, 67108864);
            return;
        }
        b.a.v(b.f46261a, this.this$0, Integer.valueOf(c.k.common_failed), (CharSequence) null, 4, (Object) null);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return d1.f92397a;
    }
}

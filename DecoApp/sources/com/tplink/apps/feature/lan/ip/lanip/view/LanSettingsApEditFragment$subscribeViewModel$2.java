package com.tplink.apps.feature.lan.ip.lanip.view;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.design.dialog.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class LanSettingsApEditFragment$subscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LanSettingsApEditFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanSettingsApEditFragment$subscribeViewModel$2(LanSettingsApEditFragment lanSettingsApEditFragment) {
        super(1);
        this.this$0 = lanSettingsApEditFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (bool == null) {
            MenuItem B1 = this.this$0.f32148p;
            if (B1 != null) {
                this.this$0.g2(B1);
            }
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem B12 = this.this$0.f32148p;
            if (B12 != null) {
                this.this$0.h2(B12);
            }
            b.f46261a.d();
            if (this.this$0.U1().L()) {
                BaseMvvmFragment.W0(this.this$0, "tplink://modular.platform/feature/more/wireless_reconnect", (Bundle) null, (Integer) null, 6, (Object) null);
            } else {
                this.this$0.z0();
            }
        } else if (f0.g(bool, Boolean.FALSE)) {
            b.f46261a.d();
            MenuItem B13 = this.this$0.f32148p;
            if (B13 != null) {
                this.this$0.h2(B13);
            }
            this.this$0.f2();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}

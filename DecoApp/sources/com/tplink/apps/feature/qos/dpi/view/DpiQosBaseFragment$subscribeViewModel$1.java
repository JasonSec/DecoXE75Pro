package com.tplink.apps.feature.qos.dpi.view;

import android.view.MenuItem;
import android.view.View;
import androidx.navigation.fragment.f;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lt1/c;", "T", "", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosBaseFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosBaseFragment<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosBaseFragment$subscribeViewModel$1(DpiQosBaseFragment<T> dpiQosBaseFragment) {
        super(1);
        this.this$0 = dpiQosBaseFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (f0.g(bool, Boolean.TRUE)) {
            this.this$0.f38433l = true;
            MenuItem s12 = this.this$0.s1();
            if (s12 != null) {
                s12.setActionView((View) null);
            }
            if (!f.a(this.this$0).s0()) {
                this.this$0.requireActivity().finish();
            }
        } else if (f0.g(bool, Boolean.FALSE)) {
            this.this$0.f38433l = true;
            MenuItem s13 = this.this$0.s1();
            if (s13 != null) {
                s13.setActionView((View) null);
            }
            this.this$0.x1();
        } else {
            this.this$0.f38433l = false;
            MenuItem s14 = this.this$0.s1();
            if (s14 != null) {
                s14.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}

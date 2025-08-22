package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import android.widget.ProgressBar;
import androidx.constraintlayout.widget.Group;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class PortCheckerActivity$subscribeToViewModel$5 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ PortCheckerActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerActivity$subscribeToViewModel$5(PortCheckerActivity portCheckerActivity) {
        super(1);
        this.this$0 = portCheckerActivity;
    }

    public final void a(Boolean bool) {
        Group group = PortCheckerActivity.c3(this.this$0).f66570d;
        f0.o(bool, "it");
        int i10 = 0;
        group.setVisibility(bool.booleanValue() ? 0 : 8);
        ProgressBar progressBar = PortCheckerActivity.c3(this.this$0).f66573g;
        if (!bool.booleanValue()) {
            i10 = 4;
        }
        progressBar.setVisibility(i10);
        if (!bool.booleanValue()) {
            PortCheckerActivity.c3(this.this$0).f66572f.setVisibility(8);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}

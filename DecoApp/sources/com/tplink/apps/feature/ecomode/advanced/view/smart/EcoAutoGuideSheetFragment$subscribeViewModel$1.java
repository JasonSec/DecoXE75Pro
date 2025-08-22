package com.tplink.apps.feature.ecomode.advanced.view.smart;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.design.c;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class EcoAutoGuideSheetFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ EcoAutoGuideSheetFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoAutoGuideSheetFragment$subscribeViewModel$1(EcoAutoGuideSheetFragment ecoAutoGuideSheetFragment) {
        super(1);
        this.this$0 = ecoAutoGuideSheetFragment;
    }

    public final void a(Boolean bool) {
        this.this$0.I3(true);
        EcoAutoGuideSheetFragment.A3(this.this$0).f33319e.setInProgress(false);
        b.f46261a.d();
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            this.this$0.dismiss();
            return;
        }
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = EcoAutoGuideSheetFragment.A3(this.this$0).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = this.this$0.getString(c.k.advanced_setting_failed);
        f0.o(string, "getString(com.tplink.app….advanced_setting_failed)");
        companion.b(b10, string, AnonymousClass1.f30696a);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}

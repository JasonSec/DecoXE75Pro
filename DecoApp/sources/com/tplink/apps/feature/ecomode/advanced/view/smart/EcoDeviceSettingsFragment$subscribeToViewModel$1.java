package com.tplink.apps.feature.ecomode.advanced.view.smart;

import android.view.MenuItem;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class EcoDeviceSettingsFragment$subscribeToViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ EcoDeviceSettingsFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoDeviceSettingsFragment$subscribeToViewModel$1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment) {
        super(1);
        this.this$0 = ecoDeviceSettingsFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (bool != null) {
            MenuItem B1 = this.this$0.f30704q;
            if (B1 != null) {
                B1.setActionView((View) null);
            }
            this.this$0.Q1(true);
            if (bool.booleanValue()) {
                f.a(this.this$0).s0();
                return;
            }
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            ConstraintLayout b10 = EcoDeviceSettingsFragment.C1(this.this$0).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = this.this$0.getString(c.k.advanced_setting_failed);
            f0.o(string, "getString(com.tplink.app….advanced_setting_failed)");
            companion.b(b10, string, AnonymousClass1.f30705a);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}

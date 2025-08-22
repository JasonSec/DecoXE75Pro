package com.tplink.apps.feature.smart.management.client.view;

import android.graphics.Bitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.s1;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.viewmodel.PairingCodeViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import f7.b;
import gm.l;
import h5.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import v8.e;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh5/a;", "pairCodeInfo", "Lkotlin/d1;", "a", "(Lh5/a;)V"}, k = 3, mv = {1, 7, 1})
final class MatterPairingCodeActivity$subscribeViewModel$2 extends Lambda implements l<a, d1> {
    final /* synthetic */ MatterPairingCodeActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterPairingCodeActivity$subscribeViewModel$2(MatterPairingCodeActivity matterPairingCodeActivity) {
        super(1);
        this.this$0 = matterPairingCodeActivity;
    }

    public final void a(@Nullable a aVar) {
        td.a.l(MatterPairingCodeActivity.f40164b1, "pairCodes: fetched result");
        String s22 = MatterPairingCodeActivity.f40164b1;
        if (aVar != null) {
            td.a.l(s22, "pairCodes: not empty");
            td.a.l(MatterPairingCodeActivity.f40164b1, "pairCodes: valid");
            PairingCodeViewModel pairingCodeViewModel = null;
            if (this.this$0.Y) {
                this.this$0.Y = false;
            } else {
                e o22 = this.this$0.S;
                if (o22 == null) {
                    f0.S("mBinding");
                    o22 = null;
                }
                ConstraintLayout b10 = o22.getRoot();
                f0.o(b10, "mBinding.root");
                String string = this.this$0.getString(c.h.mp_iot_matter_pairing_code_is_updated);
                f0.o(string, "getString(R.string.mp_io…_pairing_code_is_updated)");
                TPSnackBar.a aVar2 = new TPSnackBar.a(b10, string);
                aVar2.U(true);
                aVar2.L(true);
                aVar2.Q(-1);
                aVar2.a().q();
            }
            e o23 = this.this$0.S;
            if (o23 == null) {
                f0.S("mBinding");
                o23 = null;
            }
            o23.getRoot().measure(0, 0);
            String c10 = aVar.c();
            if (c10 != null) {
                MatterPairingCodeActivity matterPairingCodeActivity = this.this$0;
                e o24 = matterPairingCodeActivity.S;
                if (o24 == null) {
                    f0.S("mBinding");
                    o24 = null;
                }
                Bitmap n10 = b.n(c10, o24.f52166f.getMeasuredWidth(), (String) null, (String) null, (String) null, 0, 0, (Bitmap) null, (Bitmap) null, 0.0f, s1.f9989v, (Object) null);
                e o25 = matterPairingCodeActivity.S;
                if (o25 == null) {
                    f0.S("mBinding");
                    o25 = null;
                }
                o25.f52166f.setVisibility(0);
                e o26 = matterPairingCodeActivity.S;
                if (o26 == null) {
                    f0.S("mBinding");
                    o26 = null;
                }
                o26.f52166f.setImageBitmap(n10);
                e o27 = matterPairingCodeActivity.S;
                if (o27 == null) {
                    f0.S("mBinding");
                    o27 = null;
                }
                o27.f52162b.setVisibility(8);
            }
            String b11 = aVar.b();
            if (b11 != null) {
                MatterPairingCodeActivity matterPairingCodeActivity2 = this.this$0;
                e o28 = matterPairingCodeActivity2.S;
                if (o28 == null) {
                    f0.S("mBinding");
                    o28 = null;
                }
                o28.f52163c.setVisibility(0);
                e o29 = matterPairingCodeActivity2.S;
                if (o29 == null) {
                    f0.S("mBinding");
                    o29 = null;
                }
                o29.f52163c.setText(b11);
            }
            PairingCodeViewModel r22 = this.this$0.W;
            if (r22 == null) {
                f0.S("mViewModel");
            } else {
                pairingCodeViewModel = r22;
            }
            pairingCodeViewModel.s(this.this$0.X);
            this.this$0.H2(true);
            return;
        }
        td.a.g(s22, "pairCodes: empty");
        this.this$0.D2();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}

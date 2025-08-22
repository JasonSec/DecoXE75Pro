package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import com.tplink.apps.feature.ecomode.advanced.widget.a;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import gm.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "b", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class WireGuardAccountConfigFragment$subscribeToViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ WireGuardAccountConfigFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WireGuardAccountConfigFragment$subscribeToViewModel$1(WireGuardAccountConfigFragment wireGuardAccountConfigFragment) {
        super(1);
        this.this$0 = wireGuardAccountConfigFragment;
    }

    /* access modifiers changed from: private */
    public static final void c(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    public final void b(@Nullable Boolean bool) {
        if (bool == null) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
            return;
        }
        int i10 = 0;
        if (f0.g(bool, Boolean.TRUE)) {
            if (Build.VERSION.SDK_INT >= 29) {
                b.f46261a.d();
                x2.b bVar = new x2.b(this.this$0.requireContext());
                WireGuardAccountConfigFragment wireGuardAccountConfigFragment = this.this$0;
                bVar.d(false);
                s0 s0Var = s0.f92571a;
                String format = String.format(a.f31077a, Arrays.copyOf(new Object[]{wireGuardAccountConfigFragment.getString(R.string.vpn_server_file_save), wireGuardAccountConfigFragment.N3().L0()}, 2));
                f0.o(format, "format(format, *args)");
                bVar.n(format);
                bVar.B(R.string.common_ok, new w0());
                bVar.O();
                return;
            }
            b.a aVar2 = b.f46261a;
            Context requireContext2 = this.this$0.requireContext();
            f0.o(requireContext2, "requireContext()");
            aVar2.H(requireContext2, Integer.valueOf(R.string.account_change_pwd_successful), (CharSequence) null);
        } else if (f0.g(bool, Boolean.FALSE)) {
            b.f46261a.d();
            Dialog dialog = this.this$0.getDialog();
            String string = this.this$0.getString(R.string.common_save_failed);
            TPTopBar B3 = this.this$0.W0();
            if (B3 != null) {
                i10 = B3.getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Boolean) obj);
        return d1.f92397a;
    }
}

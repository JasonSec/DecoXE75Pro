package com.tplink.tpm5.component.more.internetbackup.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.internetbackup.adapter.j;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import gk.yl;
import java.util.List;
import java.util.Locale;
import sb.c;
import sb.d;

public class AccessClientSelectFragment extends BaseMvvmModalSheet<yl> {
    private k0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private j f63221b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f63222i2;

    private void w3() {
        j jVar = new j();
        this.f63221b2 = jVar;
        jVar.k(new a(this));
        this.f63221b2.setHasStableIds(true);
        ((yl) this.Y).f86732c.setAdapter(this.f63221b2);
        ((yl) this.Y).f86732c.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(TPModalBottomSheet tPModalBottomSheet) {
        this.V1.I(this.f63221b2.g());
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        Boolean bool;
        if (this.f63222i2 == null) {
            this.f63222i2 = new c();
        }
        if (!this.f63222i2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/AccessClientSelectFragment", "lambda$initView$2", new Object[]{view}))) {
            if (this.f63221b2.f() <= 0) {
                o2(Integer.valueOf(R.string.common_add));
                bool = Boolean.FALSE;
            } else {
                n2(String.format(Locale.getDefault(), "%s(%d)", new Object[]{getString(R.string.common_add), Integer.valueOf(this.f63221b2.f())}));
                bool = Boolean.TRUE;
            }
            h2(bool);
            ((yl) this.Y).f86732c.announceForAccessibility(getString(R.string.ada_vpn_client_selected, Integer.valueOf(this.f63221b2.f())));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(List list) {
        if (list.isEmpty()) {
            ((yl) this.Y).f86732c.setVisibility(8);
            ((yl) this.Y).f86731b.setVisibility(0);
            return;
        }
        this.f63221b2.l(list);
        ((yl) this.Y).f86732c.setVisibility(0);
        ((yl) this.Y).f86731b.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_access_client_select));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        C2(Integer.valueOf(R.string.address_select_title));
        o2(Integer.valueOf(R.string.common_add));
        V1(new b(this));
        h2(Boolean.FALSE);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (k0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(k0.class);
        w3();
        this.V1.N().j(getViewLifecycleOwner(), new c(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public yl G2(@NonNull View view, @Nullable Bundle bundle) {
        return yl.a(view);
    }
}

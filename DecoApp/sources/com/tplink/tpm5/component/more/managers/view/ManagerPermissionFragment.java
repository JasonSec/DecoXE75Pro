package com.tplink.tpm5.component.more.managers.view;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.managers.adapter.g;
import com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole;
import com.tplink.tpm5.component.more.managers.viewmodel.z;
import gk.tp;
import java.util.ArrayList;
import java.util.List;
import nk.b;
import ph.a;

public class ManagerPermissionFragment extends BaseMvvmModalSheet<tp> {
    private g V1;

    /* renamed from: b2  reason: collision with root package name */
    private z f63858b2;

    /* renamed from: i2  reason: collision with root package name */
    private tp f63859i2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(TPModalBottomSheet tPModalBottomSheet) {
        this.f63858b2.I0(this.V1.f());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(EnumManagerRole enumManagerRole, boolean z10) {
        h2(Boolean.valueOf(this.f63858b2.Y(this.V1.f())));
    }

    private void C3() {
        this.f63858b2.O().j(getViewLifecycleOwner(), new d(this));
        this.f63858b2.R().j(getViewLifecycleOwner(), new e(this));
    }

    private void D3(boolean z10) {
        if (W0() != null) {
            W0().setEndOptionLoadingIndicatorVisible(z10);
        }
    }

    /* access modifiers changed from: private */
    public void x3(List<a> list) {
        this.V1.l(list);
    }

    /* access modifiers changed from: private */
    public void y3(Boolean bool) {
        int i10 = 0;
        if (bool == null) {
            D3(true);
            this.V1.j(false);
            return;
        }
        this.V1.j(true);
        D3(false);
        if (bool.booleanValue()) {
            dismiss();
            return;
        }
        Dialog dialog = getDialog();
        String string = getString(R.string.common_failed);
        if (W0() != null) {
            i10 = W0().getMeasuredHeight();
        }
        b.B(dialog, string, i10);
    }

    private void z3() {
        g gVar = new g(requireContext(), new ArrayList(), this.f63858b2.e0());
        this.V1 = gVar;
        gVar.k(new f(this));
        this.f63859i2.f85544b.setAdapter(this.V1);
        this.V1.j(true);
        com.tplink.design.util.accessibility.g.g(this.f63859i2.f85545c).t();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.managers_privilege_setting_title));
        o2(Integer.valueOf(R.string.common_done));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_manager_permission));
        V1(new g(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63858b2 = (z) new w0((a1) this, (w0.b) new i((Fragment) this)).a(z.class);
        z3();
        C3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public tp G2(@NonNull View view, @Nullable Bundle bundle) {
        tp a10 = tp.a(view);
        this.f63859i2 = a10;
        return a10;
    }
}

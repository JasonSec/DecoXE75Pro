package com.tplink.tpm5.component.more.managers.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.managers.viewmodel.z;
import gk.wp;

public class ManagersPrivilegeHelperFragment extends BaseMvvmModalSheet<wp> {
    private z V1;

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(k kVar) {
        w3();
    }

    private void v3() {
        this.V1.Q().j(this, new m0(this));
    }

    private void w3() {
        int i10 = 8;
        boolean z10 = false;
        ((wp) this.Y).f86262h.setVisibility(this.V1.j0() ? 0 : 8);
        ((wp) this.Y).f86256b.setVisibility(this.V1.f0() ? 0 : 8);
        ((wp) this.Y).f86260f.setVisibility(this.V1.h0() ? 0 : 8);
        ((wp) this.Y).f86258d.setVisibility(this.V1.g0() ? 0 : 8);
        TPConstraintCardView tPConstraintCardView = ((wp) this.Y).f86265k;
        if (this.V1.k0()) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        boolean z11 = this.V1.g0() || this.V1.k0();
        if (this.V1.j0() || this.V1.f0()) {
            z10 = true;
        }
        if (!z11 && !z10) {
            ((wp) this.Y).f86267m.setText(R.string.managers_privilege_subtitle_non);
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.managers_privilege_setting_title));
        o2(Integer.valueOf(R.string.tools_common_done));
        S1(Integer.valueOf(R.layout.sheet_managers_privilege_helper));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (z) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(z.class);
        w3();
        v3();
        g.g(((wp) this.Y).f86267m).t();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public wp G2(@NonNull View view, @Nullable Bundle bundle) {
        return wp.a(view);
    }
}

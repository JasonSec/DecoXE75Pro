package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting;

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
import com.tplink.tpm5.component.quicksetup.adapter.a0;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.bq;

public class MeshDialTypeSelectFragment extends BaseMvvmModalSheet<bq> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f77241w2 = "is_secondary_selection";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f77242x2 = "dial_type";
    private boolean V1 = false;

    /* renamed from: b2  reason: collision with root package name */
    private String f77243b2 = null;

    /* renamed from: i2  reason: collision with root package name */
    private v f77244i2;

    /* renamed from: v2  reason: collision with root package name */
    private a0 f77245v2;

    private void u3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getBoolean(f77241w2, false);
            this.f77243b2 = getArguments().getString(f77242x2, "dynamic_ip");
        }
    }

    private void v3() {
        a0 a0Var;
        String str;
        a0 a0Var2;
        if (this.f77244i2.w() == null) {
            a0Var = new a0(this.f77244i2.l());
        } else {
            a0Var = new a0(this.V1 ? this.f77244i2.H() : this.f77244i2.o());
        }
        this.f77245v2 = a0Var;
        this.f77245v2.setHasStableIds(true);
        ((bq) this.Y).f80820b.setAdapter(this.f77245v2);
        ((bq) this.Y).f80820b.setItemAnimator((RecyclerView.ItemAnimator) null);
        if (this.V1) {
            C2(Integer.valueOf(R.string.advanced_secondary_connection));
            a0Var2 = this.f77245v2;
            str = this.f77244i2.G().f() == null ? "dynamic_ip" : this.f77244i2.G().f();
        } else {
            C2(Integer.valueOf(R.string.advanced_internet_connection_type));
            a0Var2 = this.f77245v2;
            str = this.f77243b2;
        }
        a0Var2.p(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.V1) {
            this.f77244i2.B0(this.f77245v2.h());
        } else {
            this.f77244i2.u0(this.f77245v2.h());
        }
        dismiss();
    }

    @NonNull
    public static MeshDialTypeSelectFragment x3(boolean z10, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f77241w2, z10);
        bundle.putString(f77242x2, str);
        MeshDialTypeSelectFragment meshDialTypeSelectFragment = new MeshDialTypeSelectFragment();
        meshDialTypeSelectFragment.setArguments(bundle);
        return meshDialTypeSelectFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        o2(Integer.valueOf(R.string.common_done));
        V1(new a(this));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_internet_connection_type));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f77244i2 = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        u3();
        v3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public bq G2(@NonNull View view, @Nullable Bundle bundle) {
        return bq.a(view);
    }
}

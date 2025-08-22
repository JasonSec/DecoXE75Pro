package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.adapter.c0;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import gk.zp;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class MeshDslIspChooseFragment extends BaseMvvmModalSheet<zp> {
    private static final String O2 = "extra_isp_profile";
    private static final String V2 = "extra_isp_profile_list";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f77311x2 = "extra_mode";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f77312y2 = "extra_wan_mode";
    private boolean V1 = false;

    /* renamed from: b2  reason: collision with root package name */
    private DslIspProfileBean f77313b2;

    /* renamed from: i2  reason: collision with root package name */
    private final List<DslIspProfileBean> f77314i2 = new ArrayList();

    /* renamed from: v2  reason: collision with root package name */
    private a f77315v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f77316w2;

    public interface a {
        void a(DslIspProfileBean dslIspProfileBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(c0 c0Var, View view) {
        if (this.f77316w2 == null) {
            this.f77316w2 = new c();
        }
        if (!this.f77316w2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslIspChooseFragment", "lambda$initView$2", new Object[]{view}))) {
            DslIspProfileBean dslIspProfileBean = (DslIspProfileBean) view.getTag();
            this.f77313b2 = dslIspProfileBean;
            c0Var.j(dslIspProfileBean);
        }
    }

    @NonNull
    public static MeshDslIspChooseFragment C3(String str, DslIspProfileBean dslIspProfileBean, List<DslIspProfileBean> list, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString(f77311x2, str);
        bundle.putParcelable(O2, dslIspProfileBean);
        bundle.putParcelableArrayList(V2, (ArrayList) list);
        bundle.putBoolean(f77312y2, z10);
        MeshDslIspChooseFragment meshDslIspChooseFragment = new MeshDslIspChooseFragment();
        meshDslIspChooseFragment.setArguments(bundle);
        return meshDslIspChooseFragment;
    }

    private void w3(String str, List<DslIspProfileBean> list) {
        this.f77314i2.clear();
        if (str == null) {
            if (list != null) {
                this.f77314i2.addAll(list);
            }
        } else if (list != null && !list.isEmpty()) {
            for (DslIspProfileBean next : list) {
                if (next.getMode().equals(str)) {
                    this.f77314i2.add(next);
                }
            }
        }
    }

    private void x3() {
        if (getArguments() != null) {
            String string = getArguments().getString(f77311x2);
            this.f77313b2 = (DslIspProfileBean) getArguments().getParcelable(O2);
            ArrayList parcelableArrayList = getArguments().getParcelableArrayList(V2);
            this.V1 = getArguments().getBoolean(f77312y2, false);
            w3(string, parcelableArrayList);
        }
        if (!this.V1) {
            this.f77314i2.sort(new e());
        }
    }

    private void y3() {
        DslIspProfileBean dslIspProfileBean = new DslIspProfileBean();
        dslIspProfileBean.setType("custom");
        this.f77314i2.add(dslIspProfileBean);
        c0 c0Var = new c0(this.f77314i2, this.f77313b2);
        c0Var.k(new f(this, c0Var));
        c0Var.setHasStableIds(true);
        ((zp) this.Y).f86944b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((zp) this.Y).f86944b.setAdapter(c0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(TPModalBottomSheet tPModalBottomSheet) {
        a aVar = this.f77315v2;
        if (aVar != null) {
            aVar.a(this.f77313b2);
        }
        dismiss();
    }

    public void D3(a aVar) {
        this.f77315v2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.common_isp));
        o2(Integer.valueOf(R.string.common_done));
        V1(new g(this));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_dsl_isp_choose));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        x3();
        y3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public zp G2(@NonNull View view, @Nullable Bundle bundle) {
        return zp.a(view);
    }
}

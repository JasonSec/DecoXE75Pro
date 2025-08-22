package com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.adapter.h0;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting.MeshCustomLocationFragment;
import gk.kq;
import sb.c;
import sb.d;

public class MeshReOnboardingAliasSelectFragment extends BaseMvvmModalSheet<kq> {
    private static final String E3 = "tag_location_custom";
    private static final String O2 = "qs_nick_name_bean";
    private static final String V2 = "is_outdoor";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f78215w3 = "is_easy_mesh";
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private h0 f78216b2;

    /* renamed from: i2  reason: collision with root package name */
    private QsNickNameBean f78217i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f78218v2;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f78219w2;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f78220x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f78221y2;

    public interface a {
        void a(QsNickNameBean qsNickNameBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f78221y2 == null) {
            this.f78221y2 = new c();
        }
        if (!this.f78221y2.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasSelectFragment", "lambda$initView$1", new Object[]{view}))) {
            com.tplink.tpm5.component.quicksetup.bean.d dVar = (com.tplink.tpm5.component.quicksetup.bean.d) view.getTag();
            if (dVar.a() != R.string.location_custom) {
                this.f78217i2.setNickname(dVar.b());
                this.f78217i2.setCustomNickname((String) null);
                h2(Boolean.TRUE);
            } else if (dVar.b() == null || dVar.b().isEmpty()) {
                H3(dVar);
            } else {
                F3(dVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f78221y2 == null) {
            this.f78221y2 = new c();
        }
        if (!this.f78221y2.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasSelectFragment", "lambda$initView$2", new Object[]{view}))) {
            H3((com.tplink.tpm5.component.quicksetup.bean.d) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(String str) {
        this.f78217i2.setNickname("custom");
        this.f78217i2.setCustomNickname(str);
        this.f78216b2.p(str);
        h2(Boolean.TRUE);
    }

    @NonNull
    public static MeshReOnboardingAliasSelectFragment D3(QsNickNameBean qsNickNameBean, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78215w3, true);
        bundle.putSerializable(O2, qsNickNameBean);
        bundle.putBoolean(E3, z10);
        MeshReOnboardingAliasSelectFragment meshReOnboardingAliasSelectFragment = new MeshReOnboardingAliasSelectFragment();
        meshReOnboardingAliasSelectFragment.setArguments(bundle);
        return meshReOnboardingAliasSelectFragment;
    }

    @NonNull
    public static MeshReOnboardingAliasSelectFragment E3(QsNickNameBean qsNickNameBean, boolean z10, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(O2, qsNickNameBean);
        bundle.putBoolean(V2, z10);
        bundle.putBoolean(E3, z11);
        MeshReOnboardingAliasSelectFragment meshReOnboardingAliasSelectFragment = new MeshReOnboardingAliasSelectFragment();
        meshReOnboardingAliasSelectFragment.setArguments(bundle);
        return meshReOnboardingAliasSelectFragment;
    }

    private void F3(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        this.f78217i2.setNickname("custom");
        this.f78217i2.setCustomNickname(dVar.b());
        h2(Boolean.TRUE);
    }

    private void H3(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        MeshCustomLocationFragment B3 = MeshCustomLocationFragment.B3(dVar.b());
        B3.C3(new f0(this));
        B3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    private void x3() {
        if (getArguments() != null && getArguments().containsKey(O2)) {
            this.f78217i2 = (QsNickNameBean) getArguments().getSerializable(O2);
        }
        if (getArguments() != null && getArguments().containsKey(V2)) {
            this.f78218v2 = getArguments().getBoolean(V2);
        }
        if (getArguments() != null && getArguments().containsKey(f78215w3)) {
            this.f78219w2 = getArguments().getBoolean(f78215w3);
        }
        if (getArguments() != null && getArguments().containsKey(E3)) {
            this.f78220x2 = getArguments().getBoolean(E3);
        }
        if (this.f78217i2 == null) {
            this.f78217i2 = new QsNickNameBean();
        }
        h2(Boolean.valueOf(this.f78217i2.getNickname() != null));
    }

    private void y3() {
        int i10;
        TextView textView;
        if (this.f78219w2) {
            textView = ((kq) this.Y).f83280d;
            i10 = R.string.easy_mesh_device_alias_info_subtitle;
        } else {
            textView = ((kq) this.Y).f83280d;
            i10 = R.string.quicksetup_location_will_be_used;
        }
        textView.setText(i10);
        h0 h0Var = new h0(vj.a.b(requireContext(), this.f78218v2, true, this.f78220x2), this.f78217i2);
        this.f78216b2 = h0Var;
        h0Var.n(new g0(this));
        this.f78216b2.m(new h0(this));
        this.f78216b2.setHasStableIds(true);
        ((kq) this.Y).f83279c.setAdapter(this.f78216b2);
        ((kq) this.Y).f83279c.setItemAnimator((RecyclerView.ItemAnimator) null);
        g.x(W0(), ((kq) this.Y).f83280d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(TPModalBottomSheet tPModalBottomSheet) {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.a(this.f78217i2);
        }
        dismiss();
    }

    public void G3(a aVar) {
        this.V1 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.iot_location_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_done));
        V1(new e0(this));
        S1(Integer.valueOf(R.layout.sheet_mesh_re_onboarding_alias_select));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        x3();
        y3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public kq G2(@NonNull View view, @Nullable Bundle bundle) {
        return kq.a(view);
    }
}

package com.tplink.tpm5.component.quicksetup.view.ap.step.alexasetup;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.nbu.bean.alexa.AccountLinkStatusResult;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity;
import com.tplink.tpm5.component.account.cooperation.view.l;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.avs.adapter.f;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.more.avs.viewmodel.h0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.spannable.d;
import gk.fa;
import java.util.List;
import nk.b;
import sb.c;

public class MeshAlexaSetupFragment extends MeshOnboardingBaseFragment<fa, a> {

    /* renamed from: x  reason: collision with root package name */
    private static final int f76629x = 0;

    /* renamed from: y  reason: collision with root package name */
    private static final int f76630y = 1;

    /* renamed from: z  reason: collision with root package name */
    private static final int f76631z = 2;

    /* renamed from: r  reason: collision with root package name */
    private f f76632r;

    /* renamed from: s  reason: collision with root package name */
    private int f76633s = 0;

    /* renamed from: t  reason: collision with root package name */
    private String f76634t;

    /* renamed from: u  reason: collision with root package name */
    private String f76635u;

    /* renamed from: v  reason: collision with root package name */
    private h0 f76636v;

    /* renamed from: w  reason: collision with root package name */
    private c f76637w;

    private SpannableString L1() {
        return d.H().p(requireContext(), R.string.avs_link_account_note, requireContext().getString(R.string.avs_link_account_enable_router_skill), true, b.s(requireContext()), b.v(requireContext()), new a(this));
    }

    private void M1() {
        Intent intent = new Intent(requireContext(), WebInterfaceActivity.class);
        intent.setAction(l.f58365l);
        requireContext().startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void N1(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            V1(2);
        }
    }

    /* access modifiers changed from: private */
    public void O1(List<ProductInfoBean> list) {
        if (list == null || list.isEmpty() || !ProductInfoBean.AvsStatus.LOGGED.equals(list.get(0).getStatus())) {
            V1(0);
        } else {
            V1(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        M1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f76637w == null) {
            this.f76637w = new c();
        }
        if (!this.f76637w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/alexasetup/MeshAlexaSetupFragment", "lambda$initView$0", new Object[]{view}))) {
            ((fa) this.f21616j).f81854j.setInProgress(true);
            if (this.f76633s == 1) {
                com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
                if (dVar != null) {
                    dVar.l();
                    return;
                }
                return;
            }
            W1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f76637w == null) {
            this.f76637w = new c();
        }
        if (!this.f76637w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/alexasetup/MeshAlexaSetupFragment", "lambda$initView$1", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(DialogInterface dialogInterface, int i10) {
        h0 h0Var = this.f76636v;
        String str = this.f76634t;
        String str2 = this.f76635u;
        h0Var.X(str, str2, str2, true, true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(DialogInterface dialogInterface, int i10) {
        ((fa) this.f21616j).f81854j.setInProgress(false);
        dialogInterface.dismiss();
    }

    @NonNull
    public static MeshAlexaSetupFragment U1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshAlexaSetupFragment meshAlexaSetupFragment = new MeshAlexaSetupFragment();
        meshAlexaSetupFragment.setArguments(bundle);
        return meshAlexaSetupFragment;
    }

    private void V1(int i10) {
        this.f76633s = i10;
        if (i10 == 1) {
            ((fa) this.f21616j).f81852h.setText(R.string.avs_example_title);
            ((fa) this.f21616j).f81853i.setVisibility(8);
            ((fa) this.f21616j).f81850f.setVisibility(8);
            ((fa) this.f21616j).f81849e.setVisibility(0);
            ((fa) this.f21616j).f81857m.setVisibility(0);
            ((fa) this.f21616j).f81858n.setVisibility(0);
            ((fa) this.f21616j).f81858n.setText(L1());
            ((fa) this.f21616j).f81858n.setMovementMethod(d.H().I());
            ((fa) this.f21616j).f81854j.setDefaultText((int) R.string.common_done);
            ((fa) this.f21616j).f81855k.setVisibility(8);
            ((fa) this.f21616j).f81856l.setVisibility(8);
        } else if (i10 == 2) {
            ((fa) this.f21616j).f81852h.setText(R.string.trouble_shooting_unable_to_connect_title);
            ((fa) this.f21616j).f81856l.setVisibility(0);
            ((fa) this.f21616j).f81850f.setVisibility(8);
            ((fa) this.f21616j).f81853i.setVisibility(8);
            ((fa) this.f21616j).f81849e.setVisibility(8);
            ((fa) this.f21616j).f81857m.setVisibility(8);
            ((fa) this.f21616j).f81858n.setVisibility(8);
            ((fa) this.f21616j).f81854j.setDefaultText((int) R.string.common_try_again);
            ((fa) this.f21616j).f81855k.setText(R.string.avs_sign_in_later);
            ((fa) this.f21616j).f81847c.setText(R.string.avs_login_failed_note_2);
            ((fa) this.f21616j).f81848d.setText(getString(R.string.avs_login_failed_note_3, this.f76634t));
        } else {
            ((fa) this.f21616j).f81852h.setText(R.string.avs_welcome_title);
            ((fa) this.f21616j).f81850f.setVisibility(0);
            ((fa) this.f21616j).f81853i.setVisibility(0);
            ((fa) this.f21616j).f81849e.setVisibility(8);
            ((fa) this.f21616j).f81857m.setVisibility(8);
            ((fa) this.f21616j).f81858n.setVisibility(8);
            ((fa) this.f21616j).f81854j.setDefaultText((int) R.string.avs_enable_action);
            ((fa) this.f21616j).f81855k.setText(R.string.common_skip);
            ((fa) this.f21616j).f81855k.setVisibility(0);
            ((fa) this.f21616j).f81856l.setVisibility(8);
            return;
        }
        ((fa) this.f21616j).f81854j.setInProgress(false);
    }

    private void W1() {
        new x2.b(requireContext()).J(R.string.ob_alexa_enable_remind_title).m(R.string.quick_setup_alexa_enable_remind_content).B(R.string.iot_lights_device_not_compatible_continue_text, new b(this)).r(R.string.common_cancel, new c(this)).d(false).O();
    }

    /* access modifiers changed from: private */
    public void X1(AccountLinkStatusResult accountLinkStatusResult) {
        if (accountLinkStatusResult != null) {
            this.f76632r.k(accountLinkStatusResult.isLinkStatus());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: K1 */
    public fa q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return fa.d(layoutInflater, viewGroup, false);
    }

    public void onResume() {
        boolean z10;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        super.onResume();
        this.f76636v.U();
        if (((fa) this.f21616j).f81854j.getVisibility() == 0) {
            if (!this.f76636v.I(this.f76635u)) {
                tPIndeterminateProgressButton = ((fa) this.f21616j).f81854j;
                z10 = false;
            } else if (!((fa) this.f21616j).f81854j.getInProgress()) {
                tPIndeterminateProgressButton = ((fa) this.f21616j).f81854j;
                z10 = true;
            } else {
                return;
            }
            tPIndeterminateProgressButton.setInProgress(z10);
        }
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        QsMasterResult masterResult = this.f77876p.b().getMasterResult();
        String str = null;
        this.f76634t = (masterResult == null || masterResult.getWireless() == null) ? null : masterResult.getWireless().getSsid();
        if (masterResult != null) {
            str = masterResult.getMasterDeviceId();
        }
        this.f76635u = str;
        this.f76636v.y();
        this.f76636v.u();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        V1(0);
        f fVar = new f(requireContext(), true);
        this.f76632r = fVar;
        ((fa) this.f21616j).f81849e.setAdapter(fVar);
        T t10 = this.f21616j;
        ((fa) t10).f81857m.setViewPager(((fa) t10).f81849e);
        ((fa) this.f21616j).f81854j.setOnClickListener(new g(this));
        ((fa) this.f21616j).f81855k.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
        h0 h0Var = (h0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(h0.class);
        this.f76636v = h0Var;
        h0Var.v().j(getViewLifecycleOwner(), new d(this));
        this.f76636v.D().j(getViewLifecycleOwner(), new e(this));
        this.f76636v.A().j(getViewLifecycleOwner(), new f(this));
    }
}

package com.tplink.tpm5.component.more.wireless.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a3;
import com.tplink.tpm5.util.spannable.d;
import gk.j8;
import java.util.List;
import kotlin.d1;
import nk.b;
import sb.c;

public class WirelessSyncAfcCardFragment extends BaseMvvmFragment<j8> {

    /* renamed from: j  reason: collision with root package name */
    private d.s f71237j;

    /* renamed from: k  reason: collision with root package name */
    private a3 f71238k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f71239l;

    /* renamed from: m  reason: collision with root package name */
    private c f71240m;

    private CharSequence A1(int i10, String str, String str2, d.s sVar) {
        if (getContext() == null) {
            return "";
        }
        d.s sVar2 = sVar;
        this.f71237j = sVar2;
        return d.H().u(getContext(), i10, str, str2, true, b.s(getContext()), b.v(getContext()), b.s(getContext()), b.v(getContext()), 0, 0, (d.s) null, sVar2);
    }

    private void B1() {
        this.f71238k.a1();
    }

    private void C1(String str) {
        this.f71238k.K1(true);
        O1(str);
        this.f71239l = true;
    }

    private void D1() {
        O1((String) null);
        ((j8) this.f28066b).f82877c.setOnClickListener(new af(this));
        ((j8) this.f28066b).f82881g.setOnClickListener(new bf(this));
        ((j8) this.f28066b).f82881g.setMovementMethod(d.H().I());
        g.g(((j8) this.f28066b).f82876b).g().r(new cf(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        C1((String) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f71240m == null) {
            this.f71240m = new c();
        }
        if (!this.f71240m.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSyncAfcCardFragment", "lambda$initView$1", new Object[]{view}))) {
            B1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f71240m == null) {
            this.f71240m = new c();
        }
        if (!this.f71240m.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSyncAfcCardFragment", "lambda$initView$2", new Object[]{view}))) {
            if (this.f71239l) {
                this.f71239l = false;
            } else {
                B1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H1() {
        return ((j8) this.f28066b).f82881g.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(n nVar, View view) {
        C1((String) nVar.f9453b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(n nVar, View view) {
        O1((String) nVar.f9453b);
        this.f71238k.K1(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(AfcSettingBean afcSettingBean) {
        if (afcSettingBean == null) {
            return;
        }
        if (afcSettingBean.isWireless6gSyncAfc("gw")) {
            P1(afcSettingBean);
        } else if (afcSettingBean.isWireless6gSyncAfc("re")) {
            R1(afcSettingBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f71240m == null) {
            this.f71240m = new c();
        }
        if (!this.f71240m.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSyncAfcCardFragment", "lambda$updateAfcPageEntry$4", new Object[]{view}))) {
            B1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 M1() {
        B1();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f71240m == null) {
            this.f71240m = new c();
        }
        if (!this.f71240m.b(sb.d.b("com/tplink/tpm5/component/more/wireless/view/WirelessSyncAfcCardFragment", "lambda$updateAfcPageEntry$6", new Object[]{view})) && g.q(view.getContext())) {
            d.s sVar = this.f71237j;
            if (sVar == null) {
                ((j8) this.f28066b).f82881g.performClick();
            } else {
                sVar.onClick(view);
            }
            this.f71239l = false;
        }
    }

    private void O1(String str) {
        S1(true);
        T1(true);
        if (str == null) {
            ((j8) this.f28066b).f82881g.setText(R.string.wireless_afc_totally_enabling_loading_tip);
            return;
        }
        ((j8) this.f28066b).f82881g.setText(getString(R.string.wireless_afc_partially_enabling_loading_tip, str));
    }

    private void P1(@NonNull AfcSettingBean afcSettingBean) {
        TextView textView;
        CharSequence string;
        if (afcSettingBean.isAfcLoading()) {
            O1((String) null);
            return;
        }
        T1(false);
        if (afcSettingBean.isCurrentLocationError()) {
            S1(true);
            textView = ((j8) this.f28066b).f82881g;
            string = getString(R.string.wireless_afc_location_support_toast, "");
        } else if (!afcSettingBean.isAfcAllFailure()) {
            Q1(afcSettingBean.getFailureAfcDeviceIdList(), true, afcSettingBean.isAfcServerFailureError());
            return;
        } else if (afcSettingBean.isAfcServerFailureError()) {
            S1(false);
            textView = ((j8) this.f28066b).f82881g;
            string = z1();
        } else {
            S1(true);
            textView = ((j8) this.f28066b).f82881g;
            string = getString(R.string.wireless_afc_obtain_status_failed, "");
        }
        textView.setText(string);
    }

    private void Q1(List<String> list, boolean z10, boolean z11) {
        TextView textView;
        CharSequence charSequence;
        n<Integer, String> O0 = this.f71238k.O0(list);
        if (((Integer) O0.f9452a).intValue() > 0) {
            T1(false);
            if (z10) {
                int i10 = ((Integer) O0.f9452a).intValue() > 1 ? R.string.wireless_afc_multiple_devices_failure : R.string.wireless_afc_single_device_failure;
                if (z11) {
                    S1(false);
                    textView = ((j8) this.f28066b).f82881g;
                    charSequence = A1(i10, (String) O0.f9453b, getString(R.string.mp_ad_afc_retry), new Cif(this, O0));
                } else {
                    S1(true);
                    textView = ((j8) this.f28066b).f82881g;
                    charSequence = A1(i10, (String) O0.f9453b, "", (d.s) null);
                }
                textView.setText(charSequence);
                return;
            }
            S1(false);
            ((j8) this.f28066b).f82881g.setText(A1(R.string.wireless_afc_off_outdoor_tip, (String) O0.f9453b, getString(R.string.wireless_afc_turn_on_tip), new jf(this, O0)));
        }
    }

    private void R1(@NonNull AfcSettingBean afcSettingBean) {
        if (!afcSettingBean.isEnable()) {
            Q1(afcSettingBean.getNotEffectAfcDeviceIdList(), false, false);
        } else if (afcSettingBean.isAfcLoading()) {
            n<Integer, String> O0 = this.f71238k.O0(afcSettingBean.getAfcDeviceIdList());
            O1(((Integer) O0.f9452a).intValue() > 0 ? (String) O0.f9453b : null);
        } else {
            Q1(afcSettingBean.getFailureAfcDeviceIdList(), true, afcSettingBean.isAfcServerFailureError());
        }
    }

    private void S1(boolean z10) {
        TPConstraintCardView tPConstraintCardView;
        View.OnClickListener onClickListener;
        if (z10) {
            this.f71237j = null;
            g.g(((j8) this.f28066b).f82876b).p();
            tPConstraintCardView = ((j8) this.f28066b).getRoot();
            onClickListener = new ef(this);
        } else {
            g.g(((j8) this.f28066b).f82876b).q(R.string.common_view_details, getString(R.string.common_view_details), new ff(this));
            tPConstraintCardView = ((j8) this.f28066b).getRoot();
            onClickListener = new gf(this);
        }
        tPConstraintCardView.setOnClickListener(onClickListener);
    }

    private void T1(boolean z10) {
        ImageView imageView;
        int i10 = 0;
        if (z10) {
            ((j8) this.f28066b).f82876b.setSelected(true);
            ((j8) this.f28066b).f82879e.setVisibility(0);
            imageView = ((j8) this.f28066b).f82880f;
            i10 = 4;
        } else {
            ((j8) this.f28066b).f82876b.setSelected(false);
            ((j8) this.f28066b).f82879e.setVisibility(8);
            imageView = ((j8) this.f28066b).f82880f;
        }
        imageView.setVisibility(i10);
    }

    private CharSequence z1() {
        if (getContext() == null) {
            return "";
        }
        this.f71237j = new hf(this);
        return d.H().p(getContext(), R.string.wireless_afc_obtain_status_failed, getString(R.string.mp_ad_afc_retry), true, B0(16842907), B0(R.attr.textColorLinkVariant), this.f71237j);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f71238k = (a3) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(a3.class);
        D1();
        this.f71238k.P0().j(getViewLifecycleOwner(), new df(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: y1 */
    public j8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return j8.d(layoutInflater, viewGroup, false);
    }
}

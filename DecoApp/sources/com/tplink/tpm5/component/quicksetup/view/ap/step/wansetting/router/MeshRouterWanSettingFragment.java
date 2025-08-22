package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.MeshPPPOEAdvancedBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsSyncConfigResult;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.MeshDialTypeSelectFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import gk.ik;
import gk.jk;
import gk.kk;
import gk.mk;
import gk.na;
import gk.nk;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class MeshRouterWanSettingFragment extends MeshOnboardingBaseFragment<na, v> {
    private MeshPPPOEAdvancedBean A;
    private QsWanIPv6Bean B;
    private String C = "dynamic_ip";
    private String D = "dynamic_ip";
    private sb.c E;

    /* renamed from: r  reason: collision with root package name */
    private kk f77450r;

    /* renamed from: s  reason: collision with root package name */
    private nk f77451s;

    /* renamed from: t  reason: collision with root package name */
    private jk f77452t;

    /* renamed from: u  reason: collision with root package name */
    private mk f77453u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public ik f77454v;

    /* renamed from: w  reason: collision with root package name */
    private MeshInfoBean f77455w;

    /* renamed from: x  reason: collision with root package name */
    private QsVlanBean f77456x = null;

    /* renamed from: y  reason: collision with root package name */
    private QsMacCloneBean f77457y = null;

    /* renamed from: z  reason: collision with root package name */
    private QsWanBean f77458z = null;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(editable.toString()) > 63) {
                tPTextField = MeshRouterWanSettingFragment.this.f77454v.f82715c;
                str = MeshRouterWanSettingFragment.this.getString(R.string.advanced_ipv4_ds_lite_aftr_name_invalid);
            } else {
                tPTextField = MeshRouterWanSettingFragment.this.f77454v.f82715c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77460a;

        b(TPTextField tPTextField) {
            this.f77460a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77460a;
                str = MeshRouterWanSettingFragment.this.getString(R.string.advanced_ip_invalid);
            } else {
                tPTextField = this.f77460a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77462a;

        c(TPTextField tPTextField) {
            this.f77462a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77462a;
                str = MeshRouterWanSettingFragment.this.getString(R.string.quicksetup_ip_setting_mask_invalid);
            } else {
                tPTextField = this.f77462a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77464a;

        d(TPTextField tPTextField) {
            this.f77464a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77464a;
                str = MeshRouterWanSettingFragment.this.getString(R.string.quicksetup_ip_setting_gateway_invalid);
            } else {
                tPTextField = this.f77464a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77466a;

        e(TPTextField tPTextField) {
            this.f77466a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77466a;
                str = MeshRouterWanSettingFragment.this.getString(R.string.quicksetup_ip_setting_dns_invalid);
            } else {
                tPTextField = this.f77466a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77468a;

        f(TPTextField tPTextField) {
            this.f77468a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77468a;
                str = MeshRouterWanSettingFragment.this.getString(R.string.quicksetup_ip_setting_dns_invalid);
            } else {
                tPTextField = this.f77468a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class g implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77470a;

        g(TPTextField tPTextField) {
            this.f77470a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 255) {
                tPTextField = this.f77470a;
                str = MeshRouterWanSettingFragment.this.getString(R.string.quicksetup_ip_setting_username_invalid);
            } else {
                tPTextField = this.f77470a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class h implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77472a;

        h(TPTextField tPTextField) {
            this.f77472a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 255) {
                tPTextField = this.f77472a;
                str = MeshRouterWanSettingFragment.this.getString(R.string.wireless_psw_invalid);
            } else {
                tPTextField = this.f77472a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class i implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77474a;

        i(TPTextField tPTextField) {
            this.f77474a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 255) {
                tPTextField = this.f77474a;
                str = MeshRouterWanSettingFragment.this.getString(R.string.advanced_vpn_server_invalid);
            } else {
                tPTextField = this.f77474a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanSettingFragment.this.e3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private boolean A2() {
        return this.f77455w.getDsLiteVersion() > 1;
    }

    private boolean B2() {
        return OnboardingStep.WAN_DIAL_STATUS_DETECT.equals(this.f77876p.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(QsSyncConfigResult qsSyncConfigResult) {
        if (qsSyncConfigResult != null && qsSyncConfigResult.getWan() != null && qsSyncConfigResult.getWan().getIpv4() != null && qsSyncConfigResult.getWan().getIpv4().getUserInfo() != null) {
            this.f77450r.f83242e.setText(qsSyncConfigResult.getWan().getIpv4().getUserInfo().getUsername());
            this.f77450r.f83244g.setText(qsSyncConfigResult.getWan().getIpv4().getUserInfo().getPassword());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z10) {
            this.f77454v.f82715c.setVisibility(8);
            this.f77454v.f82714b.K(false);
            this.f77454v.f82716d.setVisibility(0);
        } else {
            this.f77454v.f82715c.setVisibility(0);
            this.f77454v.f82714b.K(true);
            this.f77454v.f82716d.setVisibility(8);
        }
        e3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (TextUtils.isEmpty(this.f77454v.f82715c.getText()) || b2()) {
                tPTextField = this.f77454v.f82715c;
                str = null;
            } else {
                tPTextField = this.f77454v.f82715c;
                str = getString(R.string.advanced_ipv4_ds_lite_aftr_name_invalid);
            }
            tPTextField.setError((CharSequence) str);
            e3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanSettingFragment", "lambda$initView$10", new Object[]{view}))) {
            n2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanSettingFragment", "lambda$initView$11", new Object[]{view}))) {
            if (g2()) {
                j3();
            } else {
                ((na) this.f21616j).f83880h.setEnabled(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanSettingFragment", "lambda$initView$6", new Object[]{view}))) {
            ((v) this.f77872l).V(this.f77875o.B0());
            p2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanSettingFragment", "lambda$initView$7", new Object[]{view}))) {
            o2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanSettingFragment", "lambda$initView$8", new Object[]{view}))) {
            o2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshRouterWanSettingFragment", "lambda$initView$9", new Object[]{view}))) {
            o2(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            tPTextField.setError((CharSequence) (TextUtils.isEmpty(tPTextField.getText()) || com.tplink.tpm5.component.quicksetup.view.common.d.j(tPTextField.getText())) ? null : getString(R.string.quicksetup_ip_setting_gateway_invalid));
            e3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            tPTextField.setError((CharSequence) (TextUtils.isEmpty(tPTextField.getText()) || com.tplink.tpm5.component.quicksetup.view.common.d.k(tPTextField.getText())) ? null : getString(R.string.quicksetup_ip_setting_dns_invalid));
            e3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            tPTextField.setError((CharSequence) (TextUtils.isEmpty(tPTextField.getText()) || com.tplink.tpm5.component.quicksetup.view.common.d.m(tPTextField.getText())) ? null : getString(R.string.advanced_ip_invalid));
            e3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            tPTextField.setError((CharSequence) (TextUtils.isEmpty(tPTextField.getText()) || com.tplink.tpm5.component.quicksetup.view.common.d.l(tPTextField.getText())) ? null : getString(R.string.quicksetup_ip_setting_mask_invalid));
            e3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            tPTextField.setError((CharSequence) !com.tplink.tpm5.component.quicksetup.view.common.d.s(tPTextField.getText()) ? getString(R.string.quicksetup_ip_setting_dns_invalid) : null);
            e3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(String str) {
        if (str != null) {
            this.C = str;
            Y2((QsWanBean) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(String str) {
        if (str != null) {
            this.D = str;
            Y2((QsWanBean) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(QsVlanBean qsVlanBean) {
        if (qsVlanBean != null) {
            this.f77456x = qsVlanBean;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(QsMacCloneBean qsMacCloneBean) {
        if (qsMacCloneBean != null) {
            this.f77457y = qsMacCloneBean;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(MeshPPPOEAdvancedBean meshPPPOEAdvancedBean) {
        if (meshPPPOEAdvancedBean != null) {
            this.A = meshPPPOEAdvancedBean;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(QsWanIPv6Bean qsWanIPv6Bean) {
        if (qsWanIPv6Bean != null) {
            this.B = qsWanIPv6Bean;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            tPTextField.setError((CharSequence) (TextUtils.isEmpty(tPTextField.getText()) || vd.b.v(tPTextField.getText())) ? null : getString(R.string.advanced_vpn_server_invalid));
            e3();
        }
    }

    @NonNull
    public static MeshRouterWanSettingFragment X2(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        MeshRouterWanSettingFragment meshRouterWanSettingFragment = new MeshRouterWanSettingFragment();
        meshRouterWanSettingFragment.setArguments(bundle);
        return meshRouterWanSettingFragment;
    }

    private void Z2(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new d(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new x0(this, tPTextField));
    }

    private void a3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new e(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new u0(this, tPTextField));
    }

    private boolean b2() {
        String trim = this.f77454v.f82715c.getText().trim();
        if (xd.b.d(trim) > 63 || !vd.b.t(trim)) {
            this.f77454v.f82715c.setError((CharSequence) getString(R.string.advanced_ipv4_ds_lite_aftr_name_invalid));
            return false;
        }
        this.f77454v.f82715c.setError((CharSequence) null);
        return true;
    }

    private void b3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new b(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new y0(this, tPTextField));
    }

    private boolean c2() {
        String text = this.f77452t.f82984d.getText();
        String text2 = this.f77452t.f82985e.getText();
        String text3 = this.f77452t.f82992l.getText();
        if (text.length() > 255) {
            this.f77452t.f82984d.setError((CharSequence) getString(R.string.quicksetup_ip_setting_username_invalid));
        } else {
            this.f77452t.f82984d.setError((CharSequence) null);
        }
        if (text2.length() > 255) {
            this.f77452t.f82985e.setError((CharSequence) getString(R.string.wireless_psw_invalid));
        } else {
            this.f77452t.f82985e.setError((CharSequence) null);
        }
        if (!vd.b.v(text3)) {
            this.f77452t.f82992l.setError((CharSequence) getString(R.string.advanced_vpn_server_invalid));
            return false;
        }
        this.f77452t.f82992l.setError((CharSequence) null);
        return true;
    }

    private void c3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new c(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new j0(this, tPTextField));
    }

    private boolean d2() {
        String text = this.f77450r.f83242e.getText();
        String text2 = this.f77450r.f83244g.getText();
        if (text.length() > 255) {
            this.f77450r.f83242e.setError((CharSequence) getString(R.string.quicksetup_ip_setting_username_invalid));
            return false;
        }
        this.f77450r.f83242e.setError((CharSequence) null);
        if (text2.length() > 255) {
            this.f77450r.f83244g.setError((CharSequence) getString(R.string.wireless_psw_invalid));
            return true;
        }
        this.f77450r.f83244g.setError((CharSequence) null);
        return true;
    }

    private void d3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new g(tPTextField));
    }

    private boolean e2() {
        String text = this.f77453u.f83756d.getText();
        String text2 = this.f77453u.f83757e.getText();
        String text3 = this.f77453u.f83764l.getText();
        if (text.length() > 255) {
            this.f77453u.f83756d.setError((CharSequence) getString(R.string.quicksetup_ip_setting_username_invalid));
        } else {
            this.f77453u.f83756d.setError((CharSequence) null);
        }
        if (text2.length() > 255) {
            this.f77453u.f83757e.setError((CharSequence) getString(R.string.wireless_psw_invalid));
        } else {
            this.f77453u.f83757e.setError((CharSequence) null);
        }
        if (!vd.b.v(text3)) {
            this.f77453u.f83764l.setError((CharSequence) getString(R.string.advanced_vpn_server_invalid));
            return false;
        }
        this.f77453u.f83764l.setError((CharSequence) null);
        return true;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x022f, code lost:
        if (r9.f77452t.f82990j.getError() == null) goto L_0x0231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x02a1, code lost:
        if (r9.f77451s.f83934e.getError() == null) goto L_0x02b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x02b6, code lost:
        if (r9.f77450r.f83244g.getError() == null) goto L_0x02b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00e9, code lost:
        if (android.text.TextUtils.isEmpty(r9.f77454v.f82715c.getText()) == false) goto L_0x02b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x018c, code lost:
        if (r9.f77453u.f83762j.getError() == null) goto L_0x0231;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e3() {
        /*
            r9 = this;
            java.lang.String r0 = r9.C
            int r1 = r0.hashCode()
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            java.lang.String r6 = "static_ip"
            r7 = 0
            r8 = 1
            switch(r1) {
                case -2081758056: goto L_0x00ac;
                case -1322525251: goto L_0x00a2;
                case -1011595271: goto L_0x0098;
                case -520995594: goto L_0x008d;
                case -285428441: goto L_0x0082;
                case 109850: goto L_0x0077;
                case 3269186: goto L_0x006d;
                case 3447932: goto L_0x0063;
                case 106882118: goto L_0x0059;
                case 313284348: goto L_0x004e;
                case 1238769324: goto L_0x0042;
                case 1242019229: goto L_0x0036;
                case 1496580591: goto L_0x002b;
                case 1504766824: goto L_0x001f;
                case 2125908816: goto L_0x0013;
                default: goto L_0x0011;
            }
        L_0x0011:
            goto L_0x00b4
        L_0x0013:
            java.lang.String r1 = "map_e_ipv6_option"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 8
            goto L_0x00b5
        L_0x001f:
            java.lang.String r1 = "ds_lite_xpass"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 12
            goto L_0x00b5
        L_0x002b:
            java.lang.String r1 = "ds_lite_other"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = r2
            goto L_0x00b5
        L_0x0036:
            java.lang.String r1 = "map_e_ocn"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 10
            goto L_0x00b5
        L_0x0042:
            java.lang.String r1 = "ds_lite_v6_connect"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 13
            goto L_0x00b5
        L_0x004e:
            java.lang.String r1 = "map_e_v6_plus"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 7
            goto L_0x00b5
        L_0x0059:
            java.lang.String r1 = "pppoe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = r7
            goto L_0x00b5
        L_0x0063:
            java.lang.String r1 = "pptp"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = r4
            goto L_0x00b5
        L_0x006d:
            java.lang.String r1 = "l2tp"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = r5
            goto L_0x00b5
        L_0x0077:
            java.lang.String r1 = "ocn"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 9
            goto L_0x00b5
        L_0x0082:
            java.lang.String r1 = "dynamic_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 14
            goto L_0x00b5
        L_0x008d:
            java.lang.String r1 = "ds_lite_transix"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 11
            goto L_0x00b5
        L_0x0098:
            java.lang.String r1 = "v6_plus"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = 6
            goto L_0x00b5
        L_0x00a2:
            java.lang.String r1 = "dslite"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x00b4
            r0 = r3
            goto L_0x00b5
        L_0x00ac:
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L_0x00b4
            r0 = r8
            goto L_0x00b5
        L_0x00b4:
            r0 = -1
        L_0x00b5:
            if (r0 == 0) goto L_0x02a4
            if (r0 == r8) goto L_0x0239
            if (r0 == r5) goto L_0x0190
            if (r0 == r4) goto L_0x00ed
            if (r0 == r3) goto L_0x00c3
            if (r0 == r2) goto L_0x00c3
            goto L_0x02ba
        L_0x00c3:
            boolean r0 = r9.A2()
            if (r0 == 0) goto L_0x00d3
            gk.ik r0 = r9.f77454v
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f82714b
            boolean r0 = r0.I()
            if (r0 != 0) goto L_0x02ba
        L_0x00d3:
            gk.ik r0 = r9.f77454v
            com.tplink.design.text.TPTextField r0 = r0.f82715c
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x02b9
            gk.ik r0 = r9.f77454v
            com.tplink.design.text.TPTextField r0 = r0.f82715c
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x02b9
            goto L_0x02b8
        L_0x00ed:
            gk.mk r0 = r9.f77453u
            com.tplink.design.text.TPTextField r0 = r0.f83756d
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x011b
            gk.mk r0 = r9.f77453u
            com.tplink.design.text.TPTextField r0 = r0.f83757e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x011b
            gk.mk r0 = r9.f77453u
            com.tplink.design.text.TPTextField r0 = r0.f83764l
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x011b
            gk.mk r0 = r9.f77453u
            com.tplink.design.text.TPTextField r0 = r0.f83764l
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x011b
            r0 = r8
            goto L_0x011c
        L_0x011b:
            r0 = r7
        L_0x011c:
            java.lang.String r1 = r9.D
            boolean r1 = r6.equals(r1)
            if (r1 == 0) goto L_0x0236
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83755c
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83755c
            java.lang.String r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0232
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83763k
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83763k
            java.lang.String r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0232
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83754b
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83754b
            java.lang.String r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0232
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83758f
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83758f
            java.lang.String r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0232
            gk.mk r1 = r9.f77453u
            com.tplink.design.text.TPTextField r1 = r1.f83762j
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            goto L_0x0231
        L_0x0190:
            gk.jk r0 = r9.f77452t
            com.tplink.design.text.TPTextField r0 = r0.f82984d
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x01be
            gk.jk r0 = r9.f77452t
            com.tplink.design.text.TPTextField r0 = r0.f82985e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x01be
            gk.jk r0 = r9.f77452t
            com.tplink.design.text.TPTextField r0 = r0.f82992l
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x01be
            gk.jk r0 = r9.f77452t
            com.tplink.design.text.TPTextField r0 = r0.f82992l
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x01be
            r0 = r8
            goto L_0x01bf
        L_0x01be:
            r0 = r7
        L_0x01bf:
            java.lang.String r1 = r9.D
            boolean r1 = r6.equals(r1)
            if (r1 == 0) goto L_0x0236
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82983c
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82983c
            java.lang.String r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0232
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82991k
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82991k
            java.lang.String r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0232
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82982b
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82982b
            java.lang.String r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0232
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82986f
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82986f
            java.lang.String r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0232
            gk.jk r1 = r9.f77452t
            com.tplink.design.text.TPTextField r1 = r1.f82990j
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x0232
        L_0x0231:
            r7 = r8
        L_0x0232:
            r8 = r0 & r7
            goto L_0x02ba
        L_0x0236:
            r8 = r0
            goto L_0x02ba
        L_0x0239:
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83932c
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x02b9
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83932c
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x02b9
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83936g
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x02b9
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83936g
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x02b9
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83931b
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x02b9
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83931b
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x02b9
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83933d
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x02b9
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83933d
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x02b9
            gk.nk r0 = r9.f77451s
            com.tplink.design.text.TPTextField r0 = r0.f83934e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x02b9
            goto L_0x02b8
        L_0x02a4:
            gk.kk r0 = r9.f77450r
            com.tplink.design.text.TPTextField r0 = r0.f83242e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x02b9
            gk.kk r0 = r9.f77450r
            com.tplink.design.text.TPTextField r0 = r0.f83244g
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x02b9
        L_0x02b8:
            r7 = r8
        L_0x02b9:
            r8 = r7
        L_0x02ba:
            T r0 = r9.f21616j
            gk.na r0 = (gk.na) r0
            android.widget.Button r0 = r0.f83880h
            r0.setEnabled(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshRouterWanSettingFragment.e3():void");
    }

    private boolean f2(@NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5) {
        String trim = tPTextField.getText().trim();
        String trim2 = tPTextField2.getText().trim();
        String trim3 = tPTextField3.getText().trim();
        String trim4 = tPTextField4.getText().trim();
        String trim5 = tPTextField5.getText().trim();
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.m(trim)) {
            tPTextField.setError((CharSequence) getString(R.string.advanced_ip_invalid));
            return false;
        }
        tPTextField.setError((CharSequence) null);
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.l(trim2)) {
            tPTextField2.setError((CharSequence) getString(R.string.quicksetup_ip_setting_mask_invalid));
            return false;
        }
        tPTextField2.setError((CharSequence) null);
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.j(trim3)) {
            tPTextField3.setError((CharSequence) getString(R.string.quicksetup_ip_setting_gateway_invalid));
            return false;
        }
        tPTextField3.setError((CharSequence) null);
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.k(trim4)) {
            tPTextField4.setError((CharSequence) getString(R.string.quicksetup_ip_setting_dns_invalid));
            return false;
        }
        tPTextField4.setError((CharSequence) null);
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.s(trim5)) {
            tPTextField5.setError((CharSequence) getString(R.string.quicksetup_ip_setting_dns_invalid));
            return false;
        }
        tPTextField5.setError((CharSequence) null);
        return true;
    }

    private void f3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new h(tPTextField));
    }

    private boolean g2() {
        String str = this.C;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2081758056:
                if (str.equals("static_ip")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1322525251:
                if (str.equals("dslite")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3269186:
                if (str.equals("l2tp")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3447932:
                if (str.equals("pptp")) {
                    c10 = 3;
                    break;
                }
                break;
            case 106882118:
                if (str.equals("pppoe")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1496580591:
                if (str.equals(DialType.DS_LITE_OTHER)) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                nk nkVar = this.f77451s;
                return f2(nkVar.f83932c, nkVar.f83936g, nkVar.f83931b, nkVar.f83933d, nkVar.f83934e);
            case 1:
            case 5:
                if (!A2() || !this.f77454v.f82714b.I()) {
                    return b2();
                }
                return true;
            case 2:
                if (!c2()) {
                    return false;
                }
                if (!"static_ip".equals(this.D)) {
                    return true;
                }
                jk jkVar = this.f77452t;
                return f2(jkVar.f82983c, jkVar.f82991k, jkVar.f82982b, jkVar.f82986f, jkVar.f82990j);
            case 3:
                if (!e2()) {
                    return false;
                }
                if (!"static_ip".equals(this.D)) {
                    return true;
                }
                mk mkVar = this.f77453u;
                return f2(mkVar.f83755c, mkVar.f83763k, mkVar.f83754b, mkVar.f83758f, mkVar.f83762j);
            case 4:
                return d2();
            default:
                return true;
        }
    }

    private void g3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new f(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new w0(this, tPTextField));
    }

    @NonNull
    private QsWanBean h2() {
        String trim = this.f77452t.f82984d.getText().trim();
        String trim2 = this.f77452t.f82985e.getText().trim();
        String trim3 = this.f77452t.f82992l.getText().trim();
        if ("static_ip".equals(this.D)) {
            String trim4 = this.f77452t.f82983c.getText().trim();
            String trim5 = this.f77452t.f82991k.getText().trim();
            String trim6 = this.f77452t.f82982b.getText().trim();
            String trim7 = this.f77452t.f82986f.getText().trim();
            String trim8 = this.f77452t.f82990j.getText().trim();
            QsIpAccountBean qsIpAccountBean = new QsIpAccountBean(trim, trim2);
            qsIpAccountBean.setVpnServer(trim3);
            QsWanBean qsWanBean = new QsWanBean("l2tp", false, qsIpAccountBean);
            qsWanBean.setSecondaryConnection("static_ip");
            qsWanBean.setConnectionInfo(new QsIpInfoBean(trim4, trim5, trim6, trim7, trim8));
            return qsWanBean;
        }
        QsIpAccountBean qsIpAccountBean2 = new QsIpAccountBean(trim, trim2);
        qsIpAccountBean2.setVpnServer(trim3);
        QsWanBean qsWanBean2 = new QsWanBean("l2tp", true, qsIpAccountBean2);
        qsWanBean2.setSecondaryConnection("dynamic_ip");
        return qsWanBean2;
    }

    private void h3() {
        int i10;
        TextView textView;
        MeshInfoBean meshInfoBean = this.f77455w;
        if (meshInfoBean != null) {
            int tipType = meshInfoBean.getTipType();
            if (tipType == 50) {
                textView = ((na) this.f21616j).f83885m;
                i10 = R.string.quicksetup_ip_setting_unknown;
            } else if (tipType != 51) {
                textView = ((na) this.f21616j).f83885m;
                i10 = R.string.quicksetup_ip_setting_we_need;
            } else {
                textView = ((na) this.f21616j).f83885m;
                i10 = R.string.quicksetup_ip_setting_password_error;
            }
            textView.setText(getString(i10));
        }
    }

    @Nullable
    private QsWanIPv6Bean i2() {
        if (((v) this.f77872l).c0()) {
            td.a.f("onb ipv6 new data ok");
            if (this.B == null) {
                QsWanIPv6Bean qsWanIPv6Bean = new QsWanIPv6Bean();
                this.B = qsWanIPv6Bean;
                qsWanIPv6Bean.setEnableIpv6(Boolean.FALSE);
            }
            return this.B;
        }
        td.a.f("onb ipv6 new data error-support: " + ((v) this.f77872l).c0());
        return null;
    }

    private void i3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new i(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new r0(this, tPTextField));
    }

    private QsMacCloneBean j2() {
        this.f77457y = ((v) this.f77872l).t().f();
        if (((v) this.f77872l).d0() && this.f77457y == null) {
            QsMacCloneBean qsMacCloneBean = new QsMacCloneBean();
            this.f77457y = qsMacCloneBean;
            qsMacCloneBean.setEnable(false);
        }
        return this.f77457y;
    }

    private void j3() {
        QsIspBean qsIspBean;
        this.f77876p.b().setVlanBean(k2());
        this.f77876p.b().setMacCloneBean(j2());
        QsWanBean l22 = l2();
        if (l22 != null) {
            l22.setIpv6(i2());
        }
        this.f77876p.b().setWanBean(l22);
        if (((v) this.f77872l).Z()) {
            qsIspBean = new QsIspBean();
            qsIspBean.setType("custom");
            qsIspBean.setCountry(RegionCode.DE.getRegionCode());
        } else {
            qsIspBean = null;
        }
        this.f77876p.b().setWanIspBean(qsIspBean);
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            if (B2()) {
                this.f77875o.i3(true);
                this.f77877q.d();
                return;
            }
            this.f77877q.l();
        }
    }

    private QsVlanBean k2() {
        this.f77456x = ((v) this.f77872l).M().f();
        if (((v) this.f77872l).h0() && this.f77456x == null) {
            QsVlanBean qsVlanBean = new QsVlanBean();
            this.f77456x = qsVlanBean;
            qsVlanBean.setEnable(false);
            if (((v) this.f77872l).j0()) {
                this.f77456x.setIptvEnable(Boolean.FALSE);
            }
        }
        return this.f77456x;
    }

    @Nullable
    private QsWanBean l2() {
        String str = this.C;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2081758056:
                if (str.equals("static_ip")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1322525251:
                if (str.equals("dslite")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1011595271:
                if (str.equals("v6_plus")) {
                    c10 = 2;
                    break;
                }
                break;
            case -520995594:
                if (str.equals(DialType.DS_LITE_TRANSIX)) {
                    c10 = 3;
                    break;
                }
                break;
            case -285428441:
                if (str.equals("dynamic_ip")) {
                    c10 = 4;
                    break;
                }
                break;
            case 109850:
                if (str.equals("ocn")) {
                    c10 = 5;
                    break;
                }
                break;
            case 3269186:
                if (str.equals("l2tp")) {
                    c10 = 6;
                    break;
                }
                break;
            case 3447932:
                if (str.equals("pptp")) {
                    c10 = 7;
                    break;
                }
                break;
            case 106882118:
                if (str.equals("pppoe")) {
                    c10 = 8;
                    break;
                }
                break;
            case 313284348:
                if (str.equals(DialType.MAP_E_V6_PLUS)) {
                    c10 = 9;
                    break;
                }
                break;
            case 1238769324:
                if (str.equals(DialType.DS_LITE_V6_CONNECT)) {
                    c10 = 10;
                    break;
                }
                break;
            case 1242019229:
                if (str.equals(DialType.MAP_E_OCN)) {
                    c10 = 11;
                    break;
                }
                break;
            case 1496580591:
                if (str.equals(DialType.DS_LITE_OTHER)) {
                    c10 = 12;
                    break;
                }
                break;
            case 1504766824:
                if (str.equals(DialType.DS_LITE_XPASS)) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 2125908816:
                if (str.equals(DialType.MAP_E_IPV6_OPTION)) {
                    c10 = 14;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new QsWanBean("static_ip", false, new QsIpInfoBean(this.f77451s.f83932c.getText().trim(), this.f77451s.f83936g.getText().trim(), this.f77451s.f83931b.getText().trim(), this.f77451s.f83933d.getText().trim(), this.f77451s.f83934e.getText().trim()));
            case 1:
            case 12:
                String trim = this.f77454v.f82715c.getText().trim();
                QsWanBean qsWanBean = new QsWanBean(this.C, true);
                if (A2()) {
                    qsWanBean.setAftrType(this.f77454v.f82714b.I() ? "auto" : "manual");
                }
                if (!A2() || !this.f77454v.f82714b.I()) {
                    qsWanBean.setAftrName(trim);
                }
                return qsWanBean;
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                String str2 = this.C;
                return new QsWanBean(str2, "dynamic_ip".equals(str2));
            case 6:
                return h2();
            case 7:
                return m2();
            case 8:
                QsWanBean qsWanBean2 = new QsWanBean("pppoe", true, new QsIpAccountBean(this.f77450r.f83242e.getText().trim(), this.f77450r.f83244g.getText().trim()));
                if (((v) this.f77872l).e0()) {
                    if (((v) this.f77872l).A().f() != null) {
                        this.A = ((v) this.f77872l).A().f();
                    }
                    qsWanBean2.setServiceInfoBean(new ServiceInfoBean(this.A.isAdvancedEnable(), this.A.getServiceName(), this.A.getServerName()));
                }
                return qsWanBean2;
            default:
                return null;
        }
    }

    @NonNull
    private QsWanBean m2() {
        String trim = this.f77453u.f83756d.getText().trim();
        String trim2 = this.f77453u.f83757e.getText().trim();
        String trim3 = this.f77453u.f83764l.getText().trim();
        if ("static_ip".equals(this.D)) {
            String trim4 = this.f77453u.f83755c.getText().trim();
            String trim5 = this.f77453u.f83763k.getText().trim();
            String trim6 = this.f77453u.f83754b.getText().trim();
            String trim7 = this.f77453u.f83758f.getText().trim();
            String trim8 = this.f77453u.f83762j.getText().trim();
            QsIpAccountBean qsIpAccountBean = new QsIpAccountBean(trim, trim2);
            qsIpAccountBean.setVpnServer(trim3);
            QsWanBean qsWanBean = new QsWanBean("pptp", false, qsIpAccountBean);
            qsWanBean.setSecondaryConnection("static_ip");
            qsWanBean.setConnectionInfo(new QsIpInfoBean(trim4, trim5, trim6, trim7, trim8));
            return qsWanBean;
        }
        QsIpAccountBean qsIpAccountBean2 = new QsIpAccountBean(trim, trim2);
        qsIpAccountBean2.setVpnServer(trim3);
        QsWanBean qsWanBean2 = new QsWanBean("pptp", true, qsIpAccountBean2);
        qsWanBean2.setSecondaryConnection("dynamic_ip");
        return qsWanBean2;
    }

    private void n2() {
        ((v) this.f77872l).x0(this.B);
        MeshAdvancedSettingFragment.U3(this.C).show(getChildFragmentManager(), MeshAdvancedSettingFragment.class.getSimpleName());
    }

    private void o2(boolean z10) {
        MeshDialTypeSelectFragment.x3(z10, this.C).show(getChildFragmentManager(), MeshDialTypeSelectFragment.class.getName());
    }

    private void p2() {
        MeshSyncSettingFragment F3 = MeshSyncSettingFragment.F3(this.f77873m.getModel(), this.f77455w.getExtraInfoBean() == null ? null : this.f77455w.getExtraInfoBean().getDeviceColor());
        F3.G3(new s0(this));
        F3.show(getChildFragmentManager(), MeshSyncSettingFragment.class.getName());
    }

    private void q2(QsWanBean qsWanBean) {
        if (qsWanBean != null) {
            if (A2()) {
                this.f77454v.f82714b.setActionChecked("auto".equals(qsWanBean.getAftrType()));
            }
            if (!A2() || "manual".equals(qsWanBean.getAftrType())) {
                String aftrName = qsWanBean.getAftrName();
                TPTextField tPTextField = this.f77454v.f82715c;
                if (aftrName == null) {
                    aftrName = "";
                }
                tPTextField.setText(aftrName);
            }
        }
    }

    /* access modifiers changed from: private */
    public void r2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            ((v) this.f77872l).x0(this.B);
            MeshIPv6SettingFragment.B4(this.B, this.C).show(getChildFragmentManager(), MeshIPv6SettingFragment.class.getName());
        }
    }

    private void s2(QsWanBean qsWanBean) {
        TPConstraintCardView tPConstraintCardView;
        int i10;
        if (qsWanBean != null) {
            QsIpAccountBean userInfo = qsWanBean.getUserInfo();
            if (userInfo != null) {
                this.f77452t.f82984d.setText(userInfo.getUsername());
                this.f77452t.f82985e.setText(userInfo.getPassword());
                this.f77452t.f82992l.setText(userInfo.getVpnServer());
            }
            QsIpInfoBean connectionInfo = qsWanBean.getConnectionInfo();
            if (connectionInfo != null && "static_ip".equals(this.D)) {
                this.f77452t.f82983c.setText(connectionInfo.getIp());
                this.f77452t.f82991k.setText(connectionInfo.getMask());
                this.f77452t.f82982b.setText(connectionInfo.getGateway());
                this.f77452t.f82986f.setText(connectionInfo.getDns1());
                this.f77452t.f82990j.setText(connectionInfo.getDns2());
            }
        }
        if ("static_ip".equals(this.D)) {
            this.f77452t.f82988h.setContentText((int) R.string.advanced_static_ip);
            tPConstraintCardView = this.f77452t.f82989i;
            i10 = 0;
        } else {
            this.f77452t.f82988h.setContentText((int) R.string.advanced_dynamic_ip);
            tPConstraintCardView = this.f77452t.f82989i;
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
    }

    private void t2(@NonNull QsWanBean qsWanBean) {
        ServiceInfoBean serviceInfoBean = qsWanBean.getServiceInfoBean();
        boolean z10 = serviceInfoBean != null && serviceInfoBean.isEnable();
        String str = "";
        String serviceName = (serviceInfoBean == null || serviceInfoBean.getServiceName() == null) ? str : serviceInfoBean.getServiceName();
        if (!(serviceInfoBean == null || serviceInfoBean.getServerName() == null)) {
            str = serviceInfoBean.getServerName();
        }
        this.A = new MeshPPPOEAdvancedBean(z10, serviceName, str);
    }

    private void u2(QsWanBean qsWanBean) {
        if (qsWanBean != null) {
            QsIpAccountBean userInfo = qsWanBean.getUserInfo();
            if (userInfo != null) {
                this.f77450r.f83242e.setText(userInfo.getUsername());
                this.f77450r.f83244g.setText(userInfo.getPassword());
            }
            if (((v) this.f77872l).e0()) {
                t2(qsWanBean);
            }
        }
    }

    private void v2(QsWanBean qsWanBean) {
        TPConstraintCardView tPConstraintCardView;
        int i10;
        if (qsWanBean != null) {
            QsIpAccountBean userInfo = qsWanBean.getUserInfo();
            if (userInfo != null) {
                this.f77453u.f83756d.setText(userInfo.getUsername());
                this.f77453u.f83757e.setText(userInfo.getPassword());
                this.f77453u.f83764l.setText(userInfo.getVpnServer());
            }
            QsIpInfoBean connectionInfo = qsWanBean.getConnectionInfo();
            if (connectionInfo != null && "static_ip".equals(this.D)) {
                this.f77453u.f83755c.setText(connectionInfo.getIp());
                this.f77453u.f83763k.setText(connectionInfo.getMask());
                this.f77453u.f83754b.setText(connectionInfo.getGateway());
                this.f77453u.f83758f.setText(connectionInfo.getDns1());
                this.f77453u.f83762j.setText(connectionInfo.getDns2());
            }
        }
        if ("static_ip".equals(this.D)) {
            this.f77453u.f83760h.setContentText((int) R.string.advanced_static_ip);
            tPConstraintCardView = this.f77453u.f83761i;
            i10 = 0;
        } else {
            this.f77453u.f83760h.setContentText((int) R.string.advanced_dynamic_ip);
            tPConstraintCardView = this.f77453u.f83761i;
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
    }

    private void w2(QsWanBean qsWanBean) {
        QsIpInfoBean ipInfo;
        if (qsWanBean != null && (ipInfo = qsWanBean.getIpInfo()) != null) {
            this.f77451s.f83932c.setText(ipInfo.getIp());
            this.f77451s.f83936g.setText(ipInfo.getMask());
            this.f77451s.f83931b.setText(ipInfo.getGateway());
            this.f77451s.f83933d.setText(ipInfo.getDns1());
            this.f77451s.f83934e.setText(ipInfo.getDns2());
        }
    }

    private void x2() {
        com.tplink.design.util.accessibility.g.g(((na) this.f21616j).f83882j).g();
        com.tplink.design.util.accessibility.g.g(((na) this.f21616j).f83876d).g();
        com.tplink.design.util.accessibility.g.g(((na) this.f21616j).f83874b).g();
        com.tplink.design.util.accessibility.g.b(((na) this.f21616j).f83886n);
    }

    private void y2() {
        if (A2()) {
            this.f77454v.f82714b.setActionChecked(true);
            this.f77454v.f82714b.setVisibility(0);
            this.f77454v.f82714b.K(false);
            this.f77454v.f82716d.setVisibility(0);
            this.f77454v.f82715c.setVisibility(8);
        } else {
            this.f77454v.f82714b.setVisibility(8);
            this.f77454v.f82716d.setVisibility(8);
            this.f77454v.f82715c.setVisibility(0);
        }
        this.f77454v.f82714b.getActionSwitch().setOnUserCheckedChangeListener(new t0(this));
        this.f77454v.f82715c.addTextChangedListener(new a());
        EditText editText = this.f77454v.f82715c.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new v0(this));
    }

    private void z2(String str) {
        EnumVLANMode s02 = ((v) this.f77872l).s0(str);
        QsVlanBean qsVlanBean = new QsVlanBean();
        this.f77456x = qsVlanBean;
        boolean z10 = true;
        qsVlanBean.setEnable(true);
        this.f77456x.setIspName(s02.getVlanIspName());
        this.f77456x.setId(Integer.valueOf(s02.getVlanId()));
        if (s02.getVlanPriority() >= 0) {
            this.f77456x.setPriority(Integer.valueOf(s02.getVlanPriority()));
        }
        boolean z11 = s02 == EnumVLANMode.PHILIPPINES_PLDT;
        this.f77456x.setIptvMode(z11 ? "bridge" : "normal");
        if ((s02.getIptvVlanId() < 0 || s02.getIptvVlanPriority() < 0) && !z11) {
            z10 = false;
        }
        this.f77456x.setIptvEnable(Boolean.valueOf(z10));
        if (z10) {
            this.f77456x.setIptvIspName(s02.getIptvIspName());
            if (!z11) {
                this.f77456x.setIptvId(Integer.valueOf(s02.getIptvVlanId()));
                this.f77456x.setIptvPriority(Integer.valueOf(s02.getIptvVlanPriority()));
            }
        }
    }

    /* access modifiers changed from: protected */
    public void Y2(QsWanBean qsWanBean) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        TPTwoLineItemView tPTwoLineItemView2;
        int i11;
        int i12 = 8;
        ((na) this.f21616j).f83882j.setVisibility(8);
        ((na) this.f21616j).f83884l.getRoot().setVisibility(8);
        ((na) this.f21616j).f83881i.getRoot().setVisibility(8);
        ((na) this.f21616j).f83879g.getRoot().setVisibility(8);
        ((na) this.f21616j).f83883k.getRoot().setVisibility(8);
        ((na) this.f21616j).f83878f.getRoot().setVisibility(8);
        String str = this.C;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2081758056:
                if (str.equals("static_ip")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1322525251:
                if (str.equals("dslite")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1011595271:
                if (str.equals("v6_plus")) {
                    c10 = 2;
                    break;
                }
                break;
            case -520995594:
                if (str.equals(DialType.DS_LITE_TRANSIX)) {
                    c10 = 3;
                    break;
                }
                break;
            case -285428441:
                if (str.equals("dynamic_ip")) {
                    c10 = 4;
                    break;
                }
                break;
            case 109850:
                if (str.equals("ocn")) {
                    c10 = 5;
                    break;
                }
                break;
            case 3269186:
                if (str.equals("l2tp")) {
                    c10 = 6;
                    break;
                }
                break;
            case 3447932:
                if (str.equals("pptp")) {
                    c10 = 7;
                    break;
                }
                break;
            case 106882118:
                if (str.equals("pppoe")) {
                    c10 = 8;
                    break;
                }
                break;
            case 313284348:
                if (str.equals(DialType.MAP_E_V6_PLUS)) {
                    c10 = 9;
                    break;
                }
                break;
            case 1238769324:
                if (str.equals(DialType.DS_LITE_V6_CONNECT)) {
                    c10 = 10;
                    break;
                }
                break;
            case 1242019229:
                if (str.equals(DialType.MAP_E_OCN)) {
                    c10 = 11;
                    break;
                }
                break;
            case 1496580591:
                if (str.equals(DialType.DS_LITE_OTHER)) {
                    c10 = 12;
                    break;
                }
                break;
            case 1504766824:
                if (str.equals(DialType.DS_LITE_XPASS)) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 2125908816:
                if (str.equals(DialType.MAP_E_IPV6_OPTION)) {
                    c10 = 14;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                ((na) this.f21616j).f83877e.setContentText((int) R.string.advanced_static_ip);
                ((na) this.f21616j).f83884l.getRoot().setVisibility(0);
                w2(qsWanBean);
                break;
            case 1:
            case 12:
                ((na) this.f21616j).f83877e.setContentText("dslite".equals(this.C) ? R.string.advanced_ipv4_ds_lite : R.string.connection_type_other_ds_lite);
                ((na) this.f21616j).f83878f.getRoot().setVisibility(0);
                ((na) this.f21616j).f83878f.f82714b.setVisibility(A2() ? 0 : 8);
                ((na) this.f21616j).f83878f.f82715c.setVisibility((!A2() || !this.f77454v.f82714b.I()) ? 0 : 8);
                TextView textView = ((na) this.f21616j).f83878f.f82716d;
                if (A2() && this.f77454v.f82714b.I()) {
                    i12 = 0;
                }
                textView.setVisibility(i12);
                q2(qsWanBean);
                break;
            case 2:
                tPTwoLineItemView = ((na) this.f21616j).f83877e;
                i10 = R.string.advanced_ipv4_v6_plus;
                break;
            case 3:
            case 10:
            case 13:
                if (DialType.DS_LITE_TRANSIX.equals(this.C)) {
                    tPTwoLineItemView2 = ((na) this.f21616j).f83877e;
                    i11 = R.string.connection_type_ds_lite_transix;
                } else if (DialType.DS_LITE_XPASS.equals(this.C)) {
                    tPTwoLineItemView2 = ((na) this.f21616j).f83877e;
                    i11 = R.string.connection_type_ds_lite_xpass;
                } else {
                    tPTwoLineItemView2 = ((na) this.f21616j).f83877e;
                    i11 = R.string.connection_type_ds_lite_v6_connect;
                }
                tPTwoLineItemView2.setContentText(i11);
                ((na) this.f21616j).f83878f.getRoot().setVisibility(0);
                ((na) this.f21616j).f83878f.f82714b.setVisibility(8);
                ((na) this.f21616j).f83878f.f82715c.setVisibility(8);
                ((na) this.f21616j).f83878f.f82716d.setVisibility(8);
                break;
            case 4:
                tPTwoLineItemView = ((na) this.f21616j).f83877e;
                i10 = R.string.advanced_dynamic_ip;
                break;
            case 5:
                tPTwoLineItemView = ((na) this.f21616j).f83877e;
                i10 = R.string.advanced_ipv4_ocn;
                break;
            case 6:
                ((na) this.f21616j).f83877e.setContentText((int) R.string.advanced_ipv4_l2tp);
                ((na) this.f21616j).f83879g.getRoot().setVisibility(0);
                s2(qsWanBean);
                break;
            case 7:
                ((na) this.f21616j).f83877e.setContentText((int) R.string.port_service_type_pptp);
                ((na) this.f21616j).f83883k.getRoot().setVisibility(0);
                v2(qsWanBean);
                break;
            case 8:
                TPUnderlineButton tPUnderlineButton = ((na) this.f21616j).f83882j;
                if (this.f77455w.isSyncConfigSupport()) {
                    i12 = 0;
                }
                tPUnderlineButton.setVisibility(i12);
                ((na) this.f21616j).f83877e.setContentText((int) R.string.advanced_pppoe);
                ((na) this.f21616j).f83881i.getRoot().setVisibility(0);
                u2(qsWanBean);
                break;
            case 9:
                tPTwoLineItemView = ((na) this.f21616j).f83877e;
                i10 = R.string.connection_type_v6_plus;
                break;
            case 11:
                tPTwoLineItemView = ((na) this.f21616j).f83877e;
                i10 = R.string.connection_type_ocn_virtual_connect;
                break;
            case 14:
                tPTwoLineItemView = ((na) this.f21616j).f83877e;
                i10 = R.string.connection_type_ipv6_option;
                break;
        }
        tPTwoLineItemView.setContentText(i10);
        e3();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: a2 */
    public na q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return na.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77455w = this.f77876p.b().getMeshInfoBean();
        if (this.f77876p.b().getWanBean() != null) {
            QsWanBean wanBean = this.f77876p.b().getWanBean();
            this.f77458z = wanBean;
            this.C = wanBean.getDialType();
            this.D = this.f77458z.getSecondaryConnection();
            this.B = this.f77458z.getIpv6();
        }
        if (this.f77876p.b().getVlanBean() != null) {
            this.f77456x = this.f77876p.b().getVlanBean();
        }
        if (this.f77456x == null && ((v) this.f77872l).r() != null) {
            z2(((v) this.f77872l).r());
        }
        if (this.f77876p.b().getMacCloneBean() != null) {
            this.f77457y = this.f77876p.b().getMacCloneBean();
        }
        if (this.A == null) {
            MeshPPPOEAdvancedBean meshPPPOEAdvancedBean = new MeshPPPOEAdvancedBean();
            this.A = meshPPPOEAdvancedBean;
            meshPPPOEAdvancedBean.setAdvancedEnable(false);
        }
        td.a.f(this.B != null ? "onb ipv6 data ok" : "onb ipv6 data empty");
    }

    /* access modifiers changed from: protected */
    public void u1() {
        h3();
        kk kkVar = ((na) this.f21616j).f83881i;
        this.f77450r = kkVar;
        d3(kkVar.f83242e);
        f3(this.f77450r.f83244g);
        ((na) this.f21616j).f83882j.setText(getString(R.string.mesh_onboarding_sync_setting, getString(R.string.advanced_pppoe)));
        ((na) this.f21616j).f83882j.setOnClickListener(new l0(this));
        nk nkVar = ((na) this.f21616j).f83884l;
        this.f77451s = nkVar;
        b3(nkVar.f83932c);
        c3(this.f77451s.f83936g);
        Z2(this.f77451s.f83931b);
        a3(this.f77451s.f83933d);
        g3(this.f77451s.f83934e);
        jk jkVar = ((na) this.f21616j).f83879g;
        this.f77452t = jkVar;
        jkVar.f82988h.setOnClickListener(new m0(this));
        d3(this.f77452t.f82984d);
        f3(this.f77452t.f82985e);
        i3(this.f77452t.f82992l);
        b3(this.f77452t.f82983c);
        c3(this.f77452t.f82991k);
        Z2(this.f77452t.f82982b);
        a3(this.f77452t.f82986f);
        g3(this.f77452t.f82990j);
        mk mkVar = ((na) this.f21616j).f83883k;
        this.f77453u = mkVar;
        mkVar.f83760h.setOnClickListener(new n0(this));
        d3(this.f77453u.f83756d);
        f3(this.f77453u.f83757e);
        i3(this.f77453u.f83764l);
        b3(this.f77453u.f83755c);
        c3(this.f77453u.f83763k);
        Z2(this.f77453u.f83754b);
        a3(this.f77453u.f83758f);
        g3(this.f77453u.f83762j);
        this.f77454v = ((na) this.f21616j).f83878f;
        y2();
        ((na) this.f21616j).f83876d.setOnClickListener(new o0(this));
        ((na) this.f21616j).f83874b.setOnClickListener(new p0(this));
        ((na) this.f21616j).f83880h.setOnClickListener(new q0(this));
        Y2(this.f77458z);
        x2();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((v) this.f77872l).n().j(this, new z0(this));
        ((v) this.f77872l).G().j(this, new a1(this));
        ((v) this.f77872l).M().j(this, new b1(this));
        ((v) this.f77872l).t().j(this, new c1(this));
        ((v) this.f77872l).A().j(this, new d1(this));
        ((v) this.f77872l).C().j(this, new e1(this));
        this.f77875o.r0().j(getViewLifecycleOwner(), new k0(this));
    }
}

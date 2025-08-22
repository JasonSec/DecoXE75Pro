package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.dslwan.view.DSLWanActivity;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.DslCountryBean;
import com.tplink.tpm5.component.quicksetup.bean.DslIspInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DslMode;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIptvBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVoipBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.MeshDialTypeSelectFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import gk.fk;
import gk.gk;
import gk.hk;
import gk.kk;
import gk.ma;
import gk.nk;
import gk.qk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class MeshDslWanFragment extends MeshOnboardingBaseFragment<ma, v> {
    private static final String V1 = "is_dhcp_support";
    private static final int X = 1;
    private static final int Y = 2;
    private static final int Z = 3;

    /* renamed from: b1  reason: collision with root package name */
    private static final String f77317b1 = "default_region";

    /* renamed from: b2  reason: collision with root package name */
    private static final int f77318b2 = 1500;

    /* renamed from: i1  reason: collision with root package name */
    private static final String f77319i1 = "dsl_mode";

    /* renamed from: i2  reason: collision with root package name */
    private static final int f77320i2 = 1492;

    /* renamed from: v1  reason: collision with root package name */
    private static final String f77321v1 = "ipv4_info";

    /* renamed from: v2  reason: collision with root package name */
    private static final int f77322v2 = 1420;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f77323w2 = 1460;

    /* renamed from: x1  reason: collision with root package name */
    private static final String f77324x1 = "is_telephony_support";

    /* renamed from: x2  reason: collision with root package name */
    private static final int f77325x2 = 576;

    /* renamed from: y1  reason: collision with root package name */
    private static final String f77326y1 = "is_lan_ip_support";

    /* renamed from: y2  reason: collision with root package name */
    private static final int f77327y2 = 1480;
    private String A;
    private String B = "dynamic_ip";
    /* access modifiers changed from: private */
    public DslIspProfileBean C;
    private Map<String, DslIspInfoBean.IspInfoBean> D = new HashMap();
    private List<DslCountryBean.CountryBean> E = new ArrayList();
    private Boolean F;
    /* access modifiers changed from: private */
    public int G;
    private int H;
    /* access modifiers changed from: private */
    public String I;
    private Boolean J;
    private QsIspBean K;
    private boolean L = false;
    private boolean M = false;
    private boolean P = false;
    private boolean Q = false;
    private IPv4InfoBean S;
    private sb.c W;

    /* renamed from: r  reason: collision with root package name */
    public u f77328r;

    /* renamed from: s  reason: collision with root package name */
    private hk f77329s;

    /* renamed from: t  reason: collision with root package name */
    private gk f77330t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public qk f77331u;

    /* renamed from: v  reason: collision with root package name */
    private int f77332v = 1;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public boolean f77333w = true;

    /* renamed from: x  reason: collision with root package name */
    private boolean f77334x;

    /* renamed from: y  reason: collision with root package name */
    private String f77335y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public QsDslWanBean f77336z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 255) {
                tPTextField = MeshDslWanFragment.this.f77331u.f84772k;
                str = MeshDslWanFragment.this.getString(R.string.wireless_psw_invalid);
            } else {
                tPTextField = MeshDslWanFragment.this.f77331u.f84772k;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable.toString())) {
                MeshDslWanFragment.this.f77331u.f84767f.setError((CharSequence) null);
            } else {
                boolean unused = MeshDslWanFragment.this.T2();
            }
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable.toString())) {
                MeshDslWanFragment.this.f77331u.f84765d.setError((CharSequence) null);
            } else {
                boolean unused = MeshDslWanFragment.this.S2();
            }
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {
        d() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(editable.toString()) > 63) {
                tPTextField = MeshDslWanFragment.this.f77331u.f84768g.f81904c;
                str = MeshDslWanFragment.this.getString(R.string.advanced_ipv4_ds_lite_aftr_name_invalid);
            } else {
                tPTextField = MeshDslWanFragment.this.f77331u.f84768g.f81904c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77341a;

        e(TPTextField tPTextField) {
            this.f77341a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            String obj = editable.toString();
            if (MeshDslWanFragment.this.C.getPrefix() != null) {
                obj = MeshDslWanFragment.this.C.getPrefix() + obj;
            }
            if (MeshDslWanFragment.this.C.getPostfix() != null) {
                obj = obj + MeshDslWanFragment.this.C.getPostfix();
            }
            if (obj.length() > 255) {
                tPTextField = this.f77341a;
                str = MeshDslWanFragment.this.getString(R.string.quicksetup_ip_setting_username_invalid);
            } else {
                tPTextField = this.f77341a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class f implements TextWatcher {
        f() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = MeshDslWanFragment.this.f77331u.f84780s.f83241d;
                str = MeshDslWanFragment.this.getString(R.string.wireless_network_quick_set_password_hint, 1, 32);
            } else {
                tPTextField = MeshDslWanFragment.this.f77331u.f84780s.f83241d;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class g implements TextWatcher {
        g() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = MeshDslWanFragment.this.f77331u.f84780s.f83240c;
                str = MeshDslWanFragment.this.getString(R.string.wireless_network_quick_set_password_hint, 1, 32);
            } else {
                tPTextField = MeshDslWanFragment.this.f77331u.f84780s.f83240c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class h implements TextWatcher {
        h() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 16) {
                tPTextField = MeshDslWanFragment.this.f77331u.f84780s.f83239b;
                str = MeshDslWanFragment.this.getString(R.string.wireless_network_quick_set_password_hint, 1, 16);
            } else {
                tPTextField = MeshDslWanFragment.this.f77331u.f84780s.f83239b;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class i implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77346a;

        i(TPTextField tPTextField) {
            this.f77346a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 255) {
                tPTextField = this.f77346a;
                str = MeshDslWanFragment.this.getString(R.string.wireless_psw_invalid);
            } else {
                tPTextField = this.f77346a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class j implements TextWatcher {
        j() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (MeshDslWanFragment.this.f77331u.f84785x.I() && !TextUtils.isEmpty(MeshDslWanFragment.this.f77331u.f84766e.getText())) {
                MeshDslWanFragment meshDslWanFragment = MeshDslWanFragment.this;
                if (meshDslWanFragment.B2(meshDslWanFragment.f77331u.f84766e.getText()) > 4094) {
                    tPTextField = MeshDslWanFragment.this.f77331u.f84766e;
                    str = MeshDslWanFragment.this.getString(R.string.quicksetup_ip_setting_vlan_id_invalid);
                    tPTextField.setError((CharSequence) str);
                    MeshDslWanFragment.this.D4();
                }
            }
            tPTextField = MeshDslWanFragment.this.f77331u.f84766e;
            str = null;
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class k implements TPTopBar.c {
        k() {
        }

        public void a() {
            if (MeshDslWanFragment.this.f77333w) {
                MeshDslWanFragment.this.p();
            } else {
                MeshDslWanFragment.this.P4();
            }
        }

        public void b() {
            if (!MeshDslWanFragment.this.f77333w) {
                MeshDslWanFragment meshDslWanFragment = MeshDslWanFragment.this;
                u uVar = meshDslWanFragment.f77328r;
                if (uVar != null) {
                    uVar.a(meshDslWanFragment.f77336z);
                }
            } else if (MeshDslWanFragment.this.f77877q != null) {
                MeshDslWanFragment.this.f77877q.e();
            }
        }
    }

    class l implements TextWatcher {
        l() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            String text = MeshDslWanFragment.this.f77331u.f84776o.getText();
            int p22 = !TextUtils.isEmpty(text) ? MeshDslWanFragment.this.B2(text) : 0;
            if (TextUtils.isEmpty(text) || p22 > MeshDslWanFragment.this.G) {
                tPTextField = MeshDslWanFragment.this.f77331u.f84776o;
                str = MeshDslWanFragment.this.I;
            } else {
                tPTextField = MeshDslWanFragment.this.f77331u.f84776o;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class m implements TPTopBar.c {
        m() {
        }

        public void a() {
            if (MeshDslWanFragment.this.f77333w) {
                MeshDslWanFragment.this.p();
            } else {
                MeshDslWanFragment.this.P4();
            }
        }

        public void b() {
            MeshDslWanFragment.this.Q4();
        }
    }

    class n implements TPTopBar.c {
        n() {
        }

        public void a() {
            if (MeshDslWanFragment.this.f77333w) {
                MeshDslWanFragment.this.p();
            } else {
                MeshDslWanFragment.this.P4();
            }
        }

        public void b() {
            if (MeshDslWanFragment.this.O3()) {
                MeshDslWanFragment.this.Q4();
            } else {
                MeshDslWanFragment.this.I4();
            }
        }
    }

    class o implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77353a;

        o(TPTextField tPTextField) {
            this.f77353a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77353a;
                str = MeshDslWanFragment.this.getString(R.string.advanced_ip_invalid);
            } else {
                tPTextField = this.f77353a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class p implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77355a;

        p(TPTextField tPTextField) {
            this.f77355a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77355a;
                str = MeshDslWanFragment.this.getString(R.string.quicksetup_ip_setting_mask_invalid);
            } else {
                tPTextField = this.f77355a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class q implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77357a;

        q(TPTextField tPTextField) {
            this.f77357a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77357a;
                str = MeshDslWanFragment.this.getString(R.string.quicksetup_ip_setting_gateway_invalid);
            } else {
                tPTextField = this.f77357a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class r implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77359a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTextField f77360b;

        r(TPTextField tPTextField, TPTextField tPTextField2) {
            this.f77359a = tPTextField;
            this.f77360b = tPTextField2;
        }

        public void afterTextChanged(Editable editable) {
            if (editable.toString().length() > 32) {
                this.f77359a.setError((CharSequence) MeshDslWanFragment.this.getString(R.string.quicksetup_ip_setting_dns_invalid));
            } else {
                this.f77359a.setError((CharSequence) null);
            }
            if (this.f77360b.getError() == MeshDslWanFragment.this.getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns)) {
                this.f77360b.setError((CharSequence) null);
            }
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class s implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77362a;

        s(TPTextField tPTextField) {
            this.f77362a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = this.f77362a;
                str = MeshDslWanFragment.this.getString(R.string.quicksetup_ip_setting_dns_invalid);
            } else {
                tPTextField = this.f77362a;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class t implements TextWatcher {
        t() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 255) {
                tPTextField = MeshDslWanFragment.this.f77331u.f84773l;
                str = MeshDslWanFragment.this.getString(R.string.quicksetup_ip_setting_username_invalid);
            } else {
                tPTextField = MeshDslWanFragment.this.f77331u.f84773l;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshDslWanFragment.this.D4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface u {
        void a(QsDslWanBean qsDslWanBean);

        void b();

        void c();

        void d();
    }

    private void A2() {
        if (this.f77331u.f84767f.getVisibility() == 0 && this.f77331u.f84767f.isEnabled()) {
            this.f77331u.f84767f.addTextChangedListener(new b());
            EditText editText = this.f77331u.f84767f.getEditText();
            Objects.requireNonNull(editText);
            editText.setOnFocusChangeListener(new b0(this));
        }
        if (this.f77331u.f84765d.getVisibility() == 0 && this.f77331u.f84765d.isEnabled()) {
            this.f77331u.f84765d.addTextChangedListener(new c());
            EditText editText2 = this.f77331u.f84765d.getEditText();
            Objects.requireNonNull(editText2);
            editText2.setOnFocusChangeListener(new c0(this));
        }
    }

    private void A3() {
        MeshDSLRegionChooseFragment F3 = MeshDSLRegionChooseFragment.F3(this.A, this.E);
        F3.G3(new o(this));
        F3.show(getChildFragmentManager(), MeshDSLRegionChooseFragment.class.getName());
    }

    @NonNull
    public static MeshDslWanFragment A4(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar, String str, QsDslWanBean qsDslWanBean, boolean z10, boolean z11, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f77319i1, str);
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.U, qsDslWanBean);
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.S, z10);
        bundle.putBoolean(f77324x1, z11);
        bundle.putString(f77317b1, str2);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshDslWanFragment meshDslWanFragment = new MeshDslWanFragment();
        meshDslWanFragment.f77333w = true;
        meshDslWanFragment.setArguments(bundle);
        return meshDslWanFragment;
    }

    /* access modifiers changed from: private */
    public int B2(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            td.a.i(e10, "", new Object[0]);
            return -1;
        }
    }

    private void B3() {
        Boolean bool = null;
        if (this.f77333w) {
            this.F = this.f77875o.A0() == null ? null : this.f77875o.A0().getSupportMtuSize();
            if (this.f77875o.A0() != null) {
                bool = this.f77875o.A0().getUsernameAppendSupported();
            }
        } else {
            QsDslWanBean qsDslWanBean = this.f77336z;
            this.F = (qsDslWanBean == null || qsDslWanBean.getIpv4() == null) ? null : this.f77336z.getIpv4().getSupportMtuSize();
            QsDslWanBean qsDslWanBean2 = this.f77336z;
            if (!(qsDslWanBean2 == null || qsDslWanBean2.getIpv4() == null)) {
                bool = this.f77336z.getIpv4().getUsernameAppendSupported();
            }
        }
        this.J = bool;
        QsIspBean defaultIspInfo = this.f77875o.A0().getDefaultIspInfo();
        this.K = defaultIspInfo;
        if (defaultIspInfo != null && defaultIspInfo.getCountry() != null) {
            this.A = this.K.getCountry();
        }
    }

    @NonNull
    public static MeshDslWanFragment B4(String str, QsDslWanBean qsDslWanBean, boolean z10, boolean z11, boolean z12, boolean z13, String str2, IPv4InfoBean iPv4InfoBean, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString(f77319i1, str);
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.U, qsDslWanBean);
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.S, z10);
        bundle.putBoolean(f77324x1, z11);
        bundle.putBoolean(f77326y1, z12);
        bundle.putBoolean(V1, z13);
        bundle.putString(f77317b1, str2);
        bundle.putSerializable(f77321v1, iPv4InfoBean);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, new com.tplink.tpm5.component.onboarding.flow.b(new MeshOnboardingCriteria(OnboardingDeviceModel.fromModelOrDefault(str3)), OnboardingStep.WAN_SETTING));
        MeshDslWanFragment meshDslWanFragment = new MeshDslWanFragment();
        meshDslWanFragment.f77333w = false;
        meshDslWanFragment.setArguments(bundle);
        return meshDslWanFragment;
    }

    private void C2() {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.e();
        }
    }

    private void C3() {
        DslCountryBean.CountryBean countryBean;
        QsDslWanBean qsDslWanBean = this.f77336z;
        if (!(qsDslWanBean == null || qsDslWanBean.getIsp() == null || this.f77336z.getIsp().getCountry() == null)) {
            this.A = this.f77336z.getIsp().getCountry();
        }
        this.E.sort(new q());
        Iterator<DslCountryBean.CountryBean> it2 = this.E.iterator();
        while (true) {
            if (!it2.hasNext()) {
                countryBean = null;
                break;
            }
            countryBean = it2.next();
            if (countryBean.getCountry().equalsIgnoreCase(this.A)) {
                break;
            }
        }
        if (countryBean == null) {
            countryBean = this.E.get(0);
        }
        X4(countryBean);
    }

    private void C4() {
        this.f77331u.f84777p.setText(getString(R.string.mtu_size_tip, Integer.valueOf(this.H)));
        this.f77331u.f84776o.addTextChangedListener(new l());
        EditText editText = this.f77331u.f84776o.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new z(this));
    }

    private void D3() {
        this.f77331u.f84783v.setActionListener(new n());
        this.f77331u.f84764c.setOnClickListener(new k(this));
        this.f77331u.f84771j.getActionSwitch().setOnUserCheckedChangeListener(new l(this));
        this.f77331u.f84785x.getActionSwitch().setOnUserCheckedChangeListener(new m(this));
        this.f77331u.f84778q.setOnClickListener(new n(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01aa, code lost:
        if (r7.f77331u.f84780s.f83243f.getError() == null) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01ae, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01c9, code lost:
        if (r7.f77331u.f84780s.f83244g.getError() == null) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01ce, code lost:
        if (r1 != false) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0258  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x025a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void D4() {
        /*
            r7 = this;
            java.lang.String r0 = r7.B
            int r1 = r0.hashCode()
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            switch(r1) {
                case -2081758056: goto L_0x0041;
                case -1322525251: goto L_0x0037;
                case -285428441: goto L_0x002d;
                case 3239225: goto L_0x0023;
                case 106882114: goto L_0x0019;
                case 106882118: goto L_0x000f;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x004b
        L_0x000f:
            java.lang.String r1 = "pppoe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x004b
            r0 = r5
            goto L_0x004c
        L_0x0019:
            java.lang.String r1 = "pppoa"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x004b
            r0 = r6
            goto L_0x004c
        L_0x0023:
            java.lang.String r1 = "ipoa"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x004b
            r0 = r3
            goto L_0x004c
        L_0x002d:
            java.lang.String r1 = "dynamic_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x004b
            r0 = 5
            goto L_0x004c
        L_0x0037:
            java.lang.String r1 = "dslite"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x004b
            r0 = r2
            goto L_0x004c
        L_0x0041:
            java.lang.String r1 = "static_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x004b
            r0 = r4
            goto L_0x004c
        L_0x004b:
            r0 = -1
        L_0x004c:
            if (r0 == 0) goto L_0x0163
            if (r0 == r6) goto L_0x0149
            if (r0 == r4) goto L_0x00ff
            if (r0 == r3) goto L_0x00b5
            if (r0 == r2) goto L_0x0059
        L_0x0056:
            r0 = r6
            goto L_0x01d2
        L_0x0059:
            gk.qk r0 = r7.f77331u
            gk.fk r0 = r0.f84768g
            com.tplink.design.card.TPConstraintCardView r0 = r0.f81903b
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0081
            gk.qk r0 = r7.f77331u
            gk.fk r0 = r0.f84768g
            com.tplink.design.text.TPTextField r0 = r0.f81904c
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.fk r0 = r0.f84768g
            com.tplink.design.text.TPTextField r0 = r0.f81904c
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00b2
        L_0x0081:
            gk.qk r0 = r7.f77331u
            gk.fk r0 = r0.f84768g
            com.tplink.design.text.TPTextField r0 = r0.f81906e
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0099
            gk.qk r0 = r7.f77331u
            gk.fk r0 = r0.f84768g
            com.tplink.design.text.TPTextField r0 = r0.f81906e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00b2
        L_0x0099:
            gk.qk r0 = r7.f77331u
            gk.fk r0 = r0.f84768g
            com.tplink.design.text.TPTextField r0 = r0.f81907f
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0056
            gk.qk r0 = r7.f77331u
            gk.fk r0 = r0.f84768g
            com.tplink.design.text.TPTextField r0 = r0.f81907f
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00b2
            goto L_0x0056
        L_0x00b2:
            r0 = r5
            goto L_0x01d2
        L_0x00b5:
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.text.TPTextField r0 = r0.f83932c
            boolean r0 = r7.Q3(r0)
            if (r0 == 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.text.TPTextField r0 = r0.f83936g
            boolean r0 = r7.Q3(r0)
            if (r0 == 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.text.TPTextField r0 = r0.f83931b
            boolean r0 = r7.Q3(r0)
            if (r0 == 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.text.TPTextField r0 = r0.f83933d
            boolean r0 = r7.Q3(r0)
            if (r0 == 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.text.TPTextField r0 = r0.f83934e
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0056
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.text.TPTextField r0 = r0.f83934e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00b2
            goto L_0x0056
        L_0x00ff:
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.text.TPTextField r0 = r0.f83932c
            boolean r0 = r7.Q3(r0)
            if (r0 == 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.text.TPTextField r0 = r0.f83936g
            boolean r0 = r7.Q3(r0)
            if (r0 == 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.text.TPTextField r0 = r0.f83931b
            boolean r0 = r7.Q3(r0)
            if (r0 == 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.text.TPTextField r0 = r0.f83933d
            boolean r0 = r7.Q3(r0)
            if (r0 == 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.text.TPTextField r0 = r0.f83934e
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0056
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.text.TPTextField r0 = r0.f83934e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00b2
            goto L_0x0056
        L_0x0149:
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84779r
            com.tplink.design.text.TPTextField r0 = r0.f83242e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00b2
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84779r
            com.tplink.design.text.TPTextField r0 = r0.f83244g
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x00b2
            goto L_0x0056
        L_0x0163:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r1 = r7.J
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x01b0
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84780s
            com.tplink.design.card.TPConstraintCardView r0 = r0.f83245h
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x01b0
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84780s
            com.tplink.design.text.TPTextField r0 = r0.f83241d
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x019f
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84780s
            com.tplink.design.text.TPTextField r0 = r0.f83240c
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x019f
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84780s
            com.tplink.design.text.TPTextField r0 = r0.f83239b
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x019f
            r0 = r6
            goto L_0x01a0
        L_0x019f:
            r0 = r5
        L_0x01a0:
            gk.qk r1 = r7.f77331u
            gk.kk r1 = r1.f84780s
            com.tplink.design.text.TPTextField r1 = r1.f83243f
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x01ae
        L_0x01ac:
            r1 = r6
            goto L_0x01cc
        L_0x01ae:
            r1 = r5
            goto L_0x01cc
        L_0x01b0:
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84780s
            com.tplink.design.text.TPTextField r0 = r0.f83242e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x01be
            r0 = r6
            goto L_0x01bf
        L_0x01be:
            r0 = r5
        L_0x01bf:
            gk.qk r1 = r7.f77331u
            gk.kk r1 = r1.f84780s
            com.tplink.design.text.TPTextField r1 = r1.f83244g
            java.lang.CharSequence r1 = r1.getError()
            if (r1 != 0) goto L_0x01ae
            goto L_0x01ac
        L_0x01cc:
            if (r0 == 0) goto L_0x00b2
            if (r1 == 0) goto L_0x00b2
            goto L_0x0056
        L_0x01d2:
            if (r0 == 0) goto L_0x0203
            gk.qk r1 = r7.f77331u
            com.tplink.design.card.TPConstraintCardView r1 = r1.f84770i
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x0203
            gk.qk r1 = r7.f77331u
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f84771j
            com.tplink.design.switchmaterial.TPSwitch r1 = r1.getActionSwitch()
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto L_0x0203
            gk.qk r0 = r7.f77331u
            com.tplink.design.text.TPTextField r0 = r0.f84773l
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x0202
            gk.qk r0 = r7.f77331u
            com.tplink.design.text.TPTextField r0 = r0.f84772k
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x0202
            r0 = r6
            goto L_0x0203
        L_0x0202:
            r0 = r5
        L_0x0203:
            if (r0 == 0) goto L_0x0238
            gk.qk r1 = r7.f77331u
            com.tplink.design.card.TPConstraintCardView r1 = r1.f84784w
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x0238
            gk.qk r1 = r7.f77331u
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f84785x
            com.tplink.design.switchmaterial.TPSwitch r1 = r1.getActionSwitch()
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto L_0x0238
            gk.qk r0 = r7.f77331u
            com.tplink.design.text.TPTextField r0 = r0.f84766e
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x0237
            gk.qk r0 = r7.f77331u
            com.tplink.design.text.TPTextField r0 = r0.f84766e
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0237
            r0 = r6
            goto L_0x0238
        L_0x0237:
            r0 = r5
        L_0x0238:
            if (r0 == 0) goto L_0x025b
            gk.qk r1 = r7.f77331u
            com.tplink.design.card.TPConstraintCardView r1 = r1.f84786y
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x025b
            gk.qk r0 = r7.f77331u
            com.tplink.design.text.TPTextField r0 = r0.f84767f
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x025a
            gk.qk r0 = r7.f77331u
            com.tplink.design.text.TPTextField r0 = r0.f84765d
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x025a
            r0 = r6
            goto L_0x025b
        L_0x025a:
            r0 = r5
        L_0x025b:
            if (r0 == 0) goto L_0x0281
            gk.qk r1 = r7.f77331u
            androidx.constraintlayout.widget.Group r1 = r1.f84775n
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x0281
            gk.qk r0 = r7.f77331u
            com.tplink.design.text.TPTextField r0 = r0.f84776o
            java.lang.CharSequence r0 = r0.getError()
            if (r0 != 0) goto L_0x0280
            gk.qk r0 = r7.f77331u
            com.tplink.design.text.TPTextField r0 = r0.f84776o
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0280
            r5 = r6
        L_0x0280:
            r0 = r5
        L_0x0281:
            gk.qk r1 = r7.f77331u
            android.widget.Button r1 = r1.f84778q
            r1.setEnabled(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment.D4():void");
    }

    private boolean E2() {
        if (DslMode.ADSL.equals(c3())) {
            return T2() && S2();
        }
        return true;
    }

    private void E3() {
        DslCountryBean dslCountryBean = (DslCountryBean) kk.a.a(getContext(), "xdsl_country_timezone.json", DslCountryBean.class);
        if (dslCountryBean != null && dslCountryBean.getRegionList() != null) {
            this.E = dslCountryBean.getRegionList();
        }
    }

    private boolean F2() {
        if (!"isp".equals(this.C.getType()) && this.C.getAftrName() == null) {
            String text = this.f77331u.f84768g.f81904c.getText();
            if (TextUtils.isEmpty(text) || xd.b.d(text) > 63 || !vd.b.t(text)) {
                this.f77331u.f84768g.f81904c.setError((CharSequence) getString(R.string.advanced_ipv4_ds_lite_aftr_name_invalid));
                return false;
            }
        }
        this.f77331u.f84768g.f81904c.setError((CharSequence) null);
        return true;
    }

    private void F3() {
        DslIspInfoBean dslIspInfoBean = (DslIspInfoBean) kk.a.a(getContext(), "xdsl_isp.json", DslIspInfoBean.class);
        if (dslIspInfoBean != null && dslIspInfoBean.getDslIspInfoMap() != null) {
            this.D = dslIspInfoBean.getDslIspInfoMap();
        }
    }

    private void F4() {
        this.f77331u.f84768g.f81904c.setError((CharSequence) null);
        if (!"isp".equals(this.C.getType())) {
            this.f77331u.f84768g.f81904c.setEnabled(true);
            this.f77331u.f84768g.f81903b.setVisibility(0);
            this.f77331u.f84768g.f81904c.addTextChangedListener(new d());
            EditText editText = this.f77331u.f84768g.f81904c.getEditText();
            Objects.requireNonNull(editText);
            editText.setOnFocusChangeListener(new a0(this));
        } else if (this.C.getAftrName() == null || this.C.getAftrName().equals("::")) {
            this.f77331u.f84768g.f81903b.setVisibility(8);
        } else {
            this.f77331u.f84768g.f81903b.setVisibility(0);
            this.f77331u.f84768g.f81904c.setEnabled(false);
            this.f77331u.f84768g.f81904c.setText(this.C.getAftrName());
        }
    }

    private boolean G2() {
        return F2() && O2(this.f77331u.f84768g.f81906e, this.C) && N2(this.f77331u.f84768g.f81907f, this.C);
    }

    private void G3() {
        this.f77330t.f82190f.setActionListener(new m());
        this.f77330t.f82191g.getActionRadio().setClickable(false);
        this.f77330t.f82186b.getActionRadio().setClickable(false);
        this.f77330t.f82191g.setOnClickListener(new s(this));
        this.f77330t.f82186b.setOnClickListener(new d0(this));
        this.f77330t.f82188d.setOnClickListener(new f0(this));
    }

    private void G4() {
        DslIspProfileBean.CoUserNumberBean coUserNumberBean = null;
        this.f77331u.f84780s.f83241d.setError((CharSequence) null);
        this.f77331u.f84780s.f83240c.setError((CharSequence) null);
        this.f77331u.f84780s.f83239b.setError((CharSequence) null);
        this.f77331u.f84780s.f83241d.setPlaceholderText(getString(R.string.wireless_network_quick_set_password_hint, 1, 32));
        this.f77331u.f84780s.f83240c.setPlaceholderText(getString(R.string.wireless_network_quick_set_password_hint, 1, 32));
        this.f77331u.f84780s.f83239b.setPlaceholderText(getString(R.string.wireless_network_quick_set_password_hint, 1, 16));
        DslIspProfileBean dslIspProfileBean = this.C;
        DslIspProfileBean.ConnectionIdentifierBean connectionIdentifier = (dslIspProfileBean == null || dslIspProfileBean.getUsernameAppendBean() == null) ? null : this.C.getUsernameAppendBean().getConnectionIdentifier();
        DslIspProfileBean dslIspProfileBean2 = this.C;
        DslIspProfileBean.AccessNumberBean accessNumber = (dslIspProfileBean2 == null || dslIspProfileBean2.getUsernameAppendBean() == null) ? null : this.C.getUsernameAppendBean().getAccessNumber();
        DslIspProfileBean dslIspProfileBean3 = this.C;
        if (!(dslIspProfileBean3 == null || dslIspProfileBean3.getUsernameAppendBean() == null)) {
            coUserNumberBean = this.C.getUsernameAppendBean().getCoUserNumber();
        }
        if (connectionIdentifier == null || TextUtils.isEmpty(connectionIdentifier.getValue())) {
            this.f77331u.f84780s.f83241d.setEnabled(true);
            if (this.C.getPrefix() != null) {
                this.f77331u.f84780s.f83241d.setPrefixText(this.C.getPrefix());
            } else {
                this.f77331u.f84780s.f83241d.setPrefixText("");
            }
            this.f77331u.f84780s.f83241d.addTextChangedListener(new f());
            EditText editText = this.f77331u.f84780s.f83241d.getEditText();
            Objects.requireNonNull(editText);
            editText.setOnFocusChangeListener(new g0(this));
        } else {
            this.f77331u.f84780s.f83241d.setEnabled(false);
            this.f77331u.f84780s.f83241d.setText(connectionIdentifier.getValue());
        }
        if (accessNumber == null || TextUtils.isEmpty(accessNumber.getValue())) {
            this.f77331u.f84780s.f83240c.setEnabled(true);
            this.f77331u.f84780s.f83240c.addTextChangedListener(new g());
            EditText editText2 = this.f77331u.f84780s.f83240c.getEditText();
            Objects.requireNonNull(editText2);
            editText2.setOnFocusChangeListener(new h0(this));
        } else {
            this.f77331u.f84780s.f83240c.setEnabled(false);
            this.f77331u.f84780s.f83240c.setText(accessNumber.getValue());
        }
        if (coUserNumberBean == null || TextUtils.isEmpty(coUserNumberBean.getValue())) {
            this.f77331u.f84780s.f83239b.setEnabled(true);
            if (this.C.getPostfix() != null) {
                this.f77331u.f84780s.f83239b.setSuffixText(this.C.getPostfix());
            } else {
                this.f77331u.f84780s.f83239b.setSuffixText("");
            }
            this.f77331u.f84780s.f83239b.addTextChangedListener(new h());
            EditText editText3 = this.f77331u.f84780s.f83239b.getEditText();
            Objects.requireNonNull(editText3);
            editText3.setOnFocusChangeListener(new i0(this));
            return;
        }
        this.f77331u.f84780s.f83239b.setEnabled(false);
        this.f77331u.f84780s.f83239b.setText(coUserNumberBean.getValue());
    }

    private boolean H2() {
        TPTextField tPTextField;
        boolean z10;
        String str = this.B;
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
            case -285428441:
                if (str.equals("dynamic_ip")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3239225:
                if (str.equals("ipoa")) {
                    c10 = 3;
                    break;
                }
                break;
            case 106882114:
                if (str.equals("pppoa")) {
                    c10 = 4;
                    break;
                }
                break;
            case 106882118:
                if (str.equals("pppoe")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                nk nkVar = this.f77331u.f84781t;
                return Q2(nkVar.f83932c, nkVar.f83936g, nkVar.f83931b, nkVar.f83933d, nkVar.f83934e) && K2() && E2() && R2() && L2();
            case 1:
                return G2() && K2() && E2() && R2();
            case 2:
                return K2() && E2() && R2() && L2();
            case 3:
                nk nkVar2 = this.f77331u.f84769h;
                return Q2(nkVar2.f83932c, nkVar2.f83936g, nkVar2.f83931b, nkVar2.f83933d, nkVar2.f83934e) && K2() && E2() && L2();
            case 4:
                return O2(this.f77331u.f84779r.f83242e, this.C) && N2(this.f77331u.f84779r.f83244g, this.C) && K2() && E2() && L2();
            case 5:
                if (!Boolean.TRUE.equals(this.J) || this.f77331u.f84780s.f83245h.getVisibility() != 0) {
                    z10 = O2(this.f77331u.f84779r.f83242e, this.C);
                    tPTextField = this.f77331u.f84780s.f83244g;
                } else {
                    z10 = M2(this.C);
                    tPTextField = this.f77331u.f84780s.f83243f;
                }
                return z10 && N2(tPTextField, this.C) && K2() && E2() && R2() && L2();
            default:
                return true;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e4, code lost:
        if (r4.equals("static_ip") == false) goto L_0x00ab;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void H3() {
        /*
            r10 = this;
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r10.C
            java.lang.String r1 = "custom"
            r2 = 0
            if (r0 == 0) goto L_0x0036
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            gk.qk r1 = r10.f77331u
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f84764c
            r1.setEnabled(r0)
            gk.qk r1 = r10.f77331u
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f84764c
            android.widget.ImageView r1 = r1.getEndIcon()
            if (r0 == 0) goto L_0x0022
            r0 = r2
            goto L_0x0024
        L_0x0022:
            r0 = 8
        L_0x0024:
            r1.setVisibility(r0)
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r10.C
            java.lang.String r0 = r0.getDialType()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x003d
            r10.B = r0
            goto L_0x003d
        L_0x0036:
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = new com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean
            r0.<init>((java.lang.String) r1)
            r10.C = r0
        L_0x003d:
            boolean r0 = r10.L
            if (r0 != 0) goto L_0x00fd
            boolean r0 = r10.N3()
            if (r0 != 0) goto L_0x0049
            goto L_0x00fd
        L_0x0049:
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r10.C
            r1 = 1
            if (r0 == 0) goto L_0x005c
            java.lang.String r3 = "isp"
            java.lang.String r0 = r0.getType()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x005c
            r0 = r1
            goto L_0x005d
        L_0x005c:
            r0 = r2
        L_0x005d:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r3 = r10.f77336z
            if (r3 == 0) goto L_0x0079
            java.lang.String r4 = "adsl"
            java.lang.String r3 = r3.getMode()
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0079
            java.lang.String r3 = "vdsl"
            java.lang.String r4 = r10.f77335y
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0079
            r3 = r1
            goto L_0x007a
        L_0x0079:
            r3 = r2
        L_0x007a:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r4 = r10.f77336z
            if (r4 == 0) goto L_0x00fd
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r4 = r4.getIpv4()
            if (r4 == 0) goto L_0x00fd
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r4 = r10.f77336z
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r4 = r4.getIpv4()
            java.lang.String r4 = r4.getDialType()
            if (r4 == 0) goto L_0x00fd
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r4 = r10.f77336z
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r4 = r4.getIpv4()
            java.lang.String r4 = r4.getDialType()
            r4.hashCode()
            int r5 = r4.hashCode()
            java.lang.String r6 = "pppoa"
            java.lang.String r7 = "ipoa"
            java.lang.String r8 = "dynamic_ip"
            r9 = -1
            switch(r5) {
                case -2081758056: goto L_0x00de;
                case -1322525251: goto L_0x00d3;
                case -285428441: goto L_0x00ca;
                case 3239225: goto L_0x00c1;
                case 106882114: goto L_0x00b8;
                case 106882118: goto L_0x00ad;
                default: goto L_0x00ab;
            }
        L_0x00ab:
            r2 = r9
            goto L_0x00e7
        L_0x00ad:
            java.lang.String r1 = "pppoe"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L_0x00b6
            goto L_0x00ab
        L_0x00b6:
            r2 = 5
            goto L_0x00e7
        L_0x00b8:
            boolean r1 = r4.equals(r6)
            if (r1 != 0) goto L_0x00bf
            goto L_0x00ab
        L_0x00bf:
            r2 = 4
            goto L_0x00e7
        L_0x00c1:
            boolean r1 = r4.equals(r7)
            if (r1 != 0) goto L_0x00c8
            goto L_0x00ab
        L_0x00c8:
            r2 = 3
            goto L_0x00e7
        L_0x00ca:
            boolean r1 = r4.equals(r8)
            if (r1 != 0) goto L_0x00d1
            goto L_0x00ab
        L_0x00d1:
            r2 = 2
            goto L_0x00e7
        L_0x00d3:
            java.lang.String r2 = "dslite"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x00dc
            goto L_0x00ab
        L_0x00dc:
            r2 = r1
            goto L_0x00e7
        L_0x00de:
            java.lang.String r1 = "static_ip"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L_0x00e7
            goto L_0x00ab
        L_0x00e7:
            switch(r2) {
                case 0: goto L_0x00fb;
                case 1: goto L_0x00fb;
                case 2: goto L_0x00fb;
                case 3: goto L_0x00f4;
                case 4: goto L_0x00ed;
                case 5: goto L_0x00fb;
                default: goto L_0x00ea;
            }
        L_0x00ea:
            r10.B = r8
            goto L_0x00fd
        L_0x00ed:
            if (r0 != 0) goto L_0x00f1
            if (r3 != 0) goto L_0x00fd
        L_0x00f1:
            r10.B = r6
            goto L_0x00fd
        L_0x00f4:
            if (r0 != 0) goto L_0x00f8
            if (r3 != 0) goto L_0x00fd
        L_0x00f8:
            r10.B = r7
            goto L_0x00fd
        L_0x00fb:
            r10.B = r4
        L_0x00fd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment.H3():void");
    }

    private void H4() {
        this.f77331u.f84768g.getRoot().setVisibility(0);
        F4();
        if ("isp".equals(this.C.getType())) {
            S4(this.f77331u.f84768g.f81906e);
            M4(this.f77331u.f84768g.f81907f);
            return;
        }
        this.f77331u.f84768g.f81906e.setVisibility(8);
        this.f77331u.f84768g.f81907f.setVisibility(8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean I2(java.lang.String r7, java.lang.String r8, java.lang.String r9, com.tplink.design.text.TPTextField r10, com.tplink.design.text.TPTextField r11) {
        /*
            r6 = this;
            com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean r0 = r6.S
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x009a
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4LanBean r0 = r0.getIPv4LanBean()
            if (r0 == 0) goto L_0x009a
            com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean r0 = r6.S
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4LanBean r0 = r0.getIPv4LanBean()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r0 = r0.getIpInfoBean()
            java.lang.String r3 = ""
            if (r0 != 0) goto L_0x001c
            r4 = r3
            goto L_0x0020
        L_0x001c:
            java.lang.String r4 = r0.getIp()
        L_0x0020:
            if (r0 != 0) goto L_0x0023
            goto L_0x0027
        L_0x0023:
            java.lang.String r3 = r0.getMask()
        L_0x0027:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L_0x0039
            int r0 = vd.b.a(r3)
            int r5 = vd.b.a(r7)
            if (r5 >= r0) goto L_0x0038
            goto L_0x0039
        L_0x0038:
            r7 = r3
        L_0x0039:
            int r0 = vd.b.a(r4)
            int r3 = vd.b.a(r7)
            r0 = r0 & r3
            int r8 = vd.b.a(r8)
            int r3 = vd.b.a(r7)
            r8 = r8 & r3
            r3 = 1
            if (r8 != r0) goto L_0x0050
            r8 = r3
            goto L_0x0051
        L_0x0050:
            r8 = r2
        L_0x0051:
            boolean r4 = android.text.TextUtils.isEmpty(r9)
            if (r4 != 0) goto L_0x0064
            int r9 = vd.b.a(r9)
            int r7 = vd.b.a(r7)
            r7 = r7 & r9
            if (r7 != r0) goto L_0x0064
            r7 = r3
            goto L_0x0065
        L_0x0064:
            r7 = r2
        L_0x0065:
            r9 = 2131959090(0x7f131d32, float:1.955481E38)
            if (r8 == 0) goto L_0x007b
            boolean r0 = r6.Q
            if (r0 == 0) goto L_0x0073
            android.text.SpannableString r0 = r6.v3()
            goto L_0x0077
        L_0x0073:
            java.lang.String r0 = r6.getString(r9)
        L_0x0077:
            r10.setError((java.lang.CharSequence) r0)
            goto L_0x007e
        L_0x007b:
            r10.setError((java.lang.CharSequence) r1)
        L_0x007e:
            if (r7 == 0) goto L_0x0091
            boolean r10 = r6.Q
            if (r10 == 0) goto L_0x0089
            android.text.SpannableString r9 = r6.v3()
            goto L_0x008d
        L_0x0089:
            java.lang.String r9 = r6.getString(r9)
        L_0x008d:
            r11.setError((java.lang.CharSequence) r9)
            goto L_0x0094
        L_0x0091:
            r11.setError((java.lang.CharSequence) r1)
        L_0x0094:
            if (r8 != 0) goto L_0x0098
            if (r7 == 0) goto L_0x0099
        L_0x0098:
            r2 = r3
        L_0x0099:
            return r2
        L_0x009a:
            r10.setError((java.lang.CharSequence) r1)
            r11.setError((java.lang.CharSequence) r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment.I2(java.lang.String, java.lang.String, java.lang.String, com.tplink.design.text.TPTextField, com.tplink.design.text.TPTextField):boolean");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x023e  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02ef  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void I3() {
        /*
            r9 = this;
            boolean r0 = r9.L
            if (r0 != 0) goto L_0x03ce
            boolean r0 = r9.N3()
            if (r0 != 0) goto L_0x000c
            goto L_0x03ce
        L_0x000c:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r0 = r9.f77336z
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x037a
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r0 = r0.getIpv4()
            if (r0 == 0) goto L_0x037a
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r0 = r9.f77336z
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r0 = r0.getIpv4()
            java.lang.String r0 = r0.getDialType()
            if (r0 == 0) goto L_0x037a
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r0 = r9.f77336z
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r0 = r0.getIpv4()
            java.lang.String r3 = r0.getDialType()
            int r4 = r3.hashCode()
            java.lang.String r5 = "dynamic_ip"
            r6 = 4
            r7 = 3
            r8 = 2
            switch(r4) {
                case -2081758056: goto L_0x006b;
                case -1322525251: goto L_0x0061;
                case -285428441: goto L_0x0059;
                case 3239225: goto L_0x004f;
                case 106882114: goto L_0x0045;
                case 106882118: goto L_0x003b;
                default: goto L_0x003a;
            }
        L_0x003a:
            goto L_0x0075
        L_0x003b:
            java.lang.String r4 = "pppoe"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0075
            r3 = r2
            goto L_0x0076
        L_0x0045:
            java.lang.String r4 = "pppoa"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0075
            r3 = r1
            goto L_0x0076
        L_0x004f:
            java.lang.String r4 = "ipoa"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0075
            r3 = r7
            goto L_0x0076
        L_0x0059:
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0075
            r3 = 5
            goto L_0x0076
        L_0x0061:
            java.lang.String r4 = "dslite"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0075
            r3 = r6
            goto L_0x0076
        L_0x006b:
            java.lang.String r4 = "static_ip"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0075
            r3 = r8
            goto L_0x0076
        L_0x0075:
            r3 = -1
        L_0x0076:
            r4 = 8
            if (r3 == 0) goto L_0x0170
            if (r3 == r1) goto L_0x013e
            if (r3 == r8) goto L_0x00f5
            if (r3 == r7) goto L_0x00b6
            if (r3 == r6) goto L_0x0086
            r9.B = r5
            goto L_0x0238
        L_0x0086:
            gk.qk r3 = r9.f77331u
            gk.fk r3 = r3.f84768g
            com.tplink.design.text.TPTextField r3 = r3.f81904c
            java.lang.String r5 = r0.getAftrName()
            r3.setText(r5)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r3 = r0.getUserInfo()
            if (r3 == 0) goto L_0x0238
            gk.qk r3 = r9.f77331u
            gk.fk r3 = r3.f84768g
            com.tplink.design.text.TPTextField r3 = r3.f81906e
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            java.lang.String r5 = r5.getUsername()
            java.lang.String r5 = r9.u3(r5)
            r3.setText(r5)
            gk.qk r3 = r9.f77331u
            gk.fk r3 = r3.f84768g
            com.tplink.design.text.TPTextField r3 = r3.f81907f
            goto L_0x015f
        L_0x00b6:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean r3 = r0.getIpInfo()
            if (r3 == 0) goto L_0x0238
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84769h
            com.tplink.design.text.TPTextField r5 = r5.f83932c
            java.lang.String r6 = r3.getIp()
            r5.setText(r6)
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84769h
            com.tplink.design.text.TPTextField r5 = r5.f83936g
            java.lang.String r6 = r3.getMask()
            r5.setText(r6)
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84769h
            com.tplink.design.text.TPTextField r5 = r5.f83931b
            java.lang.String r6 = r3.getGateway()
            r5.setText(r6)
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84769h
            com.tplink.design.text.TPTextField r5 = r5.f83933d
            java.lang.String r6 = r3.getDns1()
            r5.setText(r6)
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84769h
            goto L_0x0133
        L_0x00f5:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean r3 = r0.getIpInfo()
            if (r3 == 0) goto L_0x0238
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84781t
            com.tplink.design.text.TPTextField r5 = r5.f83932c
            java.lang.String r6 = r3.getIp()
            r5.setText(r6)
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84781t
            com.tplink.design.text.TPTextField r5 = r5.f83936g
            java.lang.String r6 = r3.getMask()
            r5.setText(r6)
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84781t
            com.tplink.design.text.TPTextField r5 = r5.f83931b
            java.lang.String r6 = r3.getGateway()
            r5.setText(r6)
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84781t
            com.tplink.design.text.TPTextField r5 = r5.f83933d
            java.lang.String r6 = r3.getDns1()
            r5.setText(r6)
            gk.qk r5 = r9.f77331u
            gk.nk r5 = r5.f84781t
        L_0x0133:
            com.tplink.design.text.TPTextField r5 = r5.f83934e
            java.lang.String r3 = r3.getDns2()
            r5.setText(r3)
            goto L_0x0238
        L_0x013e:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r3 = r0.getUserInfo()
            if (r3 == 0) goto L_0x0238
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84779r
            com.tplink.design.text.TPTextField r3 = r3.f83242e
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            java.lang.String r5 = r5.getUsername()
            java.lang.String r5 = r9.u3(r5)
            r3.setText(r5)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84779r
        L_0x015d:
            com.tplink.design.text.TPTextField r3 = r3.f83244g
        L_0x015f:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            java.lang.String r5 = r5.getPassword()
            java.lang.String r5 = r9.s3(r5)
        L_0x016b:
            r3.setText(r5)
            goto L_0x0238
        L_0x0170:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r3 = r0.getUserInfo()
            if (r3 == 0) goto L_0x0238
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Boolean r5 = r0.getUsernameAppendSupported()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0202
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r3 = r0.getUserInfo()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean$UsernameAppendBean r3 = r3.getUsernameAppendBean()
            if (r3 == 0) goto L_0x0202
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.card.TPConstraintCardView r3 = r3.f83247j
            r3.setVisibility(r4)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.card.TPConstraintCardView r3 = r3.f83245h
            r3.setVisibility(r2)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.card.TPConstraintCardView r3 = r3.f83246i
            r3.setVisibility(r2)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.text.TPTextField r3 = r3.f83241d
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean$UsernameAppendBean r5 = r5.getUsernameAppendBean()
            java.lang.String r5 = r5.getConnectionIdentifier()
            java.lang.String r5 = r9.q3(r5)
            r3.setText(r5)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.text.TPTextField r3 = r3.f83240c
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean$UsernameAppendBean r5 = r5.getUsernameAppendBean()
            java.lang.String r5 = r5.getAccessNumber()
            java.lang.String r5 = r9.p3(r5)
            r3.setText(r5)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.text.TPTextField r3 = r3.f83239b
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean$UsernameAppendBean r5 = r5.getUsernameAppendBean()
            java.lang.String r5 = r5.getCoUserNumber()
            java.lang.String r5 = r9.o3(r5)
            r3.setText(r5)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.text.TPTextField r3 = r3.f83243f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            java.lang.String r5 = r5.getPassword()
            goto L_0x016b
        L_0x0202:
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.card.TPConstraintCardView r3 = r3.f83247j
            r3.setVisibility(r2)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.card.TPConstraintCardView r3 = r3.f83245h
            r3.setVisibility(r4)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.card.TPConstraintCardView r3 = r3.f83246i
            r3.setVisibility(r4)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            com.tplink.design.text.TPTextField r3 = r3.f83242e
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            java.lang.String r5 = r5.getUsername()
            java.lang.String r5 = r9.u3(r5)
            r3.setText(r5)
            gk.qk r3 = r9.f77331u
            gk.kk r3 = r3.f84780s
            goto L_0x015d
        L_0x0238:
            java.lang.Boolean r3 = r0.getMerEnable()
            if (r3 == 0) goto L_0x02a3
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r3 = r3.f84773l
            java.lang.Boolean r5 = r0.getMerEnable()
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x024e
            r5 = r2
            goto L_0x024f
        L_0x024e:
            r5 = r4
        L_0x024f:
            r3.setVisibility(r5)
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r3 = r3.f84772k
            java.lang.Boolean r5 = r0.getMerEnable()
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0262
            r5 = r2
            goto L_0x0263
        L_0x0262:
            r5 = r4
        L_0x0263:
            r3.setVisibility(r5)
            gk.qk r3 = r9.f77331u
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f84771j
            java.lang.Boolean r5 = r0.getMerEnable()
            boolean r5 = r5.booleanValue()
            r3.setActionChecked(r5)
            java.lang.Boolean r3 = r0.getMerEnable()
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x02a3
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r3 = r0.getUserInfo()
            if (r3 == 0) goto L_0x02a3
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r3 = r3.f84773l
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            java.lang.String r5 = r5.getUsername()
            r3.setText(r5)
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r3 = r3.f84772k
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r5 = r0.getUserInfo()
            java.lang.String r5 = r5.getPassword()
            r3.setText(r5)
        L_0x02a3:
            java.lang.Integer r3 = r0.getVpi()
            if (r3 == 0) goto L_0x02c6
            java.lang.Integer r3 = r0.getVpi()
            int r3 = r3.intValue()
            boolean r3 = r9.T3(r3)
            if (r3 == 0) goto L_0x02c6
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r3 = r3.f84767f
            java.lang.Integer r5 = r0.getVpi()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r3.setText(r5)
        L_0x02c6:
            java.lang.Integer r3 = r0.getVci()
            if (r3 == 0) goto L_0x02e9
            java.lang.Integer r3 = r0.getVci()
            int r3 = r3.intValue()
            boolean r3 = r9.S3(r3)
            if (r3 == 0) goto L_0x02e9
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r3 = r3.f84765d
            java.lang.Integer r5 = r0.getVci()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r3.setText(r5)
        L_0x02e9:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r3 = r0.getVlan()
            if (r3 == 0) goto L_0x0359
            gk.qk r3 = r9.f77331u
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f84785x
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r5 = r0.getVlan()
            boolean r5 = r5.isEnable()
            r3.setActionChecked(r5)
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r5 = r3.f84766e
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f84785x
            boolean r3 = r3.I()
            if (r3 == 0) goto L_0x0315
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r3 = r0.getVlan()
            boolean r3 = r3.isEnable()
            if (r3 == 0) goto L_0x0315
            r4 = r2
        L_0x0315:
            r5.setVisibility(r4)
            gk.qk r3 = r9.f77331u
            com.tplink.design.list.TPSingleLineItemView r4 = r3.f84785x
            com.tplink.design.text.TPTextField r3 = r3.f84766e
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L_0x0326
            r3 = r1
            goto L_0x0327
        L_0x0326:
            r3 = r2
        L_0x0327:
            r4.K(r3)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r3 = r0.getVlan()
            java.lang.Integer r3 = r3.getId()
            if (r3 == 0) goto L_0x0359
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r3 = r0.getVlan()
            java.lang.Integer r3 = r3.getId()
            int r3 = r3.intValue()
            boolean r3 = r9.R3(r3)
            if (r3 == 0) goto L_0x0359
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r3 = r3.f84766e
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r4 = r0.getVlan()
            java.lang.Integer r4 = r4.getId()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r3.setText(r4)
        L_0x0359:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Boolean r4 = r0.getSupportMtuSize()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x037a
            java.lang.Integer r3 = r0.getMtuSize()
            if (r3 == 0) goto L_0x037a
            gk.qk r3 = r9.f77331u
            com.tplink.design.text.TPTextField r3 = r3.f84776o
            java.lang.Integer r0 = r0.getMtuSize()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.setText(r0)
        L_0x037a:
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r9.C
            if (r0 == 0) goto L_0x038d
            java.lang.String r3 = "custom"
            java.lang.String r0 = r0.getType()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x038b
            goto L_0x038d
        L_0x038b:
            r0 = r2
            goto L_0x038e
        L_0x038d:
            r0 = r1
        L_0x038e:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r3 = r9.f77336z
            java.lang.String r4 = "vdsl"
            java.lang.String r5 = "adsl"
            if (r3 == 0) goto L_0x03aa
            java.lang.String r3 = r3.getMode()
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L_0x03aa
            java.lang.String r3 = r9.f77335y
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x03aa
            r3 = r1
            goto L_0x03ab
        L_0x03aa:
            r3 = r2
        L_0x03ab:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r6 = r9.f77336z
            if (r6 == 0) goto L_0x03c2
            java.lang.String r6 = r6.getMode()
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x03c2
            java.lang.String r4 = r9.f77335y
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x03c2
            r2 = r1
        L_0x03c2:
            boolean r4 = r9.L
            if (r4 != 0) goto L_0x03ce
            if (r0 == 0) goto L_0x03ce
            if (r3 != 0) goto L_0x03cc
            if (r2 == 0) goto L_0x03ce
        L_0x03cc:
            r9.L = r1
        L_0x03ce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment.I3():void");
    }

    /* access modifiers changed from: private */
    public void I4() {
        this.f77329s.getRoot().setVisibility(8);
        this.f77331u.getRoot().setVisibility(8);
        this.f77332v = 2;
        this.f77330t.getRoot().setVisibility(0);
        J3();
        com.tplink.design.util.accessibility.g.b(this.f77330t.f82189e);
    }

    private boolean J2(String str, String str2) {
        IPv4InfoBean iPv4InfoBean = this.S;
        if (iPv4InfoBean == null || iPv4InfoBean.getIPv4LanBean() == null) {
            return false;
        }
        IPInfoBean ipInfoBean = this.S.getIPv4LanBean().getIpInfoBean();
        String str3 = "";
        String ip2 = ipInfoBean == null ? str3 : ipInfoBean.getIp();
        if (ipInfoBean != null) {
            str3 = ipInfoBean.getMask();
        }
        if (!TextUtils.isEmpty(str3) && vd.b.a(str2) >= vd.b.a(str3)) {
            str2 = str3;
        }
        return (vd.b.a(str) & vd.b.a(str2)) == (vd.b.a(str2) & vd.b.a(ip2));
    }

    private void J3() {
        QsDslWanBean qsDslWanBean;
        if (!this.L && N3() && (qsDslWanBean = this.f77336z) != null && qsDslWanBean.getMode() != null) {
            if (DslMode.ADSL.equals(this.f77336z.getMode())) {
                this.f77330t.f82186b.setActionChecked(true);
                this.f77330t.f82191g.setActionChecked(false);
                return;
            }
            this.f77330t.f82186b.setActionChecked(false);
            this.f77330t.f82191g.setActionChecked(true);
        }
    }

    private void J4() {
        this.f77329s.getRoot().setVisibility(8);
        this.f77330t.getRoot().setVisibility(8);
        this.f77332v = 3;
        this.f77331u.getRoot().setVisibility(0);
        H3();
        I3();
        T4();
        com.tplink.design.util.accessibility.g.b(this.f77331u.f84782u);
    }

    private boolean K2() {
        TPTextField tPTextField;
        int i10;
        if (("isp".equals(this.C.getType()) && this.C.isMerEnable()) || ("custom".equals(this.C.getType()) && DslMode.VDSL.equals(c3()) && "dynamic_ip".equals(this.B))) {
            if (this.f77331u.f84773l.getText().length() > 255) {
                tPTextField = this.f77331u.f84773l;
                i10 = R.string.quicksetup_ip_setting_username_invalid;
            } else {
                this.f77331u.f84773l.setError((CharSequence) null);
                if (this.f77331u.f84772k.getText().length() > 255) {
                    tPTextField = this.f77331u.f84772k;
                    i10 = R.string.wireless_psw_invalid;
                } else {
                    this.f77331u.f84772k.setError((CharSequence) null);
                }
            }
            tPTextField.setError((CharSequence) getString(i10));
            return false;
        }
        return true;
    }

    private void K3() {
        this.f77329s.f82465h.setActionListener(new k());
        this.f77329s.f82463f.setOnClickListener(new t(this));
        this.f77329s.f82460c.setOnClickListener(new u(this));
        this.f77329s.f82461d.setOnClickListener(new v(this));
    }

    private void K4() {
        this.f77331u.f84773l.setError((CharSequence) null);
        this.f77331u.f84772k.setError((CharSequence) null);
        if ("isp".equals(this.C.getType()) && this.C.isMerEnable()) {
            this.f77331u.f84770i.setVisibility(0);
            this.f77331u.f84771j.getActionSwitch().setVisibility(8);
            this.f77331u.f84773l.setVisibility(0);
            this.f77331u.f84772k.setVisibility(0);
            this.f77331u.f84771j.setActionChecked(true);
        } else if (!"custom".equals(this.C.getType()) || !DslMode.VDSL.equals(c3()) || !"dynamic_ip".equals(this.B)) {
            this.f77331u.f84770i.setVisibility(8);
        } else {
            this.f77331u.f84770i.setVisibility(0);
            this.f77331u.f84771j.getActionSwitch().setVisibility(0);
            this.f77331u.f84771j.K(false);
            this.f77331u.f84773l.setVisibility(8);
            this.f77331u.f84772k.setVisibility(8);
            this.f77331u.f84771j.setActionChecked(false);
        }
        this.f77331u.f84773l.addTextChangedListener(new t());
        this.f77331u.f84772k.addTextChangedListener(new a());
    }

    private boolean L2() {
        if (P3()) {
            String text = this.f77331u.f84776o.getText();
            int B2 = !TextUtils.isEmpty(text) ? B2(text) : 0;
            if (TextUtils.isEmpty(text) || B2 < 576 || B2 > this.G) {
                this.f77331u.f84776o.setError((CharSequence) this.I);
                return false;
            }
        }
        this.f77331u.f84776o.setError((CharSequence) null);
        return true;
    }

    private boolean L3() {
        QsDslWanBean qsDslWanBean = this.f77336z;
        if (qsDslWanBean == null || qsDslWanBean.getIpv4() == null || this.f77336z.getMode() == null || !this.f77336z.getMode().equals(c3()) || this.f77336z.getIsp() == null || this.C == null) {
            return true;
        }
        QsIspBean isp = this.f77336z.getIsp();
        if (isp.getCountry().equals(this.A) && isp.getType().equals(this.C.getType())) {
            return (!"custom".equals(this.C.getType()) && (isp.getName() == null || !isp.getName().equals(this.C.getIspName()))) || !this.B.equals(this.f77336z.getIpv4().getDialType());
        }
        return true;
    }

    private void L4() {
        TPTextField tPTextField;
        String valueOf;
        if (P3()) {
            V2();
            this.f77331u.f84775n.setVisibility(0);
            if (!this.f77333w && !L3()) {
                tPTextField = this.f77331u.f84776o;
                valueOf = String.valueOf(this.f77336z.getIpv4().getMtuSize());
            } else {
                tPTextField = this.f77331u.f84776o;
                valueOf = String.valueOf(this.H);
            }
            tPTextField.setText(valueOf);
            C4();
            return;
        }
        this.f77331u.f84775n.setVisibility(8);
    }

    private boolean M2(DslIspProfileBean dslIspProfileBean) {
        TPTextField tPTextField;
        String str;
        if (!(dslIspProfileBean == null || dslIspProfileBean.getUsernameAppendBean() == null)) {
            if (dslIspProfileBean.getUsernameAppendBean().getConnectionIdentifier() == null || TextUtils.isEmpty(dslIspProfileBean.getUsernameAppendBean().getConnectionIdentifier().getValue())) {
                String text = this.f77331u.f84780s.f83241d.getText();
                if (dslIspProfileBean.getPrefix() != null) {
                    text = dslIspProfileBean.getPrefix() + text;
                }
                if (text.length() > 32 || text.length() < 1) {
                    tPTextField = this.f77331u.f84780s.f83241d;
                    str = getString(R.string.wireless_network_quick_set_password_hint, 1, 32);
                    tPTextField.setError((CharSequence) str);
                    return false;
                }
                this.f77331u.f84780s.f83241d.setError((CharSequence) null);
            }
            if (dslIspProfileBean.getUsernameAppendBean().getAccessNumber() == null || TextUtils.isEmpty(dslIspProfileBean.getUsernameAppendBean().getAccessNumber().getValue())) {
                String text2 = this.f77331u.f84780s.f83240c.getText();
                if (text2.length() > 32 || text2.length() < 1) {
                    tPTextField = this.f77331u.f84780s.f83240c;
                    str = getString(R.string.wireless_network_quick_set_password_hint, 1, 32);
                    tPTextField.setError((CharSequence) str);
                    return false;
                }
                this.f77331u.f84780s.f83240c.setError((CharSequence) null);
            }
            if (dslIspProfileBean.getUsernameAppendBean().getCoUserNumber() == null || TextUtils.isEmpty(dslIspProfileBean.getUsernameAppendBean().getCoUserNumber().getValue())) {
                String text3 = this.f77331u.f84780s.f83239b.getText();
                if (dslIspProfileBean.getPostfix() != null) {
                    text3 = text3 + dslIspProfileBean.getPostfix();
                }
                if (text3.length() > 16 || text3.length() < 1) {
                    tPTextField = this.f77331u.f84780s.f83239b;
                    str = getString(R.string.wireless_network_quick_set_password_hint, 1, 16);
                    tPTextField.setError((CharSequence) str);
                    return false;
                }
                this.f77331u.f84780s.f83239b.setError((CharSequence) null);
            }
        }
        return true;
    }

    private boolean M3() {
        IPv4InfoBean iPv4InfoBean = this.S;
        return iPv4InfoBean == null || iPv4InfoBean.getIPv4WanBean() == null || this.S.getIPv4WanBean().getUserInfoBean() == null;
    }

    private void M4(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        if (this.C.getPassword() != null) {
            tPTextField.setEnabled(this.C.isPasswordEditable());
            tPTextField.setText(this.C.isPasswordEditable() ? Y2() : this.C.getPassword());
            return;
        }
        tPTextField.setEnabled(true);
        tPTextField.addTextChangedListener(new i(tPTextField));
    }

    private boolean N2(TPTextField tPTextField, @NonNull DslIspProfileBean dslIspProfileBean) {
        if (dslIspProfileBean.getPassword() != null || tPTextField.getText().length() <= 255) {
            tPTextField.setError((CharSequence) null);
            return true;
        }
        tPTextField.setError((CharSequence) getString(R.string.wireless_psw_invalid));
        return false;
    }

    private boolean N3() {
        QsDslWanBean qsDslWanBean = this.f77336z;
        if (qsDslWanBean == null || qsDslWanBean.getIsp() == null || this.C == null) {
            return false;
        }
        QsIspBean isp = this.f77336z.getIsp();
        if (!isp.getCountry().equals(this.A) || !isp.getType().equals(this.C.getType())) {
            return false;
        }
        if ("isp".equals(isp.getType())) {
            return isp.getName().equals(this.C.getIspName());
        }
        return true;
    }

    private void N4() {
        this.f77331u.f84779r.getRoot().setVisibility(0);
        S4(this.f77331u.f84779r.f83242e);
        M4(this.f77331u.f84779r.f83244g);
    }

    private boolean O2(TPTextField tPTextField, @NonNull DslIspProfileBean dslIspProfileBean) {
        if (dslIspProfileBean.getUsername() == null) {
            String text = tPTextField.getText();
            if (dslIspProfileBean.getPrefix() != null) {
                text = dslIspProfileBean.getPrefix() + text;
            }
            if (dslIspProfileBean.getPostfix() != null) {
                text = text + dslIspProfileBean.getPostfix();
            }
            if (text.length() > 255) {
                tPTextField.setError((CharSequence) getString(R.string.quicksetup_ip_setting_username_invalid));
                return false;
            }
        }
        tPTextField.setError((CharSequence) null);
        return true;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r1.C;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean O3() {
        /*
            r1 = this;
            java.lang.String r0 = r1.f77335y
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0019
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r1.C
            if (r0 == 0) goto L_0x0017
            java.lang.String r0 = r0.getMode()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r0 = 0
            goto L_0x001a
        L_0x0019:
            r0 = 1
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment.O3():boolean");
    }

    private void O4() {
        TPTextField tPTextField;
        DslIspProfileBean dslIspProfileBean;
        this.f77331u.f84780s.getRoot().setVisibility(0);
        if (!Boolean.TRUE.equals(this.J) || (dslIspProfileBean = this.C) == null || dslIspProfileBean.getUsernameAppendBean() == null) {
            this.f77331u.f84780s.f83247j.setVisibility(0);
            this.f77331u.f84780s.f83245h.setVisibility(8);
            this.f77331u.f84780s.f83246i.setVisibility(8);
            S4(this.f77331u.f84780s.f83242e);
            tPTextField = this.f77331u.f84780s.f83244g;
        } else {
            this.f77331u.f84780s.f83247j.setVisibility(8);
            this.f77331u.f84780s.f83245h.setVisibility(0);
            this.f77331u.f84780s.f83246i.setVisibility(0);
            G4();
            tPTextField = this.f77331u.f84780s.f83243f;
        }
        M4(tPTextField);
    }

    private boolean P2(String str) {
        QsDslWanBean qsDslWanBean = this.f77336z;
        if (qsDslWanBean == null || qsDslWanBean.getIsp() == null || "custom".equals(this.f77336z.getIsp().getType()) || "custom".equals(this.C.getType()) || this.f77336z.getMode() == null || !this.f77336z.getMode().equals(str)) {
            return true;
        }
        QsIspBean isp = this.f77336z.getIsp();
        String str2 = this.A;
        return str2 == null || !str2.equals(isp.getCountry()) || isp.getName() == null || !isp.getName().equals(this.C.getIspName());
    }

    private boolean P3() {
        return Boolean.TRUE.equals(this.F) && (this.B.equals("dynamic_ip") || this.B.equals("static_ip") || this.B.equals("ipoa") || this.B.equals("pppoe") || this.B.equals("pppoa") || this.B.equals("l2tp") || this.B.equals("pptp"));
    }

    /* access modifiers changed from: private */
    public void P4() {
        new x2.b(requireContext()).m(R.string.quicksetup_quit_message).B(R.string.common_yes, new e0(this)).r(R.string.common_no, (DialogInterface.OnClickListener) null).O();
    }

    private boolean Q2(@NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5) {
        String text = tPTextField.getText();
        String text2 = tPTextField2.getText();
        String text3 = tPTextField3.getText();
        String text4 = tPTextField4.getText();
        String text5 = tPTextField5.getText();
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.m(text)) {
            tPTextField.setError((CharSequence) getString(R.string.advanced_ip_invalid));
            return false;
        }
        tPTextField.setError((CharSequence) null);
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.l(text2)) {
            tPTextField2.setError((CharSequence) getString(R.string.quicksetup_ip_setting_mask_invalid));
            return false;
        }
        tPTextField2.setError((CharSequence) null);
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.j(text3)) {
            tPTextField3.setError((CharSequence) getString(R.string.quicksetup_ip_setting_gateway_invalid));
            return false;
        }
        tPTextField3.setError((CharSequence) null);
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.k(text4)) {
            tPTextField4.setError((CharSequence) getString(R.string.quicksetup_ip_setting_dns_invalid));
            return false;
        }
        tPTextField4.setError((CharSequence) null);
        if (!com.tplink.tpm5.component.quicksetup.view.common.d.s(text5)) {
            tPTextField5.setError((CharSequence) getString(R.string.quicksetup_ip_setting_dns_invalid));
            return false;
        }
        tPTextField5.setError((CharSequence) null);
        if (J2(text, text2)) {
            tPTextField.setError(this.P ? w3() : getString(R.string.advanced_ip_invalid));
            return false;
        }
        tPTextField.setError((CharSequence) null);
        if (text4.equals(text5)) {
            tPTextField5.setError((CharSequence) getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns));
            return false;
        }
        tPTextField5.setError((CharSequence) null);
        return !I2(text2, text4, text5, tPTextField4, tPTextField5);
    }

    private boolean Q3(@NonNull TPTextField tPTextField) {
        if (tPTextField.getVisibility() != 0) {
            return true;
        }
        return tPTextField.getError() == null && !TextUtils.isEmpty(tPTextField.getText());
    }

    /* access modifiers changed from: private */
    public void Q4() {
        this.f77330t.getRoot().setVisibility(8);
        this.f77331u.getRoot().setVisibility(8);
        this.f77332v = 1;
        this.f77329s.getRoot().setVisibility(0);
        com.tplink.design.util.accessibility.g.b(this.f77329s.f82464g);
    }

    private boolean R2() {
        if ("isp".equals(this.C.getType()) || this.C.getVlanId() != null || !this.f77331u.f84785x.I() || R3(B2(this.f77331u.f84766e.getText()))) {
            this.f77331u.f84766e.setError((CharSequence) null);
            return true;
        }
        this.f77331u.f84766e.setError((CharSequence) getString(R.string.advanced_vlan_error_hint, 1, 4094));
        return false;
    }

    private boolean R3(int i10) {
        return i10 >= 1 && i10 <= 4094;
    }

    private void R4(@NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5) {
        tPTextField.setError((CharSequence) null);
        tPTextField2.setError((CharSequence) null);
        tPTextField3.setError((CharSequence) null);
        tPTextField4.setError((CharSequence) null);
        tPTextField5.setError((CharSequence) null);
        tPTextField.addTextChangedListener(new o(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new j0(this, tPTextField, tPTextField2));
        tPTextField2.addTextChangedListener(new p(tPTextField2));
        EditText editText2 = tPTextField2.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new k0(this, tPTextField2));
        tPTextField3.addTextChangedListener(new q(tPTextField3));
        EditText editText3 = tPTextField3.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new l0(this, tPTextField3));
        tPTextField4.addTextChangedListener(new r(tPTextField4, tPTextField5));
        EditText editText4 = tPTextField4.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnFocusChangeListener(new i(this, tPTextField4, tPTextField5));
        tPTextField5.addTextChangedListener(new s(tPTextField5));
        EditText editText5 = tPTextField5.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setOnFocusChangeListener(new j(this, tPTextField5, tPTextField4));
    }

    /* access modifiers changed from: private */
    public boolean S2() {
        if ("isp".equals(this.C.getType()) || this.C.getVci() != null || S3(B2(this.f77331u.f84765d.getText()))) {
            this.f77331u.f84765d.setError((CharSequence) null);
            return true;
        }
        this.f77331u.f84765d.setError((CharSequence) getString(R.string.quicksetup_ip_setting_vci_invalid));
        return false;
    }

    private boolean S3(int i10) {
        return i10 >= 1 && i10 <= 65535;
    }

    private void S4(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        if (this.C.getUsername() != null) {
            tPTextField.setEnabled(this.C.isUsernameEditable());
            tPTextField.setText(this.C.isUsernameEditable() ? Z2() : this.C.getUsername());
            return;
        }
        tPTextField.setEnabled(true);
        if (this.C.getPrefix() != null) {
            tPTextField.setPrefixText(this.C.getPrefix());
        } else {
            tPTextField.setPrefixText("");
        }
        if (this.C.getPostfix() != null) {
            tPTextField.setSuffixText(this.C.getPostfix());
        } else {
            tPTextField.setSuffixText("");
        }
        tPTextField.addTextChangedListener(new e(tPTextField));
    }

    /* access modifiers changed from: private */
    public boolean T2() {
        if ("isp".equals(this.C.getType()) || this.C.getVpi() != null || T3(B2(this.f77331u.f84767f.getText()))) {
            this.f77331u.f84767f.setError((CharSequence) null);
            return true;
        }
        this.f77331u.f84767f.setError((CharSequence) getString(R.string.quicksetup_ip_setting_vpi_invalid));
        return false;
    }

    private boolean T3(int i10) {
        return i10 >= 0 && i10 <= 255;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void T4() {
        /*
            r7 = this;
            r7.U2()
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.card.TPConstraintCardView r0 = r0.getRoot()
            r1 = 8
            r0.setVisibility(r1)
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84780s
            android.widget.LinearLayout r0 = r0.getRoot()
            r0.setVisibility(r1)
            gk.qk r0 = r7.f77331u
            gk.kk r0 = r0.f84779r
            android.widget.LinearLayout r0 = r0.getRoot()
            r0.setVisibility(r1)
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.card.TPConstraintCardView r0 = r0.getRoot()
            r0.setVisibility(r1)
            gk.qk r0 = r7.f77331u
            gk.fk r0 = r0.f84768g
            android.widget.LinearLayout r0 = r0.getRoot()
            r0.setVisibility(r1)
            gk.qk r0 = r7.f77331u
            com.tplink.design.card.TPConstraintCardView r0 = r0.f84786y
            r0.setVisibility(r1)
            gk.qk r0 = r7.f77331u
            com.tplink.design.card.TPConstraintCardView r0 = r0.f84784w
            r0.setVisibility(r1)
            gk.qk r0 = r7.f77331u
            androidx.constraintlayout.widget.Group r0 = r0.f84775n
            r0.setVisibility(r1)
            java.lang.String r0 = r7.B
            int r1 = r0.hashCode()
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            switch(r1) {
                case -2081758056: goto L_0x0092;
                case -1322525251: goto L_0x0088;
                case -285428441: goto L_0x007e;
                case 3239225: goto L_0x0074;
                case 106882114: goto L_0x006a;
                case 106882118: goto L_0x0060;
                default: goto L_0x005f;
            }
        L_0x005f:
            goto L_0x009c
        L_0x0060:
            java.lang.String r1 = "pppoe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009c
            r0 = r5
            goto L_0x009d
        L_0x006a:
            java.lang.String r1 = "pppoa"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009c
            r0 = r4
            goto L_0x009d
        L_0x0074:
            java.lang.String r1 = "ipoa"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009c
            r0 = r3
            goto L_0x009d
        L_0x007e:
            java.lang.String r1 = "dynamic_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009c
            r0 = 5
            goto L_0x009d
        L_0x0088:
            java.lang.String r1 = "dslite"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009c
            r0 = r2
            goto L_0x009d
        L_0x0092:
            java.lang.String r1 = "static_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009c
            r0 = r6
            goto L_0x009d
        L_0x009c:
            r0 = -1
        L_0x009d:
            if (r0 == 0) goto L_0x0108
            if (r0 == r5) goto L_0x00fa
            if (r0 == r4) goto L_0x00ec
            if (r0 == r3) goto L_0x00c4
            if (r0 == r2) goto L_0x00b3
            gk.qk r0 = r7.f77331u
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f84764c
            r1 = 2131951933(0x7f13013d, float:1.9540294E38)
            r0.setContentText((int) r1)
            goto L_0x012f
        L_0x00b3:
            gk.qk r0 = r7.f77331u
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f84764c
            r1 = 2131952006(0x7f130186, float:1.9540443E38)
            r0.setContentText((int) r1)
            r7.H4()
            r7.U4()
            goto L_0x0135
        L_0x00c4:
            gk.qk r0 = r7.f77331u
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f84764c
            r1 = 2131959092(0x7f131d34, float:1.9554815E38)
            r0.setContentText((int) r1)
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.card.TPConstraintCardView r0 = r0.getRoot()
            r0.setVisibility(r6)
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84769h
            com.tplink.design.text.TPTextField r2 = r0.f83932c
            com.tplink.design.text.TPTextField r3 = r0.f83936g
            com.tplink.design.text.TPTextField r4 = r0.f83931b
            com.tplink.design.text.TPTextField r5 = r0.f83933d
            com.tplink.design.text.TPTextField r6 = r0.f83934e
            r1 = r7
            r1.R4(r2, r3, r4, r5, r6)
            goto L_0x0132
        L_0x00ec:
            gk.qk r0 = r7.f77331u
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f84764c
            r1 = 2131959097(0x7f131d39, float:1.9554825E38)
            r0.setContentText((int) r1)
            r7.N4()
            goto L_0x0132
        L_0x00fa:
            gk.qk r0 = r7.f77331u
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f84764c
            r1 = 2131952117(0x7f1301f5, float:1.9540668E38)
            r0.setContentText((int) r1)
            r7.O4()
            goto L_0x012f
        L_0x0108:
            gk.qk r0 = r7.f77331u
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f84764c
            r1 = 2131952131(0x7f130203, float:1.9540696E38)
            r0.setContentText((int) r1)
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.card.TPConstraintCardView r0 = r0.getRoot()
            r0.setVisibility(r6)
            gk.qk r0 = r7.f77331u
            gk.nk r0 = r0.f84781t
            com.tplink.design.text.TPTextField r2 = r0.f83932c
            com.tplink.design.text.TPTextField r3 = r0.f83936g
            com.tplink.design.text.TPTextField r4 = r0.f83931b
            com.tplink.design.text.TPTextField r5 = r0.f83933d
            com.tplink.design.text.TPTextField r6 = r0.f83934e
            r1 = r7
            r1.R4(r2, r3, r4, r5, r6)
        L_0x012f:
            r7.U4()
        L_0x0132:
            r7.L4()
        L_0x0135:
            r7.K4()
            r7.V4()
            r7.D4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment.T4():void");
    }

    private void U2() {
        this.f77331u.f84780s.f83242e.setText("");
        this.f77331u.f84780s.f83241d.setText("");
        this.f77331u.f84780s.f83240c.setText("");
        this.f77331u.f84780s.f83239b.setText("");
        this.f77331u.f84780s.f83244g.setText("");
        this.f77331u.f84780s.f83243f.setText("");
        this.f77331u.f84779r.f83242e.setText("");
        this.f77331u.f84779r.f83244g.setText("");
        this.f77331u.f84781t.f83932c.setText("");
        this.f77331u.f84781t.f83936g.setText("");
        this.f77331u.f84781t.f83931b.setText("");
        this.f77331u.f84781t.f83933d.setText("");
        this.f77331u.f84781t.f83934e.setText("");
        this.f77331u.f84769h.f83932c.setText("");
        this.f77331u.f84769h.f83936g.setText("");
        this.f77331u.f84769h.f83931b.setText("");
        this.f77331u.f84769h.f83933d.setText("");
        this.f77331u.f84769h.f83934e.setText("");
        this.f77331u.f84768g.f81904c.setText("");
        this.f77331u.f84768g.f81906e.setText("");
        this.f77331u.f84768g.f81907f.setText("");
        this.f77331u.f84773l.setText("");
        this.f77331u.f84772k.setText("");
        this.f77331u.f84767f.setText("");
        this.f77331u.f84765d.setText("");
        this.f77331u.f84766e.setText("");
        this.f77331u.f84776o.setText("");
    }

    private boolean U3() {
        return OnboardingStep.WAN_DIAL_STATUS_DETECT.equals(this.f77876p.a());
    }

    private void U4() {
        this.f77331u.f84784w.setVisibility(0);
        this.f77331u.f84766e.setError((CharSequence) null);
        if ("isp".equals(this.C.getType())) {
            if (this.C.getVlanId() != null) {
                this.f77331u.f84766e.setVisibility(0);
                this.f77331u.f84766e.setEnabled(false);
                this.f77331u.f84766e.setText(String.valueOf(this.C.getVlanId()));
                this.f77331u.f84785x.setActionChecked(true);
            } else {
                this.f77331u.f84766e.setVisibility(8);
                this.f77331u.f84766e.setEnabled(true);
                this.f77331u.f84785x.setActionChecked(false);
            }
            this.f77331u.f84785x.setVisibility(8);
        } else {
            this.f77331u.f84766e.setVisibility(8);
            this.f77331u.f84766e.setEnabled(true);
            this.f77331u.f84785x.setVisibility(0);
            this.f77331u.f84785x.setActionChecked(false);
            this.f77331u.f84785x.K(false);
        }
        this.f77331u.f84766e.addTextChangedListener(new j());
        EditText editText = this.f77331u.f84766e.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new r(this));
    }

    private void V2() {
        String str;
        String str2 = this.B;
        str2.hashCode();
        char c10 = 65535;
        switch (str2.hashCode()) {
            case -2081758056:
                if (str2.equals("static_ip")) {
                    c10 = 0;
                    break;
                }
                break;
            case -285428441:
                if (str2.equals("dynamic_ip")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3239225:
                if (str2.equals("ipoa")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3269186:
                if (str2.equals("l2tp")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3447932:
                if (str2.equals("pptp")) {
                    c10 = 4;
                    break;
                }
                break;
            case 106882114:
                if (str2.equals("pppoa")) {
                    c10 = 5;
                    break;
                }
                break;
            case 106882118:
                if (str2.equals("pppoe")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
                this.G = 1500;
                this.H = 1500;
                str = getString(R.string.mtu_invalid_params_with_range, 576, 1500);
                break;
            case 3:
                this.G = 1460;
                this.H = 1460;
                str = getString(R.string.mtu_invalid_params_with_range, 576, 1460);
                break;
            case 4:
                this.G = 1420;
                this.H = 1420;
                str = getString(R.string.mtu_invalid_params_with_range, 576, 1420);
                break;
            case 5:
                this.G = 1492;
                this.H = 1492;
                str = getString(R.string.mtu_invalid_params_with_range, 576, 1492);
                break;
            case 6:
                this.G = 1492;
                this.H = 1480;
                str = getString(R.string.mtu_invalid_params_with_range, 576, 1492);
                break;
            default:
                this.G = 576;
                this.H = 576;
                str = null;
                break;
        }
        this.I = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view, boolean z10) {
        if (!z10) {
            T2();
            D4();
        }
    }

    private void V4() {
        this.f77331u.f84767f.setError((CharSequence) null);
        this.f77331u.f84765d.setError((CharSequence) null);
        if (DslMode.ADSL.equals(c3())) {
            this.f77331u.f84786y.setVisibility(0);
            if ("isp".equals(this.C.getType())) {
                if (this.C.getVpi() != null) {
                    this.f77331u.f84767f.setEnabled(false);
                    this.f77331u.f84767f.setText(String.valueOf(this.C.getVpi()));
                    this.f77331u.f84767f.setVisibility(0);
                } else {
                    this.f77331u.f84767f.setVisibility(8);
                }
                if (this.C.getVci() != null) {
                    this.f77331u.f84765d.setEnabled(false);
                    this.f77331u.f84765d.setText(String.valueOf(this.C.getVci()));
                } else {
                    this.f77331u.f84765d.setVisibility(8);
                    A2();
                    return;
                }
            } else {
                this.f77331u.f84767f.setEnabled(true);
                this.f77331u.f84765d.setEnabled(true);
                this.f77331u.f84767f.setVisibility(0);
            }
            this.f77331u.f84765d.setVisibility(0);
            A2();
            return;
        }
        this.f77331u.f84786y.setVisibility(8);
    }

    @NonNull
    private String W2() {
        String aftrName = this.C.getAftrName();
        return aftrName == null ? this.f77331u.f84768g.f81904c.getText() : aftrName;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view, boolean z10) {
        if (!z10) {
            S2();
            D4();
        }
    }

    private void W4() {
        DslIspProfileBean b32 = b3();
        this.C = b32;
        if (b32 == null) {
            this.C = X2();
        }
        if (this.C == null) {
            this.C = new DslIspProfileBean("custom");
        }
        this.f77329s.f82460c.setContentText("isp".equals(this.C.getType()) ? this.C.getIspName() : getString(R.string.location_custom));
    }

    @Nullable
    private DslIspProfileBean X2() {
        DslIspInfoBean.IspInfoBean ispInfoBean = this.D.get(this.A);
        if (ispInfoBean == null) {
            return null;
        }
        List<DslIspProfileBean> ispProfileList = ispInfoBean.getIspProfileList();
        ispProfileList.sort(new x());
        if (this.f77335y != null) {
            for (DslIspProfileBean next : ispProfileList) {
                if (this.K != null) {
                    if (next.getIspName().equals(this.K.getName())) {
                        next.setType("isp");
                        return next;
                    }
                } else if (next.getMode().equals(this.f77335y)) {
                    next.setType("isp");
                    return next;
                }
            }
            return null;
        } else if (ispProfileList.isEmpty()) {
            return null;
        } else {
            return ispProfileList.get(0);
        }
    }

    private void X4(@NonNull DslCountryBean.CountryBean countryBean) {
        this.A = countryBean.getCountry();
        this.f77329s.f82463f.setContentText(countryBean.getName());
        W4();
    }

    private String Y2() {
        return (M3() || this.C.getPassword() == null || this.C.getPassword().equals(this.S.getIPv4WanBean().getUserInfoBean().getPassword())) ? "" : this.S.getIPv4WanBean().getUserInfoBean().getPassword();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(View view) {
        u uVar = this.f77328r;
        if (uVar != null) {
            uVar.b();
        }
    }

    private String Z2() {
        return (M3() || this.C.getUsername() == null || this.C.getUsername().equals(this.S.getIPv4WanBean().getUserInfoBean().getUsername())) ? "" : this.S.getIPv4WanBean().getUserInfoBean().getUsername();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        u uVar = this.f77328r;
        if (uVar != null) {
            uVar.c();
        }
    }

    @NonNull
    private QsIpAccountBean a3(TPTextField tPTextField, TPTextField tPTextField2) {
        return new QsIpAccountBean(t3(tPTextField, tPTextField2), r3(tPTextField, tPTextField2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(DslIspProfileBean dslIspProfileBean) {
        this.L = true;
        this.C = dslIspProfileBean;
        this.f77329s.f82460c.setContentText("isp".equals(dslIspProfileBean.getType()) ? this.C.getIspName() : getString(R.string.location_custom));
    }

    @Nullable
    private DslIspProfileBean b3() {
        QsDslWanBean qsDslWanBean;
        if (!this.L && (qsDslWanBean = this.f77336z) != null && qsDslWanBean.getIsp() != null && this.A.equals(this.f77336z.getIsp().getCountry())) {
            if ("custom".equals(this.f77336z.getIsp().getType())) {
                return new DslIspProfileBean("custom");
            }
            DslIspInfoBean.IspInfoBean ispInfoBean = this.D.get(this.A);
            if (ispInfoBean != null) {
                for (DslIspProfileBean next : ispInfoBean.getIspProfileList()) {
                    if (next.getIspName().equals(this.f77336z.getIsp().getName())) {
                        next.setType("isp");
                        return next;
                    }
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(DslCountryBean.CountryBean countryBean) {
        this.L = true;
        X4(countryBean);
    }

    private String c3() {
        v vVar;
        String str;
        QsDslWanBean qsDslWanBean;
        if (this.L || (qsDslWanBean = this.f77336z) == null || qsDslWanBean.getMode() == null) {
            String str2 = this.f77335y;
            if (str2 != null) {
                ((v) this.f77872l).t0(str2);
                return this.f77335y;
            }
            DslIspProfileBean dslIspProfileBean = this.C;
            if (dslIspProfileBean == null || dslIspProfileBean.getMode() == null) {
                if (this.f77330t.f82191g.I()) {
                    vVar = (v) this.f77872l;
                    str = DslMode.VDSL;
                } else {
                    vVar = (v) this.f77872l;
                    str = DslMode.ADSL;
                }
                vVar.t0(str);
                return str;
            }
            ((v) this.f77872l).t0(this.C.getMode());
            return this.C.getMode();
        }
        ((v) this.f77872l).t0(this.f77336z.getMode());
        return this.f77336z.getMode();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x009d, code lost:
        if (r5.f77331u.f84771j.I() != false) goto L_0x0058;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean d3() {
        /*
            r5 = this;
            java.lang.String r0 = r5.c3()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r1 = r5.m3()
            if (r1 == 0) goto L_0x0020
            java.lang.String r2 = "adsl"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0020
            java.lang.Integer r2 = r5.l3()
            r1.setVpi(r2)
            java.lang.Integer r2 = r5.i3()
            r1.setVci(r2)
        L_0x0020:
            if (r1 == 0) goto L_0x003b
            boolean r2 = r5.P2(r0)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r3 = r5.j3(r2)
            r1.setVlan(r3)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIptvBean r2 = r5.f3(r2)
            r1.setIptv(r2)
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVoipBean r2 = r5.k3()
            r1.setVoip(r2)
        L_0x003b:
            if (r1 == 0) goto L_0x00a0
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r2 = r5.C
            java.lang.String r2 = r2.getType()
            java.lang.String r3 = "isp"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0066
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r2 = r5.C
            boolean r2 = r2.isMerEnable()
            if (r2 == 0) goto L_0x0066
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.setMerEnable(r2)
        L_0x0058:
            gk.qk r2 = r5.f77331u
            com.tplink.design.text.TPTextField r3 = r2.f84773l
            com.tplink.design.text.TPTextField r2 = r2.f84772k
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean r2 = r5.a3(r3, r2)
            r1.setUserInfo(r2)
            goto L_0x00a0
        L_0x0066:
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r2 = r5.C
            java.lang.String r2 = r2.getType()
            java.lang.String r3 = "custom"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x00a0
            java.lang.String r2 = "vdsl"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00a0
            java.lang.String r2 = "dynamic_ip"
            java.lang.String r3 = r5.B
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00a0
            gk.qk r2 = r5.f77331u
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f84771j
            boolean r2 = r2.I()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setMerEnable(r2)
            gk.qk r2 = r5.f77331u
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f84771j
            boolean r2 = r2.I()
            if (r2 == 0) goto L_0x00a0
            goto L_0x0058
        L_0x00a0:
            boolean r2 = r5.P3()
            if (r2 == 0) goto L_0x00af
            if (r1 == 0) goto L_0x00af
            java.lang.Integer r2 = r5.h3()
            r1.setMtuSize(r2)
        L_0x00af:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r2 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r3 = r5.g3()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean$QsDslWanIPv6Bean r4 = r5.e3()
            r2.<init>(r0, r3, r1, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment.d3():com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslWanFragment", "lambda$initDslIpSettingView$10", new Object[]{view})) && H2()) {
            z3();
        }
    }

    @NonNull
    private QsDslWanBean.QsDslWanIPv6Bean e3() {
        return "isp".equals(this.C.getType()) ? new QsDslWanBean.QsDslWanIPv6Bean("dual".equals(this.C.getIpStack()), this.C.getIPv6DialType()) : "dynamic_ip".equals(this.B) ? new QsDslWanBean.QsDslWanIPv6Bean(true, "dynamic_ipv6") : new QsDslWanBean.QsDslWanIPv6Bean(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslWanFragment", "lambda$initDslIpSettingView$7", new Object[]{view}))) {
            x3();
        }
    }

    private QsIptvBean f3(boolean z10) {
        if (!z10) {
            return null;
        }
        QsIptvBean qsIptvBean = new QsIptvBean();
        qsIptvBean.setEnable(false);
        DslIspInfoBean.IspInfoBean ispInfoBean = this.D.get(this.A);
        if (ispInfoBean != null && ispInfoBean.getIspIptvList() != null) {
            Iterator<DslIspProfileBean> it2 = ispInfoBean.getIspIptvList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                DslIspProfileBean next = it2.next();
                if (next.getIspName().equals(this.C.getIspName())) {
                    qsIptvBean.setEnable(true);
                    qsIptvBean.setMode(next.getMode());
                    qsIptvBean.setDialType(next.getDialType());
                    qsIptvBean.setVpi(next.getVpi());
                    qsIptvBean.setVci(next.getVci());
                    qsIptvBean.setVtag(next.getVtag());
                    qsIptvBean.setAtmEncap(next.getAtmEncap());
                    qsIptvBean.setId(next.getVlanId());
                    if ("pppoe".equals(next.getDialType()) && next.getUsername() != null && next.getPassword() != null) {
                        qsIptvBean.setUserInfo(new QsIpAccountBean(next.getUsername(), next.getPassword()));
                    }
                }
            }
        }
        return qsIptvBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            int i10 = 0;
            this.f77331u.f84773l.setVisibility(z10 ? 0 : 8);
            TPTextField tPTextField = this.f77331u.f84772k;
            if (!z10) {
                i10 = 8;
            }
            tPTextField.setVisibility(i10);
            this.f77331u.f84771j.K(z10);
            D4();
        }
    }

    @NonNull
    private QsIspBean g3() {
        QsIspBean qsIspBean = new QsIspBean();
        qsIspBean.setType(this.C.getType());
        qsIspBean.setCountry(this.A);
        if ("isp".equals(qsIspBean.getType())) {
            qsIspBean.setName(this.C.getIspName());
            qsIspBean.setAtmEncap(this.C.getAtmEncap());
        }
        return qsIspBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f77331u.f84785x.K(z10);
            this.f77331u.f84766e.setVisibility(z10 ? 0 : 8);
            D4();
        }
    }

    @Nullable
    private Integer h3() {
        if (P3()) {
            return Integer.valueOf(B2(this.f77331u.f84776o.getText()));
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslWanFragment", "lambda$initModeSelectView$4", new Object[]{view}))) {
            this.f77330t.f82191g.setActionChecked(true);
            this.f77330t.f82186b.setActionChecked(false);
            this.L = true;
        }
    }

    private Integer i3() {
        return this.C.getVci() != null ? this.C.getVci() : Integer.valueOf(B2(this.f77331u.f84765d.getText()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslWanFragment", "lambda$initModeSelectView$5", new Object[]{view}))) {
            this.f77330t.f82186b.setActionChecked(true);
            this.f77330t.f82191g.setActionChecked(false);
            this.L = true;
        }
    }

    private QsVlanBean j3(boolean z10) {
        Integer valueOf;
        if (!z10) {
            return null;
        }
        QsVlanBean qsVlanBean = new QsVlanBean();
        if ("isp".equals(this.C.getType())) {
            if (this.C.getVlanId() != null) {
                qsVlanBean.setEnable(true);
                valueOf = this.C.getVlanId();
            }
            qsVlanBean.setEnable(false);
            return qsVlanBean;
        }
        if (this.f77331u.f84784w.getVisibility() == 0 && this.f77331u.f84785x.I()) {
            qsVlanBean.setEnable(true);
            valueOf = Integer.valueOf(B2(this.f77331u.f84766e.getText()));
        }
        qsVlanBean.setEnable(false);
        return qsVlanBean;
        qsVlanBean.setId(valueOf);
        return qsVlanBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslWanFragment", "lambda$initModeSelectView$6", new Object[]{view}))) {
            J4();
        }
    }

    @Nullable
    private QsVoipBean k3() {
        DslIspInfoBean.IspInfoBean ispInfoBean;
        if (!(!this.M || (ispInfoBean = this.D.get(this.A)) == null || ispInfoBean.getIspVoipList() == null)) {
            for (DslIspProfileBean next : ispInfoBean.getIspVoipList()) {
                if (next.getIspName().equals(this.C.getIspName())) {
                    QsVoipBean qsVoipBean = new QsVoipBean();
                    qsVoipBean.setMode(next.getMode());
                    qsVoipBean.setDialType(next.getDialType());
                    qsVoipBean.setVpi(next.getVpi());
                    qsVoipBean.setVci(next.getVci());
                    qsVoipBean.setVtag(next.getVtag());
                    qsVoipBean.setAtmEncap(next.getAtmEncap());
                    qsVoipBean.setPriority(next.getPriority());
                    qsVoipBean.setVlanId(next.getVlanId());
                    qsVoipBean.setBindToInternet(next.getBindToInternet());
                    return qsVoipBean;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslWanFragment", "lambda$initRegionView$1", new Object[]{view}))) {
            A3();
        }
    }

    private Integer l3() {
        return this.C.getVpi() != null ? this.C.getVpi() : Integer.valueOf(B2(this.f77331u.f84767f.getText()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslWanFragment", "lambda$initRegionView$2", new Object[]{view}))) {
            y3();
        }
    }

    @Nullable
    private QsWanBean m3() {
        String str = this.B;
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
            case -285428441:
                if (str.equals("dynamic_ip")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3239225:
                if (str.equals("ipoa")) {
                    c10 = 3;
                    break;
                }
                break;
            case 106882114:
                if (str.equals("pppoa")) {
                    c10 = 4;
                    break;
                }
                break;
            case 106882118:
                if (str.equals("pppoe")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new QsWanBean("static_ip", false, new QsIpInfoBean(this.f77331u.f84781t.f83932c.getText(), this.f77331u.f84781t.f83936g.getText(), this.f77331u.f84781t.f83931b.getText(), this.f77331u.f84781t.f83933d.getText(), this.f77331u.f84781t.f83934e.getText()));
            case 1:
                QsWanBean qsWanBean = new QsWanBean("dslite", false);
                if ("isp".equals(this.C.getType())) {
                    fk fkVar = this.f77331u.f84768g;
                    qsWanBean.setUserInfo(a3(fkVar.f81906e, fkVar.f81907f));
                }
                qsWanBean.setAftrName(W2());
                return qsWanBean;
            case 2:
                return new QsWanBean("dynamic_ip", true);
            case 3:
                return new QsWanBean("ipoa", false, new QsIpInfoBean(this.f77331u.f84769h.f83932c.getText(), this.f77331u.f84769h.f83936g.getText(), this.f77331u.f84769h.f83931b.getText(), this.f77331u.f84769h.f83933d.getText(), this.f77331u.f84769h.f83934e.getText()));
            case 4:
                kk kkVar = this.f77331u.f84779r;
                return new QsWanBean("pppoa", true, a3(kkVar.f83242e, kkVar.f83244g));
            case 5:
                return new QsWanBean("pppoe", true, n3());
            default:
                return null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/dsl/MeshDslWanFragment", "lambda$initRegionView$3", new Object[]{view}))) {
            if (O3()) {
                J4();
            } else {
                I4();
            }
        }
    }

    @NonNull
    private QsIpAccountBean n3() {
        String str;
        String str2;
        String str3;
        if (!Boolean.TRUE.equals(this.J) || this.f77331u.f84780s.f83245h.getVisibility() != 0) {
            kk kkVar = this.f77331u.f84780s;
            String t32 = t3(kkVar.f83242e, kkVar.f83244g);
            kk kkVar2 = this.f77331u.f84780s;
            return new QsIpAccountBean(t32, r3(kkVar2.f83242e, kkVar2.f83244g));
        }
        DslIspProfileBean dslIspProfileBean = this.C;
        DslIspProfileBean.CoUserNumberBean coUserNumberBean = null;
        DslIspProfileBean.ConnectionIdentifierBean connectionIdentifier = (dslIspProfileBean == null || dslIspProfileBean.getUsernameAppendBean() == null) ? null : this.C.getUsernameAppendBean().getConnectionIdentifier();
        DslIspProfileBean dslIspProfileBean2 = this.C;
        DslIspProfileBean.AccessNumberBean accessNumber = (dslIspProfileBean2 == null || dslIspProfileBean2.getUsernameAppendBean() == null) ? null : this.C.getUsernameAppendBean().getAccessNumber();
        DslIspProfileBean dslIspProfileBean3 = this.C;
        if (!(dslIspProfileBean3 == null || dslIspProfileBean3.getUsernameAppendBean() == null)) {
            coUserNumberBean = this.C.getUsernameAppendBean().getCoUserNumber();
        }
        if (connectionIdentifier == null || TextUtils.isEmpty(connectionIdentifier.getValue())) {
            str = this.f77331u.f84780s.f83241d.getText();
            if (this.C.getPrefix() != null) {
                str = this.C.getPrefix() + str;
            }
        } else {
            str = connectionIdentifier.getValue();
        }
        if (accessNumber == null || TextUtils.isEmpty(accessNumber.getValue())) {
            String text = this.f77331u.f84780s.f83240c.getText();
            if (accessNumber == null || accessNumber.getAutoFillRule() == null || accessNumber.getAutoFillRule().getLength() == null || accessNumber.getAutoFillRule().getValue() == null || text.length() >= accessNumber.getAutoFillRule().getLength().intValue()) {
                str2 = text;
            } else {
                str2 = text + accessNumber.getAutoFillRule().getValue();
            }
        } else {
            str2 = accessNumber.getValue();
        }
        if (coUserNumberBean == null || TextUtils.isEmpty(coUserNumberBean.getValue())) {
            str3 = this.f77331u.f84780s.f83239b.getText();
            if (this.C.getPostfix() != null) {
                str3 = str3 + this.C.getPostfix();
            }
        } else {
            str3 = coUserNumberBean.getValue();
        }
        QsIpAccountBean qsIpAccountBean = new QsIpAccountBean();
        qsIpAccountBean.setUsername(str + str2 + str3);
        qsIpAccountBean.setUsernameAppendBean(new QsIpAccountBean.UsernameAppendBean(str, str2, str3));
        kk kkVar3 = this.f77331u.f84780s;
        qsIpAccountBean.setPassword(r3(kkVar3.f83242e, kkVar3.f83243f));
        return qsIpAccountBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(View view, boolean z10) {
        if (!z10) {
            L2();
        }
    }

    private String o3(String str) {
        return (str == null || this.C.getPostfix() == null || !str.endsWith(this.C.getPostfix())) ? str : str.substring(0, str.lastIndexOf(this.C.getPostfix()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(String str) {
        this.B = str;
        T4();
    }

    private String p3(String str) {
        DslIspProfileBean dslIspProfileBean = this.C;
        DslIspProfileBean.AccessNumberBean accessNumber = (dslIspProfileBean == null || dslIspProfileBean.getUsernameAppendBean() == null) ? null : this.C.getUsernameAppendBean().getAccessNumber();
        if (accessNumber == null || accessNumber.getAutoFillRule() == null || accessNumber.getAutoFillRule().getLength() == null || accessNumber.getAutoFillRule().getValue() == null || !str.endsWith(accessNumber.getAutoFillRule().getValue())) {
            return str;
        }
        String substring = str.substring(0, str.lastIndexOf(accessNumber.getAutoFillRule().getValue()));
        return substring.length() < accessNumber.getAutoFillRule().getLength().intValue() ? substring : str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view, boolean z10) {
        if (!z10) {
            F2();
            D4();
        }
    }

    private String q3(String str) {
        return (str == null || this.C.getPrefix() == null || !str.startsWith(this.C.getPrefix())) ? str : str.replaceFirst(this.C.getPrefix(), "");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            String text = this.f77331u.f84780s.f83241d.getText();
            if (text.isEmpty() || text.length() > 32) {
                tPTextField = this.f77331u.f84780s.f83241d;
                str = getString(R.string.wireless_network_quick_set_password_hint, 1, 32);
            } else {
                tPTextField = this.f77331u.f84780s.f83241d;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            D4();
        }
    }

    private String r3(TPTextField tPTextField, TPTextField tPTextField2) {
        if (this.C.isPasswordEditable()) {
            return (!TextUtils.isEmpty(tPTextField.getText()) || !TextUtils.isEmpty(tPTextField2.getText())) ? tPTextField2.getText() : this.C.getPassword() == null ? "" : this.C.getPassword();
        }
        String password = this.C.getPassword();
        return password == null ? tPTextField2.getText() : password;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            String text = this.f77331u.f84780s.f83240c.getText();
            if (text.isEmpty() || text.length() > 32) {
                tPTextField = this.f77331u.f84780s.f83240c;
                str = getString(R.string.wireless_network_quick_set_password_hint, 1, 32);
            } else {
                tPTextField = this.f77331u.f84780s.f83240c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            D4();
        }
    }

    private String s3(String str) {
        return (!this.C.isPasswordEditable() || str == null || !str.equals(this.C.getPassword())) ? str : "";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            String text = this.f77331u.f84780s.f83239b.getText();
            if (text.isEmpty() || text.length() > 16) {
                tPTextField = this.f77331u.f84780s.f83239b;
                str = getString(R.string.wireless_network_quick_set_password_hint, 1, 16);
            } else {
                tPTextField = this.f77331u.f84780s.f83239b;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            D4();
        }
    }

    private String t3(TPTextField tPTextField, TPTextField tPTextField2) {
        if (this.C.isUsernameEditable()) {
            return (!TextUtils.isEmpty(tPTextField.getText()) || !TextUtils.isEmpty(tPTextField2.getText())) ? tPTextField.getText() : this.C.getUsername() == null ? "" : this.C.getUsername();
        }
        String username = this.C.getUsername();
        if (username != null) {
            return username;
        }
        String text = tPTextField.getText();
        if (this.C.getPrefix() != null) {
            text = this.C.getPrefix() + text;
        }
        String str = text;
        if (this.C.getPostfix() == null) {
            return str;
        }
        return str + this.C.getPostfix();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null && (getActivity() instanceof DSLWanActivity)) {
            getActivity().finish();
        }
    }

    private String u3(String str) {
        if (str == null) {
            return str;
        }
        if (this.C.isUsernameEditable() && str.equals(this.C.getUsername())) {
            return "";
        }
        if (this.C.getPrefix() != null && str.startsWith(this.C.getPrefix())) {
            str = str.replaceFirst(this.C.getPrefix(), "");
        }
        return (this.C.getPostfix() == null || !str.endsWith(this.C.getPostfix())) ? str : str.substring(0, str.lastIndexOf(this.C.getPostfix()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(TPTextField tPTextField, TPTextField tPTextField2, View view, boolean z10) {
        CharSequence charSequence;
        if (!z10) {
            if (com.tplink.tpm5.component.quicksetup.view.common.d.m(tPTextField.getText())) {
                if (!com.tplink.tpm5.component.quicksetup.view.common.d.l(tPTextField2.getText()) || !J2(tPTextField.getText(), tPTextField2.getText())) {
                    charSequence = null;
                    tPTextField.setError(charSequence);
                    D4();
                } else if (this.P) {
                    charSequence = w3();
                    tPTextField.setError(charSequence);
                    D4();
                }
            }
            charSequence = getString(R.string.advanced_ip_invalid);
            tPTextField.setError(charSequence);
            D4();
        }
    }

    private SpannableString v3() {
        return com.tplink.tpm5.util.spannable.d.H().o(requireContext(), R.string.advanced_ipv4_wan_dns_conflict_with_lan_dns, getString(R.string.advanced_dhcp_server_title), "sans-serif-medium", true, nk.b.g(this), nk.b.g(this), new y(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            tPTextField.setError((CharSequence) !com.tplink.tpm5.component.quicksetup.view.common.d.l(tPTextField.getText()) ? getString(R.string.quicksetup_ip_setting_mask_invalid) : null);
            D4();
        }
    }

    private SpannableString w3() {
        return com.tplink.tpm5.util.spannable.d.H().o(requireContext(), R.string.advanced_ipv4_wan_ip_conflict_with_lan_ip, getString(R.string.advanced_lan_ip_title), "sans-serif-medium", true, nk.b.g(this), nk.b.g(this), new p(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            tPTextField.setError((CharSequence) !com.tplink.tpm5.component.quicksetup.view.common.d.j(tPTextField.getText()) ? getString(R.string.quicksetup_ip_setting_gateway_invalid) : null);
            D4();
        }
    }

    private void x3() {
        MeshDialTypeSelectFragment.x3(false, this.B).show(getChildFragmentManager(), MeshDialTypeSelectFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(TPTextField tPTextField, TPTextField tPTextField2, View view, boolean z10) {
        String str;
        if (!z10) {
            if (!com.tplink.tpm5.component.quicksetup.view.common.d.k(tPTextField.getText())) {
                str = getString(R.string.quicksetup_ip_setting_dns_invalid);
            } else if (TextUtils.isEmpty(tPTextField.getText()) || !tPTextField.getText().equals(tPTextField2.getText())) {
                str = null;
            } else {
                tPTextField2.setError((CharSequence) getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns));
                D4();
            }
            tPTextField.setError((CharSequence) str);
            D4();
        }
    }

    private void y3() {
        DslIspInfoBean.IspInfoBean ispInfoBean = this.D.get(this.A);
        MeshDslIspChooseFragment C3 = MeshDslIspChooseFragment.C3(this.f77335y, this.C, ispInfoBean != null ? ispInfoBean.getIspProfileList() : null, false);
        C3.D3(new w(this));
        C3.show(getChildFragmentManager(), MeshDslIspChooseFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(TPTextField tPTextField, TPTextField tPTextField2, View view, boolean z10) {
        String str;
        int i10;
        if (!z10) {
            if (!com.tplink.tpm5.component.quicksetup.view.common.d.s(tPTextField.getText())) {
                i10 = R.string.quicksetup_ip_setting_dns_invalid;
            } else if (TextUtils.isEmpty(tPTextField.getText()) || !tPTextField.getText().equals(tPTextField2.getText())) {
                str = null;
                tPTextField.setError((CharSequence) str);
                D4();
            } else {
                i10 = R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns;
            }
            str = getString(i10);
            tPTextField.setError((CharSequence) str);
            D4();
        }
    }

    private void z3() {
        if (this.f77333w) {
            this.f77876p.b().setDslWan(d3());
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.Z(this.f77876p);
                if (U3()) {
                    this.f77875o.i3(true);
                    this.f77877q.d();
                    return;
                }
                this.f77877q.l();
                return;
            }
            return;
        }
        u uVar = this.f77328r;
        if (uVar != null) {
            uVar.a(d3());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(View view, boolean z10) {
        if (!z10) {
            R2();
            D4();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D2 */
    public ma q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ma.d(layoutInflater, viewGroup, false);
    }

    public void E4(u uVar) {
        this.f77328r = uVar;
    }

    public boolean m() {
        int i10 = this.f77332v;
        if (i10 == 1) {
            if (!this.f77333w) {
                P4();
            } else if (this.f77334x) {
                C2();
            } else {
                p();
            }
            return true;
        } else if (i10 == 2) {
            Q4();
            return true;
        } else if (i10 != 3) {
            return super.m();
        } else {
            if (O3()) {
                Q4();
            } else {
                I4();
            }
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            this.A = getArguments().getString(f77317b1);
            this.f77335y = getArguments().getString(f77319i1);
            this.f77336z = (QsDslWanBean) getArguments().getSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.U);
            this.S = (IPv4InfoBean) getArguments().getSerializable(f77321v1);
            this.M = getArguments().getBoolean(f77324x1);
            this.P = getArguments().getBoolean(f77326y1);
            this.Q = getArguments().getBoolean(V1);
            this.f77334x = getArguments().getBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.S);
            B3();
        }
        F3();
        E3();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        T t10 = this.f21616j;
        this.f77329s = ((ma) t10).f83677d;
        this.f77330t = ((ma) t10).f83675b;
        this.f77331u = ((ma) t10).f83676c;
        C3();
        if (!this.f77333w) {
            this.f77329s.f82465h.setTitle((int) R.string.advanced_quick_setup);
            this.f77330t.f82190f.setTitle((int) R.string.advanced_quick_setup);
            this.f77331u.f84783v.setTitle((int) R.string.advanced_quick_setup);
            this.f77331u.f84778q.setText(R.string.common_save);
        }
        this.f77329s.f82465h.setStartOptionVisible(this.f77334x);
        this.f77329s.f82465h.setEndContentDescription((int) R.string.talkback_close);
        this.f77330t.f82190f.setStartContentDescription((int) R.string.talkback_back);
        this.f77330t.f82190f.setEndContentDescription((int) R.string.talkback_close);
        this.f77331u.f84783v.setStartContentDescription((int) R.string.talkback_back);
        this.f77331u.f84783v.setEndContentDescription((int) R.string.talkback_close);
        K3();
        G3();
        D3();
        if (this.f77334x) {
            J4();
            return;
        }
        hk hkVar = this.f77329s;
        com.tplink.design.util.accessibility.g.x(hkVar.f82465h, hkVar.f82464g);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((v) this.f77872l).n().j(getViewLifecycleOwner(), new h(this));
    }
}

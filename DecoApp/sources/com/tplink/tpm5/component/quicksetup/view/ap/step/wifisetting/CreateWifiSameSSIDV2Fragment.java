package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessSpecBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import gk.y8;
import gk.zn;
import java.util.Objects;

public class CreateWifiSameSSIDV2Fragment extends MeshOnboardingBaseFragment<y8, com.tplink.tpm5.component.quicksetup.viewmodel.common.a> {
    private static sb.c E;
    private Integer A;
    private Integer B;
    private c C;
    private sb.c D;

    /* renamed from: r  reason: collision with root package name */
    private String f77737r;

    /* renamed from: s  reason: collision with root package name */
    private String f77738s;

    /* renamed from: t  reason: collision with root package name */
    private String f77739t;

    /* renamed from: u  reason: collision with root package name */
    private String f77740u;

    /* renamed from: v  reason: collision with root package name */
    private String f77741v;

    /* renamed from: w  reason: collision with root package name */
    private String f77742w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f77743x = false;

    /* renamed from: y  reason: collision with root package name */
    private boolean f77744y = false;

    /* renamed from: z  reason: collision with root package name */
    private String f77745z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            CreateWifiSameSSIDV2Fragment createWifiSameSSIDV2Fragment = CreateWifiSameSSIDV2Fragment.this;
            createWifiSameSSIDV2Fragment.P1(((y8) createWifiSameSSIDV2Fragment.f21616j).f86622d);
            CreateWifiSameSSIDV2Fragment.this.f2();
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
            CreateWifiSameSSIDV2Fragment createWifiSameSSIDV2Fragment = CreateWifiSameSSIDV2Fragment.this;
            createWifiSameSSIDV2Fragment.N1(((y8) createWifiSameSSIDV2Fragment.f21616j).f86623e);
            CreateWifiSameSSIDV2Fragment.this.f2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface c {
        void a(QsWirelessBean qsWirelessBean);
    }

    private boolean R1() {
        return Q1(((y8) this.f21616j).f86622d) && O1(((y8) this.f21616j).f86623e);
    }

    @NonNull
    private String S1() {
        boolean z10 = this.f77743x;
        if (!z10 || !this.f77744y) {
            return getString(z10 ? R.string.wireless_psw_length_isp_too_short_tip : R.string.wireless_psw_length_too_short);
        }
        return getString(R.string.wireless_psw_length_isp_too_short_tip_strong, Integer.valueOf(U1()));
    }

    private int T1() {
        boolean z10 = this.f77743x;
        if (!z10 || !this.f77744y) {
            return z10 ? 63 : 64;
        }
        Integer num = this.B;
        if (num == null) {
            return 63;
        }
        return num.intValue();
    }

    private int U1() {
        boolean z10 = this.f77743x;
        if (!z10 || !this.f77744y) {
            return z10 ? 12 : 8;
        }
        Integer num = this.A;
        if (num == null) {
            return 14;
        }
        return num.intValue();
    }

    private void V1() {
        com.tplink.libtputility.platform.a.m(requireActivity());
        String text = ((y8) this.f21616j).f86622d.getText();
        String text2 = ((y8) this.f21616j).f86623e.getText();
        if (!text.isEmpty() && !text2.isEmpty()) {
            QsWirelessBean qsWirelessBean = new QsWirelessBean(text, text2);
            qsWirelessBean.setSsid6g(this.f77739t);
            qsWirelessBean.setPassword6g(this.f77740u);
            qsWirelessBean.setSsidMlo(this.f77741v);
            qsWirelessBean.setPasswordMlo(this.f77742w);
            c cVar = this.C;
            if (cVar != null) {
                cVar.a(qsWirelessBean);
            }
        }
    }

    private boolean W1(@NonNull String str) {
        TPInnerErrorTextField tPInnerErrorTextField;
        int i10;
        if (str.matches(this.f77745z)) {
            return true;
        }
        if (d.p(str)) {
            tPInnerErrorTextField = ((y8) this.f21616j).f86623e;
            i10 = R.string.wireless_password_isp_error_tip;
        } else {
            tPInnerErrorTextField = ((y8) this.f21616j).f86623e;
            i10 = R.string.wireless_psw_invalid;
        }
        tPInnerErrorTextField.setError((CharSequence) getString(i10));
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view, boolean z10) {
        if (!z10) {
            Q1(((y8) this.f21616j).f86622d);
            f2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view, boolean z10) {
        if (!z10) {
            O1(((y8) this.f21616j).f86623e);
            f2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/CreateWifiSameSSIDV2Fragment", "lambda$initView$2", new Object[]{view})) && R1()) {
            V1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/CreateWifiSameSSIDV2Fragment", "lambda$initView$3", new Object[]{view}))) {
            s1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(View view) {
        if (this.D == null) {
            this.D = new sb.c();
        }
        if (!this.D.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/CreateWifiSameSSIDV2Fragment", "lambda$initView$4", new Object[]{view}))) {
            h2();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (E == null) {
            E = new sb.c();
        }
        if (!E.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/CreateWifiSameSSIDV2Fragment", "lambda$showHelpFragment$5", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d2(TPModalBottomSheet tPModalBottomSheet, View view) {
        zn a10 = zn.a(view);
        a10.f86940f.setOnClickListener(new g(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f86939e);
    }

    @NonNull
    public static CreateWifiSameSSIDV2Fragment e2(QsWirelessBean qsWirelessBean, boolean z10, WirelessSpecBean wirelessSpecBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.O, qsWirelessBean);
        bundle.putBoolean("requireStrongPassword", z10);
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.P, wirelessSpecBean);
        CreateWifiSameSSIDV2Fragment createWifiSameSSIDV2Fragment = new CreateWifiSameSSIDV2Fragment();
        createWifiSameSSIDV2Fragment.setArguments(bundle);
        return createWifiSameSSIDV2Fragment;
    }

    /* access modifiers changed from: private */
    public void f2() {
        T t10 = this.f21616j;
        ((y8) t10).f86620b.setEnabled((!((y8) t10).f86622d.j0() || ((y8) this.f21616j).f86622d.k0()) && (!((y8) this.f21616j).f86623e.j0() || ((y8) this.f21616j).f86623e.k0()));
    }

    private void h2() {
        new TPModalBottomSheet.Builder().A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_create_wifi_failed).g(new f()).L(getChildFragmentManager(), "");
    }

    /* access modifiers changed from: protected */
    /* renamed from: M1 */
    public y8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return y8.d(layoutInflater, viewGroup, false);
    }

    public void N1(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        String text = tPInnerErrorTextField.getText();
        tPInnerErrorTextField.setError((CharSequence) text.length() > T1() ? getString(R.string.please_enter_from_to_characters, Integer.valueOf(U1()), Integer.valueOf(T1())) : (TextUtils.isEmpty(text) || !d.q(text)) ? null : getString(R.string.wireless_psw_invalid));
    }

    public boolean O1(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        String string;
        String text = tPInnerErrorTextField.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text.length() > T1()) {
                string = getString(R.string.please_enter_from_to_characters, Integer.valueOf(U1()), Integer.valueOf(T1()));
            } else {
                if (!d.q(text)) {
                    if (text.length() >= U1()) {
                        boolean z10 = this.f77743x;
                        if (!z10 || !this.f77744y) {
                            if (z10 && !d.o(text)) {
                                string = getString(R.string.wireless_password_isp_error_tip);
                            }
                        } else if (!W1(text)) {
                            return false;
                        }
                        if (vd.b.p(text)) {
                            if (text.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) || text.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                                tPInnerErrorTextField.setHelperText(getString(R.string.wireless_password_start_end_with_space_tip));
                                return true;
                            }
                            tPInnerErrorTextField.setError((CharSequence) null);
                            return true;
                        }
                    }
                }
                string = getString(R.string.wireless_psw_invalid);
            }
            tPInnerErrorTextField.setError((CharSequence) string);
            return false;
        }
        string = S1();
        tPInnerErrorTextField.setError((CharSequence) string);
        return false;
    }

    public void P1(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        String str;
        int i10;
        String text = tPInnerErrorTextField.getText();
        if (!TextUtils.isEmpty(text) && !vd.b.q(text)) {
            i10 = R.string.wireless_ssid_over_length_tip;
        } else if (TextUtils.isEmpty(text) || !text.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            str = null;
            tPInnerErrorTextField.setError((CharSequence) str);
        } else {
            i10 = R.string.wireless_network_name_start_with_space_error_tip;
        }
        str = getString(i10);
        tPInnerErrorTextField.setError((CharSequence) str);
    }

    public boolean Q1(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        int i10;
        String text = tPInnerErrorTextField.getText();
        if (TextUtils.isEmpty(text)) {
            i10 = R.string.wireless_ssid_empty_notice;
        } else if (!TextUtils.isEmpty(text) && !vd.b.q(text)) {
            i10 = R.string.wireless_ssid_over_length_tip;
        } else if (!TextUtils.isEmpty(text) && text.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            i10 = R.string.wireless_network_name_start_with_space_error_tip;
        } else if (text.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            tPInnerErrorTextField.setHelperText(getString(R.string.wireless_ssid_end_with_space_tip));
            return true;
        } else {
            tPInnerErrorTextField.setError((CharSequence) null);
            return true;
        }
        tPInnerErrorTextField.setError((CharSequence) getString(i10));
        return false;
    }

    public void g2(c cVar) {
        this.C = cVar;
    }

    public void onDestroyView() {
        com.tplink.libtputility.platform.a.m(requireActivity());
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        sk.c.k().y(a.d.V);
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            QsWirelessBean qsWirelessBean = (QsWirelessBean) arguments.getSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.O);
            if (qsWirelessBean != null) {
                this.f77737r = qsWirelessBean.getSsid();
                this.f77738s = qsWirelessBean.getPassword();
                this.f77739t = qsWirelessBean.getSsid6g();
                this.f77740u = qsWirelessBean.getPassword6g();
                this.f77741v = qsWirelessBean.getSsidMlo();
                this.f77742w = qsWirelessBean.getPasswordMlo();
            }
            WirelessSpecBean wirelessSpecBean = (WirelessSpecBean) arguments.getSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.P);
            if (wirelessSpecBean != null) {
                this.A = Integer.valueOf(wirelessSpecBean.getPswRequisite() == null ? 14 : wirelessSpecBean.getPswRequisite().getMinDigits());
                this.B = Integer.valueOf(wirelessSpecBean.getPswRequisite() == null ? 63 : wirelessSpecBean.getPswRequisite().getMaxDigits());
                String pswValidRegx = wirelessSpecBean.getPswValidRegx();
                this.f77745z = pswValidRegx;
                this.f77744y = pswValidRegx != null;
            }
            if (this.f77745z == null) {
                this.f77745z = d.d();
            }
            this.f77743x = arguments.getBoolean("requireStrongPassword", false);
        }
        this.f77875o.U3(a.d.f59639z2);
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((y8) this.f21616j).f86628j.f22378b);
        ((y8) this.f21616j).f86628j.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
        ((y8) this.f21616j).f86628j.f22378b.setNavigationContentDescription((int) R.string.talkback_back);
        ((y8) this.f21616j).f86622d.setText(this.f77737r);
        ((y8) this.f21616j).f86623e.setText(this.f77738s);
        ((y8) this.f21616j).f86622d.V(new a());
        ((y8) this.f21616j).f86623e.V(new b());
        EditText editText = ((y8) this.f21616j).f86622d.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new a(this));
        EditText editText2 = ((y8) this.f21616j).f86623e.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new b(this));
        ((y8) this.f21616j).f86620b.setOnClickListener(new c(this));
        ((y8) this.f21616j).f86621c.setOnClickListener(new d(this));
        ((y8) this.f21616j).f86627i.setOnClickListener(new e(this));
        f2();
        g.g(((y8) this.f21616j).f86627i).g();
        T t10 = this.f21616j;
        g.x(((y8) t10).f86628j.f22378b, ((y8) t10).f86629k);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}

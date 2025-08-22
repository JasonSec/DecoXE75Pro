package com.tplink.tpm5.component.more.location.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.InternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkType;
import com.tplink.tpm5.component.more.location.viewmodel.e;
import gk.xs;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import nk.b;
import sb.c;
import sb.d;

public class TestSignalStrengthFragment extends BaseMvvmModalSheet<xs> {
    public static final String M3 = "location_info";
    private c E3;
    private boolean O2 = true;
    private xs V1;
    private InternetInfoBean V2;

    /* renamed from: b2  reason: collision with root package name */
    private e f63726b2;

    /* renamed from: i2  reason: collision with root package name */
    private TPTopBar f63727i2;

    /* renamed from: v2  reason: collision with root package name */
    private Long f63728v2 = -1L;

    /* renamed from: w2  reason: collision with root package name */
    private Long f63729w2 = 0L;

    /* renamed from: w3  reason: collision with root package name */
    private String f63730w3 = "";

    /* renamed from: x2  reason: collision with root package name */
    private boolean f63731x2 = false;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f63732y2 = false;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TestSignalStrengthFragment testSignalStrengthFragment = TestSignalStrengthFragment.this;
            testSignalStrengthFragment.h2(Boolean.valueOf(testSignalStrengthFragment.M3(editable.toString())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @NonNull
    private String F3(int i10, Integer num) {
        if (num == null) {
            return getString(R.string.common_no_info);
        }
        return getString(i10, num);
    }

    private String G3(List<String> list) {
        String str;
        if (list == null || list.isEmpty()) {
            return getString(R.string.m6_iot_space_detail_display_none);
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 < list.size() - 1) {
                sb2.append(list.get(i10));
                str = AppInfo.f17638o;
            } else {
                str = list.get(i10);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    private void H3() {
        if (getArguments() != null && getArguments().containsKey(M3)) {
            this.V2 = (InternetInfoBean) getArguments().getSerializable(M3);
            this.O2 = false;
            this.f63732y2 = true;
        }
    }

    @NonNull
    private String I3(String str) {
        return getString(NetworkType.GSM.equals(str) ? R.string.internet_network_type_gsm : NetworkType.WCDMA.equals(str) ? R.string.internet_network_type_wcdma : "lte".equals(str) ? R.string.internet_network_type_lte : NetworkType.LTE_PLUS.equals(str) ? R.string.internet_network_type_lte_plus : "nr".equals(str) ? R.string.internet_network_type_nr : R.string.wireless_encryption_none);
    }

    private void J3() {
        this.f63726b2.w(this.V1.f86507f.getText(), this.f63731x2, this.f63729w2, this.f63730w3);
        dismiss();
    }

    private void K3() {
        b.x(requireActivity(), getDialog(), getDialog() != null ? getDialog().getCurrentFocus() : null);
    }

    private void L3() {
        InternetInfoBean internetInfoBean = this.V2;
        if (internetInfoBean == null) {
            this.f63727i2.setEndOptionLoadingIndicatorVisible(true);
            W3(false);
        } else {
            this.f63729w2 = internetInfoBean.getTestTime();
            b4(this.V2);
            c4(this.V2.getLocation());
            this.f63730w3 = this.V2.getLocation();
        }
        this.V1.f86514m.setTitleText((int) R.string.common_test);
        this.V1.f86514m.setOnClickListener(new m(this));
        this.V1.f86512k.setOnClickListener(new n(this));
        this.V1.f86505d.setOnClickListener(new o(this));
        this.V1.f86507f.addTextChangedListener(new a());
        if (this.V1.f86507f.getEditText() != null) {
            this.V1.f86507f.getEditText().setImeOptions(6);
            this.V1.f86507f.getEditText().setImeActionLabel(getString(R.string.common_done), 6);
            this.V1.f86507f.getEditText().setOnEditorActionListener(new p(this));
        }
    }

    /* access modifiers changed from: private */
    public boolean M3(String str) {
        return this.f63731x2 || !Objects.equals(str, this.f63730w3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(TPModalBottomSheet tPModalBottomSheet) {
        J3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.E3 == null) {
            this.E3 = new c();
        }
        if (!this.E3.b(d.b("com/tplink/tpm5/component/more/location/view/TestSignalStrengthFragment", "lambda$initView$2", new Object[]{view}))) {
            this.V1.f86514m.getActionLoading().setVisibility(0);
            this.V1.f86514m.setTitleText((int) R.string.speedtest_testing_button);
            this.f63731x2 = true;
            this.f63732y2 = false;
            this.V1.f86514m.getTitle().setAlpha(0.4f);
            W3(false);
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            this.f63728v2 = valueOf;
            this.f63726b2.j(valueOf);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.E3 == null) {
            this.E3 = new c();
        }
        if (!this.E3.b(d.b("com/tplink/tpm5/component/more/location/view/TestSignalStrengthFragment", "lambda$initView$3", new Object[]{view}))) {
            if (this.f63726b2.r()) {
                Z3();
            } else {
                Y3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.E3 == null) {
            this.E3 = new c();
        }
        if (!this.E3.b(d.b("com/tplink/tpm5/component/more/location/view/TestSignalStrengthFragment", "lambda$initView$4", new Object[]{view}))) {
            X3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean R3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        K3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(DialogInterface dialogInterface, int i10) {
        this.f63726b2.y(this.f63729w2.longValue(), this.f63730w3);
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(String str) {
        this.O2 = false;
        this.f63730w3 = str;
        this.f63731x2 = false;
        this.f63729w2 = this.f63728v2;
        c4(str);
    }

    @NonNull
    public static TestSignalStrengthFragment V3(InternetInfoBean internetInfoBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(M3, internetInfoBean);
        TestSignalStrengthFragment testSignalStrengthFragment = new TestSignalStrengthFragment();
        testSignalStrengthFragment.setArguments(bundle);
        return testSignalStrengthFragment;
    }

    private void W3(boolean z10) {
        this.V1.f86514m.setEnabled(z10);
        this.V1.f86512k.setEnabled(z10);
        this.V1.f86505d.setEnabled(z10);
    }

    private void X3() {
        new x2.b(requireContext(), 2132017987).m(R.string.placement_confirm_delete).B(R.string.common_delete, new u(this)).r(R.string.common_cancel, new v()).O();
    }

    private void Y3() {
        new SaveLocationFragment().show(getChildFragmentManager(), SaveLocationFragment.class.getName());
    }

    private void Z3() {
        new x2.b(requireContext()).m(R.string.placement_up_to_limit).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void a4() {
        if (this.V2 == null) {
            this.f63726b2.l().j(getViewLifecycleOwner(), new q(this));
            this.f63726b2.n().j(getViewLifecycleOwner(), new r(this));
        }
        this.f63726b2.k().j(getViewLifecycleOwner(), new s(this));
    }

    private void b4(@NonNull InternetInfoBean internetInfoBean) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        String string;
        this.f63732y2 = true;
        this.f63727i2.setEndOptionLoadingIndicatorVisible(false);
        if (internetInfoBean.getLocalPhoneNumber() != null) {
            tPTwoLineItemView = this.V1.f86509h;
            str = internetInfoBean.getLocalPhoneNumber();
        } else {
            tPTwoLineItemView = this.V1.f86509h;
            str = getString(R.string.common_no_info);
        }
        tPTwoLineItemView.setContentText(str);
        if (internetInfoBean.getOperator() != null) {
            tPTwoLineItemView2 = this.V1.f86504c;
            string = internetInfoBean.getOperator().getAlphaShort();
        } else if (internetInfoBean.getCpeProfile() != null) {
            tPTwoLineItemView2 = this.V1.f86504c;
            string = internetInfoBean.getCpeProfile().getName();
        } else {
            tPTwoLineItemView2 = this.V1.f86504c;
            string = getString(R.string.common_no_info);
        }
        tPTwoLineItemView2.setContentText(string);
        this.V1.f86508g.setContentText(I3(internetInfoBean.getNetworkType()));
        this.V1.f86503b.setContentText(G3(internetInfoBean.getBandList()));
        this.V1.f86510i.setTitleText("nr".equals(internetInfoBean.getNetworkType()) ? R.string.advanced_internet_ss_rsrp : R.string.advanced_internet_rsrp);
        this.V1.f86511j.setTitleText("nr".equals(internetInfoBean.getNetworkType()) ? R.string.advanced_internet_ss_rsrq : R.string.advanced_internet_rsrq);
        this.V1.f86513l.setTitleText("nr".equals(internetInfoBean.getNetworkType()) ? R.string.advanced_internet_ss_sinr : R.string.advanced_internet_snr);
        this.V1.f86510i.setContentText(F3(R.string.common_unit_dbm, internetInfoBean.getRsrp()));
        this.V1.f86511j.setContentText(F3(R.string.common_unit_db, internetInfoBean.getRsrq()));
        this.V1.f86513l.setContentText(internetInfoBean.getSnr() != null ? getString(R.string.common_unit_db, new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format(internetInfoBean.getSnr())) : getString(R.string.common_no_info));
        this.V1.f86514m.getActionLoading().setVisibility(8);
        this.V1.f86514m.getTitle().setAlpha(1.0f);
        this.V1.f86514m.setTitleText((int) R.string.common_test);
        W3(true);
    }

    private void c4(String str) {
        if (str != null) {
            this.V1.f86507f.setText(str);
            EditText editText = this.V1.f86507f.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(str.length());
        }
        int i10 = 8;
        this.V1.f86506e.setVisibility(this.O2 ? 8 : 0);
        this.V1.f86512k.setVisibility(this.O2 ? 0 : 8);
        TPSingleLineItemView tPSingleLineItemView = this.V1.f86505d;
        if (!this.O2) {
            i10 = 0;
        }
        tPSingleLineItemView.setVisibility(i10);
        n2(this.O2 ? MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR : getString(R.string.common_done));
        h2(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public void d4(@NonNull k<CpeInternetInfoBean> kVar) {
        if (ResourceStatus.SUCCESS == kVar.e() && !this.f63732y2 && kVar.c() != null) {
            InternetInfoBean internetInfoBean = new InternetInfoBean();
            internetInfoBean.copyInternetInfo(kVar.c());
            b4(internetInfoBean);
            c4((String) null);
            if (this.f63731x2) {
                h2(Boolean.TRUE);
            }
        } else if (ResourceStatus.ERROR == kVar.e()) {
            this.f63727i2.setEndOptionLoadingIndicatorVisible(false);
            this.V1.f86514m.getActionLoading().setVisibility(8);
            this.V1.f86514m.getTitle().setAlpha(1.0f);
            this.V1.f86514m.setTitleText((int) R.string.common_test);
            W3(true);
        }
    }

    /* access modifiers changed from: private */
    public void e4(List<InternetInfoBean> list) {
        String str;
        if (list == null || list.isEmpty()) {
            str = null;
        } else {
            this.f63732y2 = true;
            InternetInfoBean internetInfoBean = list.get(list.size() - 1);
            b4(internetInfoBean);
            str = internetInfoBean.getLocation();
        }
        c4(str);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: E3 */
    public xs G2(@NonNull View view, @Nullable Bundle bundle) {
        this.V1 = xs.a(view);
        this.f63727i2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
        return this.V1;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.placement_test_signal_strength));
        n2(getString(R.string.common_done));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_test_signal_strength));
        V1(new t(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63726b2 = (e) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(e.class);
        H3();
        L3();
        a4();
    }
}

package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.r1;
import gk.eu;

public class WirelessGuestBandwidthFragment extends BaseMvvmModalSheet<eu> {

    /* renamed from: v2  reason: collision with root package name */
    private static final int f71153v2 = 1000000;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f71154w2 = 1000;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f71155x2 = -1;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f71156y2 = -2;
    private r1 V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f71157b2;

    /* renamed from: i2  reason: collision with root package name */
    private WirelessSettingAdvancedBean f71158i2 = new WirelessSettingAdvancedBean();

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            WirelessGuestBandwidthFragment wirelessGuestBandwidthFragment = WirelessGuestBandwidthFragment.this;
            wirelessGuestBandwidthFragment.U3(((eu) wirelessGuestBandwidthFragment.Y).f81748d, editable.toString());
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
            WirelessGuestBandwidthFragment wirelessGuestBandwidthFragment = WirelessGuestBandwidthFragment.this;
            wirelessGuestBandwidthFragment.U3(((eu) wirelessGuestBandwidthFragment.Y).f81749e, editable.toString());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface c {
        void a(WirelessSettingAdvancedBean wirelessSettingAdvancedBean);
    }

    private void C3() {
        if (getArguments() != null && getArguments().containsKey(WirelessAdvancedSettingActivity.f71132y1)) {
            this.f71158i2 = (WirelessSettingAdvancedBean) getArguments().getSerializable(WirelessAdvancedSettingActivity.f71132y1);
        }
    }

    private WirelessGuestBean.BandwidthLimit D3() {
        WirelessGuestBean.BandwidthLimit bandwidthLimit = this.f71158i2.getBandwidthLimit();
        int E3 = E3(((eu) this.Y).f81748d.getText());
        int E32 = E3(((eu) this.Y).f81749e.getText());
        if (E3 > 0 || E32 > 0) {
            if (E3 > 0) {
                bandwidthLimit.setDownstreamBandwidth(E3);
            }
            if (E32 > 0) {
                bandwidthLimit.setUpstreamBandwidth(E32);
            }
            return bandwidthLimit;
        }
        bandwidthLimit.setEnable(false);
        return bandwidthLimit;
    }

    private int E3(String str) {
        long j10 = -1;
        if (!TextUtils.isEmpty(str)) {
            try {
                long parseLong = Long.parseLong(str) * 1000;
                if (parseLong > 1000000) {
                    j10 = -2;
                } else if (parseLong > 0) {
                    j10 = parseLong;
                }
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
        return (int) j10;
    }

    private void F3() {
        com.tplink.libtputility.platform.a.m(getActivity());
        WirelessGuestBean.BandwidthLimit D3 = D3();
        if (this.f71158i2.isCombineAdvance()) {
            this.V1.P2(D3);
            return;
        }
        this.f71158i2.setBandwidthLimit(D3());
        dismiss();
    }

    private void G3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        q2(Integer.valueOf(R.string.common_close));
        C2(Integer.valueOf(R.string.wireless_guest_network_bandwidth_control));
        h2(Boolean.FALSE);
        o2(Integer.valueOf(R.string.common_done));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        S1(Integer.valueOf(R.layout.sheet_wireless_guest_bandwidth));
        b2(new c7(this));
        V1(new d7(this));
    }

    private void H3() {
        ((eu) this.Y).f81748d.setPlaceholderText(String.format("%s-%s", new Object[]{1, 1000}));
        ((eu) this.Y).f81749e.setPlaceholderText(String.format("%s-%s", new Object[]{1, 1000}));
        ((eu) this.Y).f81748d.addTextChangedListener(new a());
        ((eu) this.Y).f81749e.addTextChangedListener(new b());
        if (((eu) this.Y).f81749e.getEditText() != null) {
            ((eu) this.Y).f81749e.getEditText().setImeOptions(6);
            ((eu) this.Y).f81749e.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            ((eu) this.Y).f81749e.getEditText().setOnEditorActionListener(new f7(this));
        }
    }

    private boolean I3() {
        return (E3(((eu) this.Y).f81748d.getText()) == this.f71158i2.getBandwidthLimit().getDownstreamBandwidth() && E3(((eu) this.Y).f81749e.getText()) == this.f71158i2.getBandwidthLimit().getUpstreamBandwidth()) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(TPModalBottomSheet tPModalBottomSheet) {
        if (I3()) {
            Q3();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(TPModalBottomSheet tPModalBottomSheet) {
        F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean L3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        ((eu) this.Y).f81749e.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void N3(WirelessInfoBean wirelessInfoBean) {
    }

    public static WirelessGuestBandwidthFragment O3(WirelessSettingAdvancedBean wirelessSettingAdvancedBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(WirelessAdvancedSettingActivity.f71132y1, wirelessSettingAdvancedBean);
        WirelessGuestBandwidthFragment wirelessGuestBandwidthFragment = new WirelessGuestBandwidthFragment();
        wirelessGuestBandwidthFragment.setArguments(bundle);
        return wirelessGuestBandwidthFragment;
    }

    private void Q3() {
        new x2.b(requireContext(), 2132017852).m(R.string.parent_control_discard_change_message).r(R.string.parent_control_discard, new e7(this)).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    private void R3() {
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.f71158i2;
        if (wirelessSettingAdvancedBean != null && wirelessSettingAdvancedBean.getBandwidthLimit() != null) {
            String str = null;
            String valueOf = this.f71158i2.getBandwidthLimit().getUpstreamBandwidth() < 0 ? null : String.valueOf(this.f71158i2.getBandwidthLimit().getUpstreamBandwidth() / 1000);
            if (this.f71158i2.getBandwidthLimit().getDownstreamBandwidth() >= 0) {
                str = String.valueOf(this.f71158i2.getBandwidthLimit().getDownstreamBandwidth() / 1000);
            }
            ((eu) this.Y).f81749e.setText(valueOf);
            ((eu) this.Y).f81748d.setText(str);
        }
    }

    /* access modifiers changed from: private */
    public void S3(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(requireContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() == 0) {
            dismiss();
        } else {
            nk.b.D(getString(R.string.common_save_failed), ((eu) this.Y).getRoot());
        }
    }

    private void T3() {
        h2(Boolean.valueOf(((eu) this.Y).f81748d.getError() == null && ((eu) this.Y).f81749e.getError() == null && !((eu) this.Y).f81748d.getText().isEmpty() && !((eu) this.Y).f81749e.getText().isEmpty() && I3()));
    }

    /* access modifiers changed from: private */
    public void U3(TPTextField tPTextField, String str) {
        String string;
        int E3 = E3(str);
        if (!TextUtils.isEmpty(str)) {
            if (E3 == -2) {
                string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, 1000 + getString(R.string.common_unit_mbps_title));
            } else if (E3 == -1) {
                string = getString(R.string.network_qos_bandwidth_at_least, 1);
            }
            tPTextField.setError((CharSequence) string);
            T3();
        }
        tPTextField.setError((CharSequence) null);
        T3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: B3 */
    public eu G2(@NonNull View view, @Nullable Bundle bundle) {
        return eu.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        G3();
    }

    public void P3(c cVar) {
        this.f71157b2 = cVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (!I3()) {
            return super.m();
        }
        Q3();
        return true;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        this.f71157b2.a(this.f71158i2);
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        r1 r1Var = (r1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(r1.class);
        this.V1 = r1Var;
        r1Var.D().j(this, new a7());
        this.V1.z().j(this, new b7(this));
        C3();
        H3();
        R3();
    }
}

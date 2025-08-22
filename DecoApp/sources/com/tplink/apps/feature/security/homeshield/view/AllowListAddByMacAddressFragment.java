package com.tplink.apps.feature.security.homeshield.view;

import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.inputmethod.b;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusAllowListViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Collections;
import o8.q;

@AndroidEntryPoint
public class AllowListAddByMacAddressFragment extends m4<q> {
    private static final String O2 = "ANTIVIRUS_SECURITY_TYPE";

    /* renamed from: x2  reason: collision with root package name */
    private AntivirusSecurityType f39231x2 = AntivirusSecurityType.WEB_PROTECTION;

    /* renamed from: y2  reason: collision with root package name */
    private AntivirusAllowListViewModel f39232y2;

    private class a extends b {
        a(EditText editText) {
            super(editText);
        }

        public void afterTextChanged(@NonNull Editable editable) {
            super.afterTextChanged(editable);
            ((q) AllowListAddByMacAddressFragment.this.Y).f49419b.setError((CharSequence) null);
            if (((q) AllowListAddByMacAddressFragment.this.Y).f49419b.getText().length() != 17) {
                AllowListAddByMacAddressFragment.this.h2(Boolean.FALSE);
            } else if (vd.b.n(editable.toString())) {
                AllowListAddByMacAddressFragment.this.h2(Boolean.TRUE);
            } else {
                ((q) AllowListAddByMacAddressFragment.this.Y).f49419b.setError((CharSequence) AllowListAddByMacAddressFragment.this.getString(c.k.quicksetup_ip_setting_mac_invalid));
                AllowListAddByMacAddressFragment.this.h2(Boolean.FALSE);
            }
            ((q) AllowListAddByMacAddressFragment.this.Y).f49419b.setPlaceholderTextForAccessibilityLabel(((q) AllowListAddByMacAddressFragment.this.Y).f49419b.getEditText() != null && (((q) AllowListAddByMacAddressFragment.this.Y).f49419b.getEditText().getText() == null || ((q) AllowListAddByMacAddressFragment.this.Y).f49419b.getEditText().getText().toString().isEmpty()));
        }
    }

    private void K3() {
        com.tplink.apps.extensions.inputmethod.a.a(requireActivity(), requireDialog(), ((q) this.Y).f49419b.getEditText());
        String text = ((q) this.Y).f49419b.getText();
        if (this.f39232y2.C(this.f39231x2, text)) {
            ((q) this.Y).f49419b.setError((CharSequence) getString(c.f.exceptions_client_exists));
            ((q) this.Y).f49419b.requestAccessibilityFocus();
            h2(Boolean.FALSE);
            return;
        }
        this.f39232y2.q(this.f39231x2, Collections.singletonList(new AntivirusWhitelistClient(text)));
        dismiss();
    }

    private void L3() {
        if (getArguments() != null && getArguments().containsKey("ANTIVIRUS_SECURITY_TYPE")) {
            this.f39231x2 = (AntivirusSecurityType) getArguments().getSerializable("ANTIVIRUS_SECURITY_TYPE");
        }
    }

    private void M3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.k.block_list_add_by_mac_address));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_save));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(c.d.sheet_allow_list_add_by_mac_address));
        V1(new a(this));
    }

    private void N3() {
        ((q) this.Y).f49419b.addTextChangedListener(new a(((q) this.Y).f49419b.getEditText()));
        if (((q) this.Y).f49419b.getEditText() != null) {
            ((q) this.Y).f49419b.getEditText().setImeOptions(6);
            ((q) this.Y).f49419b.getEditText().setImeActionLabel(getString(c.k.common_save), 6);
            ((q) this.Y).f49419b.getEditText().setOnEditorActionListener(new c(this));
            ((q) this.Y).f49419b.getEditText().requestFocus();
            com.tplink.apps.extensions.inputmethod.a.g(requireActivity(), requireDialog(), ((q) this.Y).f49419b.getEditText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(TPModalBottomSheet tPModalBottomSheet) {
        K3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean P3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        K3();
        return false;
    }

    public static AllowListAddByMacAddressFragment R3(AntivirusSecurityType antivirusSecurityType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("ANTIVIRUS_SECURITY_TYPE", antivirusSecurityType);
        AllowListAddByMacAddressFragment allowListAddByMacAddressFragment = new AllowListAddByMacAddressFragment();
        allowListAddByMacAddressFragment.setArguments(bundle);
        return allowListAddByMacAddressFragment;
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: J3 */
    public q G2(@NonNull View view, @Nullable Bundle bundle) {
        return q.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        M3();
    }

    public void S3() {
        new x2.b(requireContext()).n(getString(c.f.exceptions_add_limit_tip, Integer.valueOf(this.f39232y2.w(this.f39231x2)))).B(c.k.common_ok, new b()).O();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f39232y2 = (AntivirusAllowListViewModel) new w0(requireActivity()).a(AntivirusAllowListViewModel.class);
        L3();
        N3();
    }
}

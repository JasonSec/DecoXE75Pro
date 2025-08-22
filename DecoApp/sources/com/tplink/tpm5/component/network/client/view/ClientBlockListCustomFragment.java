package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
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
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.viewmodel.g0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.dn;
import java.util.ArrayList;
import java.util.List;
import mk.b;

public class ClientBlockListCustomFragment extends BaseMvvmModalSheet<dn> {
    private g0 V1;

    private class a extends b {
        a(EditText editText) {
            super(editText);
        }

        private void d() {
            if (!vd.b.o(((dn) ClientBlockListCustomFragment.this.Y).f81389c.getText())) {
                ClientBlockListCustomFragment.this.h2(Boolean.FALSE);
            } else if (vd.b.n(((dn) ClientBlockListCustomFragment.this.Y).f81389c.getText())) {
                ClientBlockListCustomFragment.this.h2(Boolean.TRUE);
            } else {
                ClientBlockListCustomFragment.this.h2(Boolean.FALSE);
                ((dn) ClientBlockListCustomFragment.this.Y).f81389c.setError((CharSequence) ClientBlockListCustomFragment.this.getString(R.string.quicksetup_ip_setting_mac_invalid));
            }
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            boolean z10;
            super.afterTextChanged(editable);
            ((dn) ClientBlockListCustomFragment.this.Y).f81389c.setError((CharSequence) null);
            d();
            if (((dn) ClientBlockListCustomFragment.this.Y).f81389c.getEditText() == null || (((dn) ClientBlockListCustomFragment.this.Y).f81389c.getEditText().getText() != null && !((dn) ClientBlockListCustomFragment.this.Y).f81389c.getEditText().getText().toString().isEmpty())) {
                tPTextField = ((dn) ClientBlockListCustomFragment.this.Y).f81389c;
                z10 = false;
            } else {
                tPTextField = ((dn) ClientBlockListCustomFragment.this.Y).f81389c;
                z10 = true;
            }
            tPTextField.setPlaceholderTextForAccessibilityLabel(z10);
        }
    }

    private void J3() {
        if (O3()) {
            U3();
            return;
        }
        String text = ((dn) this.Y).f81389c.getText();
        if (ExtensionsKt.C(requireContext(), text, L3(text))) {
            V3();
        } else if (this.V1.v(1)) {
            W3(getString(R.string.blocklist_limit_reached, Integer.valueOf(this.V1.q())));
        } else {
            ClientBlockBean clientBlockBean = new ClientBlockBean();
            clientBlockBean.setMac(((dn) this.Y).f81389c.getText());
            clientBlockBean.setName("");
            clientBlockBean.setClientType("");
            ClientBlockBean m10 = q7.m(this.V1.j(), this.V1.i(), clientBlockBean);
            ArrayList arrayList = new ArrayList();
            arrayList.add(m10);
            this.V1.g(arrayList);
            dismiss();
        }
    }

    private boolean K3() {
        if (vd.b.n(((dn) this.Y).f81389c.getText())) {
            ((dn) this.Y).f81389c.setError((CharSequence) null);
            return true;
        }
        ((dn) this.Y).f81389c.setError((CharSequence) getString(R.string.quicksetup_ip_setting_mac_invalid));
        return false;
    }

    private String L3(String str) {
        for (ClientBean next : this.V1.k()) {
            if (str.equals(next.getMac())) {
                return next.getIp();
            }
        }
        return "";
    }

    private void M3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        h2(bool);
        C2(Integer.valueOf(R.string.block_list_add_by_mac_address));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        U1(bool);
        V1(new p1(this));
        S1(Integer.valueOf(R.layout.sheet_client_block_list_custom));
    }

    private void N3() {
        T t10 = this.Y;
        ((dn) t10).f81389c.addTextChangedListener(new a(((dn) t10).f81389c.getEditText()));
        nk.b.A(requireActivity(), requireDialog(), ((dn) this.Y).f81389c.getEditText());
        ((dn) this.Y).f81389c.getEditText().setFocusable(true);
        ((dn) this.Y).f81389c.getEditText().setFocusableInTouchMode(true);
        ((dn) this.Y).f81389c.getEditText().requestFocus();
        getDialog().getWindow().setSoftInputMode(5);
    }

    private boolean O3() {
        List<ClientBlockBean> n10 = this.V1.n();
        if (n10 != null && !n10.isEmpty()) {
            String text = ((dn) this.Y).f81389c.getText();
            for (ClientBlockBean mac : n10) {
                if (text.equals(mac.getMac())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.libtputility.platform.a.m(getActivity());
        if (K3()) {
            J3();
        }
    }

    public static ClientBlockListCustomFragment T3() {
        return new ClientBlockListCustomFragment();
    }

    private void U3() {
        new x2.b(getActivity()).n(getString(R.string.deny_list_add_conflict_tip)).B(R.string.common_ok, new o1()).O();
    }

    private void V3() {
        new x2.b(requireActivity()).n(getString(R.string.blacklist_mac_belong_to_current_device)).B(R.string.common_ok, new n1()).O();
    }

    private void W3(String str) {
        new x2.b(requireContext()).n(str).B(R.string.common_ok, new m1()).O();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: I3 */
    public dn G2(@NonNull View view, @Nullable Bundle bundle) {
        return dn.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        M3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (g0) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(g0.class);
        N3();
    }
}

package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.adapter.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.viewmodel.b0;
import gk.ln;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import sb.c;

public class ClientWhiteListCustomFragment extends BaseMvvmModalSheet<ln> {
    private b0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private i f72641b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f72642i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f72643v2;

    class a extends FragmentStateAdapter {
        a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return ClientWhiteListVirtualMacDetailFragment.r1(i10 != 0 ? "Android" : "iOS");
        }

        public int getItemCount() {
            return 2;
        }
    }

    private class b extends mk.b {
        b(EditText editText) {
            super(editText);
        }

        public void afterTextChanged(Editable editable) {
            super.afterTextChanged(editable);
            ((ln) ClientWhiteListCustomFragment.this.Y).f83551h.setText((CharSequence) null);
            if (((ln) ClientWhiteListCustomFragment.this.Y).f83549f.getVisibility() == 0) {
                ClientWhiteListCustomFragment.this.F3();
            }
        }
    }

    private void D3() {
        List<String> g10 = this.f72641b2.g();
        if (this.V1.g0(g10.size())) {
            X3(getString(R.string.allowlist_limit_reached, Integer.valueOf(this.V1.W())));
            return;
        }
        Map<String, ClientBean> J = this.V1.J();
        Map<String, IotClientBean> I = this.V1.I();
        ArrayList arrayList = new ArrayList();
        for (String mac : g10) {
            ClientBlockBean clientBlockBean = new ClientBlockBean();
            clientBlockBean.setMac(mac);
            clientBlockBean.setName("");
            clientBlockBean.setClientType("");
            arrayList.add(q7.m(J, I, clientBlockBean));
        }
        this.V1.z(arrayList);
    }

    /* access modifiers changed from: private */
    public void F3() {
        if (vd.b.o(((ln) this.Y).f83549f.getText())) {
            if (!vd.b.n(((ln) this.Y).f83549f.getText())) {
                ((ln) this.Y).f83551h.setText(getString(R.string.quicksetup_ip_setting_mac_invalid));
            } else if (H3()) {
                this.f72641b2.f(((ln) this.Y).f83549f.getText());
                EditText editText = ((ln) this.Y).f83549f.getEditText();
                Objects.requireNonNull(editText);
                editText.setText((CharSequence) null);
                com.tplink.libtputility.platform.a.m(requireActivity());
                ((ln) this.Y).f83545b.setVisibility(0);
                ((ln) this.Y).f83549f.setVisibility(8);
            }
        }
        int itemCount = this.f72641b2.getItemCount();
        if (itemCount > 0) {
            n2(getString(R.string.block_list_add, String.valueOf(itemCount)));
            h2(Boolean.TRUE);
            ((ln) this.Y).f83546c.setVisibility(0);
            return;
        }
        n2(getString(R.string.common_add));
        h2(Boolean.FALSE);
        ((ln) this.Y).f83546c.setVisibility(8);
    }

    private boolean G3() {
        return this.f72641b2.getItemCount() > 0;
    }

    private boolean H3() {
        if (N3()) {
            ((ln) this.Y).f83551h.setText(getString(R.string.client_already_exists_in_allow_list));
            return false;
        }
        ((ln) this.Y).f83551h.setText("");
        return true;
    }

    private void I3() {
        if (o1() == null || R.drawable.mp_svg_nav_arrow_start != o1().intValue()) {
            dismiss();
            return;
        }
        Y3(true, false);
        nk.b.x(requireActivity(), requireDialog(), ((ln) this.Y).f83549f.getEditText());
    }

    private void J3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        V1(new s7(this));
        b2(new t7(this));
        S1(Integer.valueOf(R.layout.sheet_client_white_list_custom));
    }

    private void K3() {
        M3();
        T t10 = this.Y;
        new d(((ln) t10).f83553j, ((ln) t10).f83557n, new v7()).a();
    }

    private void L3() {
        this.f72641b2 = new i();
        ((ln) this.Y).f83547d.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((ln) this.Y).f83547d.setAdapter(this.f72641b2);
        this.f72641b2.l(new w7(this));
        T t10 = this.Y;
        ((ln) t10).f83549f.addTextChangedListener(new b(((ln) t10).f83549f.getEditText()));
        Y3(this.V1.c0(), false);
        ((ln) this.Y).f83556m.setOnClickListener(new x7(this));
        K3();
        ((ln) this.Y).f83545b.setOnClickListener(new y7(this));
    }

    private void M3() {
        ((ln) this.Y).f83557n.setAdapter(new a(requireActivity()));
        ((ln) this.Y).f83557n.setCurrentItem(1, true);
    }

    private boolean N3() {
        List<ClientBlockBean> S = this.V1.S();
        if (S != null && !S.isEmpty()) {
            String text = ((ln) this.Y).f83549f.getText();
            for (ClientBlockBean mac : S) {
                if (text.equals(mac.getMac())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.f72642i2) {
            dismiss();
            return;
        }
        com.tplink.libtputility.platform.a.m(getActivity());
        if (G3()) {
            D3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(TPModalBottomSheet tPModalBottomSheet) {
        I3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void Q3(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 0 ? R.string.common_android : R.string.common_ios);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view) {
        if (this.f72643v2 == null) {
            this.f72643v2 = new c();
        }
        if (!this.f72643v2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListCustomFragment", "lambda$initView$3", new Object[]{view}))) {
            this.f72641b2.k((String) view.getTag());
            F3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view) {
        if (this.f72643v2 == null) {
            this.f72643v2 = new c();
        }
        if (!this.f72643v2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListCustomFragment", "lambda$initView$4", new Object[]{view}))) {
            this.V1.I0();
            Y3(false, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        if (this.f72643v2 == null) {
            this.f72643v2 = new c();
        }
        if (!this.f72643v2.b(sb.d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListCustomFragment", "lambda$initView$5", new Object[]{view}))) {
            EditText editText = ((ln) this.Y).f83549f.getEditText();
            Objects.requireNonNull(editText);
            editText.setText("");
            ((ln) this.Y).f83545b.setVisibility(8);
            ((ln) this.Y).f83549f.setVisibility(0);
            nk.b.A(requireActivity(), requireDialog(), ((ln) this.Y).f83549f.getEditText());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.l(requireContext());
            return;
        }
        com.tplink.design.dialog.b.d();
        if (bool.booleanValue()) {
            dismiss();
        } else {
            nk.b.B(getDialog(), getString(R.string.common_save_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        }
    }

    public static ClientWhiteListCustomFragment W3() {
        return new ClientWhiteListCustomFragment();
    }

    private void X3(String str) {
        new x2.b(requireContext()).n(str).B(R.string.common_ok, new u7()).O();
    }

    private void Y3(boolean z10, boolean z11) {
        this.f72642i2 = z10;
        int i10 = R.string.talkback_close;
        int i11 = R.drawable.mp_svg_nav_cross;
        if (z10) {
            ((ln) this.Y).f83552i.setVisibility(0);
            ((ln) this.Y).f83556m.setVisibility(0);
            ((ln) this.Y).f83550g.setVisibility(8);
            ((ln) this.Y).f83548e.setVisibility(8);
            ((ln) this.Y).f83551h.setVisibility(8);
            ((ln) this.Y).f83546c.setVisibility(8);
            Boolean bool = Boolean.TRUE;
            h2(bool);
            u2((Integer) null);
            s2(bool);
            n2("");
            C2(Integer.valueOf(R.string.turn_off_virtual_mac));
            k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
            g2(Integer.valueOf(R.string.talkback_close));
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        h2(bool2);
        s2(bool2);
        C2(Integer.valueOf(R.string.block_list_add_by_mac_address));
        if (z11) {
            i11 = R.drawable.mp_svg_nav_arrow_start;
        }
        u2(Integer.valueOf(i11));
        if (z11) {
            i10 = R.string.talkback_back;
        }
        q2(Integer.valueOf(i10));
        n2(getString(R.string.common_add));
        k2((Integer) null);
        ((ln) this.Y).f83552i.setVisibility(8);
        ((ln) this.Y).f83556m.setVisibility(8);
        ((ln) this.Y).f83550g.setVisibility(0);
        ((ln) this.Y).f83548e.setVisibility(0);
        ((ln) this.Y).f83551h.setVisibility(0);
        if (this.f72641b2.getItemCount() > 0) {
            ((ln) this.Y).f83546c.setVisibility(0);
        } else {
            ((ln) this.Y).f83546c.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: E3 */
    public ln G2(@NonNull View view, @Nullable Bundle bundle) {
        return ln.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        J3();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        I3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (b0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(b0.class);
        L3();
        this.V1.G().j(getViewLifecycleOwner(), new r7(this));
    }
}

package com.tplink.tpm5.component.more.fixedwanport.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.fixedwanport.adapter.e;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.WanPortType;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.y9;
import hh.o;
import java.util.Collections;
import sb.c;
import sb.d;

public class FixedWanPortFragment extends BaseMvvmModalSheet<y9> {
    public static final int E3 = 4;
    public static final int O2 = 1;
    public static final int V2 = 2;

    /* renamed from: w3  reason: collision with root package name */
    public static final int f63060w3 = 3;
    /* access modifiers changed from: private */
    public e V1;

    /* renamed from: b2  reason: collision with root package name */
    private o f63061b2;

    /* renamed from: i2  reason: collision with root package name */
    private b f63062i2;

    /* renamed from: v2  reason: collision with root package name */
    private int f63063v2 = -1;

    /* renamed from: w2  reason: collision with root package name */
    private int f63064w2 = 2;

    /* renamed from: x2  reason: collision with root package name */
    private String f63065x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f63066y2;

    class a implements e.a {
        a() {
        }

        public void a(int i10) {
            FixedWanPortFragment.this.V1.t(i10);
            ((y9) FixedWanPortFragment.this.Y).f86632b.setEnabled(FixedWanPortFragment.this.K3());
        }

        public void b(String str) {
            FixedWanPortFragment.this.W3(str);
        }
    }

    public interface b {
        void onDismiss();
    }

    private String F3(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11 + 1;
            sb2.append(getString(R.string.iptv_port_select_title, Integer.valueOf(i12)));
            if (i11 < i10 - 1) {
                sb2.append(", ");
            }
            i11 = i12;
        }
        return sb2.toString();
    }

    private void G3() {
        if (getArguments() != null) {
            this.f63064w2 = getArguments().getInt("page_state", 2);
            this.f63065x2 = getArguments().getString("linked_port");
        }
    }

    /* access modifiers changed from: private */
    public void H3(Boolean bool) {
        if (bool != null) {
            this.V1.s(true);
            int i10 = 0;
            if (bool.booleanValue()) {
                ((y9) this.Y).f86632b.setInProgress(false);
                dismiss();
                return;
            }
            ((y9) this.Y).f86632b.setEnabled(true);
            ((y9) this.Y).f86632b.setInProgress(false);
            Dialog dialog = getDialog();
            String string = getString(this.f63064w2 == 1 ? R.string.common_failed : R.string.fixed_wan_port_failed_tips);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        }
    }

    private void I3() {
        boolean z10 = true;
        if (this.f63064w2 == 1 && !TextUtils.isEmpty(this.f63065x2)) {
            z10 = false;
        }
        Y1(z10 ? TPModalBottomSheet.ScreenType.FULL_SCREEN : TPModalBottomSheet.ScreenType.HALF_SCREEN);
        U1(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.fragment_fixed_wan_port));
    }

    private void J3() {
        int i10 = this.f63064w2;
        Integer valueOf = Integer.valueOf(R.string.talkback_close);
        if (i10 == 1) {
            String string = getString(BackupBean.BackupType.MOBILE_5G.equals(this.f63061b2.r()) ? R.string.working_mode_backup_5g : R.string.working_mode_backup_lte);
            if (TextUtils.isEmpty(this.f63065x2)) {
                D2(getString(R.string.fixed_wan_port_title, string));
                u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
                q2(Integer.valueOf(R.string.talkback_back));
                ((y9) this.Y).f86638h.setVisibility(0);
                ((y9) this.Y).f86636f.setVisibility(8);
                ((y9) this.Y).f86638h.setText(getString(R.string.fixed_wan_port_manual_note, string));
                ((y9) this.Y).f86632b.setDefaultText((int) R.string.common_confirm);
            } else {
                D2("");
                k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
                g2(valueOf);
                ((y9) this.Y).f86638h.setVisibility(8);
                ((y9) this.Y).f86636f.setVisibility(0);
                ((y9) this.Y).f86636f.setText(getString(R.string.onboarding_optimize_fixed_wan_port_auto_note, this.f63065x2));
                ((y9) this.Y).f86632b.setDefaultText((int) R.string.iot_lights_device_not_compatible_continue_text);
                ((y9) this.Y).f86640j.setVisibility(8);
                e eVar = new e();
                this.V1 = eVar;
                eVar.u(new a());
                ((y9) this.Y).f86641k.setAdapter(this.V1);
                ((y9) this.Y).f86632b.setOnClickListener(new q(this));
                ((y9) this.Y).f86632b.setEnabled(K3());
                V3(2);
            }
        } else if (i10 == 2) {
            C2(Integer.valueOf(R.string.common_change_wan_port));
            u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
            q2(valueOf);
            ((y9) this.Y).f86638h.setVisibility(0);
            ((y9) this.Y).f86636f.setVisibility(8);
            ((y9) this.Y).f86638h.setText(R.string.fixed_wan_port_change_note);
            ((y9) this.Y).f86632b.setDefaultText((int) R.string.common_change_wan_port);
        } else {
            C2(i10 == 3 ? Integer.valueOf(R.string.common_select_wan_port) : Integer.valueOf(R.string.common_change_wan_port));
            u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
            q2(valueOf);
            ((y9) this.Y).f86638h.setVisibility(0);
            ((y9) this.Y).f86636f.setVisibility(8);
            ((y9) this.Y).f86638h.setText(R.string.fixed_wan_port_change_note);
            ((y9) this.Y).f86632b.setDefaultText((int) R.string.common_confirm);
        }
        ((y9) this.Y).f86640j.setVisibility(0);
        e eVar2 = new e();
        this.V1 = eVar2;
        eVar2.u(new a());
        ((y9) this.Y).f86641k.setAdapter(this.V1);
        ((y9) this.Y).f86632b.setOnClickListener(new q(this));
        ((y9) this.Y).f86632b.setEnabled(K3());
        V3(2);
    }

    /* access modifiers changed from: private */
    public boolean K3() {
        if (this.f63064w2 != 1) {
            return this.V1.i() != this.f63063v2;
        }
        if (TextUtils.isEmpty(this.f63065x2)) {
            return this.V1.i() >= 0;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.f63066y2 == null) {
            this.f63066y2 = new c();
        }
        if (!this.f63066y2.b(d.b("com/tplink/tpm5/component/more/fixedwanport/view/FixedWanPortFragment", "lambda$initView$0", new Object[]{view}))) {
            T3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M3(int i10) {
        if (this.f63061b2.D()) {
            return getString(R.string.wan_port_ada_ports_horizontal_position_tip, Integer.valueOf(i10), F3(i10));
        }
        return getString(R.string.wan_port_ada_ports_vertical_position_tip, Integer.valueOf(i10), F3(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(Boolean bool) {
        boolean z10 = true;
        Z3(bool != null && bool.booleanValue());
        Y3(this.f63061b2.G());
        e eVar = this.V1;
        if (bool == null || !bool.booleanValue()) {
            z10 = false;
        }
        eVar.q(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        ExtensionsKt.w(requireActivity());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int P3(FixedWanPortBean.PortBean portBean, FixedWanPortBean.PortBean portBean2) {
        return portBean.getPort() - portBean2.getPort();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int Q3(FixedWanPortBean.PortBean portBean, FixedWanPortBean.PortBean portBean2) {
        return portBean.getPort() - portBean2.getPort();
    }

    public static FixedWanPortFragment R3(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("page_state", i10);
        FixedWanPortFragment fixedWanPortFragment = new FixedWanPortFragment();
        fixedWanPortFragment.setArguments(bundle);
        return fixedWanPortFragment;
    }

    public static FixedWanPortFragment S3(int i10, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("page_state", i10);
        bundle.putString("linked_port", str);
        FixedWanPortFragment fixedWanPortFragment = new FixedWanPortFragment();
        fixedWanPortFragment.setArguments(bundle);
        return fixedWanPortFragment;
    }

    private void T3() {
        ((y9) this.Y).f86632b.setInProgress(true);
        this.V1.s(false);
        ((y9) this.Y).f86632b.setEnabled(false);
        int i10 = this.f63064w2;
        if (i10 == 1) {
            if (TextUtils.isEmpty(this.f63065x2)) {
                this.f63061b2.X(this.V1.i());
            } else {
                this.f63061b2.Y();
            }
        } else if (i10 == 2) {
            this.f63061b2.U(this.V1.i());
        } else {
            this.f63061b2.W(WanPortType.FIXED, this.V1.i());
            this.f63061b2.Z();
        }
    }

    private void V3(int i10) {
        g.g(((y9) this.Y).f86639i).r(new p(this, i10));
    }

    /* access modifiers changed from: private */
    public void W3(String str) {
        new x2.b(requireContext()).K(getString(R.string.fixed_wan_port_iptv_tip1, str)).n(Html.fromHtml(getString(R.string.fixed_wan_port_iptv_tip2))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void X3() {
        this.f63061b2.u().j(getViewLifecycleOwner(), new s(this));
        this.f63061b2.z().j(getViewLifecycleOwner(), new t(this));
        this.f63061b2.y().j(getViewLifecycleOwner(), new u(this));
    }

    private void Y3(boolean z10) {
        TextView textView;
        int i10;
        if (this.f63061b2.E()) {
            ((y9) this.Y).f86637g.setText(com.tplink.tpm5.util.spannable.d.H().p(requireContext(), R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, nk.b.t(this), nk.b.w(this), new r(this)));
            ((y9) this.Y).f86637g.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
            return;
        }
        if (z10) {
            textView = ((y9) this.Y).f86637g;
            i10 = R.string.advanced_feature_disable_hint;
        } else {
            textView = ((y9) this.Y).f86637g;
            i10 = R.string.advanced_feature_manager_disable_hint;
        }
        textView.setText(i10);
    }

    private void Z3(boolean z10) {
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        boolean z11;
        if (z10) {
            ((y9) this.Y).f86637g.setVisibility(8);
            tPIndeterminateProgressButton = ((y9) this.Y).f86632b;
            z11 = true;
        } else {
            z11 = false;
            ((y9) this.Y).f86637g.setVisibility(0);
            tPIndeterminateProgressButton = ((y9) this.Y).f86632b;
        }
        tPIndeterminateProgressButton.setEnabled(z11);
        ((y9) this.Y).f86632b.setClickable(z11);
        ((y9) this.Y).f86640j.setEnabled(z11);
        ((y9) this.Y).f86640j.setClickable(z11);
        ((y9) this.Y).f86641k.setEnabled(z11);
        ((y9) this.Y).f86641k.setClickable(z11);
    }

    /* access modifiers changed from: private */
    public void a4(FixedWanPortBean fixedWanPortBean) {
        if (fixedWanPortBean != null) {
            int size = fixedWanPortBean.getPortList() == null ? 2 : fixedWanPortBean.getPortList().size();
            ((y9) this.Y).f86639i.setImageResource(this.f63061b2.w(size));
            V3(size);
            int i10 = this.f63064w2;
            if (i10 == 3) {
                Collections.sort(fixedWanPortBean.getPortList(), new v());
                int fixedWanPortValue = fixedWanPortBean.getFixedWanPortValue();
                if (fixedWanPortValue == -1) {
                    fixedWanPortValue = fixedWanPortBean.getPortList().size() - 1;
                    while (fixedWanPortValue >= 0 && fixedWanPortBean.getPortList().get(fixedWanPortValue).isIPTV()) {
                        fixedWanPortValue--;
                    }
                }
                this.V1.r(fixedWanPortBean.getPortList(), fixedWanPortValue);
            } else {
                if (i10 != 1 || TextUtils.isEmpty(this.f63065x2)) {
                    Collections.sort(fixedWanPortBean.getPortList(), new w());
                    this.V1.r(fixedWanPortBean.getPortList(), fixedWanPortBean.getFixedWanPortValue());
                }
                ((y9) this.Y).f86632b.setEnabled(K3());
            }
            this.f63063v2 = fixedWanPortBean.getFixedWanPortValue();
            ((y9) this.Y).f86632b.setEnabled(K3());
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: E3 */
    public y9 G2(@NonNull View view, @Nullable Bundle bundle) {
        return y9.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        G3();
        I3();
    }

    public void U3(b bVar) {
        this.f63062i2 = bVar;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        b bVar = this.f63062i2;
        if (bVar != null) {
            bVar.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63061b2 = (o) new w0((a1) this, (w0.b) new i((Fragment) this)).a(o.class);
        J3();
        X3();
    }
}

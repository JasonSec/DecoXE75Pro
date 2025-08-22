package com.tplink.tpm5.component.network.scaffold.view.tips;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.component.network.device.view.DeviceSetGatewayActivity;
import com.tplink.tpm5.util.spannable.d;
import gk.co;
import nk.b;
import sb.c;

public class GatewayDisconnectTipSheet extends BaseMvvmModalSheet<co> {
    protected d1 V1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private a f74974b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f74975i2;

    public interface a {
        void a();
    }

    @Nullable
    private SpannableString A3() {
        if (getContext() == null) {
            return null;
        }
        if (this.V1.h1()) {
            return d.H().p(requireContext(), R.string.network_unreachable_problem_tip_5, getString(R.string.network_unreachable_delete), true, b.t(this), b.w(this), new h(this));
        }
        return d.H().w(requireContext(), R.string.dashboard_unable_find_main_deco_tip4_owner, getString(R.string.network_unreachable_delete), getString(R.string.dashboard_unable_find_main_deco_set_main_deco), false, b.t(this), b.w(this), new j(this), new k(this, registerForActivityResult(new b.n(), new i(this))));
    }

    private void B3() {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_help));
        r2(bool);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_dashboard_error_tip));
    }

    private void C3() {
        int i10;
        TPTextViewDrawable tPTextViewDrawable;
        ((co) this.Y).f81101b.setOnClickListener(new g(this));
        ((co) this.Y).f81108i.setText(R.string.dashboard_unable_find_main_deco_title);
        ((co) this.Y).f81102c.setText(R.string.dashboard_unable_find_main_deco_tip1);
        ((co) this.Y).f81103d.setText(R.string.dashboard_unable_find_main_deco_tip2);
        if (this.V1.h1()) {
            tPTextViewDrawable = ((co) this.Y).f81104e;
            i10 = R.string.dashboard_unable_find_main_deco_tip3_reset_network;
        } else {
            tPTextViewDrawable = ((co) this.Y).f81104e;
            i10 = R.string.dashboard_unable_find_main_deco_tip3_replace_gateway;
        }
        tPTextViewDrawable.setText(i10);
        ((co) this.Y).f81105f.setText(z3());
        ((co) this.Y).f81105f.setMovementMethod(d.H().I());
        ((co) this.Y).f81106g.setVisibility(8);
        g.g(((co) this.Y).f81108i).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        dismiss();
        a aVar = this.f74974b2;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        dismiss();
        a aVar = this.f74974b2;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(ActivityResult activityResult) {
        Intent intent = new Intent(getContext(), MainActivity.class);
        if (activityResult.b() != null) {
            intent.putExtra("is_set_gateway", activityResult.b().getBooleanExtra("is_set_gateway", false));
            intent.putExtra("new_gateway_id", activityResult.b().getStringExtra("new_gateway_id"));
        }
        intent.addFlags(67108864);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        dismiss();
        a aVar = this.f74974b2;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(androidx.activity.result.g gVar, View view) {
        gVar.b(new Intent(getContext(), DeviceSetGatewayActivity.class));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f74975i2 == null) {
            this.f74975i2 = new c();
        }
        if (!this.f74975i2.b(sb.d.b("com/tplink/tpm5/component/network/scaffold/view/tips/GatewayDisconnectTipSheet", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    @Nullable
    private SpannableString z3() {
        if (getContext() == null) {
            return null;
        }
        return (!this.V1.r1() || !this.V1.v1()) ? d.H().p(requireContext(), R.string.dashboard_unable_find_main_deco_tip4_manager, getString(R.string.network_unreachable_delete), true, nk.b.t(this), nk.b.w(this), new l(this)) : A3();
    }

    public void J3(a aVar) {
        this.f74974b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        B3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (d1) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(d1.class);
        C3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public co G2(@NonNull View view, @Nullable Bundle bundle) {
        return co.a(view);
    }
}

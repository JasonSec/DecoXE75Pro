package com.tplink.tpm5.component.quicksetup.view.tss.step.network;

import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshWifiSettingFragment;
import gk.rb;
import gk.ss;
import sb.c;
import sb.d;

public class MeshTssWifiSettingFragment extends MeshWifiSettingFragment {

    /* renamed from: x  reason: collision with root package name */
    private c f78497x;

    private void G3(ss ssVar, TPModalBottomSheet tPModalBottomSheet) {
        String str;
        String str2;
        if (this.f77875o.R0().f() == null || this.f77875o.R0().f().getWireless() == null || this.f77875o.R0().f().getWireless().getBand24() == null) {
            str2 = "";
            str = str2;
        } else {
            str2 = this.f77875o.R0().f().getWireless().getBand24().getSsid();
            ssVar.f85349f.setContentText(str2);
            str = this.f77875o.R0().f().getWireless().getBand24().getPassword();
            ssVar.f85348e.setContentText(str);
            H3(ssVar.f85348e, str);
        }
        ssVar.f85345b.setOnClickListener(new b(this, str, str2, tPModalBottomSheet));
    }

    private void H3(@NonNull TPTwoLineItemView tPTwoLineItemView, String str) {
        tPTwoLineItemView.setOnClickListener(new c(this, str, tPTwoLineItemView));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(String str, String str2, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f78497x == null) {
            this.f78497x = new c();
        }
        if (!this.f78497x.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/network/MeshTssWifiSettingFragment", "lambda$bindModalSheetView$2", new Object[]{view}))) {
            ((rb) this.f21616j).f84997x.setText(str);
            ((rb) this.f21616j).f84998y.setText(str2);
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J3() {
        return getString(R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K3(TPTwoLineItemView tPTwoLineItemView) {
        return g.s((String) tPTwoLineItemView.getTitle().getText(), getString(R.string.wireless_hidden_network_new));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L3() {
        return getString(R.string.wireless_network_password_hide_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N3() {
        return getString(R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O3(TPTwoLineItemView tPTwoLineItemView) {
        return g.s((String) tPTwoLineItemView.getTitle().getText(), getString(R.string.wireless_hidden_network_new));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(String str, TPTwoLineItemView tPTwoLineItemView, View view) {
        TextView textView;
        TransformationMethod transformationMethod;
        if (this.f78497x == null) {
            this.f78497x = new c();
        }
        if (!this.f78497x.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/network/MeshTssWifiSettingFragment", "lambda$handlePasswordView$9", new Object[]{view}))) {
            if (str.contentEquals(tPTwoLineItemView.getContent().getText())) {
                tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
                g.g(tPTwoLineItemView).h(new f(this)).r(new g(this, tPTwoLineItemView));
                textView = tPTwoLineItemView.getContent();
                transformationMethod = PasswordTransformationMethod.getInstance();
            } else {
                tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility);
                g.g(tPTwoLineItemView).h(new h(this)).r(new i(tPTwoLineItemView));
                textView = tPTwoLineItemView.getContent();
                transformationMethod = HideReturnsTransformationMethod.getInstance();
            }
            textView.setTransformationMethod(transformationMethod);
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            g.g(tPTwoLineItemView).h(new j(this)).r(new k(this, tPTwoLineItemView));
            tPTwoLineItemView.getContent().setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(TPModalBottomSheet tPModalBottomSheet, View view) {
        ss a10 = ss.a(view);
        G3(a10, tPModalBottomSheet);
        tPModalBottomSheet.C0(a10.f85346c);
    }

    @NonNull
    public static MeshTssWifiSettingFragment R3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssWifiSettingFragment meshTssWifiSettingFragment = new MeshTssWifiSettingFragment();
        meshTssWifiSettingFragment.setArguments(bundle);
        return meshTssWifiSettingFragment;
    }

    private void S3() {
        new TPModalBottomSheet.Builder().A(R.drawable.svg_wireless_wifi).m(R.drawable.mp_svg_cross_circle_surface).u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).f(R.layout.sheet_sync_config_from_iot_device).g(new d(this)).L(getChildFragmentManager(), "SyncFromIoTDevice");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0007, code lost:
        r0 = r4.f77875o.R0().f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean T3() {
        /*
            r4 = this;
            int r0 = r4.f77767r
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0007
            return r1
        L_0x0007:
            com.tplink.tpm5.component.quicksetup.viewmodel.common.t0 r0 = r4.f77875o
            androidx.lifecycle.LiveData r0 = r0.R0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsTssSyncResult r0 = (com.tplink.tpm5.component.quicksetup.repository.bo.result.QsTssSyncResult) r0
            if (r0 == 0) goto L_0x004b
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessInfoBean r3 = r0.getWireless()
            if (r3 == 0) goto L_0x004b
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessInfoBean r3 = r0.getWireless()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r3 = r3.getBand24()
            if (r3 != 0) goto L_0x0026
            goto L_0x004b
        L_0x0026:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessInfoBean r3 = r0.getWireless()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r3 = r3.getBand24()
            java.lang.String r3 = r3.getSsid()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x004b
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessInfoBean r0 = r0.getWireless()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessBandBean r0 = r0.getBand24()
            java.lang.String r0 = r0.getPassword()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x004b
            r1 = r2
        L_0x004b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.tss.step.network.MeshTssWifiSettingFragment.T3():boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.f78497x == null) {
            this.f78497x = new c();
        }
        if (!this.f78497x.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/network/MeshTssWifiSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            S3();
        }
    }

    /* access modifiers changed from: protected */
    public void D2() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshTssAutoUpdateFragment.U1(this.f77876p), MeshTssAutoUpdateFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public void H2() {
        super.H2();
        ((rb) this.f21616j).A.setVisibility(T3() ? 0 : 8);
    }

    /* access modifiers changed from: protected */
    public void J2() {
        super.J2();
        ((rb) this.f21616j).A.setVisibility(T3() ? 0 : 8);
    }

    /* access modifiers changed from: protected */
    public void L2() {
        super.L2();
        ((rb) this.f21616j).A.setVisibility(T3() ? 0 : 8);
    }

    /* access modifiers changed from: protected */
    public void u1() {
        if (T3()) {
            super.u1();
            ((rb) this.f21616j).A.setVisibility(0);
            ((rb) this.f21616j).A.setOnClickListener(new e(this));
            S3();
            return;
        }
        ((rb) this.f21616j).A.setVisibility(8);
        super.u1();
    }
}

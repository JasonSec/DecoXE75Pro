package com.tplink.tpm5.component.quicksetup.view.ap.entrance.vn;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.quicksetup.viewmodel.f;
import com.tplink.tpm5.util.spannable.d;
import gk.yr;
import nk.b;
import sb.c;

public class MeshQRCodeGuideFragment extends BaseMvvmModalSheet<yr> {

    /* renamed from: v2  reason: collision with root package name */
    public static final int f76603v2 = 0;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f76604w2 = 1;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f76605x2 = 2;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f76606y2 = 3;
    private g<String> V1;

    /* renamed from: b2  reason: collision with root package name */
    private f f76607b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f76608i2;

    private CharSequence B3() {
        return d.H().p(requireContext(), R.string.onboarding_have_changed_wifi_format, getString(R.string.ocr_guide_set_up_manually), true, b.s(requireContext()), b.v(requireContext()), new e(this));
    }

    /* access modifiers changed from: private */
    public void C3() {
        this.f76607b2.w(true);
        dismiss();
    }

    private void D3() {
        this.f76607b2.z(1);
    }

    private boolean E3() {
        return getContext() != null && ContextCompat.checkSelfPermission(getContext(), "android.permission.CAMERA") == 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(TPModalBottomSheet tPModalBottomSheet) {
        this.f76607b2.z(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        O3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getActivity().getPackageName())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(DialogInterface dialogInterface, int i10) {
        this.f76607b2.z(2);
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            p.t().k0();
            D3();
        } else {
            N3();
        }
        this.f76607b2.setCameraPermissionApply();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f76608i2 == null) {
            this.f76608i2 = new c();
        }
        if (!this.f76608i2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/vn/MeshQRCodeGuideFragment", "lambda$subscribeViewModel$2", new Object[]{view}))) {
            if (E3()) {
                D3();
            } else {
                this.V1.b("android.permission.CAMERA");
            }
            p.t().a1(a.C0470a.H2, (String) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.f76608i2 == null) {
            this.f76608i2 = new c();
        }
        if (!this.f76608i2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/vn/MeshQRCodeGuideFragment", "lambda$subscribeViewModel$3", new Object[]{view}))) {
            this.f76607b2.z(3);
            dismiss();
        }
    }

    @NonNull
    public static MeshQRCodeGuideFragment M3() {
        return new MeshQRCodeGuideFragment();
    }

    private void N3() {
        if (getActivity() != null) {
            new x2.b(getActivity()).m(R.string.ocr_guide_camera_permission).B(R.string.common_go_to_settings, new b(this)).r(R.string.ocr_set_up_manually, new c(this)).O();
        }
    }

    private void O3() {
        MeshWifiConnectFragment B3 = MeshWifiConnectFragment.B3();
        B3.C3(new d(this));
        B3.show(getChildFragmentManager(), MeshWifiConnectFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public yr G2(@NonNull View view, @Nullable Bundle bundle) {
        return yr.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        setCancelable(false);
        a2(false);
        q2(Integer.valueOf(R.string.talkback_back));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        Y1(TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN);
        S1(Integer.valueOf(R.layout.sheet_qr_code_guide));
        b2(new a(this));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        this.f76607b2.z(0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f76607b2 = (f) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(f.class);
        this.V1 = registerForActivityResult(new b.m(), new f(this));
        ((yr) this.Y).f86753e.setText(B3());
        ((yr) this.Y).f86753e.setMovementMethod(d.H().I());
        ((yr) this.Y).f86754f.setOnClickListener(new g(this));
        ((yr) this.Y).f86751c.setOnClickListener(new h(this));
    }
}

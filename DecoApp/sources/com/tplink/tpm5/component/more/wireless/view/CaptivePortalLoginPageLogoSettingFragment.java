package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.design.media.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import gk.vm;
import java.io.IOException;
import nk.b;
import sb.c;
import sb.d;
import td.a;

public class CaptivePortalLoginPageLogoSettingFragment extends TPModalBottomSheet {

    /* renamed from: i1  reason: collision with root package name */
    public static final String f71094i1 = "logo_zoom";
    private vm X;
    private a0 Y;
    private g<Intent> Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f71095b1;

    /* access modifiers changed from: private */
    public void M2(Uri uri) {
        if (uri != null) {
            try {
                ParcelFileDescriptor openFileDescriptor = requireContext().getContentResolver().openFileDescriptor(uri, "r");
                long statSize = openFileDescriptor.getStatSize();
                openFileDescriptor.close();
                if (statSize > 10485760) {
                    b.D(getString(R.string.captive_portal_scale_size_limit, getString(R.string.homecare_report_mb_num, String.valueOf(10))), this.X.getRoot());
                    return;
                }
                Intent intent = new Intent(requireContext(), CaptivePortalPictureZoomActivity.class);
                intent.putExtra(CaptivePortalPictureZoomActivity.f71107b2, uri.toString());
                intent.putExtra(CaptivePortalPictureZoomActivity.f71108i2, f71094i1);
                this.Z.b(intent);
            } catch (IOException e10) {
                a.g("captive portal open logo image size error:", e10.getMessage());
                b.D(getString(R.string.captive_portal_scale_size_limit, getString(R.string.homecare_report_mb_num, String.valueOf(10))), this.X.getRoot());
            }
        }
    }

    private void N2(String str, String str2) {
        h2(Boolean.FALSE);
        this.Y.e0(str, str2);
        dismiss();
    }

    private void O2() {
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(16843499, typedValue, true);
        int complexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        View inflate = View.inflate(requireContext(), R.layout.sheet_captive_portal_logo_setting, (ViewGroup) null);
        inflate.measure(0, 0);
        int measuredHeight = inflate.getMeasuredHeight() + complexToDimensionPixelSize;
        C2(Integer.valueOf(R.string.common_logo));
        W1(Integer.valueOf(measuredHeight));
        U1(Boolean.FALSE);
        Z1(2132017976);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.common_close));
        V1(new y1(this));
        S1(Integer.valueOf(R.layout.sheet_captive_portal_logo_setting));
    }

    private void P2() {
        if (W0() != null) {
            W0().getTitleView().setClickable(false);
        }
        this.Z = registerForActivityResult(new b.n(), new t1(this));
        this.X.f86003c.setOnClickListener(new u1(this));
        this.X.f86004d.setOnClickListener(new v1(this));
        this.Y.g0(new n(a0.f71687z, Integer.MAX_VALUE));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null && b10.getExtras() != null) {
            ij.a aVar = (ij.a) b10.getExtras().getBinder(CaptivePortalPictureZoomActivity.V1);
            N2(aVar.a(), aVar.b());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f71095b1 == null) {
            this.f71095b1 = new c();
        }
        if (!this.f71095b1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageLogoSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            this.Y.b0();
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f71095b1 == null) {
            this.f71095b1 = new c();
        }
        if (!this.f71095b1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalLoginPageLogoSettingFragment", "lambda$initView$3", new Object[]{view}))) {
            U2();
        }
    }

    private void U2() {
        new c.a(requireActivity()).f(new w1(this)).a();
    }

    /* access modifiers changed from: private */
    public void V2(CaptivePortalBean.LoginPageBean loginPageBean) {
        this.X.f86004d.setVisibility((loginPageBean == null || loginPageBean.getLogo() == null || !loginPageBean.getLogo().isSupported()) ? 8 : 0);
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.X = vm.a(view);
        a0 a0Var = (a0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(a0.class);
        this.Y = a0Var;
        a0Var.s().j(getViewLifecycleOwner(), new x1(this));
        P2();
    }

    public void onCreate(@Nullable Bundle bundle) {
        O2();
        super.onCreate(bundle);
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        this.Z.d();
        a0 a0Var = this.Y;
        if (a0Var != null) {
            a0Var.g0(new n(a0.f71687z, Integer.MIN_VALUE));
        }
        super.onDismiss(dialogInterface);
    }
}

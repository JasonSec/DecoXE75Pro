package com.tplink.apps.feature.security.homeshield.view;

import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.apps.feature.security.homeshield.bean.analysis.FSecurePrivacyPolicyAnalysisBean;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusScanScaffoldViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import o8.v;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class FSecurePrivacyPolicyFragment extends t4<v> {
    private String O2 = "";
    private AntivirusScanScaffoldViewModel V2;

    /* renamed from: w3  reason: collision with root package name */
    private c f39308w3;

    /* renamed from: x2  reason: collision with root package name */
    private a f39309x2;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f39310y2;

    public interface a {
        void a(boolean z10);
    }

    private SpannableString A3() {
        return com.tplink.apps.extensions.spannable.a.H().r(requireContext(), c.f.f_secure_pp_tip, getString(c.k.about_item_title_privacy), true, M2(16842907), M2(b.c.textColorLinkVariant), new i4(this));
    }

    private void B3() {
        this.O2 = requireArguments().getString("f_secure_data_analysis");
    }

    private void C3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("toolbar_title", str);
        bundle.putString("url", this.V2.L());
        c3("tplink://modular.platform/feature/common/web", bundle);
    }

    private void D3() {
        ((v) this.Y).f49450e.setText(A3());
        ((v) this.Y).f49450e.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        ((v) this.Y).f49450e.setOnUserCheckedChangeListener(new j4(this));
        ((v) this.Y).f49449d.setEnabled(false);
        ((v) this.Y).f49447b.setOnClickListener(new k4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        C3(getString(c.k.about_item_title_privacy));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(CompoundButton compoundButton, boolean z10, boolean z11) {
        ((v) this.Y).f49447b.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f39308w3 == null) {
            this.f39308w3 = new sb.c();
        }
        if (!this.f39308w3.b(d.b("com/tplink/apps/feature/security/homeshield/view/FSecurePrivacyPolicyFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f39310y2 = true;
            dismiss();
        }
    }

    public static FSecurePrivacyPolicyFragment H3(boolean z10, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("f_secure_auto_close", z10);
        bundle.putString("f_secure_data_analysis", str);
        FSecurePrivacyPolicyFragment fSecurePrivacyPolicyFragment = new FSecurePrivacyPolicyFragment();
        fSecurePrivacyPolicyFragment.setArguments(bundle);
        return fSecurePrivacyPolicyFragment;
    }

    public void I3(a aVar) {
        this.f39309x2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Z1(Integer.valueOf(c.l.ThemeOverlay_TPDesign_BottomSheetDialog_CardDialog_Secondary));
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        u2(Integer.valueOf(c.b.svg_document_secondary));
        r2(Boolean.FALSE);
        g2(Integer.valueOf(c.k.common_close));
        C2(Integer.valueOf(c.f.f_secure_pp_update_title));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        S1(Integer.valueOf(c.d.sheet_secure_pp_update));
        R1(false);
        setCancelable(false);
        a2(false);
    }

    public void dismiss() {
        AntivirusScanScaffoldViewModel antivirusScanScaffoldViewModel = this.V2;
        boolean z10 = this.f39310y2;
        boolean z11 = false;
        if (getArguments() != null && getArguments().getBoolean("f_secure_auto_close", false)) {
            z11 = true;
        }
        antivirusScanScaffoldViewModel.A0(z10, z11);
        a aVar = this.f39309x2;
        if (aVar != null) {
            aVar.a(this.f39310y2);
        }
        super.dismiss();
        String str = this.O2;
        if (str != null && !str.isEmpty()) {
            g3(AntivirusAnalysis.CATEGORY_F_SECURE_PP, this.O2, new FSecurePrivacyPolicyAnalysisBean(this.f39310y2).toString());
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V2 = (AntivirusScanScaffoldViewModel) new w0(getParentFragment() == null ? requireActivity() : requireParentFragment()).a(AntivirusScanScaffoldViewModel.class);
        B3();
        D3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public v G2(@NonNull View view, @Nullable Bundle bundle) {
        return v.a(view);
    }
}

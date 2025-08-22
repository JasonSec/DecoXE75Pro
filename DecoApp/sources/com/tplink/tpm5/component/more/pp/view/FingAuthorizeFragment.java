package com.tplink.tpm5.component.more.pp.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.TPSpannableStringBuilder;
import com.tplink.tpm5.util.spannable.d;
import gk.uo;
import nk.b;
import sb.c;
import xh.g;

public class FingAuthorizeFragment extends BaseMvvmModalSheet<uo> {

    /* renamed from: x2  reason: collision with root package name */
    private static final String f64379x2 = "pag/mesh/fing_authorize.pag";
    private g V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f64380b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f64381i2 = false;

    /* renamed from: v2  reason: collision with root package name */
    private String f64382v2 = null;

    /* renamed from: w2  reason: collision with root package name */
    private c f64383w2;

    public interface a {
        void a();
    }

    private void A3() {
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(R.string.third_party_authorization_fing_authorize_title));
        u2(Integer.valueOf(R.drawable.svg_fing_authorize_update));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.talkback_close));
        r2(Boolean.FALSE);
        V1(new k(this));
        S1(Integer.valueOf(R.layout.sheet_fing_authorize_pp_update));
    }

    private void B3() {
        ((uo) this.Y).f85764d.setComposition(ExtensionsKt.R(requireContext(), f64379x2));
        ((uo) this.Y).f85764d.setRepeatCount(0);
        ((uo) this.Y).f85764d.play();
    }

    private void C3() {
        ((uo) this.Y).f85762b.setOnClickListener(new i(this));
        ((uo) this.Y).f85767g.setOnClickListener(new j(this));
        TPSpannableStringBuilder tPSpannableStringBuilder = new TPSpannableStringBuilder(getString(R.string.third_party_authorization_fing_authorize_content));
        tPSpannableStringBuilder.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(x3());
        ((uo) this.Y).f85765e.setText(tPSpannableStringBuilder);
        ((uo) this.Y).f85765e.setMovementMethod(d.H().I());
        B3();
        this.V1.t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        y3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(TPModalBottomSheet tPModalBottomSheet) {
        z3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f64383w2 == null) {
            this.f64383w2 = new c();
        }
        if (!this.f64383w2.b(sb.d.b("com/tplink/tpm5/component/more/pp/view/FingAuthorizeFragment", "lambda$initView$1", new Object[]{view}))) {
            z3(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f64383w2 == null) {
            this.f64383w2 = new c();
        }
        if (!this.f64383w2.b(sb.d.b("com/tplink/tpm5/component/more/pp/view/FingAuthorizeFragment", "lambda$initView$2", new Object[]{view}))) {
            z3(false);
        }
    }

    public static FingAuthorizeFragment H3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("uploadAction", str);
        FingAuthorizeFragment fingAuthorizeFragment = new FingAuthorizeFragment();
        fingAuthorizeFragment.setArguments(bundle);
        return fingAuthorizeFragment;
    }

    private void J3() {
        this.V1 = (g) new w0((a1) this, (w0.b) new i((Fragment) this)).a(g.class);
        if (getArguments() != null) {
            this.f64382v2 = getArguments().getString("uploadAction", (String) null);
        }
    }

    private SpannableString x3() {
        return d.H().p(requireContext(), R.string.third_party_authorization_fing_pp_link, getString(R.string.about_item_title_privacy), true, b.t(this), b.w(this), new h(this));
    }

    private void y3() {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.about_item_title_privacy));
        intent.putExtra("url", com.tplink.tpm5.b.B);
        startActivity(intent);
    }

    private void z3(boolean z10) {
        if (z10) {
            this.V1.i(true);
        }
        this.f64381i2 = z10;
        dismiss();
    }

    public void I3(a aVar) {
        this.f64380b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        A3();
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f64380b2;
        if (aVar != null) {
            aVar.a();
        }
        if (this.f64382v2 != null) {
            p.t().z0(this.f64381i2, this.f64382v2);
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        J3();
        C3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public uo G2(@NonNull View view, @Nullable Bundle bundle) {
        return uo.a(view);
    }
}

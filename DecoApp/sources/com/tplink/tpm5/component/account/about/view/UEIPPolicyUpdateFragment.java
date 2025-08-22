package com.tplink.tpm5.component.account.about.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.about.viewmodel.l;
import com.tplink.tpm5.util.spannable.d;
import gk.ct;
import java.util.Objects;
import nk.b;
import sb.c;

public class UEIPPolicyUpdateFragment extends BaseMvvmModalSheet<ct> {
    private l V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f58214b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f58215i2;

    public interface a {
        void onDismiss();
    }

    private SpannableString E3() {
        return d.H().w(requireContext(), R.string.login_agree_app_tip, getString(R.string.about_item_title_terms), getString(R.string.about_item_title_privacy), true, b.t(this), b.w(this), new z(this), new b0(this));
    }

    private SpannableString F3() {
        return d.H().w(requireContext(), R.string.user_statistics_ueip_policy_update_content3, getString(R.string.about_item_title_privacy), getString(R.string.about_item_title_terms), true, b.t(this), b.w(this), new d0(this), new e0(this));
    }

    private SpannableString G3() {
        return d.H().o(requireContext(), R.string.user_statistics_ueip_policy_update_content4, getString(R.string.user_experience_policy), "sans-serif-medium", true, b.t(this), b.w(this), new c0(this));
    }

    private SpannableString H3() {
        return d.H().p(requireContext(), R.string.login_agree_user_experience_tip, getString(R.string.user_experience_title), true, b.t(this), b.w(this), new a0(this));
    }

    private void I3(String str, String str2) {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("toolbar_title", str);
        intent.putExtra("url", str2);
        startActivity(intent);
    }

    private void J3() {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.user_experience_title));
        intent.putExtra("url", com.tplink.tpm5.b.X);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        I3(getString(R.string.about_item_title_terms), com.tplink.tpm5.b.V);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        I3(getString(R.string.about_item_title_privacy), com.tplink.tpm5.b.P);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        I3(getString(R.string.about_item_title_privacy), com.tplink.tpm5.b.P);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        I3(getString(R.string.about_item_title_terms), com.tplink.tpm5.b.V);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        J3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        J3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.f58215i2 == null) {
            this.f58215i2 = new c();
        }
        if (!this.f58215i2.b(sb.d.b("com/tplink/tpm5/component/account/about/view/UEIPPolicyUpdateFragment", "lambda$updateView$0", new Object[]{view}))) {
            ((ct) this.Y).f81125b.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view) {
        if (this.f58215i2 == null) {
            this.f58215i2 = new c();
        }
        if (!this.f58215i2.b(sb.d.b("com/tplink/tpm5/component/account/about/view/UEIPPolicyUpdateFragment", "lambda$updateView$1", new Object[]{view}))) {
            ((ct) this.Y).f81135l.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(CompoundButton compoundButton, boolean z10) {
        ((ct) this.Y).f81129f.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(Integer num, View view) {
        if (this.f58215i2 == null) {
            this.f58215i2 = new c();
        }
        if (!this.f58215i2.b(sb.d.b("com/tplink/tpm5/component/account/about/view/UEIPPolicyUpdateFragment", "lambda$updateView$3", new Object[]{view}))) {
            if (Objects.equals(num, 3)) {
                this.V1.e(true, ((ct) this.Y).f81135l.isChecked());
            }
            this.V1.o(num.intValue());
            dismiss();
        }
    }

    private void V3() {
        l lVar = (l) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((Fragment) this)).a(l.class);
        this.V1 = lVar;
        lVar.k();
        this.V1.h().j(getViewLifecycleOwner(), new j0(this));
    }

    /* access modifiers changed from: private */
    public void W3(Integer num) {
        TextView textView;
        if (num != null && num.intValue() != -1) {
            int intValue = num.intValue();
            if (intValue != 0) {
                if (intValue == 1) {
                    ((ct) this.Y).f81134k.setText(R.string.user_statistics_ueip_policy_update_subtitle3);
                    ((ct) this.Y).f81131h.setText(F3());
                    ((ct) this.Y).f81131h.setMovementMethod(d.H().I());
                    ((ct) this.Y).f81131h.setVisibility(0);
                } else if (intValue != 2) {
                    if (intValue == 3) {
                        ((ct) this.Y).f81134k.setText(R.string.user_statistics_ueip_policy_update_subtitle3);
                        ((ct) this.Y).f81131h.setText(getString(R.string.user_statistics_ueip_policy_update_content3, getString(R.string.about_item_title_privacy), getString(R.string.about_item_title_terms)));
                        ((ct) this.Y).f81131h.setVisibility(0);
                        ((ct) this.Y).f81132i.setText(getString(R.string.user_statistics_ueip_policy_update_content4, getString(R.string.user_experience_policy)));
                        ((ct) this.Y).f81132i.setVisibility(0);
                        ((ct) this.Y).f81130g.setVisibility(0);
                        ((ct) this.Y).f81127d.setText(E3());
                        ((ct) this.Y).f81127d.setMovementMethod(d.H().I());
                        ((ct) this.Y).f81127d.setOnTouchListener(new d.u(new f0(this)));
                        ((ct) this.Y).f81136m.setText(H3());
                        ((ct) this.Y).f81136m.setMovementMethod(d.H().I());
                        ((ct) this.Y).f81136m.setOnTouchListener(new d.u(new g0(this)));
                        ((ct) this.Y).f81125b.setOnCheckedChangeListener(new h0(this));
                        ((ct) this.Y).f81129f.setEnabled(false);
                    }
                    ((ct) this.Y).f81129f.setOnClickListener(new i0(this, num));
                } else {
                    ((ct) this.Y).f81134k.setText(R.string.user_statistics_ueip_policy_update_subtitle1);
                }
                ((ct) this.Y).f81132i.setText(G3());
                ((ct) this.Y).f81132i.setMovementMethod(d.H().I());
                ((ct) this.Y).f81132i.setVisibility(0);
                ((ct) this.Y).f81133j.setText(Html.fromHtml(getString(R.string.user_statistics_ueip_policy_update_content2)));
                textView = ((ct) this.Y).f81133j;
            } else {
                ((ct) this.Y).f81134k.setText(R.string.user_statistics_ueip_policy_update_subtitle2);
                ((ct) this.Y).f81131h.setText(F3());
                ((ct) this.Y).f81131h.setMovementMethod(d.H().I());
                textView = ((ct) this.Y).f81131h;
            }
            textView.setVisibility(0);
            ((ct) this.Y).f81129f.setOnClickListener(new i0(this, num));
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public ct G2(@NonNull View view, @Nullable Bundle bundle) {
        return ct.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(R.string.user_statistics_ueip_policy_update_title));
        u2(Integer.valueOf(R.drawable.svg_policy_update));
        r2(Boolean.FALSE);
        setCancelable(false);
        R1(false);
        a2(false);
        S1(Integer.valueOf(R.layout.sheet_ueip_device_ga_update));
    }

    public void U3(a aVar) {
        this.f58214b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        return true;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f58214b2;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        V3();
    }
}

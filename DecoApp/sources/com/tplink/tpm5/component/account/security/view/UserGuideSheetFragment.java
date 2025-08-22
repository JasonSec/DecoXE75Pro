package com.tplink.tpm5.component.account.security.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.q3;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.as;
import sb.c;
import sb.d;

public class UserGuideSheetFragment extends BaseMvvmModalSheet<as> {

    /* renamed from: i2  reason: collision with root package name */
    private static final String f58819i2 = "IS_DEFAULT_METHOD";
    private boolean V1 = true;

    /* renamed from: b2  reason: collision with root package name */
    private c f58820b2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f58820b2 == null) {
            this.f58820b2 = new c();
        }
        if (!this.f58820b2.b(d.b("com/tplink/tpm5/component/account/security/view/UserGuideSheetFragment", "lambda$initView$2", new Object[]{view}))) {
            dismiss();
        }
    }

    @NonNull
    public static UserGuideSheetFragment B3(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f58819i2, z10);
        UserGuideSheetFragment userGuideSheetFragment = new UserGuideSheetFragment();
        userGuideSheetFragment.setArguments(bundle);
        return userGuideSheetFragment;
    }

    private void w3() {
        g.g(((as) this.Y).f80596e).t();
        g.x(W0(), ((as) this.Y).f80596e);
    }

    private void x3() {
        View.OnClickListener onClickListener;
        Button button;
        if (this.V1) {
            ((as) this.Y).f80596e.setText(R.string.mfa_default_method_via);
            ((as) this.Y).f80595d.setImageResource(R.mipmap.ill_receive_code_deco);
            ((as) this.Y).f80593b.setText(R.string.mfa_code_default_description);
            if (q3.p(requireContext()).a()) {
                ((as) this.Y).f80594c.setText(R.string.common_got_it_normal);
                button = ((as) this.Y).f80594c;
                onClickListener = new s1(this);
            } else {
                ((as) this.Y).f80594c.setText(R.string.mfa_allow_notification);
                button = ((as) this.Y).f80594c;
                onClickListener = new t1(this);
            }
        } else {
            ((as) this.Y).f80596e.setText(R.string.mfa_alternative_method_via);
            ((as) this.Y).f80595d.setImageResource(R.drawable.svg_receive_code_email);
            ((as) this.Y).f80593b.setText(R.string.mfa_code_alternative_description);
            ((as) this.Y).f80594c.setText(R.string.common_got_it_normal);
            button = ((as) this.Y).f80594c;
            onClickListener = new u1(this);
        }
        button.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f58820b2 == null) {
            this.f58820b2 = new c();
        }
        if (!this.f58820b2.b(d.b("com/tplink/tpm5/component/account/security/view/UserGuideSheetFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f58820b2 == null) {
            this.f58820b2 = new c();
        }
        if (!this.f58820b2.b(d.b("com/tplink/tpm5/component/account/security/view/UserGuideSheetFragment", "lambda$initView$1", new Object[]{view}))) {
            Intent intent = new Intent();
            if (Build.VERSION.SDK_INT >= 26) {
                intent.addFlags(268435456);
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", requireContext().getPackageName(), (String) null));
            } else {
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("app_package", requireContext().getPackageName());
                intent.putExtra("app_uid", requireContext().getApplicationInfo().uid);
            }
            startActivity(intent);
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Z1(2132017965);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_ad_svg_help_highlight_clickable));
        z2(true);
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_receive_code));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.V1 = getArguments().getBoolean(f58819i2, true);
        }
        x3();
        w3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public as G2(@NonNull View view, @Nullable Bundle bundle) {
        return as.a(view);
    }
}

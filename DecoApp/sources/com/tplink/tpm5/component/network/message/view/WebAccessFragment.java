package com.tplink.tpm5.component.network.message.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.zt;
import nk.b;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class WebAccessFragment extends BaseMvvmModalSheet<zt> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f74169v2 = "owner_name";

    /* renamed from: w2  reason: collision with root package name */
    private static final String f74170w2 = "website";
    private zt V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f74171b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f74172i2;

    public interface a {
        void a(String str);

        void b(String str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(String str, View view) {
        a aVar;
        if (this.f74172i2 == null) {
            this.f74172i2 = new c();
        }
        if (!this.f74172i2.b(d.b("com/tplink/tpm5/component/network/message/view/WebAccessFragment", "lambda$initView$2", new Object[]{view})) && (aVar = this.f74171b2) != null) {
            aVar.a(str);
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f74172i2 == null) {
            this.f74172i2 = new c();
        }
        if (!this.f74172i2.b(d.b("com/tplink/tpm5/component/network/message/view/WebAccessFragment", "lambda$initView$3", new Object[]{view}))) {
            dismiss();
        }
    }

    @NonNull
    public static WebAccessFragment C3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("owner_name", str);
        bundle.putString("website", str2);
        WebAccessFragment webAccessFragment = new WebAccessFragment();
        webAccessFragment.setArguments(bundle);
        return webAccessFragment;
    }

    private void D3(Context context, @NonNull String str) {
        if (!str.startsWith("https://") && !str.startsWith("http://")) {
            str = "https://" + str;
        }
        com.tplink.libtputility.platform.a.p(context, str);
    }

    private void x3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("owner_name");
            String string2 = arguments.getString("website") == null ? "" : arguments.getString("website");
            this.V1.f86980f.setText(getString(R.string.home_care_request_website_content, string));
            this.V1.f86979e.setText(com.tplink.tpm5.util.spannable.d.H().q(requireContext(), string2, 0, string2.length(), true, b.t(this), b.w(this), new g0(this, string2)));
            this.V1.f86979e.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
            this.V1.f86976b.setOnClickListener(new h0(this, string2));
            this.V1.f86978d.setOnClickListener(new i0(this, string));
            this.V1.f86977c.setOnClickListener(new j0(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(String str, View view) {
        D3(requireContext(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(String str, View view) {
        a aVar;
        if (this.f74172i2 == null) {
            this.f74172i2 = new c();
        }
        if (!this.f74172i2.b(d.b("com/tplink/tpm5/component/network/message/view/WebAccessFragment", "lambda$initView$1", new Object[]{view})) && (aVar = this.f74171b2) != null) {
            aVar.b(str);
            this.V1.f86978d.setVisibility(8);
            this.V1.f86976b.setVisibility(8);
            this.V1.f86977c.setVisibility(0);
        }
    }

    public void E3(a aVar) {
        this.f74171b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_parental_controls));
        r2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.m6_setting_setting_parent_control));
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_web_access));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        x3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w3 */
    public zt G2(@NotNull View view, @Nullable Bundle bundle) {
        zt a10 = zt.a(view);
        this.V1 = a10;
        return a10;
    }
}

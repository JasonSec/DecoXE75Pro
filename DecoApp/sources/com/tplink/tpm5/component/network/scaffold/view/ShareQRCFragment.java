package com.tplink.tpm5.component.network.scaffold.view;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.scaffold.viewmodel.u1;
import com.tplink.tpm5.d;
import f7.b;
import gk.jg;
import gk.ms;
import sb.c;
import sb.d;

public class ShareQRCFragment extends BaseMvvmModalSheet<ms> {
    private static final String O2 = "OWE";
    private static final String V2 = "WPA";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f74817w3 = "nopass";
    private u1 V1;

    /* renamed from: b2  reason: collision with root package name */
    private String f74818b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f74819i2;

    /* renamed from: v2  reason: collision with root package name */
    private String f74820v2;

    /* renamed from: w2  reason: collision with root package name */
    private String f74821w2;

    /* renamed from: x2  reason: collision with root package name */
    private Bitmap f74822x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f74823y2;

    private String A3(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) == '\\') {
                str2 = "\\\\";
            } else if (str.charAt(i10) == ';') {
                str2 = "\\;";
            } else {
                sb2.append(str.charAt(i10));
            }
            sb2.append(str2);
        }
        return sb2.toString();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String B3(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "WPA"
            if (r4 == 0) goto L_0x0055
            int r1 = r4.hashCode()
            r2 = 1
            switch(r1) {
                case -1020489334: goto L_0x003f;
                case 110461: goto L_0x0035;
                case 3387192: goto L_0x002b;
                case 3655818: goto L_0x0021;
                case 3655819: goto L_0x0017;
                case 381799463: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0049
        L_0x000d:
            java.lang.String r1 = "wpa2+wpa"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0049
            r4 = 3
            goto L_0x004a
        L_0x0017:
            java.lang.String r1 = "wpa3"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0049
            r4 = 4
            goto L_0x004a
        L_0x0021:
            java.lang.String r1 = "wpa2"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0049
            r4 = 2
            goto L_0x004a
        L_0x002b:
            java.lang.String r1 = "none"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0049
            r4 = r2
            goto L_0x004a
        L_0x0035:
            java.lang.String r1 = "owe"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0049
            r4 = 0
            goto L_0x004a
        L_0x003f:
            java.lang.String r1 = "wpa3+wpa2"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0049
            r4 = 5
            goto L_0x004a
        L_0x0049:
            r4 = -1
        L_0x004a:
            if (r4 == 0) goto L_0x0052
            if (r4 == r2) goto L_0x004f
            return r0
        L_0x004f:
            java.lang.String r4 = "nopass"
            return r4
        L_0x0052:
            java.lang.String r4 = "OWE"
            return r4
        L_0x0055:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scaffold.view.ShareQRCFragment.B3(java.lang.String):java.lang.String");
    }

    /* access modifiers changed from: private */
    public void C3(Uri uri) {
        if (uri != null) {
            J3(uri);
        }
    }

    private void D3() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_share_enable));
        z2(true);
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_share_qrc));
    }

    private void E3() {
        if (getArguments() != null) {
            this.f74818b2 = getArguments().getString(SmartBulb.KEY_SSID, (String) null);
            this.f74819i2 = getArguments().getString(CaptivePortalAnalysisBean.AuthenticationType.PASSWORD, (String) null);
            this.f74820v2 = getArguments().getString("shareTitle", (String) null);
            this.f74821w2 = getArguments().getString("encryptionMode", (String) null);
        }
        if (!TextUtils.isEmpty(this.f74818b2)) {
            ((ms) this.Y).f83801b.setText(this.f74818b2);
            ((ms) this.Y).f83807h.setText(getString(R.string.network_share_qr_tip, this.f74818b2));
        }
        z3();
        g.g(((ms) this.Y).f83804e).m(true);
        ((ms) this.Y).f83802c.setImageBitmap(this.f74822x2);
        ((ms) this.Y).f83802c.setContentDescription(getString(R.string.wireless_network_share_qrcode_label));
        ((ms) this.Y).f83805f.setOnClickListener(new k3(this));
        ((ms) this.Y).f83806g.setOnClickListener(new l3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f74823y2 == null) {
            this.f74823y2 = new c();
        }
        if (!this.f74823y2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/ShareQRCFragment", "lambda$initView$0", new Object[]{view}))) {
            I3();
            sk.c.k().u(a.b.f59267b1, a.C0470a.f59233v5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f74823y2 == null) {
            this.f74823y2 = new c();
        }
        if (!this.f74823y2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/ShareQRCFragment", "lambda$initView$1", new Object[]{view}))) {
            w3();
            sk.c.k().u(a.b.f59267b1, a.C0470a.f59226u5);
        }
    }

    @NonNull
    public static ShareQRCFragment H3(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartBulb.KEY_SSID, str);
        bundle.putString(CaptivePortalAnalysisBean.AuthenticationType.PASSWORD, str2);
        bundle.putString("shareTitle", str3);
        bundle.putString("encryptionMode", str4);
        ShareQRCFragment shareQRCFragment = new ShareQRCFragment();
        shareQRCFragment.setArguments(bundle);
        return shareQRCFragment;
    }

    private void I3() {
        String str;
        String e10 = this.V1.e();
        if (TextUtils.isEmpty(this.f74819i2)) {
            str = String.format(getString(R.string.wireless_share_content_no_password), new Object[]{e10, this.f74818b2});
        } else {
            str = String.format(getString(R.string.wireless_share_content), new Object[]{e10, this.f74818b2, this.f74819i2});
        }
        if (getActivity() != null) {
            com.tplink.libtputility.platform.a.w(requireActivity(), this.f74820v2, str);
        }
    }

    private void J3(Uri uri) {
        if (getContext() != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.putExtra("android.intent.extra.SUBJECT", "");
            intent.putExtra("android.intent.extra.TEXT", "");
            intent.setFlags(268435456);
            startActivity(Intent.createChooser(intent, (CharSequence) null));
        }
    }

    private void w3() {
        jg c10 = jg.c(getLayoutInflater());
        if (!TextUtils.isEmpty(this.f74818b2)) {
            c10.f82962c.setText(this.f74818b2);
            c10.f82966g.setText(getString(R.string.network_share_qr_tip, this.f74818b2));
        }
        if (this.f74822x2 == null) {
            z3();
        }
        c10.f82964e.setImageBitmap(this.f74822x2);
        y3(c10.f82963d, ((ms) this.Y).f83803d);
        this.V1.g(x3(c10.f82963d));
    }

    private Bitmap x3(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    private void y3(View view, View view2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private void z3() {
        String B3 = B3(this.f74821w2);
        this.f74822x2 = getContext() != null ? b.b("WIFI:S:" + A3(this.f74818b2) + ";T:" + B3 + ";P:" + A3(this.f74819i2) + ";", getResources().getDimensionPixelSize(d.g.quick_setup_success_device_width)) : null;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        D3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (u1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(u1.class);
        E3();
        this.V1.d().j(getViewLifecycleOwner(), new j3(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public ms G2(@NonNull View view, @Nullable Bundle bundle) {
        return ms.a(view);
    }
}

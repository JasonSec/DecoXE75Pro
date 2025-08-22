package com.tplink.tpm5.component.account.login.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import g7.b;
import gk.pp;
import of.o;

public class LoginCaptchaCheckFragment extends BaseMvvmModalSheet<pp> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f58577w2 = "checkCaptchaCodeInterface";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f58578x2 = "cloudUsername";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f58579y2 = "javascript:webAPI.getInterfaceStyle('%s')";
    private o V1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public e f58580b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f58581i2;

    /* renamed from: v2  reason: collision with root package name */
    private final g7.b f58582v2 = new g7.b((b.a) null);

    private class b {
        private b() {
        }

        @JavascriptInterface
        public void onCaptchaCodeChecked(String str) {
            if (Integer.parseInt(str) == 0) {
                LoginCaptchaCheckFragment.this.dismiss();
                LoginCaptchaCheckFragment.this.f58580b2.a();
            }
        }
    }

    public class c {
        public c() {
        }

        @JavascriptInterface
        public void notifyInfo(String str) {
            LoginCaptchaCheckFragment.this.J3();
        }
    }

    private class d extends WebChromeClient {
        private d() {
        }

        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            ((pp) LoginCaptchaCheckFragment.this.Y).f84508b.setProgress(Math.max(i10, 10));
            if (i10 == 100) {
                ((pp) LoginCaptchaCheckFragment.this.Y).f84508b.setVisibility(8);
                ((pp) LoginCaptchaCheckFragment.this.Y).f84509c.setVisibility(0);
            } else if (((pp) LoginCaptchaCheckFragment.this.Y).f84508b.getVisibility() != 0) {
                ((pp) LoginCaptchaCheckFragment.this.Y).f84508b.setVisibility(0);
                ((pp) LoginCaptchaCheckFragment.this.Y).f84509c.setVisibility(4);
            }
        }
    }

    public interface e {
        void a();
    }

    private int D3() {
        return getResources().getConfiguration().uiMode & 48;
    }

    private void E3() {
        U1(Boolean.FALSE);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_login_captcha_check));
    }

    @SuppressLint({"SetJavaScriptEnabled", "ClickableViewAccessibility"})
    private void F3() {
        if (getArguments() != null) {
            this.f58581i2 = this.V1.i(getArguments().getString(f58578x2), D3());
        }
        ((pp) this.Y).f84509c.setOnTouchListener(new h3(this));
        WebSettings settings = ((pp) this.Y).f84509c.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setMixedContentMode(2);
        ((pp) this.Y).f84509c.setWebViewClient(new WebViewClient());
        ((pp) this.Y).f84509c.setWebChromeClient(new d());
        ((pp) this.Y).f84509c.addJavascriptInterface(new b(), f58577w2);
        ((pp) this.Y).f84509c.loadUrl(this.f58581i2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean G3(View view, MotionEvent motionEvent) {
        ((pp) this.Y).f84509c.requestDisallowInterceptTouchEvent(true);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3() {
        ((pp) this.Y).f84509c.loadUrl(ok.a.a(D3()));
    }

    @NonNull
    public static LoginCaptchaCheckFragment I3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f58578x2, str);
        LoginCaptchaCheckFragment loginCaptchaCheckFragment = new LoginCaptchaCheckFragment();
        loginCaptchaCheckFragment.setArguments(bundle);
        return loginCaptchaCheckFragment;
    }

    /* access modifiers changed from: private */
    public void J3() {
        this.f58582v2.postDelayed(new i3(this), 100);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: C3 */
    public pp G2(@NonNull View view, @Nullable Bundle bundle) {
        return pp.a(view);
    }

    public void K3(e eVar) {
        this.f58580b2 = eVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        E3();
    }

    public void onDestroyView() {
        T t10 = this.Y;
        if (t10 != null) {
            ((pp) t10).f84509c.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
            ((pp) this.Y).f84509c.clearHistory();
            ((ViewGroup) ((pp) this.Y).f84509c.getParent()).removeView(((pp) this.Y).f84509c);
            ((pp) this.Y).f84509c.destroy();
        }
        this.f58582v2.removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (o) new w0(requireActivity()).a(o.class);
        F3();
    }
}

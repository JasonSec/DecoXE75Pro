package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.design.view.flow.template.g;
import com.tplink.apps.feature.smart.onboarding.c;
import sb.c;
import sb.d;
import y8.j0;

public class CommonWebViewFragment extends BaseMvvmFragment<j0> implements g {

    /* renamed from: l  reason: collision with root package name */
    public static final String f41302l = "EXTRA_EXTERNAL_URL";

    /* renamed from: m  reason: collision with root package name */
    public static final String f41303m = "https://www.tp-link.com/en/support/faq/2009/?app=deco";

    /* renamed from: n  reason: collision with root package name */
    public static final String f41304n = "https://www.tp-link.com/support/faq/3037/?app=deco";

    /* renamed from: j  reason: collision with root package name */
    private e f41305j;

    /* renamed from: k  reason: collision with root package name */
    private c f41306k;

    class a extends WebViewClient {
        a() {
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (CommonWebViewFragment.this.isVisible()) {
                Toast.makeText(CommonWebViewFragment.this.getActivity(), c.i.mp_iot_quicksetup_error_no_internet_connection, 0).show();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q1(View view) {
        if (this.f41306k == null) {
            this.f41306k = new sb.c();
        }
        if (!this.f41306k.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/CommonWebViewFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            m();
        }
    }

    public static CommonWebViewFragment r1(Bundle bundle) {
        CommonWebViewFragment commonWebViewFragment = new CommonWebViewFragment();
        commonWebViewFragment.setArguments(bundle);
        return commonWebViewFragment;
    }

    public void F(e eVar) {
        this.f41305j = eVar;
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"SetJavaScriptEnabled"})
    public void l1(@Nullable Bundle bundle) {
        ((j0) this.f28066b).f52981b.setOnClickListener(new c(this));
        setHasOptionsMenu(true);
        String string = (getArguments() == null || !getArguments().containsKey(f41302l)) ? f41303m : getArguments().getString(f41302l);
        ((j0) this.f28066b).f52982c.getSettings().setCacheMode(2);
        ((j0) this.f28066b).f52982c.loadUrl(string);
        ((j0) this.f28066b).f52982c.setWebViewClient(new a());
        ((j0) this.f28066b).f52982c.getSettings().setJavaScriptEnabled(true);
    }

    public boolean m() {
        e eVar = this.f41305j;
        if (eVar == null) {
            return super.m();
        }
        eVar.e();
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public j0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return j0.d(layoutInflater, viewGroup, false);
    }
}

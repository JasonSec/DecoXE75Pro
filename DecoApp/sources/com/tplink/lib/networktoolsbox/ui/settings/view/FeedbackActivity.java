package com.tplink.lib.networktoolsbox.ui.settings.view;

import android.annotation.SuppressLint;
import android.webkit.JavascriptInterface;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.tplink.design.webview.TPSecurityWebView;
import com.tplink.lib.networktoolsbox.b;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAFeedbackStatus;
import com.tplink.lib.networktoolsbox.ui.settings.view.CommonWebActivity;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.component.account.cooperation.view.l;
import ec.a;
import ic.d;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import sk.c;
import td.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0003J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0014J\b\u0010\b\u001a\u00020\u0003H\u0014R\u0014\u0010\f\u001a\u00020\t8\u0002XD¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/FeedbackActivity;", "Lcom/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "u3", "v3", "w3", "h3", "g3", "", "i2", "Ljava/lang/String;", "postScript", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "()V", "JavaScriptInject", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Route(path = "/about/Feedback")
public final class FeedbackActivity extends CommonWebActivity implements CoroutineScope {

    /* renamed from: b2  reason: collision with root package name */
    private final /* synthetic */ CoroutineScope f54617b2 = CoroutineScopeKt.MainScope();
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    private final String f54618i2 = l.f58376w;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\b\u0010\u0007\u001a\u00020\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/FeedbackActivity$JavaScriptInject;", "", "", "params", "Lkotlin/d1;", "postMessage", "getAppEncryptLog", "getDutEncryptLog", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/settings/view/FeedbackActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public final class JavaScriptInject {
        public JavaScriptInject() {
        }

        @JavascriptInterface
        @Nullable
        public final String getAppEncryptLog() {
            return FeedbackActivity.this.c3().isAppLogEnable() ? FeedbackActivity.this.c3().getAppEncryptLog() : "";
        }

        @JavascriptInterface
        @NotNull
        public final String getDutEncryptLog() {
            return "";
        }

        @JavascriptInterface
        public final void postMessage(@Nullable String str) {
            a.c("postMessage");
            if (str != null) {
                try {
                    String string = new JSONObject(str).getString("message");
                    if (f0.g(string, "submitted")) {
                        a.c("submitted");
                        c.k().v(a.b.f66009o, a.C0487a.f65958g0, new Gson().z(new GAFeedbackStatus(FeedbackActivity.this.d3(), FeedbackActivity.this.c3().isAppLogEnable())));
                    } else if (f0.g(string, l.f58357d)) {
                        td.a.c(l.f58357d);
                        FeedbackActivity feedbackActivity = FeedbackActivity.this;
                        CoroutineLaunchExtensionKt.g(feedbackActivity, 500, (CoroutineContext) null, (CoroutineStart) null, new FeedbackActivity$JavaScriptInject$postMessage$1(feedbackActivity, (kotlin.coroutines.c<? super FeedbackActivity$JavaScriptInject$postMessage$1>) null), 6, (Object) null);
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void u3() {
        ((d) J1()).f66318d.getSettings().setJavaScriptEnabled(true);
        ((d) J1()).f66318d.getSettings().setDefaultTextEncodingName("UTF-8");
        ((d) J1()).f66318d.getSettings().setAllowFileAccess(false);
        ((d) J1()).f66318d.getSettings().setAllowFileAccessFromFileURLs(false);
        ((d) J1()).f66318d.getSettings().setDomStorageEnabled(true);
        ((d) J1()).f66318d.getSettings().setCacheMode(2);
        ((d) J1()).f66318d.getSettings().setSupportZoom(false);
        ((d) J1()).f66318d.getSettings().setBuiltInZoomControls(false);
        ((d) J1()).f66318d.setWebViewClient(new CommonWebActivity.b());
        ((d) J1()).f66318d.setWebChromeClient(new CommonWebActivity.a());
        ((d) J1()).f66318d.addJavascriptInterface(new JavaScriptInject(), l.f58354a);
        TPSecurityWebView tPSecurityWebView = ((d) J1()).f66318d;
        tPSecurityWebView.loadUrl("javascript:" + this.f54618i2);
    }

    private final void v3() {
        if (PlatformUtils.t(this)) {
            ((d) J1()).f66318d.setVisibility(0);
            ((d) J1()).f66319e.setVisibility(8);
            ((d) J1()).f66316b.setProgress(0);
            ((d) J1()).f66316b.setVisibility(0);
            w3();
            return;
        }
        ((d) J1()).f66319e.setVisibility(0);
        ((d) J1()).f66318d.setVisibility(8);
        ((d) J1()).f66316b.setVisibility(8);
    }

    private final void w3() {
        s0 s0Var = s0.f92571a;
        String format = String.format("javascript:post('%s', %s);", Arrays.copyOf(new Object[]{b.f53818d, c3().getFaqsPostBody()}, 2));
        f0.o(format, "format(format, *args)");
        ((d) J1()).f66318d.loadUrl(format);
    }

    /* access modifiers changed from: protected */
    public void g3() {
        v3();
        c3().readAppEncryptLog();
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f54617b2.getCoroutineContext();
    }

    /* access modifiers changed from: protected */
    public void h3() {
        f1(((d) J1()).f66317c);
        u3();
    }
}

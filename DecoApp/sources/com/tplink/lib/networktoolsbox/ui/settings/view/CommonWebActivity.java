package com.tplink.lib.networktoolsbox.ui.settings.view;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.design.extentions.f;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.utils.media.c;
import com.tplink.lib.networktoolsbox.common.utils.media.h;
import com.tplink.lib.networktoolsbox.ui.settings.viewModel.SettingsViewModel;
import com.tplink.libtputility.platform.PlatformUtils;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/about/CommonWeb")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003DEFB\u0007¢\u0006\u0004\bA\u0010BJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0003J\u001c\u0010\u000f\u001a\u00020\u00032\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\fH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u001a\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010!\u001a\u00020\u0003H\u0014J\b\u0010\"\u001a\u00020\u0003H\u0014J\b\u0010#\u001a\u00020\u0003H\u0014R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010.\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058DX\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\"\u0010@\u001a\u00020\u001c8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b;\u0010/\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006G"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/d;", "Lkotlin/d1;", "l3", "Landroid/net/Uri;", "uri", "f3", "Ljava/io/File;", "imgFile", "e3", "i3", "Landroid/webkit/ValueCallback;", "", "uploadMsg", "j3", "o3", "k3", "q3", "Z2", "Landroid/os/Bundle;", "savedInstanceState", "Y2", "e2", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onDestroy", "h3", "g3", "", "W", "Ljava/lang/String;", "url", "Landroidx/appcompat/app/c;", "X", "Landroidx/appcompat/app/c;", "mChooseDlg", "Y", "Landroid/webkit/ValueCallback;", "mUploadMessageForAndroid5", "Z", "Ljava/io/File;", "mImgFile", "b1", "Lic/d;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/settings/viewModel/SettingsViewModel;", "i1", "Lkotlin/p;", "c3", "()Lcom/tplink/lib/networktoolsbox/ui/settings/viewModel/SettingsViewModel;", "mViewModel", "v1", "d3", "()Z", "n3", "(Z)V", "uploadImage", "<init>", "()V", "x1", "a", "b", "c", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public class CommonWebActivity extends BaseActivity<ic.d> {
    private static sb.c V1;
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final c f54608x1 = new c((u) null);
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    private static final String f54609y1 = (AppPlatform.ANDROID + Build.VERSION.RELEASE);
    @NotNull
    private String W = "";
    @Nullable
    private androidx.appcompat.app.c X;
    @Nullable
    private ValueCallback<Uri[]> Y;
    @Nullable
    private File Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public ic.d f54610b1;
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private final p f54611i1 = r.a(new CommonWebActivity$mViewModel$2(this));

    /* renamed from: v1  reason: collision with root package name */
    private boolean f54612v1;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u001c\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J0\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¨\u0006\u0016"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity$a;", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "view", "", "newProgress", "Lkotlin/d1;", "onProgressChanged", "", "title", "onReceivedTitle", "webView", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "Landroid/webkit/WebChromeClient$FileChooserParams;", "fileChooserParams", "", "onShowFileChooser", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public final class a extends WebChromeClient {
        public a() {
        }

        public void onProgressChanged(@Nullable WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            ic.d dVar = null;
            if (i10 == 100) {
                ic.d V2 = CommonWebActivity.this.f54610b1;
                if (V2 == null) {
                    f0.S("mBinding");
                } else {
                    dVar = V2;
                }
                dVar.f66316b.setVisibility(8);
                return;
            }
            ic.d V22 = CommonWebActivity.this.f54610b1;
            if (V22 == null) {
                f0.S("mBinding");
            } else {
                dVar = V22;
            }
            dVar.f66316b.setProgress(i10);
        }

        public void onReceivedTitle(@Nullable WebView webView, @Nullable String str) {
            ic.d dVar = null;
            if (!TextUtils.isEmpty(str)) {
                ic.d V2 = CommonWebActivity.this.f54610b1;
                if (V2 == null) {
                    f0.S("mBinding");
                    V2 = null;
                }
                V2.f66317c.setTitle((CharSequence) str);
            }
            CommonWebActivity commonWebActivity = CommonWebActivity.this;
            ic.d V22 = commonWebActivity.f54610b1;
            if (V22 == null) {
                f0.S("mBinding");
            } else {
                dVar = V22;
            }
            commonWebActivity.f1(dVar.f66317c);
            super.onReceivedTitle(webView, str);
        }

        public boolean onShowFileChooser(@Nullable WebView webView, @NotNull ValueCallback<Uri[]> valueCallback, @Nullable WebChromeClient.FileChooserParams fileChooserParams) {
            f0.p(valueCallback, "filePathCallback");
            CommonWebActivity.this.j3(valueCallback);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity$b;", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "errorCode", "", "description", "failingUrl", "Lkotlin/d1;", "onReceivedError", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends WebViewClient {
        public b() {
        }

        public void onReceivedError(@Nullable WebView webView, int i10, @Nullable String str, @Nullable String str2) {
            super.onReceivedError(webView, i10, str, str2);
            ic.d V2 = CommonWebActivity.this.f54610b1;
            ic.d dVar = null;
            if (V2 == null) {
                f0.S("mBinding");
                V2 = null;
            }
            V2.f66318d.setVisibility(8);
            ic.d V22 = CommonWebActivity.this.f54610b1;
            if (V22 == null) {
                f0.S("mBinding");
                V22 = null;
            }
            V22.f66319e.setVisibility(0);
            ic.d V23 = CommonWebActivity.this.f54610b1;
            if (V23 == null) {
                f0.S("mBinding");
                V23 = null;
            }
            V23.f66316b.setVisibility(8);
            ic.d V24 = CommonWebActivity.this.f54610b1;
            if (V24 == null) {
                f0.S("mBinding");
            } else {
                dVar = V24;
            }
            dVar.f66316b.setProgress(0);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity$c;", "", "", "OS_VERSION", "Ljava/lang/String;", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity$d", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements com.tplink.design.extentions.a {

        /* renamed from: b  reason: collision with root package name */
        private static sb.c f54615b;

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CommonWebActivity f54616a;

        d(CommonWebActivity commonWebActivity) {
            this.f54616a = commonWebActivity;
        }

        /* access modifiers changed from: private */
        public static final void d(androidx.appcompat.app.c cVar, CommonWebActivity commonWebActivity, View view) {
            if (f54615b == null) {
                f54615b = new sb.c();
            }
            if (!f54615b.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity$showAddImageDlg$dialog$1", "onShow$lambda$0", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                f0.p(commonWebActivity, "this$0");
                cVar.dismiss();
                commonWebActivity.q3();
            }
        }

        /* access modifiers changed from: private */
        public static final void e(androidx.appcompat.app.c cVar, CommonWebActivity commonWebActivity, View view) {
            if (f54615b == null) {
                f54615b = new sb.c();
            }
            if (!f54615b.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity$showAddImageDlg$dialog$1", "onShow$lambda$1", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                f0.p(commonWebActivity, "this$0");
                cVar.dismiss();
                commonWebActivity.Z2();
            }
        }

        public void a(@NotNull androidx.appcompat.app.c cVar) {
            f0.p(cVar, "dialog");
            View findViewById = cVar.findViewById(c.i.dlg_take_photo);
            View findViewById2 = cVar.findViewById(c.i.dlg_chose_album);
            if (findViewById != null && findViewById2 != null) {
                findViewById.setOnClickListener(new h(cVar, this.f54616a));
                findViewById2.setOnClickListener(new i(cVar, this.f54616a));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void Z2() {
        new c.a(this).h(new e(this)).b(new f(this)).d();
    }

    /* access modifiers changed from: private */
    public static final void a3(CommonWebActivity commonWebActivity, Uri uri) {
        f0.p(commonWebActivity, "this$0");
        commonWebActivity.f3(uri);
    }

    /* access modifiers changed from: private */
    public static final void b3(CommonWebActivity commonWebActivity) {
        f0.p(commonWebActivity, "this$0");
        commonWebActivity.k3();
    }

    private final void e3(File file) {
        String str;
        try {
            str = MediaStore.Images.Media.insertImage(getContentResolver(), file != null ? file.getAbsolutePath() : null, "", "");
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
            str = null;
        }
        Uri parse = str != null ? Uri.parse(str) : null;
        if (u.K1(f54609y1, "android4.4.4", true)) {
            parse = Uri.fromFile(this.Z);
        }
        if (parse != null) {
            ValueCallback<Uri[]> valueCallback = this.Y;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(new Uri[]{parse});
            }
            this.Y = null;
            this.f54612v1 = true;
        }
    }

    private final void f3(Uri uri) {
        String b10;
        if (!(uri == null || !u.K1(f54609y1, "android4.4.4", true) || (b10 = com.tplink.lib.networktoolsbox.ui.settings.a.f54606a.b(this, uri)) == null)) {
            if (!u.u2(b10, "file://", false, 2, (Object) null)) {
                b10 = "file://" + b10;
            }
            uri = Uri.parse(b10);
        }
        if (uri != null) {
            ValueCallback<Uri[]> valueCallback = this.Y;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(new Uri[]{uri});
            }
            this.Y = null;
            this.f54612v1 = true;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void i3() {
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("url");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.W = stringExtra;
        }
        String stringExtra2 = getIntent().getStringExtra("toolbar_title");
        ic.d dVar = null;
        if (!TextUtils.isEmpty(stringExtra2)) {
            ic.d dVar2 = this.f54610b1;
            if (dVar2 == null) {
                f0.S("mBinding");
                dVar2 = null;
            }
            dVar2.f66317c.setTitle((CharSequence) stringExtra2);
        }
        ic.d dVar3 = this.f54610b1;
        if (dVar3 == null) {
            f0.S("mBinding");
            dVar3 = null;
        }
        f1(dVar3.f66317c);
        ic.d dVar4 = this.f54610b1;
        if (dVar4 == null) {
            f0.S("mBinding");
            dVar4 = null;
        }
        dVar4.f66318d.getSettings().setJavaScriptEnabled(true);
        ic.d dVar5 = this.f54610b1;
        if (dVar5 == null) {
            f0.S("mBinding");
            dVar5 = null;
        }
        dVar5.f66318d.getSettings().setAllowFileAccess(false);
        ic.d dVar6 = this.f54610b1;
        if (dVar6 == null) {
            f0.S("mBinding");
            dVar6 = null;
        }
        dVar6.f66318d.getSettings().setSupportZoom(false);
        ic.d dVar7 = this.f54610b1;
        if (dVar7 == null) {
            f0.S("mBinding");
            dVar7 = null;
        }
        dVar7.f66318d.getSettings().setBuiltInZoomControls(false);
        ic.d dVar8 = this.f54610b1;
        if (dVar8 == null) {
            f0.S("mBinding");
            dVar8 = null;
        }
        dVar8.f66318d.loadUrl(this.W);
        ic.d dVar9 = this.f54610b1;
        if (dVar9 == null) {
            f0.S("mBinding");
            dVar9 = null;
        }
        dVar9.f66318d.setWebViewClient(new b());
        ic.d dVar10 = this.f54610b1;
        if (dVar10 == null) {
            f0.S("mBinding");
        } else {
            dVar = dVar10;
        }
        dVar.f66318d.setWebChromeClient(new a());
    }

    /* access modifiers changed from: private */
    public final void j3(ValueCallback<Uri[]> valueCallback) {
        this.Y = valueCallback;
        o3();
    }

    private final void k3() {
        ValueCallback<Uri[]> valueCallback = this.Y;
        if (valueCallback != null) {
            valueCallback.onReceiveValue((Object) null);
        }
        this.Y = null;
    }

    private final void l3() {
        ic.d dVar = this.f54610b1;
        if (dVar == null) {
            f0.S("mBinding");
            dVar = null;
        }
        dVar.f66319e.setOnClickListener(new g(this));
    }

    /* access modifiers changed from: private */
    public static final void m3(CommonWebActivity commonWebActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/settings/view/CommonWebActivity", "setOnClick$lambda$0", new Object[]{view}))) {
            f0.p(commonWebActivity, "this$0");
            if (PlatformUtils.t(commonWebActivity)) {
                ic.d dVar = commonWebActivity.f54610b1;
                ic.d dVar2 = null;
                if (dVar == null) {
                    f0.S("mBinding");
                    dVar = null;
                }
                dVar.f66318d.setVisibility(0);
                ic.d dVar3 = commonWebActivity.f54610b1;
                if (dVar3 == null) {
                    f0.S("mBinding");
                    dVar3 = null;
                }
                dVar3.f66319e.setVisibility(8);
                ic.d dVar4 = commonWebActivity.f54610b1;
                if (dVar4 == null) {
                    f0.S("mBinding");
                    dVar4 = null;
                }
                dVar4.f66316b.setVisibility(0);
                ic.d dVar5 = commonWebActivity.f54610b1;
                if (dVar5 == null) {
                    f0.S("mBinding");
                    dVar5 = null;
                }
                dVar5.f66316b.setProgress(0);
                ic.d dVar6 = commonWebActivity.f54610b1;
                if (dVar6 == null) {
                    f0.S("mBinding");
                } else {
                    dVar2 = dVar6;
                }
                dVar2.f66318d.loadUrl(commonWebActivity.W);
            }
        }
    }

    private final void o3() {
        x2.b F0 = new x2.b(this).L(c.l.tools_layout_change_icon_dlg);
        f0.o(F0, "MaterialAlertDialogBuild…s_layout_change_icon_dlg)");
        f.o(F0, new d(this)).setOnCancelListener(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void p3(CommonWebActivity commonWebActivity, DialogInterface dialogInterface) {
        f0.p(commonWebActivity, "this$0");
        commonWebActivity.k3();
    }

    /* access modifiers changed from: private */
    public final void q3() {
        new h.a(this).e(c3().isFirstTimeApplyCameraPermission()).g(new a(this)).b(new b(this)).c(new c(this)).i();
    }

    /* access modifiers changed from: private */
    public static final void r3(CommonWebActivity commonWebActivity, File file) {
        f0.p(commonWebActivity, "this$0");
        f0.p(file, "photo");
        commonWebActivity.e3(file);
    }

    /* access modifiers changed from: private */
    public static final void s3(CommonWebActivity commonWebActivity) {
        f0.p(commonWebActivity, "this$0");
        commonWebActivity.k3();
    }

    /* access modifiers changed from: private */
    public static final void t3(CommonWebActivity commonWebActivity) {
        f0.p(commonWebActivity, "this$0");
        commonWebActivity.c3().setCameraPermissionApply();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: Y2 */
    public ic.d t1(@Nullable Bundle bundle) {
        ic.d c10 = ic.d.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        this.f54610b1 = c10;
        if (c10 != null) {
            return c10;
        }
        f0.S("mBinding");
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final SettingsViewModel c3() {
        return (SettingsViewModel) this.f54611i1.getValue();
    }

    /* access modifiers changed from: protected */
    public final boolean d3() {
        return this.f54612v1;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        h3();
        g3();
    }

    /* access modifiers changed from: protected */
    public void g3() {
    }

    /* access modifiers changed from: protected */
    public void h3() {
        i3();
        l3();
    }

    /* access modifiers changed from: protected */
    public final void n3(boolean z10) {
        this.f54612v1 = z10;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        ic.d dVar = this.f54610b1;
        if (dVar != null) {
            ic.d dVar2 = null;
            if (dVar == null) {
                f0.S("mBinding");
                dVar = null;
            }
            dVar.f66318d.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
            ic.d dVar3 = this.f54610b1;
            if (dVar3 == null) {
                f0.S("mBinding");
                dVar3 = null;
            }
            dVar3.f66318d.clearHistory();
            ic.d dVar4 = this.f54610b1;
            if (dVar4 == null) {
                f0.S("mBinding");
                dVar4 = null;
            }
            ViewParent parent = dVar4.f66318d.getParent();
            f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            ic.d dVar5 = this.f54610b1;
            if (dVar5 == null) {
                f0.S("mBinding");
                dVar5 = null;
            }
            viewGroup.removeView(dVar5.f66318d);
            ic.d dVar6 = this.f54610b1;
            if (dVar6 == null) {
                f0.S("mBinding");
            } else {
                dVar2 = dVar6;
            }
            dVar2.f66318d.destroy();
        }
    }

    public boolean onKeyDown(int i10, @Nullable KeyEvent keyEvent) {
        if (i10 == 4) {
            ic.d dVar = this.f54610b1;
            ic.d dVar2 = null;
            if (dVar == null) {
                f0.S("mBinding");
                dVar = null;
            }
            if (dVar.f66318d.canGoBack()) {
                ic.d dVar3 = this.f54610b1;
                if (dVar3 == null) {
                    f0.S("mBinding");
                } else {
                    dVar2 = dVar3;
                }
                dVar2.f66318d.goBack();
                return true;
            }
        }
        finish();
        return false;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        onBackPressed();
        return super.onOptionsItemSelected(menuItem);
    }
}

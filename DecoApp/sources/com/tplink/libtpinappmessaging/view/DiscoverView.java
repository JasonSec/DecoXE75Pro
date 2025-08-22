package com.tplink.libtpinappmessaging.view;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import bd.g;
import com.tplink.libtpinappmessaging.model.e;
import com.tplink.libtpinappmessaging.model.web.PageNameMessage;
import com.tplink.libtpinappmessaging.model.web.ShareLinkInfo;
import com.tplink.libtpinappmessaging.utils.f;
import com.tplink.libtpinappmessaging.utils.n;
import com.tplink.libtpinappmessaging.utils.s;
import com.tplink.libtpinappmessaging.utils.v;
import dd.l;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u0003\u001a\u001d\u001fB1\b\u0007\u0012\u0006\u00103\u001a\u000202\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00106\u001a\u00020\u0005¢\u0006\u0004\b7\u00108J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u0016\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tJ\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0002J\u0006\u0010\u0018\u001a\u00020\u0002R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\r\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020\t8\u0002XD¢\u0006\u0006\n\u0004\b,\u0010\u001eR\u0014\u0010/\u001a\u00020\t8\u0002XD¢\u0006\u0006\n\u0004\b.\u0010\u001eR\u0014\u00101\u001a\u00020\t8\u0002XD¢\u0006\u0006\n\u0004\b0\u0010\u001e¨\u0006:"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/DiscoverView;", "Landroid/widget/FrameLayout;", "Lkotlin/d1;", "o", "w", "", "newProgress", "setProgress", "q", "", "m", "getInterfaceStyleData", "url", "appType", "setUrl", "Ldd/d;", "discoveryListener", "Ldd/l;", "modalMessageListener", "setDiscoveryListener", "", "s", "n", "t", "u", "Lbd/g;", "a", "Lbd/g;", "binding", "b", "Ljava/lang/String;", "c", "Lcom/tplink/libtpinappmessaging/utils/s;", "d", "Lcom/tplink/libtpinappmessaging/utils/s;", "webViewHelper", "Lcom/tplink/libtpinappmessaging/view/TPWebView;", "e", "Lcom/tplink/libtpinappmessaging/view/TPWebView;", "webView", "f", "Ldd/d;", "g", "Ldd/l;", "h", "JS_GET_INTERFACE_STYLE", "i", "INTERFACE_STYLE_LIGHT", "j", "INTERFACE_STYLE_DARK", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;I)V", "l", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class DiscoverView extends FrameLayout {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f55710l = new a((u) null);

    /* renamed from: m  reason: collision with root package name */
    private static sb.c f55711m;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public g f55712a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f55713b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f55714c;

    /* renamed from: d  reason: collision with root package name */
    private s f55715d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final TPWebView f55716e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public dd.d f55717f;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public l f55718g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f55719h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f55720i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f55721j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public Map<Integer, View> f55722k;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/DiscoverView$a;", "", "Landroid/content/Context;", "context", "", "url", "appType", "Lcom/tplink/libtpinappmessaging/view/DiscoverView;", "a", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final DiscoverView a(@NotNull Context context, @NotNull String str, @NotNull String str2) {
            f0.p(context, "context");
            f0.p(str, "url");
            f0.p(str2, "appType");
            DiscoverView discoverView = new DiscoverView(context, str2, (AttributeSet) null, 0, 12, (u) null);
            discoverView.setUrl(str, str2);
            return discoverView;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/DiscoverView$b;", "", "", "jsonString", "Lkotlin/d1;", "notifyInfo", "<init>", "(Lcom/tplink/libtpinappmessaging/view/DiscoverView;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public final class b {
        public b() {
        }

        @JavascriptInterface
        public final void notifyInfo(@Nullable String str) {
            DiscoverView.this.q();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/DiscoverView$c;", "", "", "jsonString", "Lkotlin/d1;", "share", "openInAppPage", "<init>", "(Lcom/tplink/libtpinappmessaging/view/DiscoverView;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public final class c {
        public c() {
        }

        @JavascriptInterface
        public final void openInAppPage(@Nullable String str) {
            Object n10 = f.f55640a.n(str, PageNameMessage.class);
            f0.o(n10, "GSON.fromJson(jsonString…eNameMessage::class.java)");
            PageNameMessage pageNameMessage = (PageNameMessage) n10;
            l h10 = DiscoverView.this.f55718g;
            if (h10 != null) {
                String pageName = pageNameMessage.getPageName();
                f0.o(pageName, "pageNameMessage.pageName");
                h10.a(pageName);
            }
        }

        @JavascriptInterface
        public final void share(@Nullable String str) {
            Object n10 = f.f55640a.n(str, ShareLinkInfo.class);
            f0.o(n10, "GSON.fromJson(jsonString…hareLinkInfo::class.java)");
            n.h(DiscoverView.this.f55716e.getContext(), (ShareLinkInfo) n10);
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J&\u0010\u0012\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¨\u0006\u0013"}, d2 = {"com/tplink/libtpinappmessaging/view/DiscoverView$d", "Lcom/tplink/libtpinappmessaging/utils/s$c;", "Landroid/webkit/WebView;", "view", "", "url", "Landroid/graphics/Bitmap;", "favicon", "Lkotlin/d1;", "a", "b", "", "newProgress", "c", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceError;", "error", "d", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class d implements s.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DiscoverView f55725a;

        d(DiscoverView discoverView) {
            this.f55725a = discoverView;
        }

        public void a(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
            g f10 = this.f55725a.f55712a;
            g gVar = null;
            if (f10 == null) {
                f0.S("binding");
                f10 = null;
            }
            f10.f53633h.setVisibility(0);
            g f11 = this.f55725a.f55712a;
            if (f11 == null) {
                f0.S("binding");
                f11 = null;
            }
            f11.f53629d.setVisibility(8);
            g f12 = this.f55725a.f55712a;
            if (f12 == null) {
                f0.S("binding");
            } else {
                gVar = f12;
            }
            gVar.f53628c.setVisibility(8);
            dd.d g10 = this.f55725a.f55717f;
            if (g10 != null) {
                g10.a(true);
            }
        }

        public void b(@Nullable WebView webView, @Nullable String str) {
            if (!n.d(this.f55725a.getContext())) {
                dd.d g10 = this.f55725a.f55717f;
                if (g10 != null) {
                    g10.a(false);
                }
                g f10 = this.f55725a.f55712a;
                if (f10 == null) {
                    f0.S("binding");
                    f10 = null;
                }
                f10.f53628c.setVisibility(0);
            }
        }

        public void c(@Nullable WebView webView, int i10) {
            String url;
            this.f55725a.setProgress(i10);
            dd.d g10 = this.f55725a.f55717f;
            if (g10 != null) {
                g10.b(this.f55725a.f55716e.canGoBack());
            }
            if (webView != null && (url = webView.getUrl()) != null) {
                boolean V2 = StringsKt__StringsKt.V2(url, "#/discovery?", false, 2, (Object) null);
                dd.d g11 = this.f55725a.f55717f;
                if (g11 != null) {
                    g11.c(V2);
                }
            }
        }

        public void d(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
            boolean z10 = true;
            if (!(webResourceError != null && webResourceError.getErrorCode() == -8)) {
                if (!(webResourceError != null && webResourceError.getErrorCode() == -1)) {
                    if (webResourceError == null || webResourceError.getErrorCode() != -6) {
                        z10 = false;
                    }
                    if (!z10) {
                        this.f55725a.w();
                    }
                }
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiscoverView(@NotNull Context context, @Nullable String str) {
        this(context, str, (AttributeSet) null, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiscoverView(@NotNull Context context, @Nullable String str, @Nullable AttributeSet attributeSet) {
        this(context, str, attributeSet, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiscoverView(@NotNull Context context, @Nullable String str, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f55722k = new LinkedHashMap();
        this.f55713b = str;
        this.f55716e = com.tplink.libtpinappmessaging.utils.u.f55706b.c(context);
        this.f55719h = ok.a.f87256a;
        this.f55720i = "light";
        this.f55721j = "dark";
        o();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DiscoverView(Context context, String str, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, str, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    private final String getInterfaceStyleData() {
        return (getContext().getResources().getConfiguration().uiMode & 48) == 32 ? this.f55721j : this.f55720i;
    }

    private final String m() {
        e eVar = new e();
        eVar.b(getInterfaceStyleData());
        String z10 = f.f55640a.z(eVar);
        f0.o(z10, "GSON.toJson(interfaceStyle)");
        return z10;
    }

    private final void o() {
        g d10 = g.d(LayoutInflater.from(getContext()), this, true);
        f0.o(d10, "inflate(LayoutInflater.from(context), this, true)");
        this.f55712a = d10;
        g gVar = null;
        if (d10 == null) {
            f0.S("binding");
            d10 = null;
        }
        d10.f53633h.removeAllViews();
        g gVar2 = this.f55712a;
        if (gVar2 == null) {
            f0.S("binding");
            gVar2 = null;
        }
        gVar2.f53633h.addView(this.f55716e, new ViewGroup.LayoutParams(-1, -1));
        WebSettings settings = this.f55716e.getSettings();
        f0.o(settings, "webView.settings");
        v.a(settings);
        this.f55716e.addJavascriptInterface(new b(), "inIACNotify");
        this.f55716e.addJavascriptInterface(new c(), "inAppAPI");
        s sVar = new s(this.f55716e, this.f55714c);
        sVar.A(new d(this));
        this.f55715d = sVar;
        g gVar3 = this.f55712a;
        if (gVar3 == null) {
            f0.S("binding");
        } else {
            gVar = gVar3;
        }
        gVar.f53631f.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: private */
    public static final void p(DiscoverView discoverView, View view) {
        if (f55711m == null) {
            f55711m = new sb.c();
        }
        if (!f55711m.b(sb.d.b("com/tplink/libtpinappmessaging/view/DiscoverView", "initView$lambda-1", new Object[]{view}))) {
            f0.p(discoverView, "this$0");
            discoverView.u();
        }
    }

    /* access modifiers changed from: private */
    public final void q() {
        this.f55716e.postDelayed(new b(this), 100);
    }

    /* access modifiers changed from: private */
    public static final void r(DiscoverView discoverView) {
        f0.p(discoverView, "this$0");
        s0 s0Var = s0.f92571a;
        String format = String.format(discoverView.f55719h, Arrays.copyOf(new Object[]{discoverView.m()}, 1));
        f0.o(format, "format(format, *args)");
        n.e(format, discoverView.f55716e, discoverView.f55714c);
    }

    /* access modifiers changed from: private */
    public final void setProgress(int i10) {
        int i11;
        ProgressBar progressBar;
        g gVar = null;
        int i12 = 100;
        g gVar2 = this.f55712a;
        if (i10 == 100) {
            if (gVar2 == null) {
                f0.S("binding");
                gVar2 = null;
            }
            progressBar = gVar2.f53630e;
            i11 = 8;
        } else {
            if (gVar2 == null) {
                f0.S("binding");
                gVar2 = null;
            }
            progressBar = gVar2.f53630e;
            i11 = 0;
        }
        progressBar.setVisibility(i11);
        int i13 = 10;
        if (i10 >= 10) {
            i13 = i10;
        }
        if (i10 <= 100) {
            i12 = i13;
        }
        g gVar3 = this.f55712a;
        if (gVar3 == null) {
            f0.S("binding");
        } else {
            gVar = gVar3;
        }
        gVar.f53630e.setProgress(i12);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002f, code lost:
        r1 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004d, code lost:
        if (r4 == null) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0029, code lost:
        if (r4 == null) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void v(com.tplink.libtpinappmessaging.view.DiscoverView r4) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r4, r0)
            bd.g r0 = r4.f55712a
            r1 = 0
            java.lang.String r2 = "binding"
            if (r0 != 0) goto L_0x0010
            kotlin.jvm.internal.f0.S(r2)
            r0 = r1
        L_0x0010:
            android.widget.FrameLayout r0 = r0.f53633h
            int r0 = r0.getVisibility()
            r3 = 8
            if (r0 != 0) goto L_0x0036
            bd.g r0 = r4.f55712a
            if (r0 != 0) goto L_0x0022
            kotlin.jvm.internal.f0.S(r2)
            r0 = r1
        L_0x0022:
            com.tplink.libtpinappmessaging.view.LoadingIndicator r0 = r0.f53629d
            r0.setVisibility(r3)
            bd.g r4 = r4.f55712a
            if (r4 != 0) goto L_0x002f
        L_0x002b:
            kotlin.jvm.internal.f0.S(r2)
            goto L_0x0030
        L_0x002f:
            r1 = r4
        L_0x0030:
            android.widget.LinearLayout r4 = r1.f53628c
            r4.setVisibility(r3)
            goto L_0x0050
        L_0x0036:
            bd.g r0 = r4.f55712a
            if (r0 != 0) goto L_0x003e
            kotlin.jvm.internal.f0.S(r2)
            r0 = r1
        L_0x003e:
            com.tplink.libtpinappmessaging.view.LoadingIndicator r0 = r0.f53629d
            r0.setVisibility(r3)
            dd.d r0 = r4.f55717f
            r3 = 0
            if (r0 == 0) goto L_0x004b
            r0.a(r3)
        L_0x004b:
            bd.g r4 = r4.f55712a
            if (r4 != 0) goto L_0x002f
            goto L_0x002b
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.view.DiscoverView.v(com.tplink.libtpinappmessaging.view.DiscoverView):void");
    }

    /* access modifiers changed from: private */
    public final void w() {
        g gVar = this.f55712a;
        g gVar2 = null;
        if (gVar == null) {
            f0.S("binding");
            gVar = null;
        }
        gVar.f53628c.setVisibility(0);
        dd.d dVar = this.f55717f;
        if (dVar != null) {
            dVar.a(false);
        }
        g gVar3 = this.f55712a;
        if (gVar3 == null) {
            f0.S("binding");
            gVar3 = null;
        }
        gVar3.f53633h.setVisibility(8);
        g gVar4 = this.f55712a;
        if (gVar4 == null) {
            f0.S("binding");
        } else {
            gVar2 = gVar4;
        }
        gVar2.f53629d.setVisibility(8);
    }

    public void d() {
        this.f55722k.clear();
    }

    @Nullable
    public View e(int i10) {
        Map<Integer, View> map = this.f55722k;
        View view = map.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i10);
        if (findViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }

    public final boolean n() {
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData newPlainText = ClipData.newPlainText("url", this.f55716e.getUrl());
        if (clipboardManager == null) {
            return false;
        }
        clipboardManager.setPrimaryClip(newPlainText);
        return true;
    }

    public final boolean s() {
        if (!this.f55716e.canGoBack()) {
            return false;
        }
        this.f55716e.goBack();
        return true;
    }

    public final void setDiscoveryListener(@Nullable dd.d dVar, @Nullable l lVar) {
        this.f55717f = dVar;
        this.f55718g = lVar;
    }

    public final void setUrl(@NotNull String str, @NotNull String str2) {
        f0.p(str, "url");
        f0.p(str2, "appType");
        this.f55713b = str;
        this.f55714c = str2;
        n.e(str, this.f55716e, str2);
    }

    public final void t() {
        try {
            n.g(getContext(), this.f55716e.getUrl());
        } catch (Exception unused) {
        }
    }

    public final void u() {
        if (!TextUtils.isEmpty(this.f55713b)) {
            String str = this.f55713b;
            if (!(str != null && StringsKt__StringsKt.q3(str, '?', 0, false, 6, (Object) null) == 0)) {
                g gVar = this.f55712a;
                g gVar2 = null;
                if (gVar == null) {
                    f0.S("binding");
                    gVar = null;
                }
                gVar.f53629d.setVisibility(0);
                g gVar3 = this.f55712a;
                if (gVar3 == null) {
                    f0.S("binding");
                    gVar3 = null;
                }
                gVar3.f53628c.setVisibility(8);
                this.f55716e.reload();
                g gVar4 = this.f55712a;
                if (gVar4 == null) {
                    f0.S("binding");
                } else {
                    gVar2 = gVar4;
                }
                gVar2.f53631f.postDelayed(new c(this), 1000);
                return;
            }
        }
        dd.d dVar = this.f55717f;
        if (dVar != null) {
            dVar.d();
        }
    }
}

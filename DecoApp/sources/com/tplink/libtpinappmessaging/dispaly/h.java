package com.tplink.libtpinappmessaging.dispaly;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.bumptech.glide.k;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.accessibility.IACAccessibilityUtilsKt;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.IAMException;
import com.tplink.libtpinappmessaging.model.j;
import com.tplink.libtpinappmessaging.view.DiscoverView;
import com.tplink.libtpinappmessaging.view.ModalDialogFragment;
import com.tplink.libtpinappmessaging.view.RatingDialogFragment;
import com.tplink.libtpinappmessaging.view.TPFunctionRateCardView;
import com.tplink.libtpinappmessaging.view.banner.BannerView;
import com.tplink.libtpinappmessaging.view.y;
import com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager;
import com.tplink.libtpinappmessaging.windowmanager.c;
import dd.l;
import dd.m;
import dd.n;
import dd.o;
import io.reactivex.g0;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.Set;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import yc.b;

public class h implements dd.i {
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static final String f55555r = dd.i.class.getSimpleName();

    /* renamed from: s  reason: collision with root package name */
    private static final int f55556s = 5000;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public n f55557a;

    /* renamed from: b  reason: collision with root package name */
    private o f55558b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public l f55559c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public m f55560d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Application f55561e;

    /* renamed from: f  reason: collision with root package name */
    private LayoutInflater f55562f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public CountDownTimer f55563g;

    /* renamed from: h  reason: collision with root package name */
    private WeakReference<Activity> f55564h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f55565i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public WeakReference<View> f55566j;

    /* renamed from: k  reason: collision with root package name */
    private DiscoverView f55567k;

    /* renamed from: l  reason: collision with root package name */
    private dd.d f55568l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public com.tplink.libtpinappmessaging.model.a f55569m;

    /* renamed from: n  reason: collision with root package name */
    private String f55570n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public ViewGroup f55571o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public IAMRepository f55572p;

    /* renamed from: q  reason: collision with root package name */
    private sb.c f55573q;

    class a implements g0<com.tplink.libtpinappmessaging.model.f> {
        a() {
        }

        /* renamed from: a */
        public void onNext(com.tplink.libtpinappmessaging.model.f fVar) {
            com.tplink.libtpinappmessaging.windowmanager.a aVar;
            if (fVar instanceof j) {
                aVar = h.this.U(fVar);
            } else if (fVar instanceof com.tplink.libtpinappmessaging.model.g) {
                aVar = h.this.R((com.tplink.libtpinappmessaging.model.g) fVar);
            } else {
                boolean z10 = fVar instanceof com.tplink.libtpinappmessaging.model.h;
                if (z10) {
                    com.tplink.libtpinappmessaging.model.h hVar = (com.tplink.libtpinappmessaging.model.h) fVar;
                    if (Objects.equals(hVar.l().getTemplate(), RatingContext.RatingTemplate.SATISFIED_MODAL)) {
                        aVar = h.this.S(hVar);
                    }
                }
                if (z10) {
                    com.tplink.libtpinappmessaging.model.h hVar2 = (com.tplink.libtpinappmessaging.model.h) fVar;
                    if (Objects.equals(hVar2.l().getTemplate(), RatingContext.RatingTemplate.SCORE_CARD)) {
                        h.this.Q(hVar2);
                    }
                }
                aVar = null;
            }
            if (aVar != null) {
                WindowTaskManager.f55916c.a().d(new c.a().i(fVar.c()).u(aVar).p(aVar.W()).l(true).a());
            }
            FragmentActivity fragmentActivity = (FragmentActivity) com.tplink.libtpinappmessaging.utils.a.b().c().get();
            WindowTaskManager.f55916c.a().g(fragmentActivity, fragmentActivity.B0());
        }

        public void onComplete() {
            Log.d(h.f55555r, "onComplete: ");
        }

        public void onError(Throwable th2) {
            Log.e(h.f55555r, "onError: ", th2);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            Log.d(h.f55555r, "onSubscribe: ");
        }
    }

    class b implements g0<com.tplink.libtpinappmessaging.model.f> {
        b() {
        }

        /* renamed from: a */
        public void onNext(com.tplink.libtpinappmessaging.model.f fVar) {
            h.this.T(fVar);
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
            if (th2 instanceof IAMException) {
                IAMException iAMException = (IAMException) th2;
                int errorCode = iAMException.getErrorCode();
                com.tplink.libtpinappmessaging.utils.j.a(h.f55555r + "Splash onError \n[msg]:" + iAMException.getMessage());
                if ((errorCode == -2 || errorCode == -3 || errorCode == -1) && h.this.f55557a != null) {
                    h.this.f55557a.onFinish();
                    n unused = h.this.f55557a = null;
                }
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
        }
    }

    class c implements g0<com.tplink.libtpinappmessaging.model.f> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f55576a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f55577b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Long f55578c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ dd.a f55579d;

        c(String str, ViewGroup viewGroup, Long l10, dd.a aVar) {
            this.f55576a = str;
            this.f55577b = viewGroup;
            this.f55578c = l10;
            this.f55579d = aVar;
        }

        /* renamed from: a */
        public void onNext(@NotNull com.tplink.libtpinappmessaging.model.f fVar) {
            com.tplink.libtpinappmessaging.utils.j.b("IAC -> subscribeBannerMessage:messageInfo.taskId=" + fVar.e());
            com.tplink.libtpinappmessaging.model.a aVar = (com.tplink.libtpinappmessaging.model.a) fVar;
            if (!aVar.equals(h.this.f55569m) && aVar.l() != null && aVar.l().contains(this.f55576a)) {
                h.this.P(this.f55577b, aVar, this.f55578c, this.f55579d);
                com.tplink.libtpinappmessaging.utils.j.a("IAC -> subscribeBannerMessage: " + aVar.toString());
                com.tplink.libtpinappmessaging.model.a unused = h.this.f55569m = aVar;
            }
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
        }
    }

    class d implements g0<com.tplink.libtpinappmessaging.model.f> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f55581a;

        d(ViewGroup viewGroup) {
            this.f55581a = viewGroup;
        }

        /* renamed from: a */
        public void onNext(@NotNull com.tplink.libtpinappmessaging.model.f fVar) {
            com.tplink.libtpinappmessaging.model.a aVar = (com.tplink.libtpinappmessaging.model.a) fVar;
            if (!aVar.equals(h.this.f55569m)) {
                h.this.O(this.f55581a, aVar);
                com.tplink.libtpinappmessaging.utils.j.a("IAC -> subscribeBannerMessage: " + aVar.toString());
                com.tplink.libtpinappmessaging.model.a unused = h.this.f55569m = aVar;
            }
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
        }
    }

    class e extends CountDownTimer {
        e(long j10, long j11) {
            super(j10, j11);
        }

        public void onFinish() {
            if (h.this.f55557a != null) {
                if (!(h.this.f55565i || h.this.f55566j == null || h.this.f55566j.get() == null)) {
                    ((View) h.this.f55566j.get()).setVisibility(8);
                }
                h.this.f55557a.onFinish();
                n unused = h.this.f55557a = null;
            }
            if (h.this.f55563g != null) {
                h.this.f55563g.cancel();
                CountDownTimer unused2 = h.this.f55563g = null;
            }
        }

        public void onTick(long j10) {
        }
    }

    class f implements gm.a<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f55584a;

        f(View view) {
            this.f55584a = view;
        }

        /* renamed from: a */
        public String invoke() {
            return this.f55584a.getContext().getString(b.n.iac_ada_common_close);
        }
    }

    class g implements m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.tplink.libtpinappmessaging.model.h f55586a;

        g(com.tplink.libtpinappmessaging.model.h hVar) {
            this.f55586a = hVar;
        }

        public void a(String str, String str2) {
            h.this.f55560d.a(str, str2);
            com.tplink.libtpinappmessaging.utils.i.g().n(this.f55586a.e(), this.f55586a.d(), this.f55586a.a());
        }

        public void b(String str, String str2, int i10, String str3, @Nullable Set<String> set, @Nullable String str4) {
            h.this.f55560d.b(str, str2, i10, str3, set, str4);
            com.tplink.libtpinappmessaging.utils.i.g().i(this.f55586a.e(), this.f55586a.d(), this.f55586a.a());
        }
    }

    /* renamed from: com.tplink.libtpinappmessaging.dispaly.h$h  reason: collision with other inner class name */
    class C0445h implements m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPFunctionRateCardView f55588a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.tplink.libtpinappmessaging.model.h f55589b;

        C0445h(TPFunctionRateCardView tPFunctionRateCardView, com.tplink.libtpinappmessaging.model.h hVar) {
            this.f55588a = tPFunctionRateCardView;
            this.f55589b = hVar;
        }

        public void a(String str, String str2) {
            h.this.f55560d.a(str, str2);
            h.this.f55571o.removeView(this.f55588a);
            h.this.f55571o.setVisibility(8);
            h.this.f55572p.Z5(this.f55589b.e(), IAMRepository.F.intValue());
            com.tplink.libtpinappmessaging.utils.i.g().n(this.f55589b.e(), this.f55589b.d(), this.f55589b.a());
        }

        public void b(String str, String str2, int i10, String str3, @Nullable Set<String> set, @Nullable String str4) {
            h.this.f55560d.b(str, str2, i10, str3, set, str4);
            h.this.f55571o.removeView(this.f55588a);
            h.this.f55571o.setVisibility(8);
            h.this.f55572p.Z5(this.f55589b.e(), IAMRepository.F.intValue());
            com.tplink.libtpinappmessaging.utils.i.g().i(this.f55589b.e(), this.f55589b.d(), this.f55589b.a());
        }
    }

    class i implements gd.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f55591a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BannerView f55592b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ dd.a f55593c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ com.tplink.libtpinappmessaging.model.a f55594d;

        i(ViewGroup viewGroup, BannerView bannerView, dd.a aVar, com.tplink.libtpinappmessaging.model.a aVar2) {
            this.f55591a = viewGroup;
            this.f55592b = bannerView;
            this.f55593c = aVar;
            this.f55594d = aVar2;
        }

        public void a(@NotNull BannerMaterial bannerMaterial, int i10) {
            if (!TextUtils.isEmpty(bannerMaterial.getJumpUrl())) {
                com.tplink.libtpinappmessaging.utils.i.g().j(this.f55594d.e(), this.f55594d.k().get(i10).getMaterialId(), this.f55594d.d(), this.f55594d.a());
                if (bannerMaterial.isJumpWebpage()) {
                    Uri parse = Uri.parse(bannerMaterial.getJumpUrl());
                    if (!bannerMaterial.getJumpUrl().contains("https")) {
                        parse = Uri.parse("https://" + bannerMaterial.getJumpUrl());
                    }
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(parse);
                    intent.addFlags(268435456);
                    try {
                        com.tplink.libtpinappmessaging.utils.j.b(h.f55555r + " banner try to jump url: " + bannerMaterial.getJumpUrl());
                        h.this.f55561e.startActivity(intent);
                    } catch (ActivityNotFoundException e10) {
                        com.tplink.libtpinappmessaging.utils.j.b(h.f55555r + " banner jump failed");
                        e10.printStackTrace();
                    }
                } else {
                    String deepLinkUrl = bannerMaterial.getDeepLinkUrl();
                    if (deepLinkUrl != null && h.this.f55559c != null) {
                        h.this.f55559c.a(deepLinkUrl);
                    }
                }
            }
        }

        public void b(int i10) {
            this.f55591a.removeView(this.f55592b);
            this.f55591a.setVisibility(8);
            dd.a aVar = this.f55593c;
            if (aVar != null) {
                aVar.a(false);
            }
            if (i10 >= 0 && i10 < this.f55594d.k().size()) {
                com.tplink.libtpinappmessaging.utils.i.g().k(this.f55594d.e(), this.f55594d.k().get(i10).getMaterialId());
            }
        }
    }

    public h(Application application, boolean z10, String str, IAMRepository iAMRepository) {
        this.f55561e = application;
        this.f55565i = z10;
        this.f55562f = (LayoutInflater) application.getSystemService("layout_inflater");
        this.f55570n = str;
        this.f55572p = iAMRepository;
        f0();
    }

    /* access modifiers changed from: private */
    public void O(ViewGroup viewGroup, com.tplink.libtpinappmessaging.model.a aVar) {
        P(viewGroup, aVar, (Long) null, (dd.a) null);
    }

    /* access modifiers changed from: private */
    public void P(ViewGroup viewGroup, com.tplink.libtpinappmessaging.model.a aVar, Long l10, dd.a aVar2) {
        if (viewGroup != null) {
            com.tplink.libtpinappmessaging.utils.j.a("IAC -> displayBannerMessage: " + aVar.toString());
            viewGroup.post(new c(this, viewGroup, aVar, l10, aVar2));
        }
    }

    /* access modifiers changed from: private */
    public void Q(com.tplink.libtpinappmessaging.model.h hVar) {
        if (this.f55571o != null && Objects.equals(hVar.l().getTemplate(), RatingContext.RatingTemplate.SCORE_CARD)) {
            com.tplink.libtpinappmessaging.utils.j.a("IAC -> displayRateMessage: " + hVar.toString());
            this.f55571o.post(new g(this, hVar));
        }
    }

    /* access modifiers changed from: private */
    public com.tplink.libtpinappmessaging.windowmanager.a R(com.tplink.libtpinappmessaging.model.g gVar) {
        com.tplink.libtpinappmessaging.utils.j.b(f55555r + " rev \n[ModalMessage]");
        FragmentActivity fragmentActivity = (FragmentActivity) com.tplink.libtpinappmessaging.utils.a.b().c().get();
        if (fragmentActivity == null || fragmentActivity.isDestroyed()) {
            return null;
        }
        ModalDialogFragment a10 = ModalDialogFragment.f55730h.a(gVar.k(), gVar.l(), gVar.m(), gVar.b());
        a10.v0(new b(this, gVar, a10));
        com.tplink.libtpinappmessaging.utils.i.g().n(gVar.e(), gVar.d(), gVar.a());
        return a10;
    }

    /* access modifiers changed from: private */
    public com.tplink.libtpinappmessaging.windowmanager.a S(com.tplink.libtpinappmessaging.model.h hVar) {
        com.tplink.libtpinappmessaging.utils.j.b(f55555r + " rev \n[RateMessage]");
        FragmentActivity fragmentActivity = (FragmentActivity) com.tplink.libtpinappmessaging.utils.a.b().c().get();
        if (fragmentActivity == null || fragmentActivity.isDestroyed()) {
            return null;
        }
        RatingDialogFragment a10 = RatingDialogFragment.G.a(hVar.k(), hVar.l().getTitle(), hVar.l().getSatisfiedContent(), hVar.l().getUnsatisfiedContent());
        a10.O0(new g(hVar));
        return a10;
    }

    /* access modifiers changed from: private */
    public void T(com.tplink.libtpinappmessaging.model.f fVar) {
        if (this.f55564h.get() != null) {
            com.tplink.libtpinappmessaging.utils.i.g().n(fVar.e(), fVar.d(), fVar.a());
            Window window = this.f55564h.get().getWindow();
            if (window != null) {
                View findViewById = window.getDecorView().findViewById(16908290);
                if (findViewById instanceof ViewGroup) {
                    View inflate = this.f55562f.inflate(b.k.layout_splash, (ViewGroup) null);
                    ImageView imageView = (ImageView) inflate.findViewById(b.h.iv_splash);
                    ImageView imageView2 = (ImageView) inflate.findViewById(b.h.tv_count);
                    this.f55566j = new WeakReference<>(inflate);
                    ((ViewGroup) findViewById).addView(inflate);
                    boolean z10 = false;
                    inflate.setVisibility(0);
                    inflate.setAlpha(0.0f);
                    inflate.animate().alpha(1.0f).setDuration(300).start();
                    if ((fVar instanceof com.tplink.libtpinappmessaging.model.i) && imageView != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(f55555r);
                        sb2.append(" rev \n[SplashMessage]:");
                        com.tplink.libtpinappmessaging.model.i iVar = (com.tplink.libtpinappmessaging.model.i) fVar;
                        sb2.append(iVar.l());
                        com.tplink.libtpinappmessaging.utils.j.b(sb2.toString());
                        ((k) ((k) com.bumptech.glide.c.F(imageView).f(new File(iVar.l())).M0(true)).t(com.bumptech.glide.load.engine.h.f18948b)).u1(imageView);
                        this.f55563g = new e(CoroutineLiveDataKt.f11872a, 1000).start();
                        imageView2.setOnClickListener(new d(this));
                        imageView.setOnClickListener(new e(this, fVar));
                        if (!TextUtils.isEmpty(iVar.m()) || !TextUtils.isEmpty(iVar.k())) {
                            z10 = true;
                        }
                        IACAccessibilityUtilsKt.d(imageView).u(z10).r(new f(fVar));
                        IACAccessibilityUtilsKt.d(imageView2).g().r(new f(findViewById));
                        return;
                    }
                    return;
                }
            }
        }
        V();
    }

    /* access modifiers changed from: private */
    public com.tplink.libtpinappmessaging.windowmanager.a U(com.tplink.libtpinappmessaging.model.f fVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f55555r);
        sb2.append(" rev \n[WebMessage]:");
        j jVar = (j) fVar;
        sb2.append(jVar.k());
        com.tplink.libtpinappmessaging.utils.j.b(sb2.toString());
        Activity activity = com.tplink.libtpinappmessaging.utils.a.b().c().get();
        if (activity == null || activity.isDestroyed()) {
            return null;
        }
        y yVar = new y(activity, jVar.k(), this.f55570n);
        com.tplink.libtpinappmessaging.utils.i.g().n(fVar.e(), fVar.d(), fVar.a());
        return yVar;
    }

    private void V() {
        n nVar = this.f55557a;
        if (nVar != null) {
            nVar.onFinish();
            this.f55557a = null;
        }
    }

    private boolean W(View view) {
        while (view != null) {
            if (view.getVisibility() != 0) {
                return false;
            }
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(ViewGroup viewGroup, com.tplink.libtpinappmessaging.model.a aVar, Long l10, dd.a aVar2) {
        com.tplink.libtpinappmessaging.utils.j.b(f55555r + " receive [BannerMessage]");
        viewGroup.removeAllViews();
        if (!CollectionUtils.isEmpty(aVar.k())) {
            BannerView bannerView = new BannerView(viewGroup.getContext());
            bannerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewGroup.addView(bannerView);
            viewGroup.setVisibility(0);
            bannerView.j(aVar.k(), l10);
            if (aVar2 != null) {
                aVar2.a(true);
            }
            bannerView.setBannerListener(new i(viewGroup, bannerView, aVar2, aVar));
            com.tplink.libtpinappmessaging.utils.i.g().n(aVar.e(), aVar.d(), aVar.a());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(com.tplink.libtpinappmessaging.model.h hVar) {
        com.tplink.libtpinappmessaging.utils.j.b(f55555r + " receive [RateMessage]");
        this.f55571o.removeAllViews();
        TPFunctionRateCardView tPFunctionRateCardView = new TPFunctionRateCardView(this.f55571o.getContext());
        tPFunctionRateCardView.setRatingContext(hVar.l(), hVar.k());
        tPFunctionRateCardView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        tPFunctionRateCardView.setParentView(this.f55571o);
        this.f55571o.addView(tPFunctionRateCardView);
        this.f55571o.setVisibility(0);
        tPFunctionRateCardView.setRatingSubmitListener(new C0445h(tPFunctionRateCardView, hVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 Z(com.tplink.libtpinappmessaging.model.g gVar, ModalDialogFragment modalDialogFragment, String str, Boolean bool) {
        com.tplink.libtpinappmessaging.utils.i.g().i(gVar.e(), gVar.d(), gVar.a());
        StringBuilder sb2 = new StringBuilder();
        String str2 = f55555r;
        sb2.append(str2);
        sb2.append(" clickModalDialog, JumpUrl: ");
        sb2.append(str);
        sb2.append(" isWebPageUrl: ");
        sb2.append(bool);
        com.tplink.libtpinappmessaging.utils.j.b(sb2.toString());
        if (bool.booleanValue()) {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(parse);
            intent.addFlags(268435456);
            try {
                com.tplink.libtpinappmessaging.utils.j.b(str2 + " modal try to jump to: " + str);
                this.f55561e.startActivity(intent);
            } catch (ActivityNotFoundException e10) {
                com.tplink.libtpinappmessaging.utils.j.b(f55555r + " modal jump failed");
                e10.printStackTrace();
            }
        } else {
            l lVar = this.f55559c;
            if (lVar != null) {
                lVar.a(str);
                com.tplink.libtpinappmessaging.utils.j.b(str2 + " deepLink url:" + str);
            }
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        modalDialogFragment.dismiss();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(View view) {
        if (this.f55573q == null) {
            this.f55573q = new sb.c();
        }
        if (!this.f55573q.b(sb.d.b("com/tplink/libtpinappmessaging/dispaly/IAMDisplayImp", "lambda$displaySplashMessage$1", new Object[]{view}))) {
            CountDownTimer countDownTimer = this.f55563g;
            if (countDownTimer != null) {
                countDownTimer.onFinish();
            }
            WeakReference<View> weakReference = this.f55566j;
            if (weakReference != null && weakReference.get() != null) {
                this.f55566j.get().setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(com.tplink.libtpinappmessaging.model.f fVar, View view) {
        StringBuilder sb2;
        if (this.f55573q == null) {
            this.f55573q = new sb.c();
        }
        if (!this.f55573q.b(sb.d.b("com/tplink/libtpinappmessaging/dispaly/IAMDisplayImp", "lambda$displaySplashMessage$2", new Object[]{view}))) {
            com.tplink.libtpinappmessaging.model.i iVar = (com.tplink.libtpinappmessaging.model.i) fVar;
            if (!TextUtils.isEmpty(iVar.m())) {
                com.tplink.libtpinappmessaging.utils.i.g().i(fVar.e(), fVar.d(), fVar.a());
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(((com.tplink.libtpinappmessaging.model.i) fVar).m()));
                intent.addFlags(268435456);
                try {
                    if (this.f55557a != null) {
                        CountDownTimer countDownTimer = this.f55563g;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        WeakReference<View> weakReference = this.f55566j;
                        if (!(weakReference == null || weakReference.get() == null)) {
                            this.f55566j.get().setVisibility(8);
                        }
                        this.f55557a.onFinish();
                        this.f55557a = null;
                    }
                    com.tplink.libtpinappmessaging.utils.j.b(f55555r + " splash try to jump to: " + ((com.tplink.libtpinappmessaging.model.i) fVar).m());
                    this.f55561e.startActivity(intent);
                } catch (ActivityNotFoundException e10) {
                    e = e10;
                    sb2 = new StringBuilder();
                    sb2.append(f55555r);
                    sb2.append(" splash jump failed");
                    com.tplink.libtpinappmessaging.utils.j.b(sb2.toString());
                    e.printStackTrace();
                }
            } else if (!TextUtils.isEmpty(iVar.k())) {
                com.tplink.libtpinappmessaging.utils.i.g().i(fVar.e(), fVar.d(), fVar.a());
                try {
                    if (this.f55557a != null) {
                        CountDownTimer countDownTimer2 = this.f55563g;
                        if (countDownTimer2 != null) {
                            countDownTimer2.cancel();
                        }
                        WeakReference<View> weakReference2 = this.f55566j;
                        if (!(weakReference2 == null || weakReference2.get() == null)) {
                            this.f55566j.get().setVisibility(8);
                        }
                        this.f55557a.onFinish();
                        this.f55557a = null;
                    }
                    com.tplink.libtpinappmessaging.utils.j.b(f55555r + " splash try to jump to:" + ((com.tplink.libtpinappmessaging.model.i) fVar).k());
                    l lVar = this.f55559c;
                    if (lVar != null) {
                        lVar.a(((com.tplink.libtpinappmessaging.model.i) fVar).k());
                    }
                } catch (ActivityNotFoundException e11) {
                    e = e11;
                    sb2 = new StringBuilder();
                    sb2.append(f55555r);
                    sb2.append(" splash jump failed");
                    com.tplink.libtpinappmessaging.utils.j.b(sb2.toString());
                    e.printStackTrace();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(String str) {
        l lVar = this.f55559c;
        if (lVar != null) {
            lVar.a(str);
        }
    }

    private void d0(ViewGroup viewGroup) {
        com.tplink.libtpinappmessaging.utils.m.a().observeOn(io.reactivex.schedulers.b.b(cd.c.a())).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).safeSubscribe(new d(viewGroup));
    }

    private void e0(String str, ViewGroup viewGroup, Long l10, dd.a aVar) {
        com.tplink.libtpinappmessaging.utils.j.a("IAC -> subscribeBannerMessage:pageId=" + str);
        com.tplink.libtpinappmessaging.utils.m.a().observeOn(io.reactivex.schedulers.b.b(cd.c.a())).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).safeSubscribe(new c(str, viewGroup, l10, aVar));
    }

    private void f0() {
        com.tplink.libtpinappmessaging.utils.m.d().observeOn(io.reactivex.schedulers.b.b(cd.c.a())).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).safeSubscribe(new a());
    }

    private void g0() {
        com.tplink.libtpinappmessaging.utils.m.f().observeOn(io.reactivex.schedulers.b.b(cd.c.a())).safeSubscribe(new b());
    }

    public void b() {
        WeakReference<View> weakReference;
        if (this.f55565i && (weakReference = this.f55566j) != null && weakReference.get() != null) {
            this.f55566j.get().setVisibility(8);
        }
    }

    public boolean c() {
        DiscoverView discoverView = this.f55567k;
        if (discoverView == null || !W(discoverView)) {
            return false;
        }
        return this.f55567k.s();
    }

    public void d(ViewGroup viewGroup) {
        d0(viewGroup);
    }

    public void e(String str, ViewGroup viewGroup, Long l10) {
        e0(str, viewGroup, l10, (dd.a) null);
    }

    public void f(l lVar) {
        this.f55559c = lVar;
    }

    public void g(String str, ViewGroup viewGroup, dd.a aVar) {
        e0(str, viewGroup, 3000L, aVar);
    }

    public void h(m mVar) {
        this.f55560d = mVar;
    }

    public void i(dd.d dVar) {
        this.f55568l = dVar;
    }

    public void j(ViewGroup viewGroup) {
        this.f55571o = viewGroup;
    }

    public void k(o oVar) {
        this.f55558b = oVar;
    }

    public void l(Activity activity) {
        this.f55564h = new WeakReference<>(activity);
    }

    public void m(ViewGroup viewGroup, String str) {
        if (viewGroup != null) {
            com.tplink.libtpinappmessaging.utils.j.b(f55555r + "start Discover");
            DiscoverView a10 = DiscoverView.f55710l.a(viewGroup.getContext(), str, this.f55570n);
            this.f55567k = a10;
            a10.setDiscoveryListener(this.f55568l, new a(this));
            viewGroup.addView(this.f55567k);
        }
    }

    public void n(n nVar) {
        this.f55557a = nVar;
        g0();
    }
}

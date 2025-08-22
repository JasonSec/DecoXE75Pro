package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.quicksetup.adapter.h1;
import gk.ar;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OnboardingOcrTipSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/ar;", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/d1;", "L2", "Landroid/view/View;", "container", "v3", "q3", "onDestroyView", "<init>", "()V", "V1", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class OnboardingOcrTipSheet extends BaseMvvmModalSheet<ar> {
    @NotNull
    public static final a V1 = new a((u) null);

    /* renamed from: b2  reason: collision with root package name */
    private static final int f76575b2 = 3;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f76576i2 = 0;

    /* renamed from: v2  reason: collision with root package name */
    private static final int f76577v2 = 1;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f76578w2 = 2;

    /* renamed from: x2  reason: collision with root package name */
    private static final long f76579x2 = 2000;

    /* renamed from: y2  reason: collision with root package name */
    private static c f76580y2;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OnboardingOcrTipSheet$a;", "", "", "PAGER_COUNT", "I", "PAGE_INDEX_0", "PAGE_INDEX_1", "PAGE_INDEX_2", "", "PAGE_SLIDE_DELAY", "J", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OnboardingOcrTipSheet$b", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OnboardingOcrTipSheet f76581a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f76582b;

        b(OnboardingOcrTipSheet onboardingOcrTipSheet, Runnable runnable) {
            this.f76581a = onboardingOcrTipSheet;
            this.f76582b = runnable;
        }

        public void onPageSelected(int i10) {
            p pVar;
            String str;
            super.onPageSelected(i10);
            if (i10 == 0) {
                pVar = p.t();
                str = a.C0470a.O2;
            } else if (i10 != 1) {
                if (i10 == 2) {
                    pVar = p.t();
                    str = a.C0470a.Q2;
                }
                OnboardingOcrTipSheet.u3(this.f76581a).f80591f.removeCallbacks(this.f76582b);
                OnboardingOcrTipSheet.u3(this.f76581a).f80591f.postDelayed(this.f76582b, OnboardingOcrTipSheet.f76579x2);
            } else {
                pVar = p.t();
                str = a.C0470a.P2;
            }
            pVar.b1(str);
            OnboardingOcrTipSheet.u3(this.f76581a).f80591f.removeCallbacks(this.f76582b);
            OnboardingOcrTipSheet.u3(this.f76581a).f80591f.postDelayed(this.f76582b, OnboardingOcrTipSheet.f76579x2);
        }
    }

    public static final /* synthetic */ ar u3(OnboardingOcrTipSheet onboardingOcrTipSheet) {
        return (ar) onboardingOcrTipSheet.Y2();
    }

    /* access modifiers changed from: private */
    public static final void w3(OnboardingOcrTipSheet onboardingOcrTipSheet) {
        f0.p(onboardingOcrTipSheet, "this$0");
        ((ar) onboardingOcrTipSheet.Y2()).f80591f.setCurrentItem(((ar) onboardingOcrTipSheet.Y2()).f80591f.getCurrentItem() == 2 ? 0 : ((ar) onboardingOcrTipSheet.Y2()).f80591f.getCurrentItem() + 1);
    }

    /* access modifiers changed from: private */
    public static final void x3(OnboardingOcrTipSheet onboardingOcrTipSheet, View view) {
        if (f76580y2 == null) {
            f76580y2 = new c();
        }
        if (!f76580y2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OnboardingOcrTipSheet", "subscribeViewModel$lambda$1", new Object[]{view}))) {
            f0.p(onboardingOcrTipSheet, "this$0");
            onboardingOcrTipSheet.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.mipmap.ic_question));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_onboarding_ocr_tip));
    }

    public void onDestroyView() {
        super.onDestroyView();
        ((ar) Y2()).f80591f.removeCallbacks((Runnable) null);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        n nVar = new n(this);
        ((ar) Y2()).f80591f.setAdapter(new h1());
        ((ar) Y2()).f80591f.registerOnPageChangeCallback(new b(this, nVar));
        ((ar) Y2()).f80589d.setViewPager(((ar) Y2()).f80591f);
        ((ar) Y2()).f80587b.setOnClickListener(new o(this));
        TextView textView = ((ar) Y2()).f80590e;
        f0.o(textView, "viewBinding.guideTitle");
        g.g(textView).t();
        g.x(W0(), ((ar) Y2()).f80590e);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v3 */
    public ar G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        ar a10 = ar.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}

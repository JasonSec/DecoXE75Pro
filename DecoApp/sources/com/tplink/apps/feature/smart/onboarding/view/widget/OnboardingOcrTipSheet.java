package com.tplink.apps.feature.smart.onboarding.view.widget;

import android.os.Bundle;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.button.MaterialButton;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.adapter.g0;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y8.h2;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u001a\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\r\u001a\u00020\bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/widget/OnboardingOcrTipSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly8/h2;", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "u3", "Lkotlin/d1;", "q3", "L2", "view", "L1", "onDestroyView", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class OnboardingOcrTipSheet extends BaseMvvmModalSheet<h2> {
    private static c V1;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/smart/onboarding/view/widget/OnboardingOcrTipSheet$a", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h2 f41855a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f41856b;

        a(h2 h2Var, Runnable runnable) {
            this.f41855a = h2Var;
            this.f41856b = runnable;
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            ViewPager2 viewPager2 = this.f41855a.f52941f;
            if (viewPager2 != null) {
                viewPager2.removeCallbacks(this.f41856b);
            }
            ViewPager2 viewPager22 = this.f41855a.f52941f;
            if (viewPager22 != null) {
                viewPager22.postDelayed(this.f41856b, 2000);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/smart/onboarding/view/widget/OnboardingOcrTipSheet$b", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "Lkotlin/d1;", "i0", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TPModalBottomSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OnboardingOcrTipSheet f41857a;

        b(OnboardingOcrTipSheet onboardingOcrTipSheet) {
            this.f41857a = onboardingOcrTipSheet;
        }

        public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
            f0.p(tPModalBottomSheet, "sheet");
            this.f41857a.dismiss();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0032  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void v3(y8.h2 r4) {
        /*
            java.lang.String r0 = "$binding"
            kotlin.jvm.internal.f0.p(r4, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r4.f52941f
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x002e
            int r0 = r0.getCurrentItem()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            androidx.viewpager2.widget.ViewPager2 r3 = r4.f52941f
            androidx.recyclerview.widget.RecyclerView$Adapter r3 = r3.getAdapter()
            if (r3 == 0) goto L_0x0020
            int r3 = r3.getItemCount()
            goto L_0x0021
        L_0x0020:
            r3 = 3
        L_0x0021:
            int r3 = r3 - r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.equals(r3)
            if (r0 != r2) goto L_0x002e
            r0 = r2
            goto L_0x002f
        L_0x002e:
            r0 = r1
        L_0x002f:
            if (r0 == 0) goto L_0x0032
            goto L_0x003a
        L_0x0032:
            androidx.viewpager2.widget.ViewPager2 r0 = r4.f52941f
            int r0 = r0.getCurrentItem()
            int r1 = r0 + 1
        L_0x003a:
            androidx.viewpager2.widget.ViewPager2 r4 = r4.f52941f
            r4.setCurrentItem(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.widget.OnboardingOcrTipSheet.v3(y8.h2):void");
    }

    /* access modifiers changed from: private */
    public static final void w3(OnboardingOcrTipSheet onboardingOcrTipSheet, View view) {
        if (V1 == null) {
            V1 = new c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/widget/OnboardingOcrTipSheet", "bindView$lambda$1", new Object[]{view}))) {
            f0.p(onboardingOcrTipSheet, "this$0");
            onboardingOcrTipSheet.dismiss();
        }
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(c.h.mp_iot_ic_question));
        Boolean bool = Boolean.FALSE;
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        g2(Integer.valueOf(c.i.mp_iot_talkback_close));
        S1(Integer.valueOf(c.f.mp_iot_sheet_onboarding_ocr_tip));
        U1(bool);
        V1(new b(this));
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        ((h2) Y2()).f52941f.removeCallbacks((Runnable) null);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u3 */
    public h2 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        h2 a10 = h2.a(view);
        f0.o(a10, "bind(container)");
        TPTopBar W0 = W0();
        MaterialButton startOptionView = W0 != null ? W0.getStartOptionView() : null;
        if (startOptionView != null) {
            startOptionView.setImportantForAccessibility(2);
        }
        a aVar = new a(a10);
        a10.f52941f.setAdapter(new g0());
        a10.f52939d.setViewPager(a10.f52941f);
        a10.f52941f.registerOnPageChangeCallback(new a(a10, aVar));
        a10.f52937b.setOnClickListener(new b(this));
        return a10;
    }
}

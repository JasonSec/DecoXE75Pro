package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware;

import android.animation.Animator;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.f;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.r;
import com.airbnb.lottie.value.j;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.design.view.flow.template.g;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import sb.c;
import y8.g0;

public class CustomAnimationModalPagerFragment extends BaseMvvmFragment<g0> implements g {

    /* renamed from: p  reason: collision with root package name */
    private static final String f41308p = "CustomAnimationModalPagerFragment";

    /* renamed from: q  reason: collision with root package name */
    private static final String f41309q;

    /* renamed from: r  reason: collision with root package name */
    private static final String f41310r;

    /* renamed from: j  reason: collision with root package name */
    private String f41311j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f41312k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public b f41313l;

    /* renamed from: m  reason: collision with root package name */
    private IoTPageViewModel f41314m;

    /* renamed from: n  reason: collision with root package name */
    private e f41315n;

    /* renamed from: o  reason: collision with root package name */
    private c f41316o;

    private class b implements Animator.AnimatorListener {
        private b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(f fVar) {
            if (fVar != null) {
                ((g0) CustomAnimationModalPagerFragment.this.f28066b).f52883b.setComposition(fVar);
                ((g0) CustomAnimationModalPagerFragment.this.f28066b).f52883b.y(true);
                ((g0) CustomAnimationModalPagerFragment.this.f28066b).f52883b.l(new d("**"), l.C, new j(new r(ContextCompat.getColor(CustomAnimationModalPagerFragment.this.getContext(), c.b.iot_onboarding_bg_image_mask_color))));
                ((g0) CustomAnimationModalPagerFragment.this.f28066b).f52883b.A();
            }
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            if (CustomAnimationModalPagerFragment.this.getActivity() != null) {
                f.b.a(CustomAnimationModalPagerFragment.this.getActivity(), CustomAnimationModalPagerFragment.this.f41312k, new f(this));
            }
        }

        public void onAnimationRepeat(Animator animator) {
            if (!CustomAnimationModalPagerFragment.this.getUserVisibleHint()) {
                ((g0) CustomAnimationModalPagerFragment.this.f28066b).f52883b.n();
                ((g0) CustomAnimationModalPagerFragment.this.f28066b).f52883b.clearAnimation();
                ((g0) CustomAnimationModalPagerFragment.this.f28066b).f52883b.E(CustomAnimationModalPagerFragment.this.f41313l);
            }
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    static {
        String simpleName = CustomAnimationModalPagerFragment.class.getSimpleName();
        f41309q = simpleName + ".EXTRA_FIRST_ANIMATION_FILE";
        f41310r = simpleName + ".EXTRA_SECOND_LOOP_ANIMATION_FILE";
    }

    private void A1() {
        if (getArguments() != null) {
            this.f41314m = (IoTPageViewModel) getArguments().getParcelable("EXTRA_PAGE_VIEW_MODEL");
            Bundle arguments = getArguments();
            String str = f41309q;
            if (arguments.containsKey(str)) {
                this.f41311j = getArguments().getString(str);
            }
            Bundle arguments2 = getArguments();
            String str2 = f41310r;
            if (arguments2.containsKey(str2)) {
                this.f41312k = getArguments().getString(str2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f41316o == null) {
            this.f41316o = new sb.c();
        }
        if (!this.f41316o.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/CustomAnimationModalPagerFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            this.f41315n.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f41316o == null) {
            this.f41316o = new sb.c();
        }
        if (!this.f41316o.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/CustomAnimationModalPagerFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            this.f41315n.e();
        }
    }

    public static CustomAnimationModalPagerFragment D1(IoTPageViewModel ioTPageViewModel, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f41309q, str);
        bundle.putString(f41310r, str2);
        bundle.putParcelable("EXTRA_PAGE_VIEW_MODEL", ioTPageViewModel);
        CustomAnimationModalPagerFragment customAnimationModalPagerFragment = new CustomAnimationModalPagerFragment();
        customAnimationModalPagerFragment.setArguments(bundle);
        return customAnimationModalPagerFragment;
    }

    private void E1() {
        if (((g0) this.f28066b).f52883b != null && !TextUtils.isEmpty(this.f41311j) && !TextUtils.isEmpty(this.f41312k)) {
            ((g0) this.f28066b).f52883b.setAnimation(this.f41311j);
            ((g0) this.f28066b).f52883b.y(false);
            ((g0) this.f28066b).f52883b.l(new d("**"), l.C, new j(new r(ContextCompat.getColor(getContext(), c.b.iot_onboarding_bg_image_mask_color))));
            ((g0) this.f28066b).f52883b.i(this.f41313l);
            ((g0) this.f28066b).f52883b.A();
            ((g0) this.f28066b).f52883b.setVisibility(0);
        }
    }

    public void F(e eVar) {
        this.f41315n = eVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f41313l = new b();
        if (this.f41314m != null) {
            com.tplink.apps.feature.smart.onboarding.view.template.e eVar = new com.tplink.apps.feature.smart.onboarding.view.template.e(((g0) this.f28066b).getRoot());
            IoTPageViewModel I = new IoTPageViewModel.b(this.f41314m).X(this.f41311j).e0(new d(this)).Y(new e(this)).I();
            this.f41314m = I;
            eVar.c(I);
            E1();
        }
    }

    public boolean m() {
        this.f41315n.e();
        return true;
    }

    public void onResume() {
        super.onResume();
        E1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: z1 */
    public g0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        A1();
        return g0.d(layoutInflater, viewGroup, false);
    }
}

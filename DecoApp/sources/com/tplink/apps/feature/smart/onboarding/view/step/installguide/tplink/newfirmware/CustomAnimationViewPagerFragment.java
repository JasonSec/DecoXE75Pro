package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware;

import android.animation.Animator;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.f;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.r;
import com.airbnb.lottie.value.j;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.PagerStaticPageFragment;
import com.tplink.apps.feature.smart.onboarding.view.widget.TPLottieAnimationView;
import org.jetbrains.annotations.NotNull;

public class CustomAnimationViewPagerFragment extends PagerStaticPageFragment {

    /* renamed from: t  reason: collision with root package name */
    private static final String f41318t = "com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CustomAnimationViewPagerFragment";

    /* renamed from: u  reason: collision with root package name */
    private static final String f41319u;

    /* renamed from: v  reason: collision with root package name */
    private static final String f41320v;

    /* renamed from: p  reason: collision with root package name */
    private String f41321p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public String f41322q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public TPLottieAnimationView f41323r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public a f41324s;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(f fVar) {
            if (fVar != null) {
                CustomAnimationViewPagerFragment.this.f41323r.setComposition(fVar);
                CustomAnimationViewPagerFragment.this.f41323r.y(true);
                CustomAnimationViewPagerFragment.this.f41323r.l(new d("**"), l.C, new j(new r(ContextCompat.getColor(CustomAnimationViewPagerFragment.this.getContext(), c.b.iot_onboarding_bg_image_mask_color))));
                CustomAnimationViewPagerFragment.this.f41323r.A();
            }
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            if (CustomAnimationViewPagerFragment.this.getActivity() != null) {
                f.b.a(CustomAnimationViewPagerFragment.this.getActivity(), CustomAnimationViewPagerFragment.this.f41322q, new h(this));
            }
        }

        public void onAnimationRepeat(Animator animator) {
            if (!CustomAnimationViewPagerFragment.this.getUserVisibleHint()) {
                CustomAnimationViewPagerFragment.this.f41323r.n();
                CustomAnimationViewPagerFragment.this.f41323r.clearAnimation();
                CustomAnimationViewPagerFragment.this.f41323r.E(CustomAnimationViewPagerFragment.this.f41324s);
            }
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    static {
        String name = CustomAnimationViewPagerFragment.class.getName();
        f41319u = name + ".EXTRA_FIRST_ANIMATION_FILE";
        f41320v = name + ".EXTRA_SECOND_LOOP_ANIMATION_FILE";
    }

    private void B1() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f41319u;
            if (arguments.containsKey(str)) {
                this.f41321p = getArguments().getString(str);
            }
            Bundle arguments2 = getArguments();
            String str2 = f41320v;
            if (arguments2.containsKey(str2)) {
                this.f41322q = getArguments().getString(str2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1() {
        this.f41323r.A();
        this.f41323r.setVisibility(0);
    }

    public static CustomAnimationViewPagerFragment D1(DefaultPagerPageViewModel<IoTPageViewModel> defaultPagerPageViewModel, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f41319u, str);
        bundle.putString(f41320v, str2);
        bundle.putParcelable("EXTRA_PAGE_VIEW_MODEL", defaultPagerPageViewModel);
        CustomAnimationViewPagerFragment customAnimationViewPagerFragment = new CustomAnimationViewPagerFragment();
        customAnimationViewPagerFragment.setArguments(bundle);
        return customAnimationViewPagerFragment;
    }

    private void E1(boolean z10) {
        if (this.f41323r != null && !TextUtils.isEmpty(this.f41321p) && !TextUtils.isEmpty(this.f41322q)) {
            if (z10) {
                this.f41323r.setAnimation(this.f41321p);
                this.f41323r.y(false);
                this.f41323r.l(new d("**"), l.C, new j(new r(ContextCompat.getColor(getContext(), c.b.iot_onboarding_bg_image_mask_color))));
                this.f41323r.i(this.f41324s);
                new Handler().postDelayed(new g(this), 100);
                return;
            }
            this.f41323r.setVisibility(4);
            this.f41323r.E(this.f41324s);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public void onResume() {
        super.onResume();
        E1(true);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        B1();
        this.f41323r = (TPLottieAnimationView) view.findViewById(c.d.animation_view);
        this.f41324s = new a();
        E1(true);
    }
}

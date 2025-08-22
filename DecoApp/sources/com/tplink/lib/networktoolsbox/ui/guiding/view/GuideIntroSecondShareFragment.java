package com.tplink.lib.networktoolsbox.ui.guiding.view;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.guiding.viewModel.GuideViewModel;
import ec.a;
import gm.l;
import ic.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroSecondShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/v0;", "Lkotlin/d1;", "O0", "P0", "R0", "N0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "L0", "G0", "Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "f", "Lkotlin/p;", "M0", "()Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "mViewModel", "<init>", "()V", "g", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuideIntroSecondShareFragment extends BaseFragment<v0> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f54321g = new a((u) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final String f54322h = "lottie_files/images/guide_second/";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f54323i = "lottie_files/images/guide_second_night/";

    /* renamed from: j  reason: collision with root package name */
    private static c f54324j;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54325f = r.a(new GuideIntroSecondShareFragment$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroSecondShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroSecondShareFragment;", "a", "", "LIGHT_IMAGE_FOLDER", "Ljava/lang/String;", "NIGHT_IMAGE_FOLDER", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final GuideIntroSecondShareFragment a() {
            return new GuideIntroSecondShareFragment();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroSecondShareFragment$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GuideIntroSecondShareFragment f54326a;

        b(GuideIntroSecondShareFragment guideIntroSecondShareFragment) {
            this.f54326a = guideIntroSecondShareFragment;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animation");
            this.f54326a.M0().getLottieAnimReady().q(Boolean.TRUE);
        }
    }

    public static final /* synthetic */ v0 J0(GuideIntroSecondShareFragment guideIntroSecondShareFragment) {
        return (v0) guideIntroSecondShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final GuideViewModel M0() {
        return (GuideViewModel) this.f54325f.getValue();
    }

    private final void N0() {
        String str;
        ((v0) u0()).f66874c.i(new b(this));
        ((v0) u0()).f66874c.n();
        LottieAnimationView lottieAnimationView = ((v0) u0()).f66874c;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        if (ExtensionKt.I(requireContext)) {
            lottieAnimationView.setImageAssetsFolder(f54323i);
            str = "lottie_files/guide_second_anim_night.json";
        } else {
            lottieAnimationView.setImageAssetsFolder(f54322h);
            str = "lottie_files/guide_second_anim.json";
        }
        lottieAnimationView.setAnimation(str);
        ((v0) u0()).f66874c.A();
    }

    private final void O0() {
        N0();
        P0();
        ((v0) u0()).f66877f.sendAccessibilityEvent(8);
        sk.c.k().v(a.b.f65998d, "ActionEnter", a.c.f66038o);
    }

    private final void P0() {
        ((v0) u0()).f66875d.setOnClickListener(new k(this));
    }

    /* access modifiers changed from: private */
    public static final void Q0(GuideIntroSecondShareFragment guideIntroSecondShareFragment, View view) {
        if (f54324j == null) {
            f54324j = new c();
        }
        if (!f54324j.b(d.b("com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroSecondShareFragment", "setOnClickListener$lambda$0", new Object[]{view}))) {
            f0.p(guideIntroSecondShareFragment, "this$0");
            ExtensionKt.L(guideIntroSecondShareFragment, c.i.action_guideIntroSecondShareFragment_to_guideIntroThirdShareFragment);
            sk.c.k().v(a.b.f65998d, a.C0487a.f65953e, a.c.f66039p);
        }
    }

    private final void R0() {
        M0().getLottieAnimReady().j(this, new j(new GuideIntroSecondShareFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void S0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        O0();
        R0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L0 */
    public v0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        v0 d10 = v0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}

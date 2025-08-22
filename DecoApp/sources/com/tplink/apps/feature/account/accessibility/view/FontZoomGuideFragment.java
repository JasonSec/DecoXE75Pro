package com.tplink.apps.feature.account.accessibility.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.account.accessibility.c;
import com.tplink.apps.feature.account.accessibility.viewmodel.AccessibilitySettingsViewModel;
import h7.b;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014R\u001b\u0010\u0011\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/feature/account/accessibility/view/FontZoomGuideFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lh7/b;", "Lkotlin/d1;", "u3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "s3", "q3", "Lcom/tplink/apps/feature/account/accessibility/viewmodel/AccessibilitySettingsViewModel;", "V1", "Lkotlin/p;", "t3", "()Lcom/tplink/apps/feature/account/accessibility/viewmodel/AccessibilitySettingsViewModel;", "mViewModel", "<init>", "()V", "b2", "a", "accessibility_release"}, k = 1, mv = {1, 7, 1})
public final class FontZoomGuideFragment extends BaseMvvmModalSheet<b> {
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public static final a f29844b2 = new a((u) null);
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public static final String f29845i2 = "AppDynamicFontSizeGuideBottomFragment";
    @NotNull
    private final p V1 = FragmentViewModelLazyKt.h(this, n0.d(AccessibilitySettingsViewModel.class), new FontZoomGuideFragment$special$$inlined$activityViewModels$default$1(this), new FontZoomGuideFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new FontZoomGuideFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/account/accessibility/view/FontZoomGuideFragment$a;", "", "Lcom/tplink/apps/feature/account/accessibility/view/FontZoomGuideFragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "accessibility_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FontZoomGuideFragment a() {
            return new FontZoomGuideFragment();
        }
    }

    private final AccessibilitySettingsViewModel t3() {
        return (AccessibilitySettingsViewModel) this.V1.getValue();
    }

    private final void u3() {
        PAGView pAGView = ((b) Y2()).f33176c;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        pAGView.setComposition(b7.a.j(requireContext, t3().i()));
        pAGView.setRepeatCount(1);
        pAGView.play();
        PAGView pAGView2 = ((b) Y2()).f33177d;
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        pAGView2.setComposition(b7.a.j(requireContext2, t3().j()));
        pAGView2.setRepeatCount(1);
        pAGView2.play();
    }

    @JvmStatic
    @NotNull
    public static final FontZoomGuideFragment v3() {
        return f29844b2.a();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.b.md_ad_fragment_font_zoom_guide));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(c.k.common_close));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        u3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: s3 */
    public b G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        b a10 = b.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}

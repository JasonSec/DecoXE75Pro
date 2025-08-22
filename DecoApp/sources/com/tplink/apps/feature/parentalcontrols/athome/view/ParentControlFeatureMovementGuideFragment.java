package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeContainerActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import g8.k1;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\fH\u0014J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\b\u0010\u0010\u001a\u00020\u0004H\u0014J\b\u0010\u0011\u001a\u00020\u0004H\u0014J\b\u0010\u0012\u001a\u00020\u0004H\u0014J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/view/ParentControlFeatureMovementGuideFragment;", "Lcom/tplink/apps/feature/parentalcontrols/athome/view/base/AtHomeBaseModalSheet;", "Lg8/k1;", "Lcom/tplink/apps/feature/parentalcontrols/athome/viewmodel/AtHomeProfileDetailViewModel;", "Lkotlin/d1;", "F3", "E3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "D3", "Ljava/lang/Class;", "u3", "L2", "y3", "t3", "x3", "z3", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "", "i2", "Z", "isWeb", "<init>", "()V", "v2", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class ParentControlFeatureMovementGuideFragment extends AtHomeBaseModalSheet<k1, AtHomeProfileDetailViewModel> {
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    public static final a f36217v2 = new a((u) null);
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    private static final String f36218w2 = "is_website";

    /* renamed from: x2  reason: collision with root package name */
    private static c f36219x2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f36220i2;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/view/ParentControlFeatureMovementGuideFragment$a;", "", "", "ownerId", "", "isWeb", "Lcom/tplink/apps/feature/parentalcontrols/athome/view/ParentControlFeatureMovementGuideFragment;", "a", "IS_WEB", "Ljava/lang/String;", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ParentControlFeatureMovementGuideFragment a(@NotNull String str, boolean z10) {
            f0.p(str, "ownerId");
            Bundle bundle = new Bundle();
            bundle.putString(AtHomeBaseActivity.S, str);
            bundle.putBoolean(ParentControlFeatureMovementGuideFragment.f36218w2, z10);
            ParentControlFeatureMovementGuideFragment parentControlFeatureMovementGuideFragment = new ParentControlFeatureMovementGuideFragment();
            parentControlFeatureMovementGuideFragment.setArguments(bundle);
            return parentControlFeatureMovementGuideFragment;
        }
    }

    private final void E3() {
        ((AtHomeProfileDetailViewModel) this.V1).V1();
        Intent intent = new Intent(requireContext(), AtHomeContainerActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.f36482b2);
        intent.putExtra("page_state", 17);
        startActivity(intent);
        dismiss();
    }

    private final void F3() {
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        S1(Integer.valueOf(c.e.mp_hs_sheet_parent_control_block_feature_movement_guide));
        u2(Integer.valueOf(c.C0330c.mp_hs_svg_upgrade));
        Boolean bool = Boolean.FALSE;
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        g2(Integer.valueOf(c.k.common_close));
        C2(Integer.valueOf(c.h.mp_hs_parent_control_upgrade_title));
        E2(TPTopBar.TitleViewType.TITLE_START);
        U1(bool);
        V1(new e0());
    }

    /* access modifiers changed from: private */
    public static final void G3(TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "it");
        tPModalBottomSheet.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void H3(ParentControlFeatureMovementGuideFragment parentControlFeatureMovementGuideFragment, View view) {
        f0.p(parentControlFeatureMovementGuideFragment, "this$0");
        parentControlFeatureMovementGuideFragment.E3();
    }

    /* access modifiers changed from: private */
    public static final void I3(ParentControlFeatureMovementGuideFragment parentControlFeatureMovementGuideFragment, View view) {
        if (f36219x2 == null) {
            f36219x2 = new sb.c();
        }
        if (!f36219x2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlFeatureMovementGuideFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(parentControlFeatureMovementGuideFragment, "this$0");
            parentControlFeatureMovementGuideFragment.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D3 */
    public k1 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        k1 a10 = k1.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        F3();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        ((AtHomeProfileDetailViewModel) this.V1).V1();
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void t3() {
        if (getArguments() != null && requireArguments().containsKey(f36218w2)) {
            this.f36220i2 = requireArguments().getBoolean(f36218w2);
            this.f36482b2 = requireArguments().getString(AtHomeBaseActivity.S);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void x3() {
        if (this.f36220i2) {
            ((k1) Y2()).f47373d.setVisibility(0);
            TextView textView = ((k1) Y2()).f47373d;
            com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            textView.setText(H.r(requireContext, c.h.mp_hs_parent_control_homecare_insight_block_moved_website, S2(c.h.parent_control_blocked_apps), true, M2(16842907), M2(b.c.textColorLinkVariant), new f0(this)));
            ((k1) Y2()).f47373d.setMovementMethod(com.tplink.apps.extensions.spannable.a.f29779a.I());
        }
        ((k1) Y2()).f47374e.setOnClickListener(new g0(this));
    }

    /* access modifiers changed from: protected */
    public void y3() {
        Fragment requireParentFragment = requireParentFragment();
        f0.o(requireParentFragment, "requireParentFragment()");
        this.V1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u) new w0(requireParentFragment).a(AtHomeProfileDetailViewModel.class);
    }

    /* access modifiers changed from: protected */
    public void z3() {
    }
}

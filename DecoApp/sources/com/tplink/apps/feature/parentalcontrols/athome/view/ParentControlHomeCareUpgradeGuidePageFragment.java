package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.tplink.apps.architecture.BaseMvvmFragment;
import g8.i1;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0016J&\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/view/ParentControlHomeCareUpgradeGuidePageFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lg8/i1;", "Lkotlin/d1;", "p1", "q1", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "o1", "l1", "", "j", "Ljava/lang/String;", "mContentTag", "<init>", "()V", "k", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class ParentControlHomeCareUpgradeGuidePageFragment extends BaseMvvmFragment<i1> {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f36233k = new a((u) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f36234l = "content_filtering_introduction";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f36235m = "time_management_introduction";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final String f36236n = "detailed_statistics_introduction";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final String f36237o = "start_free_trail";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final String f36238p = "page_content";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private String f36239j = f36234l;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/view/ParentControlHomeCareUpgradeGuidePageFragment$a;", "", "", "pageContentTag", "Lcom/tplink/apps/feature/parentalcontrols/athome/view/ParentControlHomeCareUpgradeGuidePageFragment;", "a", "CONTENT_FILTERING_INTRODUCTION_TAG", "Ljava/lang/String;", "DETAILED_STATISTICS_INTRODUCTION_TAG", "PAGE_TAG", "START_FREE_TRAIL_TAG", "TIME_MANAGEMENT_INTRODUCTION_TAG", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ParentControlHomeCareUpgradeGuidePageFragment a(@Nullable String str) {
            Bundle bundle = new Bundle();
            bundle.putString(ParentControlHomeCareUpgradeGuidePageFragment.f36238p, str);
            ParentControlHomeCareUpgradeGuidePageFragment parentControlHomeCareUpgradeGuidePageFragment = new ParentControlHomeCareUpgradeGuidePageFragment();
            parentControlHomeCareUpgradeGuidePageFragment.setArguments(bundle);
            return parentControlHomeCareUpgradeGuidePageFragment;
        }
    }

    private final void p1() {
        if (getArguments() != null && requireArguments().containsKey(f36238p)) {
            String string = requireArguments().getString(f36238p, f36234l);
            f0.o(string, "requireArguments().getSt…DUCTION_TAG\n            )");
            this.f36239j = string;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void q1() {
        /*
            r2 = this;
            java.lang.String r0 = r2.f36239j
            int r1 = r0.hashCode()
            switch(r1) {
                case -436136107: goto L_0x0097;
                case 294882087: goto L_0x0069;
                case 1260261156: goto L_0x003b;
                case 1942964848: goto L_0x000b;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x009d
        L_0x000b:
            java.lang.String r1 = "start_free_trail"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0015
            goto L_0x009d
        L_0x0015:
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            com.tplink.design.text.TPTextView r0 = r0.f47331d
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_try_new_feature
            r0.setText(r1)
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            android.widget.TextView r0 = r0.f47329b
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_upgrade_feature_start_free_trail_detail
            r0.setText(r1)
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            android.widget.ImageView r0 = r0.f47330c
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.mp_hs_svg_start_your_free_trial
            goto L_0x00c1
        L_0x003b:
            java.lang.String r1 = "time_management_introduction"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0044
            goto L_0x009d
        L_0x0044:
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            com.tplink.design.text.TPTextView r0 = r0.f47331d
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_upgrade_feature_time_management
            r0.setText(r1)
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            android.widget.TextView r0 = r0.f47329b
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_upgrade_feature_time_management_detail
            r0.setText(r1)
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            android.widget.ImageView r0 = r0.f47330c
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.mp_hs_svg_more_flexible_time_management
            goto L_0x00c1
        L_0x0069:
            java.lang.String r1 = "detailed_statistics_introduction"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0072
            goto L_0x009d
        L_0x0072:
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            com.tplink.design.text.TPTextView r0 = r0.f47331d
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_upgrade_feature_statistics
            r0.setText(r1)
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            android.widget.TextView r0 = r0.f47329b
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_upgrade_feature_statistics_detail
            r0.setText(r1)
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            android.widget.ImageView r0 = r0.f47330c
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.mp_hs_svg_more_detailed_statistics
            goto L_0x00c1
        L_0x0097:
            java.lang.String r1 = "content_filtering_introduction"
            boolean r0 = r0.equals(r1)
        L_0x009d:
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            com.tplink.design.text.TPTextView r0 = r0.f47331d
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_upgrade_feature_filter
            r0.setText(r1)
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            android.widget.TextView r0 = r0.f47329b
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_upgrade_feature_filter_detail
            r0.setText(r1)
            t1.c r0 = r2.N0()
            g8.i1 r0 = (g8.i1) r0
            android.widget.ImageView r0 = r0.f47330c
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.mp_hs_svg_enhanced_content_filtering
        L_0x00c1:
            r0.setImageResource(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlHomeCareUpgradeGuidePageFragment.q1():void");
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        q1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: o1 */
    public i1 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        p1();
        return i1.c(getLayoutInflater());
    }

    public void onStart() {
        super.onStart();
        super.onStart();
        ViewParent parent = ((i1) N0()).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }
}

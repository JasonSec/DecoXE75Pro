package i8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.list.TPListSectionView;
import t1.c;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48091a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f48092b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48093c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f48094d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48095e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f48096f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f48097g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f48098h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f48099i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48100j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f48101k;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView, @NonNull RecyclerView recyclerView2, @NonNull TPListSectionView tPListSectionView2, @NonNull RecyclerView recyclerView3, @NonNull TPListSectionView tPListSectionView3, @NonNull TextView textView2, @NonNull g gVar) {
        this.f48091a = constraintLayout;
        this.f48092b = fragmentContainerView;
        this.f48093c = recyclerView;
        this.f48094d = tPListSectionView;
        this.f48095e = textView;
        this.f48096f = recyclerView2;
        this.f48097g = tPListSectionView2;
        this.f48098h = recyclerView3;
        this.f48099i = tPListSectionView3;
        this.f48100j = textView2;
        this.f48101k = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0063, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static i8.m a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.advanced_ll
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            androidx.fragment.app.FragmentContainerView r4 = (androidx.fragment.app.FragmentContainerView) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.app_management_rv
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.app_management_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            com.tplink.design.list.TPListSectionView r6 = (com.tplink.design.list.TPListSectionView) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.restricted_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.system_permissions_rv
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            if (r8 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.system_permissions_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            com.tplink.design.list.TPListSectionView r9 = (com.tplink.design.list.TPListSectionView) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.system_tools_rv
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
            if (r10 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.system_tools_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            com.tplink.design.list.TPListSectionView r11 = (com.tplink.design.list.TPListSectionView) r11
            if (r11 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.tips_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r12 = r1
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.toolbar
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            a7.g r13 = a7.g.a(r1)
            i8.m r0 = new i8.m
            r3 = r14
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L_0x0079:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.m.a(android.view.View):i8.m");
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_on_the_go_system_manage, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48091a;
    }
}

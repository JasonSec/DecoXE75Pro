package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.searchview.TPSearchBar;
import t1.c;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48543a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f48544b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final View f48545c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f48546d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48547e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f48548f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Layer f48549g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialDivider f48550h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48551i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48552j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f48553k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSearchBar f48554l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPListSectionView f48555m;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull View view, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull Layer layer, @NonNull MaterialDivider materialDivider, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TPSearchBar tPSearchBar, @NonNull TPListSectionView tPListSectionView) {
        this.f48543a = constraintLayout;
        this.f48544b = group;
        this.f48545c = view;
        this.f48546d = tPBlankView;
        this.f48547e = textView;
        this.f48548f = recyclerView;
        this.f48549g = layer;
        this.f48550h = materialDivider;
        this.f48551i = textView2;
        this.f48552j = textView3;
        this.f48553k = imageView;
        this.f48554l = tPSearchBar;
        this.f48555m = tPListSectionView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.anchor_view;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k8.m a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.advanced_gone_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            androidx.constraintlayout.widget.Group r5 = (androidx.constraintlayout.widget.Group) r5
            if (r5 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.anchor_view
            android.view.View r6 = t1.d.a(r0, r1)
            if (r6 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.blank_view
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.blank.TPBlankView r7 = (com.tplink.design.blank.TPBlankView) r7
            if (r7 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.block_num_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.category_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            if (r9 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.cl_filter
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            androidx.constraintlayout.helper.widget.Layer r10 = (androidx.constraintlayout.helper.widget.Layer) r10
            if (r10 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.divider
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.divider.MaterialDivider r11 = (com.tplink.design.divider.MaterialDivider) r11
            if (r11 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.empty_data_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.filtered_by_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.filtered_select_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.ImageView r14 = (android.widget.ImageView) r14
            if (r14 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.search_bar
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.searchview.TPSearchBar r15 = (com.tplink.design.searchview.TPSearchBar) r15
            if (r15 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.sv_apps
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPListSectionView r16 = (com.tplink.design.list.TPListSectionView) r16
            if (r16 == 0) goto L_0x008e
            k8.m r1 = new k8.m
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r1
        L_0x008e:
            android.content.res.Resources r0 = r17.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.m.a(android.view.View):k8.m");
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_select_app, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48543a;
    }
}

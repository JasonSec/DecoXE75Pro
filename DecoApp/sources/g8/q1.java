package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class q1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47517a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f47518b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final View f47519c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f47520d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47521e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f47522f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialDivider f47523g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f47524h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f47525i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageButton f47526j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Layer f47527k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSearchBar f47528l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPUnderlineButton f47529m;

    private q1(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull View view, @NonNull TPTextView tPTextView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull MaterialDivider materialDivider, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageButton imageButton, @NonNull Layer layer, @NonNull TPSearchBar tPSearchBar, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f47517a = constraintLayout;
        this.f47518b = group;
        this.f47519c = view;
        this.f47520d = tPTextView;
        this.f47521e = textView;
        this.f47522f = recyclerView;
        this.f47523g = materialDivider;
        this.f47524h = textView2;
        this.f47525i = textView3;
        this.f47526j = imageButton;
        this.f47527k = layer;
        this.f47528l = tPSearchBar;
        this.f47529m = tPUnderlineButton;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.anchor_view;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.q1 a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.advanced_gone_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            androidx.constraintlayout.widget.Group r5 = (androidx.constraintlayout.widget.Group) r5
            if (r5 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.anchor_view
            android.view.View r6 = t1.d.a(r0, r1)
            if (r6 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.apps_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.text.TPTextView r7 = (com.tplink.design.text.TPTextView) r7
            if (r7 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.block_num_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            if (r9 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.divider
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.divider.MaterialDivider r10 = (com.tplink.design.divider.MaterialDivider) r10
            if (r10 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.empty_data_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.filtered_by_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.filtered_select_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.ImageButton r13 = (android.widget.ImageButton) r13
            if (r13 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.layer_filter
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            androidx.constraintlayout.helper.widget.Layer r14 = (androidx.constraintlayout.helper.widget.Layer) r14
            if (r14 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.search_bar
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.searchview.TPSearchBar r15 = (com.tplink.design.searchview.TPSearchBar) r15
            if (r15 == 0) goto L_0x008e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.select_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.button.TPUnderlineButton r16 = (com.tplink.design.button.TPUnderlineButton) r16
            if (r16 == 0) goto L_0x008e
            g8.q1 r1 = new g8.q1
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
        throw new UnsupportedOperationException("Method not decompiled: g8.q1.a(android.view.View):g8.q1");
    }

    @NonNull
    public static q1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_dpi_select_app, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47517a;
    }
}

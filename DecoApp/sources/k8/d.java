package k8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48416a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f48417b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48418c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f48419d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f48420e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f48421f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f48422g;

    private d(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull g gVar) {
        this.f48416a = constraintLayout;
        this.f48417b = tPBlankView;
        this.f48418c = textView;
        this.f48419d = tPConstraintCardView;
        this.f48420e = recyclerView;
        this.f48421f = tPListSectionView;
        this.f48422g = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k8.d a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.blank_view
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            com.tplink.design.blank.TPBlankView r4 = (com.tplink.design.blank.TPBlankView) r4
            if (r4 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.client_acceleration_content
            android.view.View r1 = t1.d.a(r10, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.client_list_card
            android.view.View r1 = t1.d.a(r10, r0)
            r6 = r1
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.client_selected_rv
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            if (r7 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.client_subtitle
            android.view.View r1 = t1.d.a(r10, r0)
            r8 = r1
            com.tplink.design.list.TPListSectionView r8 = (com.tplink.design.list.TPListSectionView) r8
            if (r8 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x004d
            a7.g r9 = a7.g.a(r1)
            k8.d r0 = new k8.d
            r3 = r10
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        L_0x004d:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.d.a(android.view.View):k8.d");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_client_acceleration, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48416a;
    }
}

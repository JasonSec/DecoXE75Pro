package i8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48006a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f48007b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f48008c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f48009d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f48010e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f48011f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f48012g;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull g gVar) {
        this.f48006a = constraintLayout;
        this.f48007b = tPConstraintCardView;
        this.f48008c = tPConstraintCardView2;
        this.f48009d = tPSingleLineItemView;
        this.f48010e = tPTwoLineItemView;
        this.f48011f = tPTwoLineItemView2;
        this.f48012g = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static i8.c a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.device_info_card
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.device_name_card
            android.view.View r1 = t1.d.a(r10, r0)
            r5 = r1
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.item_device_name
            android.view.View r1 = t1.d.a(r10, r0)
            r6 = r1
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.item_model_name
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            if (r7 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.item_os_version
            android.view.View r1 = t1.d.a(r10, r0)
            r8 = r1
            com.tplink.design.list.TPTwoLineItemView r8 = (com.tplink.design.list.TPTwoLineItemView) r8
            if (r8 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.toolbar
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x004d
            a7.g r9 = a7.g.a(r1)
            i8.c r0 = new i8.c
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
        throw new UnsupportedOperationException("Method not decompiled: i8.c.a(android.view.View):i8.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.activity_on_the_go_client, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48006a;
    }
}

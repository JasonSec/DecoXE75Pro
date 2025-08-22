package k7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33735a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f33736b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final NestedScrollView f33737c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f33738d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f33739e;

    private l(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull NestedScrollView nestedScrollView, @NonNull g gVar, @NonNull TPTextView tPTextView) {
        this.f33735a = constraintLayout;
        this.f33736b = recyclerView;
        this.f33737c = nestedScrollView;
        this.f33738d = gVar;
        this.f33739e = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0016, code lost:
        r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mp_toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k7.l a(@androidx.annotation.NonNull android.view.View r8) {
        /*
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.device_type_rv
            android.view.View r1 = t1.d.a(r8, r0)
            r4 = r1
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            if (r4 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.more_nsv
            android.view.View r1 = t1.d.a(r8, r0)
            r5 = r1
            androidx.core.widget.NestedScrollView r5 = (androidx.core.widget.NestedScrollView) r5
            if (r5 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mp_toolbar
            android.view.View r1 = t1.d.a(r8, r0)
            if (r1 == 0) goto L_0x0037
            a7.g r6 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.title_tv
            android.view.View r1 = t1.d.a(r8, r0)
            r7 = r1
            com.tplink.design.text.TPTextView r7 = (com.tplink.design.text.TPTextView) r7
            if (r7 == 0) goto L_0x0037
            k7.l r0 = new k7.l
            r3 = r8
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        L_0x0037:
            android.content.res.Resources r8 = r8.getResources()
            java.lang.String r8 = r8.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r8 = r1.concat(r8)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k7.l.a(android.view.View):k7.l");
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_fragment_mounting_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33735a;
    }
}

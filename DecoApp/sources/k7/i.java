package k7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33718a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final NestedScrollView f33719b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f33720c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f33721d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f33722e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33723f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f33724g;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull g gVar, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f33718a = constraintLayout;
        this.f33719b = nestedScrollView;
        this.f33720c = recyclerView;
        this.f33721d = gVar;
        this.f33722e = button;
        this.f33723f = textView;
        this.f33724g = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0016, code lost:
        r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mp_toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k7.i a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.more_nsv
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            androidx.core.widget.NestedScrollView r4 = (androidx.core.widget.NestedScrollView) r4
            if (r4 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mounting_detail_rv
            android.view.View r1 = t1.d.a(r10, r0)
            r5 = r1
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            if (r5 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mp_toolbar
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x004d
            a7.g r6 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.next_btn
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.note_tv
            android.view.View r1 = t1.d.a(r10, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.title_tv
            android.view.View r1 = t1.d.a(r10, r0)
            r9 = r1
            com.tplink.design.text.TPTextView r9 = (com.tplink.design.text.TPTextView) r9
            if (r9 == 0) goto L_0x004d
            k7.i r0 = new k7.i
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
        throw new UnsupportedOperationException("Method not decompiled: k7.i.a(android.view.View):k7.i");
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_fragment_mount_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33718a;
    }
}

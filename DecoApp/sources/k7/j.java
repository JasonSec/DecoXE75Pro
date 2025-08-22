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

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33725a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f33726b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final NestedScrollView f33727c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33728d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f33729e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f33730f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f33731g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f33732h;

    private j(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull Button button, @NonNull g gVar, @NonNull Button button2, @NonNull TPTextView tPTextView) {
        this.f33725a = constraintLayout;
        this.f33726b = recyclerView;
        this.f33727c = nestedScrollView;
        this.f33728d = textView;
        this.f33729e = button;
        this.f33730f = gVar;
        this.f33731g = button2;
        this.f33732h = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mp_toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k7.j a(@androidx.annotation.NonNull android.view.View r11) {
        /*
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.device_type_rv
            android.view.View r1 = t1.d.a(r11, r0)
            r4 = r1
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            if (r4 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.more_nsv
            android.view.View r1 = t1.d.a(r11, r0)
            r5 = r1
            androidx.core.widget.NestedScrollView r5 = (androidx.core.widget.NestedScrollView) r5
            if (r5 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mount_note
            android.view.View r1 = t1.d.a(r11, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mounted_btn
            android.view.View r1 = t1.d.a(r11, r0)
            r7 = r1
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.mp_toolbar
            android.view.View r1 = t1.d.a(r11, r0)
            if (r1 == 0) goto L_0x0058
            a7.g r8 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.skip_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r9 = r1
            android.widget.Button r9 = (android.widget.Button) r9
            if (r9 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.title_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r10 = r1
            com.tplink.design.text.TPTextView r10 = (com.tplink.design.text.TPTextView) r10
            if (r10 == 0) goto L_0x0058
            k7.j r0 = new k7.j
            r3 = r11
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L_0x0058:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k7.j.a(android.view.View):k7.j");
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_fragment_mount_place, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33725a;
    }
}

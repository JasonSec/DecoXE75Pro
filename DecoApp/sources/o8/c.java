package o8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.text.TPTextView;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49279a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final NestedScrollView f49280b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLoadingIndicator f49281c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f49282d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f49283e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f49284f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPIndeterminateProgressButton f49285g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPRefreshLayout f49286h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f49287i;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull NestedScrollView nestedScrollView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPBlankView tPBlankView, @NonNull TPTextView tPTextView, @NonNull RecyclerView recyclerView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull g gVar) {
        this.f49279a = constraintLayout;
        this.f49280b = nestedScrollView;
        this.f49281c = tPLoadingIndicator;
        this.f49282d = tPBlankView;
        this.f49283e = tPTextView;
        this.f49284f = recyclerView;
        this.f49285g = tPIndeterminateProgressButton;
        this.f49286h = tPRefreshLayout;
        this.f49287i = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004d, code lost:
        r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static o8.c a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.function_off_nv
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            androidx.core.widget.NestedScrollView r4 = (androidx.core.widget.NestedScrollView) r4
            if (r4 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.loading_indicator
            android.view.View r1 = t1.d.a(r12, r0)
            r5 = r1
            com.tplink.design.indicator.TPLoadingIndicator r5 = (com.tplink.design.indicator.TPLoadingIndicator) r5
            if (r5 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.protection_off_bv
            android.view.View r1 = t1.d.a(r12, r0)
            r6 = r1
            com.tplink.design.blank.TPBlankView r6 = (com.tplink.design.blank.TPBlankView) r6
            if (r6 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.protection_off_title
            android.view.View r1 = t1.d.a(r12, r0)
            r7 = r1
            com.tplink.design.text.TPTextView r7 = (com.tplink.design.text.TPTextView) r7
            if (r7 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.protection_rv
            android.view.View r1 = t1.d.a(r12, r0)
            r8 = r1
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            if (r8 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.protection_turn_on_btn
            android.view.View r1 = t1.d.a(r12, r0)
            r9 = r1
            com.tplink.design.button.TPIndeterminateProgressButton r9 = (com.tplink.design.button.TPIndeterminateProgressButton) r9
            if (r9 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.refresh_layout
            android.view.View r1 = t1.d.a(r12, r0)
            r10 = r1
            com.tplink.design.layout.TPRefreshLayout r10 = (com.tplink.design.layout.TPRefreshLayout) r10
            if (r10 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.toolbar
            android.view.View r1 = t1.d.a(r12, r0)
            if (r1 == 0) goto L_0x0063
            a7.g r11 = a7.g.a(r1)
            o8.c r0 = new o8.c
            r3 = r12
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L_0x0063:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.c.a(android.view.View):o8.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.activity_antivirus_security_type, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49279a;
    }
}

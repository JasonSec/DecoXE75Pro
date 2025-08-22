package j8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.scaffold.c;
import com.tplink.design.text.TPTextView;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48241a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48242b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f48243c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f48244d;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull g gVar, @NonNull TPTextView tPTextView) {
        this.f48241a = constraintLayout;
        this.f48242b = imageView;
        this.f48243c = gVar;
        this.f48244d = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.scaffold.c.b.top_bar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j8.c a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.scaffold.c.b.iv_parent_control_guide
            android.view.View r1 = t1.d.a(r4, r0)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L_0x0029
            int r0 = com.tplink.apps.feature.parentalcontrols.scaffold.c.b.top_bar
            android.view.View r2 = t1.d.a(r4, r0)
            if (r2 == 0) goto L_0x0029
            a7.g r0 = a7.g.a(r2)
            int r2 = com.tplink.apps.feature.parentalcontrols.scaffold.c.b.tv_parent_control_title
            android.view.View r3 = t1.d.a(r4, r2)
            com.tplink.design.text.TPTextView r3 = (com.tplink.design.text.TPTextView) r3
            if (r3 == 0) goto L_0x0028
            j8.c r2 = new j8.c
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r2.<init>(r4, r1, r0, r3)
            return r2
        L_0x0028:
            r0 = r2
        L_0x0029:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j8.c.a(android.view.View):j8.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0335c.fragment_parent_control_user_not_match, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48241a;
    }
}

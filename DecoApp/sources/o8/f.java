package o8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49332a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f49333b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f49334c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49335d;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull g gVar, @NonNull TextView textView) {
        this.f49332a = constraintLayout;
        this.f49333b = imageView;
        this.f49334c = gVar;
        this.f49335d = textView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.top_bar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static o8.f a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.iv_guide
            android.view.View r1 = t1.d.a(r4, r0)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L_0x0029
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.top_bar
            android.view.View r2 = t1.d.a(r4, r0)
            if (r2 == 0) goto L_0x0029
            a7.g r0 = a7.g.a(r2)
            int r2 = com.tplink.apps.feature.security.homeshield.c.C0341c.tv_title
            android.view.View r3 = t1.d.a(r4, r2)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0028
            o8.f r2 = new o8.f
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
        throw new UnsupportedOperationException("Method not decompiled: o8.f.a(android.view.View):o8.f");
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_antivirus_user_not_match, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49332a;
    }
}

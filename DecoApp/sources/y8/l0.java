package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class l0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53026a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f53027b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53028c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PAGView f53029d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f53030e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialToolbar f53031f;

    private l0(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull TextView textView, @NonNull PAGView pAGView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialToolbar materialToolbar) {
        this.f53026a = constraintLayout;
        this.f53027b = appBarLayout;
        this.f53028c = textView;
        this.f53029d = pAGView;
        this.f53030e = constraintLayout2;
        this.f53031f = materialToolbar;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        int i10 = c.d.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
        if (appBarLayout != null) {
            i10 = c.d.bottom_tip;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.pag_view;
                PAGView pAGView = (PAGView) d.a(view, i10);
                if (pAGView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = c.d.toolbar;
                    MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                    if (materialToolbar != null) {
                        return new l0(constraintLayout, appBarLayout, textView, pAGView, constraintLayout, materialToolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_matter_device_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53026a;
    }
}

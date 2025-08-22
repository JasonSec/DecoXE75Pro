package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class a0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52700a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f52701b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52702c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RelativeLayout f52703d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialToolbar f52704e;

    private a0(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout, @NonNull MaterialToolbar materialToolbar) {
        this.f52700a = constraintLayout;
        this.f52701b = appBarLayout;
        this.f52702c = textView;
        this.f52703d = relativeLayout;
        this.f52704e = materialToolbar;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        int i10 = c.d.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
        if (appBarLayout != null) {
            i10 = c.d.bottom_tip;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.qs_pag_view;
                RelativeLayout relativeLayout = (RelativeLayout) d.a(view, i10);
                if (relativeLayout != null) {
                    i10 = c.d.toolbar;
                    MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                    if (materialToolbar != null) {
                        return new a0((ConstraintLayout) view, appBarLayout, textView, relativeLayout, materialToolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_qs_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52700a;
    }
}

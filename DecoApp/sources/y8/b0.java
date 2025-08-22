package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52741a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f52742b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f52743c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52744d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PAGView f52745e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialToolbar f52746f;

    private b0(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull Button button, @NonNull TextView textView, @NonNull PAGView pAGView, @NonNull MaterialToolbar materialToolbar) {
        this.f52741a = constraintLayout;
        this.f52742b = appBarLayout;
        this.f52743c = button;
        this.f52744d = textView;
        this.f52745e = pAGView;
        this.f52746f = materialToolbar;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        int i10 = c.d.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
        if (appBarLayout != null) {
            i10 = c.d.bottom_button;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.d.bottom_tip;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.pag_view;
                    PAGView pAGView = (PAGView) d.a(view, i10);
                    if (pAGView != null) {
                        i10 = c.d.toolbar;
                        MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                        if (materialToolbar != null) {
                            return new b0((ConstraintLayout) view, appBarLayout, button, textView, pAGView, materialToolbar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52741a;
    }
}

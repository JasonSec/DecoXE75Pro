package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class a9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f80469a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f80470b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final e8 f80471c;

    private a9(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull e8 e8Var) {
        this.f80469a = coordinatorLayout;
        this.f80470b = fragmentContainerView;
        this.f80471c = e8Var;
    }

    @NonNull
    public static a9 a(@NonNull View view) {
        int i10 = R.id.firmware_content;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.firmware_content);
        if (fragmentContainerView != null) {
            i10 = R.id.network_top_bar;
            View a10 = d.a(view, R.id.network_top_bar);
            if (a10 != null) {
                return new a9((CoordinatorLayout) view, fragmentContainerView, e8.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_dashboard_force_upgrade, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f80469a;
    }
}

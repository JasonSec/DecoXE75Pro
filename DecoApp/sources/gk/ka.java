package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ka implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83175a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final g f83176b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FragmentContainerView f83177c;

    private ka(@NonNull ConstraintLayout constraintLayout, @NonNull g gVar, @NonNull FragmentContainerView fragmentContainerView) {
        this.f83175a = constraintLayout;
        this.f83176b = gVar;
        this.f83177c = fragmentContainerView;
    }

    @NonNull
    public static ka a(@NonNull View view) {
        int i10 = R.id.toolbar;
        View a10 = d.a(view, R.id.toolbar);
        if (a10 != null) {
            g a11 = g.a(a10);
            FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.wan_setting_content);
            if (fragmentContainerView != null) {
                return new ka((ConstraintLayout) view, a11, fragmentContainerView);
            }
            i10 = R.id.wan_setting_content;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ka c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ka d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_wan_router, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83175a;
    }
}

package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66456a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f66457b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FragmentContainerView f66458c;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull FragmentContainerView fragmentContainerView) {
        this.f66456a = constraintLayout;
        this.f66457b = constraintLayout2;
        this.f66458c = fragmentContainerView;
    }

    @NonNull
    public static i a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = c.i.nav_host_fragment;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, i10);
        if (fragmentContainerView != null) {
            return new i(constraintLayout, constraintLayout, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66456a;
    }
}

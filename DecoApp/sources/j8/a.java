package j8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.parentalcontrols.scaffold.c;
import t1.c;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FragmentContainerView f48233a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f48234b;

    private a(@NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.f48233a = fragmentContainerView;
        this.f48234b = fragmentContainerView2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        if (view != null) {
            FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
            return new a(fragmentContainerView, fragmentContainerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0335c.fragment_parent_control_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FragmentContainerView getRoot() {
        return this.f48233a;
    }
}

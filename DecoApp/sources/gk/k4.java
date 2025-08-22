package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class k4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83103a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f83104b;

    private k4(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView) {
        this.f83103a = linearLayout;
        this.f83104b = fragmentContainerView;
    }

    @NonNull
    public static k4 a(@NonNull View view) {
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.fragment_container);
        if (fragmentContainerView != null) {
            return new k4((LinearLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.fragment_container)));
    }

    @NonNull
    public static k4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_mounting_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83103a;
    }
}

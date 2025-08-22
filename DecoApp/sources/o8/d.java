package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FragmentContainerView f49292a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f49293b;

    private d(@NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.f49292a = fragmentContainerView;
        this.f49293b = fragmentContainerView2;
    }

    @NonNull
    public static d a(@NonNull View view) {
        if (view != null) {
            FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
            return new d(fragmentContainerView, fragmentContainerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_antivirus_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FragmentContainerView getRoot() {
        return this.f49292a;
    }
}

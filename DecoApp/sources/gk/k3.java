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

public final class k3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83100a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f83101b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f83102c;

    private k3(@NonNull ConstraintLayout constraintLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull g gVar) {
        this.f83100a = constraintLayout;
        this.f83101b = fragmentContainerView;
        this.f83102c = gVar;
    }

    @NonNull
    public static k3 a(@NonNull View view) {
        int i10 = R.id.internet_connection_container;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.internet_connection_container);
        if (fragmentContainerView != null) {
            i10 = R.id.toolbar;
            View a10 = d.a(view, R.id.toolbar);
            if (a10 != null) {
                return new k3((ConstraintLayout) view, fragmentContainerView, g.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_internet_connection_wan, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83100a;
    }
}

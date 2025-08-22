package gk;

import a7.h;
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

public final class a8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f80466a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f80467b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final h f80468c;

    private a8(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull h hVar) {
        this.f80466a = coordinatorLayout;
        this.f80467b = fragmentContainerView;
        this.f80468c = hVar;
    }

    @NonNull
    public static a8 a(@NonNull View view) {
        int i10 = R.id.wireless_content;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.wireless_content);
        if (fragmentContainerView != null) {
            i10 = R.id.wireless_toolbar;
            View a10 = d.a(view, R.id.wireless_toolbar);
            if (a10 != null) {
                return new a8((CoordinatorLayout) view, fragmentContainerView, h.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_home, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f80466a;
    }
}

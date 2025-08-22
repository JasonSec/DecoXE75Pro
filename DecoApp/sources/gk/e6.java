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

public final class e6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f81555a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f81556b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final h f81557c;

    private e6(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull h hVar) {
        this.f81555a = coordinatorLayout;
        this.f81556b = fragmentContainerView;
        this.f81557c = hVar;
    }

    @NonNull
    public static e6 a(@NonNull View view) {
        int i10 = R.id.sms_fcv;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.sms_fcv);
        if (fragmentContainerView != null) {
            i10 = R.id.sms_top_bar;
            View a10 = d.a(view, R.id.sms_top_bar);
            if (a10 != null) {
                return new e6((CoordinatorLayout) view, fragmentContainerView, h.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_sms, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f81555a;
    }
}

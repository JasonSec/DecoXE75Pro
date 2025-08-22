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

public final class z7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86851a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final g f86852b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FragmentContainerView f86853c;

    private z7(@NonNull ConstraintLayout constraintLayout, @NonNull g gVar, @NonNull FragmentContainerView fragmentContainerView) {
        this.f86851a = constraintLayout;
        this.f86852b = gVar;
        this.f86853c = fragmentContainerView;
    }

    @NonNull
    public static z7 a(@NonNull View view) {
        int i10 = R.id.toolbar;
        View a10 = d.a(view, R.id.toolbar);
        if (a10 != null) {
            g a11 = g.a(a10);
            FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.wireless_setting_content);
            if (fragmentContainerView != null) {
                return new z7((ConstraintLayout) view, a11, fragmentContainerView);
            }
            i10 = R.id.wireless_setting_content;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_guest_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86851a;
    }
}

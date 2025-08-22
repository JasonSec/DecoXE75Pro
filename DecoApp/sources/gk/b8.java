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

public final class b8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80691a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final g f80692b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FragmentContainerView f80693c;

    private b8(@NonNull ConstraintLayout constraintLayout, @NonNull g gVar, @NonNull FragmentContainerView fragmentContainerView) {
        this.f80691a = constraintLayout;
        this.f80692b = gVar;
        this.f80693c = fragmentContainerView;
    }

    @NonNull
    public static b8 a(@NonNull View view) {
        int i10 = R.id.toolbar;
        View a10 = d.a(view, R.id.toolbar);
        if (a10 != null) {
            g a11 = g.a(a10);
            FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.wireless_setting_content);
            if (fragmentContainerView != null) {
                return new b8((ConstraintLayout) view, a11, fragmentContainerView);
            }
            i10 = R.id.wireless_setting_content;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80691a;
    }
}

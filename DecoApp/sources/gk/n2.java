package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class n2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83836a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f83837b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f83838c;

    private n2(@NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout, @NonNull g gVar) {
        this.f83836a = constraintLayout;
        this.f83837b = frameLayout;
        this.f83838c = gVar;
    }

    @NonNull
    public static n2 a(@NonNull View view) {
        int i10 = R.id.layout_discover_container;
        FrameLayout frameLayout = (FrameLayout) d.a(view, R.id.layout_discover_container);
        if (frameLayout != null) {
            i10 = R.id.toolbar;
            View a10 = d.a(view, R.id.toolbar);
            if (a10 != null) {
                return new n2((ConstraintLayout) view, frameLayout, g.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_discover, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83836a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.tpm5.R;
import t1.c;

public final class m5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f83648a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CoordinatorLayout f83649b;

    private m5(@NonNull CoordinatorLayout coordinatorLayout, @NonNull CoordinatorLayout coordinatorLayout2) {
        this.f83648a = coordinatorLayout;
        this.f83649b = coordinatorLayout2;
    }

    @NonNull
    public static m5 a(@NonNull View view) {
        if (view != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            return new m5(coordinatorLayout, coordinatorLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static m5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_qos_speed_test_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f83648a;
    }
}

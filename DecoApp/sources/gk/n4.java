package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.extentions.WindowInsetsFrameLayout;
import com.tplink.tpm5.R;
import t1.c;

public final class n4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final WindowInsetsFrameLayout f83841a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final WindowInsetsFrameLayout f83842b;

    private n4(@NonNull WindowInsetsFrameLayout windowInsetsFrameLayout, @NonNull WindowInsetsFrameLayout windowInsetsFrameLayout2) {
        this.f83841a = windowInsetsFrameLayout;
        this.f83842b = windowInsetsFrameLayout2;
    }

    @NonNull
    public static n4 a(@NonNull View view) {
        if (view != null) {
            WindowInsetsFrameLayout windowInsetsFrameLayout = (WindowInsetsFrameLayout) view;
            return new n4(windowInsetsFrameLayout, windowInsetsFrameLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static n4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_network_performance_optimization, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public WindowInsetsFrameLayout getRoot() {
        return this.f83841a;
    }
}

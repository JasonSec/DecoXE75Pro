package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;

public final class ym implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f86733a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f86734b;

    private ym(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f86733a = frameLayout;
        this.f86734b = frameLayout2;
    }

    @NonNull
    public static ym a(@NonNull View view) {
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new ym(frameLayout, frameLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ym c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ym d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_cell_lock_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f86733a;
    }
}

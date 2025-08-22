package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;

public final class n3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f83839a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f83840b;

    private n3(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f83839a = frameLayout;
        this.f83840b = frameLayout2;
    }

    @NonNull
    public static n3 a(@NonNull View view) {
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new n3(frameLayout, frameLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static n3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_iot_base_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f83839a;
    }
}

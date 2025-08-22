package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.speedtest.view.SpeedTestView;
import t1.c;

public final class td implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final SpeedTestView f85492a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final SpeedTestView f85493b;

    private td(@NonNull SpeedTestView speedTestView, @NonNull SpeedTestView speedTestView2) {
        this.f85492a = speedTestView;
        this.f85493b = speedTestView2;
    }

    @NonNull
    public static td a(@NonNull View view) {
        if (view != null) {
            SpeedTestView speedTestView = (SpeedTestView) view;
            return new td(speedTestView, speedTestView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static td c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static td d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_speed_test_anim, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public SpeedTestView getRoot() {
        return this.f85492a;
    }
}

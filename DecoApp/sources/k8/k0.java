package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.qos.dpi.c;
import t1.c;

public final class k0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Button f48528a;

    private k0(@NonNull Button button) {
        this.f48528a = button;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        if (view != null) {
            return new k0((Button) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static k0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_scene_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public Button getRoot() {
        return this.f48528a;
    }
}

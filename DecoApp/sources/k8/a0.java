package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.qos.dpi.c;
import t1.c;

public final class a0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Button f48389a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48390b;

    private a0(@NonNull Button button, @NonNull Button button2) {
        this.f48389a = button;
        this.f48390b = button2;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        if (view != null) {
            Button button = (Button) view;
            return new a0(button, button);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_custom_scene_delete, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public Button getRoot() {
        return this.f48389a;
    }
}

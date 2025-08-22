package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.qos.dpi.c;
import t1.c;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Button f48607a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48608b;

    private w(@NonNull Button button, @NonNull Button button2) {
        this.f48607a = button;
        this.f48608b = button2;
    }

    @NonNull
    public static w a(@NonNull View view) {
        if (view != null) {
            Button button = (Button) view;
            return new w(button, button);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_btn_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public Button getRoot() {
        return this.f48607a;
    }
}

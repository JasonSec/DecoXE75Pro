package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.smartaction.c;
import t1.c;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Button f51464a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f51465b;

    private j(@NonNull Button button, @NonNull Button button2) {
        this.f51464a = button;
        this.f51465b = button2;
    }

    @NonNull
    public static j a(@NonNull View view) {
        if (view != null) {
            Button button = (Button) view;
            return new j(button, button);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_item_smart_common_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public Button getRoot() {
        return this.f51464a;
    }
}

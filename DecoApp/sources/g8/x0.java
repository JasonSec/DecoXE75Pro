package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.picker.TPWheelView;
import t1.c;
import t1.d;

public final class x0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47721a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPWheelView f47722b;

    private x0(@NonNull LinearLayout linearLayout, @NonNull TPWheelView tPWheelView) {
        this.f47721a = linearLayout;
        this.f47722b = tPWheelView;
    }

    @NonNull
    public static x0 a(@NonNull View view) {
        int i10 = c.d.duration_picker;
        TPWheelView tPWheelView = (TPWheelView) d.a(view, i10);
        if (tPWheelView != null) {
            return new x0((LinearLayout) view, tPWheelView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_family_duration, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47721a;
    }
}

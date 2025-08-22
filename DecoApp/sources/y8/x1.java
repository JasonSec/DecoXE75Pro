package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class x1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f53315a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f53316b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f53317c;

    private x1(@NonNull LinearLayout linearLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull LinearLayout linearLayout2) {
        this.f53315a = linearLayout;
        this.f53316b = tPTextViewDrawable;
        this.f53317c = linearLayout2;
    }

    @NonNull
    public static x1 a(@NonNull View view) {
        int i10 = c.d.connect_device_network;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
        if (tPTextViewDrawable != null) {
            i10 = c.d.layout_reset;
            LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
            if (linearLayout != null) {
                return new x1((LinearLayout) view, tPTextViewDrawable, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_soft_ap_no_find_tips_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f53315a;
    }
}

package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.advanced.ecomode.c;
import t1.c;
import t1.d;

public final class o0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33476a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f33477b;

    private o0(@NonNull LinearLayout linearLayout, @NonNull Button button) {
        this.f33476a = linearLayout;
        this.f33477b = button;
    }

    @NonNull
    public static o0 a(@NonNull View view) {
        int i10 = c.e.estimate_help_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            return new o0((LinearLayout) view, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_power_save_estimate_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33476a;
    }
}

package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class t1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47626a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final x0 f47627b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final z0 f47628c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f47629d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f47630e;

    private t1(@NonNull ConstraintLayout constraintLayout, @NonNull x0 x0Var, @NonNull z0 z0Var, @NonNull Button button, @NonNull TPTextView tPTextView) {
        this.f47626a = constraintLayout;
        this.f47627b = x0Var;
        this.f47628c = z0Var;
        this.f47629d = button;
        this.f47630e = tPTextView;
    }

    @NonNull
    public static t1 a(@NonNull View view) {
        int i10 = c.d.layout_duration;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            x0 a11 = x0.a(a10);
            i10 = c.d.layout_setting;
            View a12 = d.a(view, i10);
            if (a12 != null) {
                z0 a13 = z0.a(a12);
                i10 = c.d.start_family_time_btn;
                Button button = (Button) d.a(view, i10);
                if (button != null) {
                    i10 = c.d.title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        return new t1((ConstraintLayout) view, a11, a13, button, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_family, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47626a;
    }
}

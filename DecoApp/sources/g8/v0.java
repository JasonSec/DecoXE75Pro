package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import t1.c;
import t1.d;

public final class v0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47673a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CircularProgressIndicator f47674b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f47675c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47676d;

    private v0(@NonNull ConstraintLayout constraintLayout, @NonNull CircularProgressIndicator circularProgressIndicator, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView) {
        this.f47673a = constraintLayout;
        this.f47674b = circularProgressIndicator;
        this.f47675c = constraintLayout2;
        this.f47676d = textView;
    }

    @NonNull
    public static v0 a(@NonNull View view) {
        int i10 = c.d.circle_progress_indicator;
        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) d.a(view, i10);
        if (circularProgressIndicator != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i11 = c.d.remaining_time_tv;
            TextView textView = (TextView) d.a(view, i11);
            if (textView != null) {
                return new v0(constraintLayout, circularProgressIndicator, constraintLayout, textView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_circlr_count_down, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47673a;
    }
}

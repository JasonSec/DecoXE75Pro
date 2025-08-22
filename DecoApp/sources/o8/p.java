package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49414a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f49415b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f49416c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49417d;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2) {
        this.f49414a = constraintLayout;
        this.f49415b = textView;
        this.f49416c = constraintLayout2;
        this.f49417d = textView2;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i10 = c.C0341c.date_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i11 = c.C0341c.times_tv;
            TextView textView2 = (TextView) d.a(view, i11);
            if (textView2 != null) {
                return new p(constraintLayout, textView, constraintLayout, textView2);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.layout_tp_bar_chart_date_marker_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49414a;
    }
}

package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.report.c;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48742a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48743b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48744c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f48745d;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2) {
        this.f48742a = constraintLayout;
        this.f48743b = textView;
        this.f48744c = textView2;
        this.f48745d = constraintLayout2;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = c.e.content_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.date_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new n(constraintLayout, textView, textView2, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_barchart_marker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48742a;
    }
}

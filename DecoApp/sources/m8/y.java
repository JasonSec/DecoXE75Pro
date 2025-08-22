package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.report.c;
import t1.c;
import t1.d;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f48847a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48848b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48849c;

    private y(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f48847a = relativeLayout;
        this.f48848b = textView;
        this.f48849c = textView2;
    }

    @NonNull
    public static y a(@NonNull View view) {
        int i10 = c.e.tv_count;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.tv_date;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                return new y((RelativeLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_tp_line_chart_marker_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f48847a;
    }
}

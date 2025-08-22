package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.report.c;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f48842a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48843b;

    private w(@NonNull FrameLayout frameLayout, @NonNull TextView textView) {
        this.f48842a = frameLayout;
        this.f48843b = textView;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = c.e.tab_custom;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            return new w((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_report_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f48842a;
    }
}

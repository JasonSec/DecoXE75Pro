package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.report.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48839a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48840b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f48841c;

    private v(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f48839a = constraintLayout;
        this.f48840b = textView;
        this.f48841c = tPTextView;
    }

    @NonNull
    public static v a(@NonNull View view) {
        int i10 = c.e.app_category_content;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.app_category_title;
            TPTextView tPTextView = (TPTextView) d.a(view, i10);
            if (tPTextView != null) {
                return new v((ConstraintLayout) view, textView, tPTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_report_app_category, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48839a;
    }
}

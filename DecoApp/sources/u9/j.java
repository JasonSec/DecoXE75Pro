package u9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.trafficusage.c;
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52070a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52071b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52072c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52073d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52074e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f52075f;

    private j(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2) {
        this.f52070a = constraintLayout;
        this.f52071b = imageView;
        this.f52072c = imageView2;
        this.f52073d = textView;
        this.f52074e = textView2;
        this.f52075f = constraintLayout2;
    }

    @NonNull
    public static j a(@NonNull View view) {
        int i10 = c.C0364c.top_bar_end_action;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0364c.top_bar_start_action;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                i10 = c.C0364c.top_bar_subtitle;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0364c.top_bar_title;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.C0364c.top_bar_title_cl;
                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                        if (constraintLayout != null) {
                            return new j((ConstraintLayout) view, imageView, imageView2, textView, textView2, constraintLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_gc_layout_two_line_top_bar, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52070a;
    }
}

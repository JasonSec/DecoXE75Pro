package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.design.widget.NumberProgressView;
import com.tplink.apps.feature.report.c;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48719a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48720b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ShapeableImageView f48721c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NumberProgressView f48722d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48723e;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ShapeableImageView shapeableImageView, @NonNull NumberProgressView numberProgressView, @NonNull TextView textView2) {
        this.f48719a = constraintLayout;
        this.f48720b = textView;
        this.f48721c = shapeableImageView;
        this.f48722d = numberProgressView;
        this.f48723e = textView2;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = c.e.item_title;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.iv_head;
            ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view, i10);
            if (shapeableImageView != null) {
                i10 = c.e.line_progress_indicator;
                NumberProgressView numberProgressView = (NumberProgressView) d.a(view, i10);
                if (numberProgressView != null) {
                    i10 = c.e.tv_progress_text;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        return new i((ConstraintLayout) view, textView, shapeableImageView, numberProgressView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.item_home_care_avira_online_rank, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48719a;
    }
}

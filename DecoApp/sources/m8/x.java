package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.feature.report.c;
import t1.c;
import t1.d;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48844a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ShapeableImageView f48845b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48846c;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull ShapeableImageView shapeableImageView, @NonNull TextView textView) {
        this.f48844a = constraintLayout;
        this.f48845b = shapeableImageView;
        this.f48846c = textView;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = c.e.iv_avatar;
        ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view, i10);
        if (shapeableImageView != null) {
            i10 = c.e.tv_name;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new x((ConstraintLayout) view, shapeableImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_tab_homecare_avira_report_owner, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48844a;
    }
}

package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.widget.TPRatingBar;
import t1.c;
import t1.d;

public final class z0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f66972a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f66973b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPRatingBar f66974c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66975d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f66976e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f66977f;

    private z0(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TPRatingBar tPRatingBar, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView2) {
        this.f66972a = linearLayout;
        this.f66973b = imageView;
        this.f66974c = tPRatingBar;
        this.f66975d = textView;
        this.f66976e = constraintLayout;
        this.f66977f = textView2;
    }

    @NonNull
    public static z0 a(@NonNull View view) {
        int i10 = c.i.arrow_img;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.i.grade_rb;
            TPRatingBar tPRatingBar = (TPRatingBar) d.a(view, i10);
            if (tPRatingBar != null) {
                i10 = c.i.history_ssid_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.i.root_ly;
                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                    if (constraintLayout != null) {
                        i10 = c.i.time_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            return new z0((LinearLayout) view, imageView, tPRatingBar, textView, constraintLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_exam_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f66972a;
    }
}

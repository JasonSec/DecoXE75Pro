package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85301a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f85302b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f85303c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85304d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f85305e;

    private sj(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull View view) {
        this.f85301a = constraintLayout;
        this.f85302b = linearLayout;
        this.f85303c = imageView;
        this.f85304d = textView;
        this.f85305e = view;
    }

    @NonNull
    public static sj a(@NonNull View view) {
        int i10 = R.id.cl_popup_tips;
        LinearLayout linearLayout = (LinearLayout) d.a(view, R.id.cl_popup_tips);
        if (linearLayout != null) {
            i10 = R.id.iv_triangle_down;
            ImageView imageView = (ImageView) d.a(view, R.id.iv_triangle_down);
            if (imageView != null) {
                i10 = R.id.tv_tips;
                TextView textView = (TextView) d.a(view, R.id.tv_tips);
                if (textView != null) {
                    i10 = R.id.view_cover;
                    View a10 = d.a(view, R.id.view_cover);
                    if (a10 != null) {
                        return new sj((ConstraintLayout) view, linearLayout, imageView, textView, a10);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static sj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_first_guide_norton_tip_down, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85301a;
    }
}

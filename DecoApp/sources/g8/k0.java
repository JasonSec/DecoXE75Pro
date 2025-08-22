package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.design.widget.NumberProgressView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class k0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47364a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f47365b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f47366c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f47367d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NumberProgressView f47368e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47369f;

    private k0(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull NumberProgressView numberProgressView, @NonNull TextView textView) {
        this.f47364a = constraintLayout;
        this.f47365b = materialDivider;
        this.f47366c = imageView;
        this.f47367d = imageView2;
        this.f47368e = numberProgressView;
        this.f47369f = textView;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        int i10 = c.d.item_divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.d.item_end_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.d.item_icon_iv;
                ImageView imageView2 = (ImageView) d.a(view, i10);
                if (imageView2 != null) {
                    i10 = c.d.item_progress;
                    NumberProgressView numberProgressView = (NumberProgressView) d.a(view, i10);
                    if (numberProgressView != null) {
                        i10 = c.d.item_title_tv;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            return new k0((ConstraintLayout) view, materialDivider, imageView, imageView2, numberProgressView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_usage, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47364a;
    }
}

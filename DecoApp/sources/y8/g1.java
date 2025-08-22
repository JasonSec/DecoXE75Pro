package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class g1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52897a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f52898b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RelativeLayout f52899c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52900d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f52901e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52902f;

    private g1(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f52897a = constraintLayout;
        this.f52898b = materialDivider;
        this.f52899c = relativeLayout;
        this.f52900d = textView;
        this.f52901e = imageView;
        this.f52902f = textView2;
    }

    @NonNull
    public static g1 a(@NonNull View view) {
        int i10 = c.d.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.d.iot_profile_badge;
            RelativeLayout relativeLayout = (RelativeLayout) d.a(view, i10);
            if (relativeLayout != null) {
                i10 = c.d.iot_profile_badge_count;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.iot_profile_icon;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.d.iot_profile_title;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            return new g1((ConstraintLayout) view, materialDivider, relativeLayout, textView, imageView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_category_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52897a;
    }
}

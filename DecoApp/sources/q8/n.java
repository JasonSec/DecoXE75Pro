package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51750a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f51751b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f51752c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51753d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f51754e;

    private n(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2) {
        this.f51750a = tPConstraintCardView;
        this.f51751b = tPConstraintCardView2;
        this.f51752c = imageView;
        this.f51753d = textView;
        this.f51754e = imageView2;
    }

    @NonNull
    public static n a(@NonNull View view) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
        int i10 = c.C0342c.no_risks_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0342c.no_risks_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0342c.no_risks_type_iv;
                ImageView imageView2 = (ImageView) d.a(view, i10);
                if (imageView2 != null) {
                    return new n(tPConstraintCardView, tPConstraintCardView, imageView, textView, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_norton_security_no_risks, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51750a;
    }
}

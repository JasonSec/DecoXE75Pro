package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class g0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48442a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f48443b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f48444c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48445d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f48446e;

    private g0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2) {
        this.f48442a = constraintLayout;
        this.f48443b = tPConstraintCardView;
        this.f48444c = imageView;
        this.f48445d = textView;
        this.f48446e = imageView2;
    }

    @NonNull
    public static g0 a(@NonNull View view) {
        int i10 = c.C0337c.app_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.C0337c.app_icon;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0337c.app_name;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0337c.btn_remove;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        return new g0((ConstraintLayout) view, tPConstraintCardView, imageView, textView, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_frequently_app, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48442a;
    }
}

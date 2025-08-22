package t8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.feature.smart.iot.client.c;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51919a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ShapeableImageView f51920b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f51921c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51922d;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull ShapeableImageView shapeableImageView, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f51919a = constraintLayout;
        this.f51920b = shapeableImageView;
        this.f51921c = imageView;
        this.f51922d = textView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = c.d.iv_light_effect;
        ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view, i10);
        if (shapeableImageView != null) {
            i10 = c.d.iv_light_effect_select;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.d.tv_light_effect;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new a((ConstraintLayout) view, shapeableImageView, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.mp_iot_item_light_effect, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51919a;
    }
}

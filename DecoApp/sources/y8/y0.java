package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class y0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPSingleLineItemView f53323a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ShapeableImageView f53324b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f53325c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53326d;

    private y0(@NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ShapeableImageView shapeableImageView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView) {
        this.f53323a = tPSingleLineItemView;
        this.f53324b = shapeableImageView;
        this.f53325c = tPSingleLineItemView2;
        this.f53326d = textView;
    }

    @NonNull
    public static y0 a(@NonNull View view) {
        int i10 = c.d.badge_background;
        ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view, i10);
        if (shapeableImageView != null) {
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) view;
            int i11 = c.d.iot_profile_badge_count;
            TextView textView = (TextView) d.a(view, i11);
            if (textView != null) {
                return new y0(tPSingleLineItemView, shapeableImageView, tPSingleLineItemView, textView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_iot_brand, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPSingleLineItemView getRoot() {
        return this.f53323a;
    }
}

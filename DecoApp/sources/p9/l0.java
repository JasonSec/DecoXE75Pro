package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.slider.Slider;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class l0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51482a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f51483b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f51484c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f51485d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f51486e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Slider f51487f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f51488g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f51489h;

    private l0(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Slider slider, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f51482a = linearLayout;
        this.f51483b = imageView;
        this.f51484c = imageView2;
        this.f51485d = tPConstraintCardView;
        this.f51486e = tPTwoLineItemView;
        this.f51487f = slider;
        this.f51488g = tPSingleLineItemView;
        this.f51489h = tPSingleLineItemView2;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        int i10 = c.C0358c.dim_brightness_bright;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0358c.dim_brightness_dark;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                i10 = c.C0358c.dim_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.C0358c.dim_item_view;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView != null) {
                        i10 = c.C0358c.dim_slider;
                        Slider slider = (Slider) d.a(view, i10);
                        if (slider != null) {
                            i10 = c.C0358c.disable_item_view;
                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                            if (tPSingleLineItemView != null) {
                                i10 = c.C0358c.enable_item_view;
                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                                if (tPSingleLineItemView2 != null) {
                                    return new l0((LinearLayout) view, imageView, imageView2, tPConstraintCardView, tPTwoLineItemView, slider, tPSingleLineItemView, tPSingleLineItemView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_viewstub_smart_action_switch_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51482a;
    }
}

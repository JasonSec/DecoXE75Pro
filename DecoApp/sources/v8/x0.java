package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.iot.client.widget.ColorPresetView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.widget.LightBrightnessController;
import t1.c;
import t1.d;

public final class x0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52552a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f52553b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ColorPresetView f52554c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f52555d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ColorPresetView f52556e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ColorPresetView f52557f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ColorPresetView f52558g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ColorPresetView f52559h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52560i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final LightBrightnessController f52561j;

    private x0(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ColorPresetView colorPresetView, @NonNull ConstraintLayout constraintLayout3, @NonNull ColorPresetView colorPresetView2, @NonNull ColorPresetView colorPresetView3, @NonNull ColorPresetView colorPresetView4, @NonNull ColorPresetView colorPresetView5, @NonNull TextView textView, @NonNull LightBrightnessController lightBrightnessController) {
        this.f52552a = constraintLayout;
        this.f52553b = constraintLayout2;
        this.f52554c = colorPresetView;
        this.f52555d = constraintLayout3;
        this.f52556e = colorPresetView2;
        this.f52557f = colorPresetView3;
        this.f52558g = colorPresetView4;
        this.f52559h = colorPresetView5;
        this.f52560i = textView;
        this.f52561j = lightBrightnessController;
    }

    @NonNull
    public static x0 a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = c.e.light_brightness_color_picker_blue;
        ColorPresetView colorPresetView = (ColorPresetView) d.a(view, i10);
        if (colorPresetView != null) {
            i10 = c.e.light_brightness_color_picker_cl;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view, i10);
            if (constraintLayout2 != null) {
                i10 = c.e.light_brightness_color_picker_deep_blue;
                ColorPresetView colorPresetView2 = (ColorPresetView) d.a(view, i10);
                if (colorPresetView2 != null) {
                    i10 = c.e.light_brightness_color_picker_purple;
                    ColorPresetView colorPresetView3 = (ColorPresetView) d.a(view, i10);
                    if (colorPresetView3 != null) {
                        i10 = c.e.light_brightness_color_picker_white;
                        ColorPresetView colorPresetView4 = (ColorPresetView) d.a(view, i10);
                        if (colorPresetView4 != null) {
                            i10 = c.e.light_brightness_color_picker_yellow;
                            ColorPresetView colorPresetView5 = (ColorPresetView) d.a(view, i10);
                            if (colorPresetView5 != null) {
                                i10 = c.e.light_brightness_tv;
                                TextView textView = (TextView) d.a(view, i10);
                                if (textView != null) {
                                    i10 = c.e.light_brightness_view;
                                    LightBrightnessController lightBrightnessController = (LightBrightnessController) d.a(view, i10);
                                    if (lightBrightnessController != null) {
                                        return new x0(constraintLayout, constraintLayout, colorPresetView, constraintLayout2, colorPresetView2, colorPresetView3, colorPresetView4, colorPresetView5, textView, lightBrightnessController);
                                    }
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
    public static x0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_light_brightness, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52552a;
    }
}

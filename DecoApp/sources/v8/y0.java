package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.iot.client.widget.ColorPresetView;
import com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView;
import com.tplink.apps.feature.smart.management.c;
import t1.c;
import t1.d;

public final class y0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52569a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ColorPresetView f52570b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCircleColorView f52571c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ColorPresetView f52572d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ColorPresetView f52573e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ColorPresetView f52574f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ColorPresetView f52575g;

    private y0(@NonNull ConstraintLayout constraintLayout, @NonNull ColorPresetView colorPresetView, @NonNull TPCircleColorView tPCircleColorView, @NonNull ColorPresetView colorPresetView2, @NonNull ColorPresetView colorPresetView3, @NonNull ColorPresetView colorPresetView4, @NonNull ColorPresetView colorPresetView5) {
        this.f52569a = constraintLayout;
        this.f52570b = colorPresetView;
        this.f52571c = tPCircleColorView;
        this.f52572d = colorPresetView2;
        this.f52573e = colorPresetView3;
        this.f52574f = colorPresetView4;
        this.f52575g = colorPresetView5;
    }

    @NonNull
    public static y0 a(@NonNull View view) {
        int i10 = c.e.light_color_picker_blue;
        ColorPresetView colorPresetView = (ColorPresetView) d.a(view, i10);
        if (colorPresetView != null) {
            i10 = c.e.light_color_picker_colorView;
            TPCircleColorView tPCircleColorView = (TPCircleColorView) d.a(view, i10);
            if (tPCircleColorView != null) {
                i10 = c.e.light_color_picker_deep_blue;
                ColorPresetView colorPresetView2 = (ColorPresetView) d.a(view, i10);
                if (colorPresetView2 != null) {
                    i10 = c.e.light_color_picker_purple;
                    ColorPresetView colorPresetView3 = (ColorPresetView) d.a(view, i10);
                    if (colorPresetView3 != null) {
                        i10 = c.e.light_color_picker_white;
                        ColorPresetView colorPresetView4 = (ColorPresetView) d.a(view, i10);
                        if (colorPresetView4 != null) {
                            i10 = c.e.light_color_picker_yellow;
                            ColorPresetView colorPresetView5 = (ColorPresetView) d.a(view, i10);
                            if (colorPresetView5 != null) {
                                return new y0((ConstraintLayout) view, colorPresetView, tPCircleColorView, colorPresetView2, colorPresetView3, colorPresetView4, colorPresetView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_light_color_picker_management, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52569a;
    }
}

package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.iot.client.widget.ColorPresetView;
import com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView;
import com.tplink.apps.feature.smart.smartaction.c;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51506a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ColorPresetView f51507b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCircleColorView f51508c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ColorPresetView f51509d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ColorPresetView f51510e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ColorPresetView f51511f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ColorPresetView f51512g;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull ColorPresetView colorPresetView, @NonNull TPCircleColorView tPCircleColorView, @NonNull ColorPresetView colorPresetView2, @NonNull ColorPresetView colorPresetView3, @NonNull ColorPresetView colorPresetView4, @NonNull ColorPresetView colorPresetView5) {
        this.f51506a = constraintLayout;
        this.f51507b = colorPresetView;
        this.f51508c = tPCircleColorView;
        this.f51509d = colorPresetView2;
        this.f51510e = colorPresetView3;
        this.f51511f = colorPresetView4;
        this.f51512g = colorPresetView5;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = c.C0358c.light_color_picker_blue;
        ColorPresetView colorPresetView = (ColorPresetView) d.a(view, i10);
        if (colorPresetView != null) {
            i10 = c.C0358c.light_color_picker_colorView;
            TPCircleColorView tPCircleColorView = (TPCircleColorView) d.a(view, i10);
            if (tPCircleColorView != null) {
                i10 = c.C0358c.light_color_picker_deep_blue;
                ColorPresetView colorPresetView2 = (ColorPresetView) d.a(view, i10);
                if (colorPresetView2 != null) {
                    i10 = c.C0358c.light_color_picker_purple;
                    ColorPresetView colorPresetView3 = (ColorPresetView) d.a(view, i10);
                    if (colorPresetView3 != null) {
                        i10 = c.C0358c.light_color_picker_white;
                        ColorPresetView colorPresetView4 = (ColorPresetView) d.a(view, i10);
                        if (colorPresetView4 != null) {
                            i10 = c.C0358c.light_color_picker_yellow;
                            ColorPresetView colorPresetView5 = (ColorPresetView) d.a(view, i10);
                            if (colorPresetView5 != null) {
                                return new q((ConstraintLayout) view, colorPresetView, tPCircleColorView, colorPresetView2, colorPresetView3, colorPresetView4, colorPresetView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_layout_smart_light_color_picker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51506a;
    }
}

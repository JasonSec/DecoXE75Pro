package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.widget.LightBrightnessController;
import t1.c;
import t1.d;

public final class a0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52107a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f52108b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LightBrightnessController f52109c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52110d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52111e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52112f;

    private a0(@NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout, @NonNull LightBrightnessController lightBrightnessController, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView) {
        this.f52107a = linearLayout;
        this.f52108b = constraintLayout;
        this.f52109c = lightBrightnessController;
        this.f52110d = textView;
        this.f52111e = textView2;
        this.f52112f = imageView;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        int i10 = c.e.smart_client_brightness_cl;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
        if (constraintLayout != null) {
            i10 = c.e.smart_client_brightness_controller;
            LightBrightnessController lightBrightnessController = (LightBrightnessController) d.a(view, i10);
            if (lightBrightnessController != null) {
                i10 = c.e.smart_client_brightness_tip_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.e.smart_client_brightness_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.e.smart_client_icon_iv;
                        ImageView imageView = (ImageView) d.a(view, i10);
                        if (imageView != null) {
                            return new a0((LinearLayout) view, constraintLayout, lightBrightnessController, textView, textView2, imageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_smart_group_device_icon, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52107a;
    }
}

package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.iot.client.widget.ColorPointView;
import com.tplink.apps.feature.smart.management.c;
import t1.c;
import t1.d;

public final class l0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52369a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52370b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52371c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52372d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ColorPointView f52373e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52374f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52375g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52376h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52377i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f52378j;

    private l0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ColorPointView colorPointView, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull ImageView imageView4) {
        this.f52369a = constraintLayout;
        this.f52370b = textView;
        this.f52371c = imageView;
        this.f52372d = textView2;
        this.f52373e = colorPointView;
        this.f52374f = imageView2;
        this.f52375g = textView3;
        this.f52376h = textView4;
        this.f52377i = imageView3;
        this.f52378j = imageView4;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        int i10 = c.e.camera_security_block_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.smart_device_icon_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.e.smart_device_light_brightness_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.e.smart_device_light_color_point;
                    ColorPointView colorPointView = (ColorPointView) d.a(view, i10);
                    if (colorPointView != null) {
                        i10 = c.e.smart_device_loading_iv;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            i10 = c.e.smart_device_location_tv;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                i10 = c.e.smart_device_name_tv;
                                TextView textView4 = (TextView) d.a(view, i10);
                                if (textView4 != null) {
                                    i10 = c.e.smart_device_offline_iv;
                                    ImageView imageView3 = (ImageView) d.a(view, i10);
                                    if (imageView3 != null) {
                                        i10 = c.e.smart_device_switch_iv;
                                        ImageView imageView4 = (ImageView) d.a(view, i10);
                                        if (imageView4 != null) {
                                            return new l0((ConstraintLayout) view, textView, imageView, textView2, colorPointView, imageView2, textView3, textView4, imageView3, imageView4);
                                        }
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
    public static l0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_light, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52369a;
    }
}

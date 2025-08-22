package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.management.c;
import t1.c;
import t1.d;

public final class n0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52398a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52399b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52400c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52401d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f52402e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52403f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52404g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52405h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52406i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f52407j;

    private n0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView4, @NonNull ImageView imageView5) {
        this.f52398a = constraintLayout;
        this.f52399b = textView;
        this.f52400c = imageView;
        this.f52401d = textView2;
        this.f52402e = imageView2;
        this.f52403f = imageView3;
        this.f52404g = textView3;
        this.f52405h = textView4;
        this.f52406i = imageView4;
        this.f52407j = imageView5;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        int i10 = c.e.camera_security_block_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.smart_device_abnormal_icon_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.e.smart_device_abnormal_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.e.smart_device_icon_iv;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        i10 = c.e.smart_device_loading_iv;
                        ImageView imageView3 = (ImageView) d.a(view, i10);
                        if (imageView3 != null) {
                            i10 = c.e.smart_device_location_tv;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                i10 = c.e.smart_device_name_tv;
                                TextView textView4 = (TextView) d.a(view, i10);
                                if (textView4 != null) {
                                    i10 = c.e.smart_device_offline_iv;
                                    ImageView imageView4 = (ImageView) d.a(view, i10);
                                    if (imageView4 != null) {
                                        i10 = c.e.smart_device_switch_iv;
                                        ImageView imageView5 = (ImageView) d.a(view, i10);
                                        if (imageView5 != null) {
                                            return new n0((ConstraintLayout) view, textView, imageView, textView2, imageView2, imageView3, textView3, textView4, imageView4, imageView5);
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
    public static n0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_lock, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52398a;
    }
}

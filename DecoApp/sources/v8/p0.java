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

public final class p0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52422a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52423b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52424c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f52425d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52426e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52427f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f52428g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f52429h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52430i;

    private p0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull TextView textView4) {
        this.f52422a = constraintLayout;
        this.f52423b = textView;
        this.f52424c = imageView;
        this.f52425d = imageView2;
        this.f52426e = textView2;
        this.f52427f = textView3;
        this.f52428g = imageView3;
        this.f52429h = imageView4;
        this.f52430i = textView4;
    }

    @NonNull
    public static p0 a(@NonNull View view) {
        int i10 = c.e.camera_security_block_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.smart_device_icon_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.e.smart_device_loading_iv;
                ImageView imageView2 = (ImageView) d.a(view, i10);
                if (imageView2 != null) {
                    i10 = c.e.smart_device_location_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.e.smart_device_name_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.e.smart_device_new_icon_iv;
                            ImageView imageView3 = (ImageView) d.a(view, i10);
                            if (imageView3 != null) {
                                i10 = c.e.smart_device_offline_iv;
                                ImageView imageView4 = (ImageView) d.a(view, i10);
                                if (imageView4 != null) {
                                    i10 = c.e.smart_occupancy_tv;
                                    TextView textView4 = (TextView) d.a(view, i10);
                                    if (textView4 != null) {
                                        return new p0((ConstraintLayout) view, textView, imageView, imageView2, textView2, textView3, imageView3, imageView4, textView4);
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
    public static p0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_occupancy_tag, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52422a;
    }
}

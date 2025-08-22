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

public final class s0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52476a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52477b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52478c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f52479d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52480e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52481f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f52482g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52483h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52484i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52485j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f52486k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f52487l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f52488m;

    private s0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView2, @NonNull TextView textView5, @NonNull ImageView imageView3, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9) {
        this.f52476a = constraintLayout;
        this.f52477b = textView;
        this.f52478c = textView2;
        this.f52479d = imageView;
        this.f52480e = textView3;
        this.f52481f = textView4;
        this.f52482g = imageView2;
        this.f52483h = textView5;
        this.f52484i = imageView3;
        this.f52485j = textView6;
        this.f52486k = textView7;
        this.f52487l = textView8;
        this.f52488m = textView9;
    }

    @NonNull
    public static s0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.smart_arrival_sensor_status_tv;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.e.smart_contact_sensor_status_tv;
            TextView textView2 = (TextView) d.a(view2, i10);
            if (textView2 != null) {
                i10 = c.e.smart_device_icon_iv;
                ImageView imageView = (ImageView) d.a(view2, i10);
                if (imageView != null) {
                    i10 = c.e.smart_device_name_tv;
                    TextView textView3 = (TextView) d.a(view2, i10);
                    if (textView3 != null) {
                        i10 = c.e.smart_device_offline_tv;
                        TextView textView4 = (TextView) d.a(view2, i10);
                        if (textView4 != null) {
                            i10 = c.e.smart_device_red_emergency_iv;
                            ImageView imageView2 = (ImageView) d.a(view2, i10);
                            if (imageView2 != null) {
                                i10 = c.e.smart_device_red_emergency_tv;
                                TextView textView5 = (TextView) d.a(view2, i10);
                                if (textView5 != null) {
                                    i10 = c.e.smart_device_yellow_warning_iv;
                                    ImageView imageView3 = (ImageView) d.a(view2, i10);
                                    if (imageView3 != null) {
                                        i10 = c.e.smart_device_yellow_warning_tv;
                                        TextView textView6 = (TextView) d.a(view2, i10);
                                        if (textView6 != null) {
                                            i10 = c.e.smart_montion_sensor_triggerd_time_tv;
                                            TextView textView7 = (TextView) d.a(view2, i10);
                                            if (textView7 != null) {
                                                i10 = c.e.smart_montion_sensor_triggerd_tv;
                                                TextView textView8 = (TextView) d.a(view2, i10);
                                                if (textView8 != null) {
                                                    i10 = c.e.smart_temperature_sensor_status_tv;
                                                    TextView textView9 = (TextView) d.a(view2, i10);
                                                    if (textView9 != null) {
                                                        return new s0((ConstraintLayout) view2, textView, textView2, imageView, textView3, textView4, imageView2, textView5, imageView3, textView6, textView7, textView8, textView9);
                                                    }
                                                }
                                            }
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
    public static s0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_sensor_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52476a;
    }
}

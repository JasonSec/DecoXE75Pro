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

public final class r0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52453a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52454b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52455c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52456d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f52457e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52458f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52459g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52460h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52461i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f52462j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f52463k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f52464l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f52465m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f52466n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f52467o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f52468p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f52469q;

    private r0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull TextView textView6, @NonNull ImageView imageView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10) {
        this.f52453a = constraintLayout;
        this.f52454b = textView;
        this.f52455c = textView2;
        this.f52456d = textView3;
        this.f52457e = imageView;
        this.f52458f = imageView2;
        this.f52459g = textView4;
        this.f52460h = textView5;
        this.f52461i = imageView3;
        this.f52462j = imageView4;
        this.f52463k = imageView5;
        this.f52464l = textView6;
        this.f52465m = imageView6;
        this.f52466n = textView7;
        this.f52467o = textView8;
        this.f52468p = textView9;
        this.f52469q = textView10;
    }

    @NonNull
    public static r0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.camera_security_block_tv;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.e.smart_arrival_sensor_status_tv;
            TextView textView2 = (TextView) d.a(view2, i10);
            if (textView2 != null) {
                i10 = c.e.smart_contact_sensor_status_tv;
                TextView textView3 = (TextView) d.a(view2, i10);
                if (textView3 != null) {
                    i10 = c.e.smart_device_icon_iv;
                    ImageView imageView = (ImageView) d.a(view2, i10);
                    if (imageView != null) {
                        i10 = c.e.smart_device_loading_iv;
                        ImageView imageView2 = (ImageView) d.a(view2, i10);
                        if (imageView2 != null) {
                            i10 = c.e.smart_device_location_tv;
                            TextView textView4 = (TextView) d.a(view2, i10);
                            if (textView4 != null) {
                                i10 = c.e.smart_device_name_tv;
                                TextView textView5 = (TextView) d.a(view2, i10);
                                if (textView5 != null) {
                                    i10 = c.e.smart_device_new_icon_iv;
                                    ImageView imageView3 = (ImageView) d.a(view2, i10);
                                    if (imageView3 != null) {
                                        i10 = c.e.smart_device_offline_iv;
                                        ImageView imageView4 = (ImageView) d.a(view2, i10);
                                        if (imageView4 != null) {
                                            i10 = c.e.smart_device_red_emergency_iv;
                                            ImageView imageView5 = (ImageView) d.a(view2, i10);
                                            if (imageView5 != null) {
                                                i10 = c.e.smart_device_red_emergency_tv;
                                                TextView textView6 = (TextView) d.a(view2, i10);
                                                if (textView6 != null) {
                                                    i10 = c.e.smart_device_yellow_warning_iv;
                                                    ImageView imageView6 = (ImageView) d.a(view2, i10);
                                                    if (imageView6 != null) {
                                                        i10 = c.e.smart_device_yellow_warning_tv;
                                                        TextView textView7 = (TextView) d.a(view2, i10);
                                                        if (textView7 != null) {
                                                            i10 = c.e.smart_montio_sensor_triggerd_time_tv;
                                                            TextView textView8 = (TextView) d.a(view2, i10);
                                                            if (textView8 != null) {
                                                                i10 = c.e.smart_montio_sensor_triggerd_tv;
                                                                TextView textView9 = (TextView) d.a(view2, i10);
                                                                if (textView9 != null) {
                                                                    i10 = c.e.smart_temperature_sensor_status_tv;
                                                                    TextView textView10 = (TextView) d.a(view2, i10);
                                                                    if (textView10 != null) {
                                                                        return new r0((ConstraintLayout) view2, textView, textView2, textView3, imageView, imageView2, textView4, textView5, imageView3, imageView4, imageView5, textView6, imageView6, textView7, textView8, textView9, textView10);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_sensor, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52453a;
    }
}

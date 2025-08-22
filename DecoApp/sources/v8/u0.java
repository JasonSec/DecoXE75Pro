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

public final class u0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52505a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52506b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52507c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52508d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52509e;

    private u0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f52505a = constraintLayout;
        this.f52506b = imageView;
        this.f52507c = textView;
        this.f52508d = textView2;
        this.f52509e = textView3;
    }

    @NonNull
    public static u0 a(@NonNull View view) {
        int i10 = c.e.smart_device_icon_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.e.smart_device_light_brightness_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.smart_device_name_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.e.smart_device_offline_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        return new u0((ConstraintLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_switch_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52505a;
    }
}

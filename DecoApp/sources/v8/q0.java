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

public final class q0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52437a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52438b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52439c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52440d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52441e;

    private q0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f52437a = constraintLayout;
        this.f52438b = imageView;
        this.f52439c = textView;
        this.f52440d = textView2;
        this.f52441e = textView3;
    }

    @NonNull
    public static q0 a(@NonNull View view) {
        int i10 = c.e.smart_device_icon_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.e.smart_device_name_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.smart_device_offline_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.e.smart_occupancy_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        return new q0((ConstraintLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_occupancy_tag_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52437a;
    }
}

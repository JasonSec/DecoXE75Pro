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

public final class o0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52412a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52413b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52414c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f52415d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52416e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52417f;

    private o0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f52412a = constraintLayout;
        this.f52413b = imageView;
        this.f52414c = textView;
        this.f52415d = imageView2;
        this.f52416e = textView2;
        this.f52417f = textView3;
    }

    @NonNull
    public static o0 a(@NonNull View view) {
        int i10 = c.e.smart_device_abnormal_icon_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.e.smart_device_abnormal_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.smart_device_icon_iv;
                ImageView imageView2 = (ImageView) d.a(view, i10);
                if (imageView2 != null) {
                    i10 = c.e.smart_device_name_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.e.smart_device_offline_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            return new o0((ConstraintLayout) view, imageView, textView, imageView2, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_lock_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52412a;
    }
}

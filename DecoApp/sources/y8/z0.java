package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class z0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f53336a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f53337b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f53338c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Barrier f53339d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f53340e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53341f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53342g;

    private z0(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull Barrier barrier, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f53336a = tPConstraintCardView;
        this.f53337b = imageView;
        this.f53338c = imageView2;
        this.f53339d = barrier;
        this.f53340e = textView;
        this.f53341f = textView2;
        this.f53342g = textView3;
    }

    @NonNull
    public static z0 a(@NonNull View view) {
        int i10 = c.d.client_edit_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.client_icon;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                i10 = c.d.client_info_barrier;
                Barrier barrier = (Barrier) d.a(view, i10);
                if (barrier != null) {
                    i10 = c.d.client_mac;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.d.client_name;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.d.client_test_button;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                return new z0((TPConstraintCardView) view, imageView, imageView2, barrier, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_iot_device_added, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f53336a;
    }
}

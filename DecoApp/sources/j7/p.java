package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f33478a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f33479b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f33480c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33481d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f33482e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33483f;

    private p(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView2) {
        this.f33478a = tPConstraintCardView;
        this.f33479b = imageView;
        this.f33480c = imageView2;
        this.f33481d = textView;
        this.f33482e = tPUnderlineButton;
        this.f33483f = textView2;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i10 = c.e.eco_mode_bulb;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.e.eco_mode_close_iv;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                i10 = c.e.eco_mode_dashboard_tip_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.e.eco_mode_turn_off_tv;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                    if (tPUnderlineButton != null) {
                        i10 = c.e.wifi_schedule_tip_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            return new p((TPConstraintCardView) view, imageView, imageView2, textView, tPUnderlineButton, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_mode_general_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f33478a;
    }
}

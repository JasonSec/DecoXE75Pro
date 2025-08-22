package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway.buildinpage.wirestyle.wiringvalidator.TWSWiringValidatorListItemView;
import t1.c;
import t1.d;

public final class p1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TWSWiringValidatorListItemView f53145a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f53146b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53147c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f53148d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f53149e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f53150f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageButton f53151g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f53152h;

    private p1(@NonNull TWSWiringValidatorListItemView tWSWiringValidatorListItemView, @NonNull ImageButton imageButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView2, @NonNull ImageButton imageButton2, @NonNull TextView textView2) {
        this.f53145a = tWSWiringValidatorListItemView;
        this.f53146b = imageButton;
        this.f53147c = textView;
        this.f53148d = imageView;
        this.f53149e = relativeLayout;
        this.f53150f = imageView2;
        this.f53151g = imageButton2;
        this.f53152h = textView2;
    }

    @NonNull
    public static p1 a(@NonNull View view) {
        int i10 = c.d.add_button;
        ImageButton imageButton = (ImageButton) d.a(view, i10);
        if (imageButton != null) {
            i10 = c.d.color_text;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.pill_background;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.d.pill_layout;
                    RelativeLayout relativeLayout = (RelativeLayout) d.a(view, i10);
                    if (relativeLayout != null) {
                        i10 = c.d.pill_number_background;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            i10 = c.d.subtract_button;
                            ImageButton imageButton2 = (ImageButton) d.a(view, i10);
                            if (imageButton2 != null) {
                                i10 = c.d.wire_count;
                                TextView textView2 = (TextView) d.a(view, i10);
                                if (textView2 != null) {
                                    return new p1((TWSWiringValidatorListItemView) view, imageButton, textView, imageView, relativeLayout, imageView2, imageButton2, textView2);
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
    public static p1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_wire_in_guide_validator_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TWSWiringValidatorListItemView getRoot() {
        return this.f53145a;
    }
}

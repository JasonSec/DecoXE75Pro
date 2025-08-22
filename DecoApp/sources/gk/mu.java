package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83812a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83813b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83814c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f83815d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83816e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f83817f;

    private mu(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull ImageView imageView3) {
        this.f83812a = constraintLayout;
        this.f83813b = imageView;
        this.f83814c = textView;
        this.f83815d = imageView2;
        this.f83816e = textView2;
        this.f83817f = imageView3;
    }

    @NonNull
    public static mu a(@NonNull View view) {
        int i10 = R.id.led_blue_image_view;
        ImageView imageView = (ImageView) d.a(view, R.id.led_blue_image_view);
        if (imageView != null) {
            i10 = R.id.led_blue_text_view;
            TextView textView = (TextView) d.a(view, R.id.led_blue_text_view);
            if (textView != null) {
                i10 = R.id.led_yellow_image_view;
                ImageView imageView2 = (ImageView) d.a(view, R.id.led_yellow_image_view);
                if (imageView2 != null) {
                    i10 = R.id.led_yellow_text_view;
                    TextView textView2 = (TextView) d.a(view, R.id.led_yellow_text_view);
                    if (textView2 != null) {
                        i10 = R.id.triangle_line_image_view;
                        ImageView imageView3 = (ImageView) d.a(view, R.id.triangle_line_image_view);
                        if (imageView3 != null) {
                            return new mu((ConstraintLayout) view, imageView, textView, imageView2, textView2, imageView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static mu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.view_stub_onboarding_guide_led, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83812a;
    }
}

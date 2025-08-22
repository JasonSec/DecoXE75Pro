package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class za implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86868a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86869b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86870c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86871d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f86872e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f86873f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f86874g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f86875h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86876i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPUnderlineButton f86877j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageButton f86878k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f86879l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f86880m;

    private za(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull ImageView imageView3, @NonNull TPTextView tPTextView, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView4, @NonNull TextView textView2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageButton imageButton, @NonNull g gVar, @NonNull ImageView imageView5) {
        this.f86868a = constraintLayout;
        this.f86869b = imageView;
        this.f86870c = imageView2;
        this.f86871d = textView;
        this.f86872e = imageView3;
        this.f86873f = tPTextView;
        this.f86874g = constraintLayout2;
        this.f86875h = imageView4;
        this.f86876i = textView2;
        this.f86877j = tPUnderlineButton;
        this.f86878k = imageButton;
        this.f86879l = gVar;
        this.f86880m = imageView5;
    }

    @NonNull
    public static za a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.device_led_iv;
        ImageView imageView = (ImageView) d.a(view2, R.id.device_led_iv);
        if (imageView != null) {
            i10 = R.id.led_blue_image_view;
            ImageView imageView2 = (ImageView) d.a(view2, R.id.led_blue_image_view);
            if (imageView2 != null) {
                i10 = R.id.led_blue_text_view;
                TextView textView = (TextView) d.a(view2, R.id.led_blue_text_view);
                if (textView != null) {
                    i10 = R.id.led_dot_view;
                    ImageView imageView3 = (ImageView) d.a(view2, R.id.led_dot_view);
                    if (imageView3 != null) {
                        i10 = R.id.led_guide_title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view2, R.id.led_guide_title_tv);
                        if (tPTextView != null) {
                            i10 = R.id.led_guide_view;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.led_guide_view);
                            if (constraintLayout != null) {
                                i10 = R.id.led_yellow_image_view;
                                ImageView imageView4 = (ImageView) d.a(view2, R.id.led_yellow_image_view);
                                if (imageView4 != null) {
                                    i10 = R.id.led_yellow_text_view;
                                    TextView textView2 = (TextView) d.a(view2, R.id.led_yellow_text_view);
                                    if (textView2 != null) {
                                        i10 = R.id.link_text_button;
                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.link_text_button);
                                        if (tPUnderlineButton != null) {
                                            i10 = R.id.primary_button;
                                            ImageButton imageButton = (ImageButton) d.a(view2, R.id.primary_button);
                                            if (imageButton != null) {
                                                i10 = R.id.toolbar;
                                                View a10 = d.a(view2, R.id.toolbar);
                                                if (a10 != null) {
                                                    g a11 = g.a(a10);
                                                    i10 = R.id.triangle_line_image_view;
                                                    ImageView imageView5 = (ImageView) d.a(view2, R.id.triangle_line_image_view);
                                                    if (imageView5 != null) {
                                                        return new za((ConstraintLayout) view2, imageView, imageView2, textView, imageView3, tPTextView, constraintLayout, imageView4, textView2, tPUnderlineButton, imageButton, a11, imageView5);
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
    public static za c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static za d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_device_led_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86868a;
    }
}

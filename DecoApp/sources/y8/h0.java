package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class h0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52910a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52911b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52912c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f52913d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewStub f52914e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52915f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f52916g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52917h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52918i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f52919j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f52920k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f52921l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f52922m;

    private h0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout, @NonNull ViewStub viewStub, @NonNull TextView textView, @NonNull ImageView imageView3, @NonNull TextView textView2, @NonNull ImageView imageView4, @NonNull Button button, @NonNull Button button2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f52910a = constraintLayout;
        this.f52911b = imageView;
        this.f52912c = imageView2;
        this.f52913d = linearLayout;
        this.f52914e = viewStub;
        this.f52915f = textView;
        this.f52916g = imageView3;
        this.f52917h = textView2;
        this.f52918i = imageView4;
        this.f52919j = button;
        this.f52920k = button2;
        this.f52921l = textView3;
        this.f52922m = textView4;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.bg_iv;
        ImageView imageView = (ImageView) d.a(view2, i10);
        if (imageView != null) {
            i10 = c.d.content_iv;
            ImageView imageView2 = (ImageView) d.a(view2, i10);
            if (imageView2 != null) {
                i10 = c.d.content_view_ll;
                LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
                if (linearLayout != null) {
                    i10 = c.d.content_view_stub;
                    ViewStub viewStub = (ViewStub) d.a(view2, i10);
                    if (viewStub != null) {
                        i10 = c.d.description_text_view;
                        TextView textView = (TextView) d.a(view2, i10);
                        if (textView != null) {
                            i10 = c.d.dot_iv;
                            ImageView imageView3 = (ImageView) d.a(view2, i10);
                            if (imageView3 != null) {
                                i10 = c.d.link_text_button;
                                TextView textView2 = (TextView) d.a(view2, i10);
                                if (textView2 != null) {
                                    i10 = c.d.navigate_back_image_view;
                                    ImageView imageView4 = (ImageView) d.a(view2, i10);
                                    if (imageView4 != null) {
                                        i10 = c.d.primary_button;
                                        Button button = (Button) d.a(view2, i10);
                                        if (button != null) {
                                            i10 = c.d.second_button;
                                            Button button2 = (Button) d.a(view2, i10);
                                            if (button2 != null) {
                                                i10 = c.d.tip_text_view;
                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                if (textView3 != null) {
                                                    i10 = c.d.title_text_view;
                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                    if (textView4 != null) {
                                                        return new h0((ConstraintLayout) view2, imageView, imageView2, linearLayout, viewStub, textView, imageView3, textView2, imageView4, button, button2, textView3, textView4);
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
    public static h0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_svg_delete_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52910a;
    }
}

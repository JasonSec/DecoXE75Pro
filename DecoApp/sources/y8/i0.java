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
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class i0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52954a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52955b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52956c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f52957d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewStub f52958e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52959f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f52960g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f52961h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPUnderlineButton f52962i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f52963j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f52964k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPIndeterminateProgressButton f52965l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Button f52966m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextViewDrawable f52967n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ViewStub f52968o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f52969p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f52970q;

    private i0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout, @NonNull ViewStub viewStub, @NonNull TextView textView, @NonNull ImageView imageView3, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageView imageView4, @NonNull Button button, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Button button2, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull ViewStub viewStub2, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f52954a = constraintLayout;
        this.f52955b = imageView;
        this.f52956c = imageView2;
        this.f52957d = linearLayout;
        this.f52958e = viewStub;
        this.f52959f = textView;
        this.f52960g = imageView3;
        this.f52961h = tPTextViewDrawable;
        this.f52962i = tPUnderlineButton;
        this.f52963j = imageView4;
        this.f52964k = button;
        this.f52965l = tPIndeterminateProgressButton;
        this.f52966m = button2;
        this.f52967n = tPTextViewDrawable2;
        this.f52968o = viewStub2;
        this.f52969p = textView2;
        this.f52970q = textView3;
    }

    @NonNull
    public static i0 a(@NonNull View view) {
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
                                i10 = c.d.first_tip_tv;
                                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, i10);
                                if (tPTextViewDrawable != null) {
                                    i10 = c.d.link_text_button;
                                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                                    if (tPUnderlineButton != null) {
                                        i10 = c.d.navigate_back_image_view;
                                        ImageView imageView4 = (ImageView) d.a(view2, i10);
                                        if (imageView4 != null) {
                                            i10 = c.d.primary_button;
                                            Button button = (Button) d.a(view2, i10);
                                            if (button != null) {
                                                i10 = c.d.refresh_button;
                                                TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, i10);
                                                if (tPIndeterminateProgressButton != null) {
                                                    i10 = c.d.second_button;
                                                    Button button2 = (Button) d.a(view2, i10);
                                                    if (button2 != null) {
                                                        i10 = c.d.second_tip_tv;
                                                        TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, i10);
                                                        if (tPTextViewDrawable2 != null) {
                                                            i10 = c.d.tip_content_view_stub;
                                                            ViewStub viewStub2 = (ViewStub) d.a(view2, i10);
                                                            if (viewStub2 != null) {
                                                                i10 = c.d.tip_text_view;
                                                                TextView textView2 = (TextView) d.a(view2, i10);
                                                                if (textView2 != null) {
                                                                    i10 = c.d.title_text_view;
                                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                                    if (textView3 != null) {
                                                                        return new i0((ConstraintLayout) view2, imageView, imageView2, linearLayout, viewStub, textView, imageView3, tPTextViewDrawable, tPUnderlineButton, imageView4, button, tPIndeterminateProgressButton, button2, tPTextViewDrawable2, viewStub2, textView2, textView3);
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
    public static i0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_svg_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52954a;
    }
}

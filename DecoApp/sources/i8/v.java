package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48157a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f48158b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f48159c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48160d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f48161e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f48162f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48163g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f48164h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48165i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPLoadingIndicator f48166j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f48167k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPUnderlineButton f48168l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f48169m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f48170n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f48171o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f48172p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f48173q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ImageView f48174r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f48175s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final NestedScrollView f48176t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f48177u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPTextView f48178v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final ConstraintLayout f48179w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final ImageView f48180x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPUnderlineButton f48181y;

    private v(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull Button button, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull Button button2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView3, @NonNull ImageView imageView2, @NonNull TPTextView tPTextView2, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView5, @NonNull TPTextView tPTextView3, @NonNull ConstraintLayout constraintLayout4, @NonNull ImageView imageView5, @NonNull TPUnderlineButton tPUnderlineButton2) {
        this.f48157a = constraintLayout;
        this.f48158b = barrier;
        this.f48159c = constraintLayout2;
        this.f48160d = textView;
        this.f48161e = tPTextView;
        this.f48162f = imageView;
        this.f48163g = textView2;
        this.f48164h = button;
        this.f48165i = tPIndeterminateProgressButton;
        this.f48166j = tPLoadingIndicator;
        this.f48167k = button2;
        this.f48168l = tPUnderlineButton;
        this.f48169m = constraintLayout3;
        this.f48170n = textView3;
        this.f48171o = imageView2;
        this.f48172p = tPTextView2;
        this.f48173q = textView4;
        this.f48174r = imageView3;
        this.f48175s = imageView4;
        this.f48176t = nestedScrollView;
        this.f48177u = textView5;
        this.f48178v = tPTextView3;
        this.f48179w = constraintLayout4;
        this.f48180x = imageView5;
        this.f48181y = tPUnderlineButton2;
    }

    @NonNull
    public static v a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0331c.button_barrier;
        Barrier barrier = (Barrier) d.a(view2, i10);
        if (barrier != null) {
            i10 = c.C0331c.create_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
            if (constraintLayout != null) {
                i10 = c.C0331c.create_note_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.C0331c.create_title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                    if (tPTextView != null) {
                        i10 = c.C0331c.guide_view;
                        ImageView imageView = (ImageView) d.a(view2, i10);
                        if (imageView != null) {
                            i10 = c.C0331c.ios_device_note_tv;
                            TextView textView2 = (TextView) d.a(view2, i10);
                            if (textView2 != null) {
                                i10 = c.C0331c.primary_btn;
                                Button button = (Button) d.a(view2, i10);
                                if (button != null) {
                                    i10 = c.C0331c.progress_btn;
                                    TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, i10);
                                    if (tPIndeterminateProgressButton != null) {
                                        i10 = c.C0331c.qr_code_loading;
                                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
                                        if (tPLoadingIndicator != null) {
                                            i10 = c.C0331c.scan_btn;
                                            Button button2 = (Button) d.a(view2, i10);
                                            if (button2 != null) {
                                                i10 = c.C0331c.scan_disable_btn;
                                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                                                if (tPUnderlineButton != null) {
                                                    i10 = c.C0331c.scan_layout;
                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                                                    if (constraintLayout2 != null) {
                                                        i10 = c.C0331c.scan_note_tv;
                                                        TextView textView3 = (TextView) d.a(view2, i10);
                                                        if (textView3 != null) {
                                                            i10 = c.C0331c.scan_refresh_iv;
                                                            ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                            if (imageView2 != null) {
                                                                i10 = c.C0331c.scan_title_tv;
                                                                TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                                if (tPTextView2 != null) {
                                                                    i10 = c.C0331c.scan_try_tv;
                                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = c.C0331c.scan_view;
                                                                        ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                                        if (imageView3 != null) {
                                                                            i10 = c.C0331c.scan_view_bg;
                                                                            ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                                            if (imageView4 != null) {
                                                                                i10 = c.C0331c.scroll_view;
                                                                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, i10);
                                                                                if (nestedScrollView != null) {
                                                                                    i10 = c.C0331c.setting_content_tv;
                                                                                    TextView textView5 = (TextView) d.a(view2, i10);
                                                                                    if (textView5 != null) {
                                                                                        i10 = c.C0331c.setting_title_tv;
                                                                                        TPTextView tPTextView3 = (TPTextView) d.a(view2, i10);
                                                                                        if (tPTextView3 != null) {
                                                                                            i10 = c.C0331c.setup_layout;
                                                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, i10);
                                                                                            if (constraintLayout3 != null) {
                                                                                                i10 = c.C0331c.setup_view;
                                                                                                ImageView imageView5 = (ImageView) d.a(view2, i10);
                                                                                                if (imageView5 != null) {
                                                                                                    i10 = c.C0331c.text_btn;
                                                                                                    TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view2, i10);
                                                                                                    if (tPUnderlineButton2 != null) {
                                                                                                        return new v((ConstraintLayout) view2, barrier, constraintLayout, textView, tPTextView, imageView, textView2, button, tPIndeterminateProgressButton, tPLoadingIndicator, button2, tPUnderlineButton, constraintLayout2, textView3, imageView2, tPTextView2, textView4, imageView3, imageView4, nestedScrollView, textView5, tPTextView3, constraintLayout3, imageView5, tPUnderlineButton2);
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
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_kid_shield_create, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48157a;
    }
}

package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.image.TPImageView;
import t1.c;
import t1.d;

public final class g0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52224a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final x0 f52225b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final y0 f52226c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final z0 f52227d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f52228e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52229f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52230g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f52231h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52232i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52233j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final LinearLayout f52234k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f52235l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPImageView f52236m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f52237n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f52238o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final LinearLayout f52239p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f52240q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TabLayout f52241r;

    private g0(@NonNull LinearLayout linearLayout, @NonNull x0 x0Var, @NonNull y0 y0Var, @NonNull z0 z0Var, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPImageView tPImageView, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull LinearLayout linearLayout3, @NonNull TextView textView3, @NonNull TabLayout tabLayout) {
        this.f52224a = linearLayout;
        this.f52225b = x0Var;
        this.f52226c = y0Var;
        this.f52227d = z0Var;
        this.f52228e = tPConstraintCardView;
        this.f52229f = imageView;
        this.f52230g = textView;
        this.f52231h = tPConstraintCardView2;
        this.f52232i = imageView2;
        this.f52233j = textView2;
        this.f52234k = linearLayout2;
        this.f52235l = tPConstraintCardView3;
        this.f52236m = tPImageView;
        this.f52237n = imageView3;
        this.f52238o = imageView4;
        this.f52239p = linearLayout3;
        this.f52240q = textView3;
        this.f52241r = tabLayout;
    }

    @NonNull
    public static g0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.light_brightness_layout;
        View a10 = d.a(view2, i10);
        if (a10 != null) {
            x0 a11 = x0.a(a10);
            i10 = c.e.light_color_picker_layout;
            View a12 = d.a(view2, i10);
            if (a12 != null) {
                y0 a13 = y0.a(a12);
                i10 = c.e.light_color_temperature_layout;
                View a14 = d.a(view2, i10);
                if (a14 != null) {
                    z0 a15 = z0.a(a14);
                    i10 = c.e.light_effect_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.e.light_effect_card_iv;
                        ImageView imageView = (ImageView) d.a(view2, i10);
                        if (imageView != null) {
                            i10 = c.e.light_effect_tv;
                            TextView textView = (TextView) d.a(view2, i10);
                            if (textView != null) {
                                i10 = c.e.light_schedule_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                if (tPConstraintCardView2 != null) {
                                    i10 = c.e.light_schedule_card_iv;
                                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                                    if (imageView2 != null) {
                                        i10 = c.e.light_schedule_tv;
                                        TextView textView2 = (TextView) d.a(view2, i10);
                                        if (textView2 != null) {
                                            i10 = c.e.light_setting_ll;
                                            LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
                                            if (linearLayout != null) {
                                                i10 = c.e.light_switch_card;
                                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                if (tPConstraintCardView3 != null) {
                                                    i10 = c.e.light_switch_card_iv;
                                                    TPImageView tPImageView = (TPImageView) d.a(view2, i10);
                                                    if (tPImageView != null) {
                                                        i10 = c.e.light_switch_iv;
                                                        ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                        if (imageView3 != null) {
                                                            i10 = c.e.light_switch_loading_iv;
                                                            ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                            if (imageView4 != null) {
                                                                i10 = c.e.light_switch_schedule_ll;
                                                                LinearLayout linearLayout2 = (LinearLayout) d.a(view2, i10);
                                                                if (linearLayout2 != null) {
                                                                    i10 = c.e.light_switch_tv;
                                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                                    if (textView3 != null) {
                                                                        i10 = c.e.light_tab_layout;
                                                                        TabLayout tabLayout = (TabLayout) d.a(view2, i10);
                                                                        if (tabLayout != null) {
                                                                            return new g0((LinearLayout) view2, a11, a13, a15, tPConstraintCardView, imageView, textView, tPConstraintCardView2, imageView2, textView2, linearLayout, tPConstraintCardView3, tPImageView, imageView3, imageView4, linearLayout2, textView3, tabLayout);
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
    public static g0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_detail_light_strip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52224a;
    }
}

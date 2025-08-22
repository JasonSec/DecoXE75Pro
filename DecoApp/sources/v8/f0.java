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

public final class f0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52185a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final x0 f52186b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final y0 f52187c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final z0 f52188d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f52189e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52190f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52191g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f52192h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f52193i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPImageView f52194j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f52195k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f52196l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final LinearLayout f52197m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f52198n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TabLayout f52199o;

    private f0(@NonNull LinearLayout linearLayout, @NonNull x0 x0Var, @NonNull y0 y0Var, @NonNull z0 z0Var, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPImageView tPImageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout3, @NonNull TextView textView2, @NonNull TabLayout tabLayout) {
        this.f52185a = linearLayout;
        this.f52186b = x0Var;
        this.f52187c = y0Var;
        this.f52188d = z0Var;
        this.f52189e = tPConstraintCardView;
        this.f52190f = imageView;
        this.f52191g = textView;
        this.f52192h = linearLayout2;
        this.f52193i = tPConstraintCardView2;
        this.f52194j = tPImageView;
        this.f52195k = imageView2;
        this.f52196l = imageView3;
        this.f52197m = linearLayout3;
        this.f52198n = textView2;
        this.f52199o = tabLayout;
    }

    @NonNull
    public static f0 a(@NonNull View view) {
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
                    i10 = c.e.light_schedule_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.e.light_schedule_card_iv;
                        ImageView imageView = (ImageView) d.a(view2, i10);
                        if (imageView != null) {
                            i10 = c.e.light_schedule_tv;
                            TextView textView = (TextView) d.a(view2, i10);
                            if (textView != null) {
                                i10 = c.e.light_setting_ll;
                                LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
                                if (linearLayout != null) {
                                    i10 = c.e.light_switch_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = c.e.light_switch_card_iv;
                                        TPImageView tPImageView = (TPImageView) d.a(view2, i10);
                                        if (tPImageView != null) {
                                            i10 = c.e.light_switch_iv;
                                            ImageView imageView2 = (ImageView) d.a(view2, i10);
                                            if (imageView2 != null) {
                                                i10 = c.e.light_switch_loading_iv;
                                                ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                if (imageView3 != null) {
                                                    i10 = c.e.light_switch_schedule_ll;
                                                    LinearLayout linearLayout2 = (LinearLayout) d.a(view2, i10);
                                                    if (linearLayout2 != null) {
                                                        i10 = c.e.light_switch_tv;
                                                        TextView textView2 = (TextView) d.a(view2, i10);
                                                        if (textView2 != null) {
                                                            i10 = c.e.light_tab_layout;
                                                            TabLayout tabLayout = (TabLayout) d.a(view2, i10);
                                                            if (tabLayout != null) {
                                                                return new f0((LinearLayout) view2, a11, a13, a15, tPConstraintCardView, imageView, textView, linearLayout, tPConstraintCardView2, tPImageView, imageView2, imageView3, linearLayout2, textView2, tabLayout);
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
    public static f0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_detail_light, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52185a;
    }
}

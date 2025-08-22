package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class d1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52805a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52806b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52807c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52808d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52809e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52810f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f52811g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f52812h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52813i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f52814j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f52815k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f52816l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f52817m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f52818n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f52819o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f52820p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f52821q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f52822r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f52823s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f52824t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPConstraintCardView f52825u;

    private d1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4) {
        this.f52805a = constraintLayout;
        this.f52806b = textView;
        this.f52807c = textView2;
        this.f52808d = textView3;
        this.f52809e = textView4;
        this.f52810f = tPConstraintCardView;
        this.f52811g = tPConstraintCardView2;
        this.f52812h = imageView;
        this.f52813i = imageView2;
        this.f52814j = imageView3;
        this.f52815k = imageView4;
        this.f52816l = textView5;
        this.f52817m = textView6;
        this.f52818n = textView7;
        this.f52819o = textView8;
        this.f52820p = textView9;
        this.f52821q = textView10;
        this.f52822r = textView11;
        this.f52823s = textView12;
        this.f52824t = tPConstraintCardView3;
        this.f52825u = tPConstraintCardView4;
    }

    @NonNull
    public static d1 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.device_count_tv_end_bottom;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.d.device_count_tv_end_top;
            TextView textView2 = (TextView) d.a(view2, i10);
            if (textView2 != null) {
                i10 = c.d.device_count_tv_start_bottom;
                TextView textView3 = (TextView) d.a(view2, i10);
                if (textView3 != null) {
                    i10 = c.d.device_count_tv_start_top;
                    TextView textView4 = (TextView) d.a(view2, i10);
                    if (textView4 != null) {
                        i10 = c.d.device_end_bottom_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.d.device_end_top_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                            if (tPConstraintCardView2 != null) {
                                i10 = c.d.device_icon_iv_end_bottom;
                                ImageView imageView = (ImageView) d.a(view2, i10);
                                if (imageView != null) {
                                    i10 = c.d.device_icon_iv_end_top;
                                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                                    if (imageView2 != null) {
                                        i10 = c.d.device_icon_iv_start_bottom;
                                        ImageView imageView3 = (ImageView) d.a(view2, i10);
                                        if (imageView3 != null) {
                                            i10 = c.d.device_icon_iv_start_top;
                                            ImageView imageView4 = (ImageView) d.a(view2, i10);
                                            if (imageView4 != null) {
                                                i10 = c.d.device_mac_tv_end_bottom;
                                                TextView textView5 = (TextView) d.a(view2, i10);
                                                if (textView5 != null) {
                                                    i10 = c.d.device_mac_tv_end_top;
                                                    TextView textView6 = (TextView) d.a(view2, i10);
                                                    if (textView6 != null) {
                                                        i10 = c.d.device_mac_tv_start_bottom;
                                                        TextView textView7 = (TextView) d.a(view2, i10);
                                                        if (textView7 != null) {
                                                            i10 = c.d.device_mac_tv_start_top;
                                                            TextView textView8 = (TextView) d.a(view2, i10);
                                                            if (textView8 != null) {
                                                                i10 = c.d.device_name_tv_end_bottom;
                                                                TextView textView9 = (TextView) d.a(view2, i10);
                                                                if (textView9 != null) {
                                                                    i10 = c.d.device_name_tv_end_top;
                                                                    TextView textView10 = (TextView) d.a(view2, i10);
                                                                    if (textView10 != null) {
                                                                        i10 = c.d.device_name_tv_start_bottom;
                                                                        TextView textView11 = (TextView) d.a(view2, i10);
                                                                        if (textView11 != null) {
                                                                            i10 = c.d.device_name_tv_start_top;
                                                                            TextView textView12 = (TextView) d.a(view2, i10);
                                                                            if (textView12 != null) {
                                                                                i10 = c.d.device_start_bottom_card;
                                                                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                                                if (tPConstraintCardView3 != null) {
                                                                                    i10 = c.d.device_start_top_card;
                                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, i10);
                                                                                    if (tPConstraintCardView4 != null) {
                                                                                        return new d1((ConstraintLayout) view2, textView, textView2, textView3, textView4, tPConstraintCardView, tPConstraintCardView2, imageView, imageView2, imageView3, imageView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, tPConstraintCardView3, tPConstraintCardView4);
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
    public static d1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_iot_tss_devices, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52805a;
    }
}

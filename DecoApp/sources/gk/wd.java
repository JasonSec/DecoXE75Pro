package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86155a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86156b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86157c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f86158d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f86159e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f86160f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f86161g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f86162h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f86163i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f86164j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f86165k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f86166l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f86167m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f86168n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final MaterialDivider f86169o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f86170p;

    private wd(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull ImageView imageView6, @NonNull ImageView imageView7, @NonNull ImageView imageView8, @NonNull ImageView imageView9, @NonNull ImageView imageView10, @NonNull ImageView imageView11, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView12) {
        this.f86155a = constraintLayout;
        this.f86156b = textView;
        this.f86157c = textView2;
        this.f86158d = imageView;
        this.f86159e = imageView2;
        this.f86160f = imageView3;
        this.f86161g = imageView4;
        this.f86162h = imageView5;
        this.f86163i = imageView6;
        this.f86164j = imageView7;
        this.f86165k = imageView8;
        this.f86166l = imageView9;
        this.f86167m = imageView10;
        this.f86168n = imageView11;
        this.f86169o = materialDivider;
        this.f86170p = imageView12;
    }

    @NonNull
    public static wd a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.bottom_note;
        TextView textView = (TextView) d.a(view2, R.id.bottom_note);
        if (textView != null) {
            i10 = R.id.bottom_tip;
            TextView textView2 = (TextView) d.a(view2, R.id.bottom_tip);
            if (textView2 != null) {
                i10 = R.id.close_btn;
                ImageView imageView = (ImageView) d.a(view2, R.id.close_btn);
                if (imageView != null) {
                    i10 = R.id.color_bar_down;
                    ImageView imageView2 = (ImageView) d.a(view2, R.id.color_bar_down);
                    if (imageView2 != null) {
                        i10 = R.id.color_bar_up;
                        ImageView imageView3 = (ImageView) d.a(view2, R.id.color_bar_up);
                        if (imageView3 != null) {
                            i10 = R.id.deco_device_im;
                            ImageView imageView4 = (ImageView) d.a(view2, R.id.deco_device_im);
                            if (imageView4 != null) {
                                i10 = R.id.device_ripple_1;
                                ImageView imageView5 = (ImageView) d.a(view2, R.id.device_ripple_1);
                                if (imageView5 != null) {
                                    i10 = R.id.device_ripple_2;
                                    ImageView imageView6 = (ImageView) d.a(view2, R.id.device_ripple_2);
                                    if (imageView6 != null) {
                                        i10 = R.id.device_ripple_3;
                                        ImageView imageView7 = (ImageView) d.a(view2, R.id.device_ripple_3);
                                        if (imageView7 != null) {
                                            i10 = R.id.earth_im;
                                            ImageView imageView8 = (ImageView) d.a(view2, R.id.earth_im);
                                            if (imageView8 != null) {
                                                i10 = R.id.earth_ripple_1;
                                                ImageView imageView9 = (ImageView) d.a(view2, R.id.earth_ripple_1);
                                                if (imageView9 != null) {
                                                    i10 = R.id.earth_ripple_2;
                                                    ImageView imageView10 = (ImageView) d.a(view2, R.id.earth_ripple_2);
                                                    if (imageView10 != null) {
                                                        i10 = R.id.earth_ripple_3;
                                                        ImageView imageView11 = (ImageView) d.a(view2, R.id.earth_ripple_3);
                                                        if (imageView11 != null) {
                                                            i10 = R.id.line;
                                                            MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.line);
                                                            if (materialDivider != null) {
                                                                i10 = R.id.state_icon;
                                                                ImageView imageView12 = (ImageView) d.a(view2, R.id.state_icon);
                                                                if (imageView12 != null) {
                                                                    return new wd((ConstraintLayout) view2, textView, textView2, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9, imageView10, imageView11, materialDivider, imageView12);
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
    public static wd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_speed_test_window_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86155a;
    }
}

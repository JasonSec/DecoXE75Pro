package r9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.subscription.c;
import com.tplink.apps.feature.subscription.view.ProgressWaveView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51854a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f51855b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f51856c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51857d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f51858e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewPager2PageIndicator f51859f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51860g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ViewPager2 f51861h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f51862i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextView f51863j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f51864k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextView f51865l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ProgressWaveView f51866m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f51867n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextView f51868o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPUnderlineButton f51869p;

    private d(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TextView textView2, @NonNull ViewPager2 viewPager2, @NonNull ImageView imageView3, @NonNull TPTextView tPTextView, @NonNull Group group, @NonNull TPTextView tPTextView2, @NonNull ProgressWaveView progressWaveView, @NonNull ImageView imageView4, @NonNull TPTextView tPTextView3, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f51854a = constraintLayout;
        this.f51855b = tPIndeterminateProgressButton;
        this.f51856c = imageView;
        this.f51857d = textView;
        this.f51858e = imageView2;
        this.f51859f = viewPager2PageIndicator;
        this.f51860g = textView2;
        this.f51861h = viewPager2;
        this.f51862i = imageView3;
        this.f51863j = tPTextView;
        this.f51864k = group;
        this.f51865l = tPTextView2;
        this.f51866m = progressWaveView;
        this.f51867n = imageView4;
        this.f51868o = tPTextView3;
        this.f51869p = tPUnderlineButton;
    }

    @NonNull
    public static d a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.billing_result_action_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) t1.d.a(view2, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.d.billing_result_close_iv;
            ImageView imageView = (ImageView) t1.d.a(view2, i10);
            if (imageView != null) {
                i10 = c.d.billing_result_detail_tv;
                TextView textView = (TextView) t1.d.a(view2, i10);
                if (textView != null) {
                    i10 = c.d.billing_result_halo_iv;
                    ImageView imageView2 = (ImageView) t1.d.a(view2, i10);
                    if (imageView2 != null) {
                        i10 = c.d.billing_result_introduce_indicator;
                        ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) t1.d.a(view2, i10);
                        if (viewPager2PageIndicator != null) {
                            i10 = c.d.billing_result_introduce_tv;
                            TextView textView2 = (TextView) t1.d.a(view2, i10);
                            if (textView2 != null) {
                                i10 = c.d.billing_result_introduce_viewpager;
                                ViewPager2 viewPager2 = (ViewPager2) t1.d.a(view2, i10);
                                if (viewPager2 != null) {
                                    i10 = c.d.billing_result_iv;
                                    ImageView imageView3 = (ImageView) t1.d.a(view2, i10);
                                    if (imageView3 != null) {
                                        i10 = c.d.billing_result_loading_tv;
                                        TPTextView tPTextView = (TPTextView) t1.d.a(view2, i10);
                                        if (tPTextView != null) {
                                            i10 = c.d.billing_result_progress_group;
                                            Group group = (Group) t1.d.a(view2, i10);
                                            if (group != null) {
                                                i10 = c.d.billing_result_progress_tv;
                                                TPTextView tPTextView2 = (TPTextView) t1.d.a(view2, i10);
                                                if (tPTextView2 != null) {
                                                    i10 = c.d.billing_result_progress_wv;
                                                    ProgressWaveView progressWaveView = (ProgressWaveView) t1.d.a(view2, i10);
                                                    if (progressWaveView != null) {
                                                        i10 = c.d.billing_result_shield_iv;
                                                        ImageView imageView4 = (ImageView) t1.d.a(view2, i10);
                                                        if (imageView4 != null) {
                                                            i10 = c.d.billing_result_tv;
                                                            TPTextView tPTextView3 = (TPTextView) t1.d.a(view2, i10);
                                                            if (tPTextView3 != null) {
                                                                i10 = c.d.contact_us_tv;
                                                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) t1.d.a(view2, i10);
                                                                if (tPUnderlineButton != null) {
                                                                    return new d((ConstraintLayout) view2, tPIndeterminateProgressButton, imageView, textView, imageView2, viewPager2PageIndicator, textView2, viewPager2, imageView3, tPTextView, group, tPTextView2, progressWaveView, imageView4, tPTextView3, tPUnderlineButton);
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
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_billing_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51854a;
    }
}

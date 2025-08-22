package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.image.TPImageView;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import t1.c;
import t1.d;

public final class k0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52342a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2PageIndicator f52343b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f52344c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2 f52345d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f52346e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52347f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f52348g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPImageView f52349h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52350i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f52351j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final LinearLayout f52352k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f52353l;

    private k0(@NonNull LinearLayout linearLayout, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2 viewPager2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPImageView tPImageView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2) {
        this.f52342a = linearLayout;
        this.f52343b = viewPager2PageIndicator;
        this.f52344c = constraintLayout;
        this.f52345d = viewPager2;
        this.f52346e = tPConstraintCardView;
        this.f52347f = textView;
        this.f52348g = tPConstraintCardView2;
        this.f52349h = tPImageView;
        this.f52350i = imageView;
        this.f52351j = imageView2;
        this.f52352k = linearLayout2;
        this.f52353l = textView2;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        int i10 = c.e.page_indicator;
        ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, i10);
        if (viewPager2PageIndicator != null) {
            i10 = c.e.smart_device_switch_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
            if (constraintLayout != null) {
                i10 = c.e.smart_device_viewpager;
                ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                if (viewPager2 != null) {
                    i10 = c.e.switch_schedule_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.e.switch_schedule_tv;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.e.switch_switch_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                            if (tPConstraintCardView2 != null) {
                                i10 = c.e.switch_switch_card_iv;
                                TPImageView tPImageView = (TPImageView) d.a(view, i10);
                                if (tPImageView != null) {
                                    i10 = c.e.switch_switch_iv;
                                    ImageView imageView = (ImageView) d.a(view, i10);
                                    if (imageView != null) {
                                        i10 = c.e.switch_switch_loading_iv;
                                        ImageView imageView2 = (ImageView) d.a(view, i10);
                                        if (imageView2 != null) {
                                            i10 = c.e.switch_switch_schedule_ll;
                                            LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
                                            if (linearLayout != null) {
                                                i10 = c.e.switch_switch_tv;
                                                TextView textView2 = (TextView) d.a(view, i10);
                                                if (textView2 != null) {
                                                    return new k0((LinearLayout) view, viewPager2PageIndicator, constraintLayout, viewPager2, tPConstraintCardView, textView, tPConstraintCardView2, tPImageView, imageView, imageView2, linearLayout, textView2);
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
    public static k0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_detail_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52342a;
    }
}

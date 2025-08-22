package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import t1.c;
import t1.d;

public final class h2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52936a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f52937b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52938c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2PageIndicator f52939d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52940e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewPager2 f52941f;

    private h2(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TextView textView2, @NonNull ViewPager2 viewPager2) {
        this.f52936a = constraintLayout;
        this.f52937b = button;
        this.f52938c = textView;
        this.f52939d = viewPager2PageIndicator;
        this.f52940e = textView2;
        this.f52941f = viewPager2;
    }

    @NonNull
    public static h2 a(@NonNull View view) {
        int i10 = c.d.guide_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.guide_description;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.guide_page_indicator;
                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, i10);
                if (viewPager2PageIndicator != null) {
                    i10 = c.d.guide_title;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.d.guide_viewpager;
                        ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                        if (viewPager2 != null) {
                            return new h2((ConstraintLayout) view, button, textView, viewPager2PageIndicator, textView2, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_sheet_onboarding_ocr_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52936a;
    }
}

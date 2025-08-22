package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ar implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80586a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f80587b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80588c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2PageIndicator f80589d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f80590e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewPager2 f80591f;

    private ar(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TextView textView2, @NonNull ViewPager2 viewPager2) {
        this.f80586a = constraintLayout;
        this.f80587b = button;
        this.f80588c = textView;
        this.f80589d = viewPager2PageIndicator;
        this.f80590e = textView2;
        this.f80591f = viewPager2;
    }

    @NonNull
    public static ar a(@NonNull View view) {
        int i10 = R.id.guide_btn;
        Button button = (Button) d.a(view, R.id.guide_btn);
        if (button != null) {
            i10 = R.id.guide_description;
            TextView textView = (TextView) d.a(view, R.id.guide_description);
            if (textView != null) {
                i10 = R.id.guide_page_indicator;
                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.guide_page_indicator);
                if (viewPager2PageIndicator != null) {
                    i10 = R.id.guide_title;
                    TextView textView2 = (TextView) d.a(view, R.id.guide_title);
                    if (textView2 != null) {
                        i10 = R.id.guide_viewpager;
                        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.guide_viewpager);
                        if (viewPager2 != null) {
                            return new ar((ConstraintLayout) view, button, textView, viewPager2PageIndicator, textView2, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ar c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ar d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_onboarding_ocr_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80586a;
    }
}

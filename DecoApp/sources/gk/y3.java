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
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86569a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2PageIndicator f86570b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f86571c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f86572d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f86573e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f86574f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86575g;

    private y3(@NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull ViewPager2 viewPager2, @NonNull ek ekVar, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button, @NonNull TextView textView) {
        this.f86569a = constraintLayout;
        this.f86570b = viewPager2PageIndicator;
        this.f86571c = viewPager2;
        this.f86572d = ekVar;
        this.f86573e = tPUnderlineButton;
        this.f86574f = button;
        this.f86575g = textView;
    }

    @NonNull
    public static y3 a(@NonNull View view) {
        int i10 = R.id.indicator;
        ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.indicator);
        if (viewPager2PageIndicator != null) {
            i10 = R.id.location_guide_view_page;
            ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.location_guide_view_page);
            if (viewPager2 != null) {
                i10 = R.id.manager_tip_layout;
                View a10 = d.a(view, R.id.manager_tip_layout);
                if (a10 != null) {
                    ek a11 = ek.a(a10);
                    i10 = R.id.saved_btn;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.saved_btn);
                    if (tPUnderlineButton != null) {
                        i10 = R.id.test_btn;
                        Button button = (Button) d.a(view, R.id.test_btn);
                        if (button != null) {
                            i10 = R.id.top_tips;
                            TextView textView = (TextView) d.a(view, R.id.top_tips);
                            if (textView != null) {
                                return new y3((ConstraintLayout) view, viewPager2PageIndicator, viewPager2, a11, tPUnderlineButton, button, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_location_optimize, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86569a;
    }
}

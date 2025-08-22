package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class yn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86735a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86736b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2PageIndicator f86737c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86738d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86739e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewPager2 f86740f;

    private yn(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ViewPager2 viewPager2) {
        this.f86735a = nestedScrollView;
        this.f86736b = button;
        this.f86737c = viewPager2PageIndicator;
        this.f86738d = textView;
        this.f86739e = textView2;
        this.f86740f = viewPager2;
    }

    @NonNull
    public static yn a(@NonNull View view) {
        int i10 = R.id.confirm_btn;
        Button button = (Button) d.a(view, R.id.confirm_btn);
        if (button != null) {
            i10 = R.id.guide_indicator;
            ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.guide_indicator);
            if (viewPager2PageIndicator != null) {
                i10 = R.id.widget_create_guide_subtitle;
                TextView textView = (TextView) d.a(view, R.id.widget_create_guide_subtitle);
                if (textView != null) {
                    i10 = R.id.widget_create_guide_title;
                    TextView textView2 = (TextView) d.a(view, R.id.widget_create_guide_title);
                    if (textView2 != null) {
                        i10 = R.id.widget_create_guide_vg;
                        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.widget_create_guide_vg);
                        if (viewPager2 != null) {
                            return new yn((NestedScrollView) view, button, viewPager2PageIndicator, textView, textView2, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static yn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_create_vpn_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86735a;
    }
}

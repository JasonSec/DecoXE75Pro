package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import t1.c;
import t1.d;

public final class e1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f52173a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f52174b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2PageIndicator f52175c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f52176d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f52177e;

    private e1(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ViewPager2 viewPager2) {
        this.f52173a = nestedScrollView;
        this.f52174b = button;
        this.f52175c = viewPager2PageIndicator;
        this.f52176d = tPUnderlineButton;
        this.f52177e = viewPager2;
    }

    @NonNull
    public static e1 a(@NonNull View view) {
        int i10 = c.e.guide_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.e.guide_page_indicator;
            ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, i10);
            if (viewPager2PageIndicator != null) {
                i10 = c.e.guide_text_btn;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                if (tPUnderlineButton != null) {
                    i10 = c.e.guide_viewpager;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                    if (viewPager2 != null) {
                        return new e1((NestedScrollView) view, button, viewPager2PageIndicator, tPUnderlineButton, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_sheet_smart_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f52173a;
    }
}

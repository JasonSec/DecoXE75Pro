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

public final class ip implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82738a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82739b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82740c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2PageIndicator f82741d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f82742e;

    private ip(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull ViewPager2 viewPager2) {
        this.f82738a = constraintLayout;
        this.f82739b = button;
        this.f82740c = textView;
        this.f82741d = viewPager2PageIndicator;
        this.f82742e = viewPager2;
    }

    @NonNull
    public static ip a(@NonNull View view) {
        int i10 = R.id.add_this_btn;
        Button button = (Button) d.a(view, R.id.add_this_btn);
        if (button != null) {
            i10 = R.id.content_title;
            TextView textView = (TextView) d.a(view, R.id.content_title);
            if (textView != null) {
                i10 = R.id.indicator;
                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.indicator);
                if (viewPager2PageIndicator != null) {
                    i10 = R.id.view_pager;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.view_pager);
                    if (viewPager2 != null) {
                        return new ip((ConstraintLayout) view, button, textView, viewPager2PageIndicator, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ip c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ip d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_iot_tss_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82738a;
    }
}

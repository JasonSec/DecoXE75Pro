package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.list.TPListSectionView;
import t1.c;
import t1.d;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52993a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2PageIndicator f52994b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f52995c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f52996d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52997e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52998f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52999g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ViewPager2 f53000h;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ViewPager2 viewPager2) {
        this.f52993a = constraintLayout;
        this.f52994b = viewPager2PageIndicator;
        this.f52995c = tPListSectionView;
        this.f52996d = recyclerView;
        this.f52997e = textView;
        this.f52998f = textView2;
        this.f52999g = textView3;
        this.f53000h = viewPager2;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = c.d.indicator;
        ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, i10);
        if (viewPager2PageIndicator != null) {
            i10 = c.d.iot_device_tv;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
            if (tPListSectionView != null) {
                i10 = c.d.iot_tplink_device_list;
                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                if (recyclerView != null) {
                    i10 = c.d.select_device_title;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.d.tss_found_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.d.tss_scan_tv;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                i10 = c.d.view_pager;
                                ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                                if (viewPager2 != null) {
                                    return new k((ConstraintLayout) view, viewPager2PageIndicator, tPListSectionView, recyclerView, textView, textView2, textView3, viewPager2);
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
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_setup_tplink_device_category, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52993a;
    }
}

package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.chip.Chip;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class h0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33357a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Chip f33358b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33359c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33360d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f33361e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33362f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Chip f33363g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f33364h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f33365i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ViewPager2 f33366j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Chip f33367k;

    private h0(@NonNull NestedScrollView nestedScrollView, @NonNull Chip chip2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TextView textView3, @NonNull Chip chip3, @NonNull LinearLayout linearLayout, @NonNull TextView textView4, @NonNull ViewPager2 viewPager2, @NonNull Chip chip4) {
        this.f33357a = nestedScrollView;
        this.f33358b = chip2;
        this.f33359c = textView;
        this.f33360d = textView2;
        this.f33361e = tPTextView;
        this.f33362f = textView3;
        this.f33363g = chip3;
        this.f33364h = linearLayout;
        this.f33365i = textView4;
        this.f33366j = viewPager2;
        this.f33367k = chip4;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        int i10 = c.e.balanced_chip;
        Chip chip2 = (Chip) d.a(view, i10);
        if (chip2 != null) {
            i10 = c.e.eco_describe_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.eco_introduce_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.e.eco_v2_help_tv1;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        i10 = c.e.eco_v2_help_v4;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.e.efficient_chip;
                            Chip chip3 = (Chip) d.a(view, i10);
                            if (chip3 != null) {
                                i10 = c.e.mode_cl;
                                LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
                                if (linearLayout != null) {
                                    i10 = c.e.network_unsteady_tip;
                                    TextView textView4 = (TextView) d.a(view, i10);
                                    if (textView4 != null) {
                                        i10 = c.e.power_mode_view_pager;
                                        ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                                        if (viewPager2 != null) {
                                            i10 = c.e.standby_chip;
                                            Chip chip4 = (Chip) d.a(view, i10);
                                            if (chip4 != null) {
                                                return new h0((NestedScrollView) view, chip2, textView, textView2, tPTextView, textView3, chip3, linearLayout, textView4, viewPager2, chip4);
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
    public static h0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_mode_advanced_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33357a;
    }
}

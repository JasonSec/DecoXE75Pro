package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class a0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80382a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80383b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f80384c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f80385d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f80386e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80387f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80388g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ViewPager2PageIndicator f80389h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ek f80390i;

    private a0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView, @NonNull ViewPager2 viewPager2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull ek ekVar) {
        this.f80382a = constraintLayout;
        this.f80383b = textView;
        this.f80384c = tPListSectionView;
        this.f80385d = recyclerView;
        this.f80386e = viewPager2;
        this.f80387f = textView2;
        this.f80388g = textView3;
        this.f80389h = viewPager2PageIndicator;
        this.f80390i = ekVar;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        int i10 = R.id.avs_amazon_mark_text;
        TextView textView = (TextView) d.a(view, R.id.avs_amazon_mark_text);
        if (textView != null) {
            i10 = R.id.avs_deco_tv;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.avs_deco_tv);
            if (tPListSectionView != null) {
                i10 = R.id.avs_device_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.avs_device_list_rv);
                if (recyclerView != null) {
                    i10 = R.id.avs_example_page;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.avs_example_page);
                    if (viewPager2 != null) {
                        i10 = R.id.avs_extend_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.avs_extend_tv);
                        if (textView2 != null) {
                            i10 = R.id.avs_guide_note_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.avs_guide_note_tv);
                            if (textView3 != null) {
                                i10 = R.id.indicator;
                                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.indicator);
                                if (viewPager2PageIndicator != null) {
                                    i10 = R.id.manager_tip_layout;
                                    View a10 = d.a(view, R.id.manager_tip_layout);
                                    if (a10 != null) {
                                        return new a0((ConstraintLayout) view, textView, tPListSectionView, recyclerView, viewPager2, textView2, textView3, viewPager2PageIndicator, ek.a(a10));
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
    public static a0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_avs, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80382a;
    }
}

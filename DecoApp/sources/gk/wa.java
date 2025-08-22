package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wa implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86135a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86136b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2PageIndicator f86137c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f86138d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f86139e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageButton f86140f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f86141g;

    private wa(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TPTextView tPTextView, @NonNull ViewPager2 viewPager2, @NonNull ImageButton imageButton, @NonNull g gVar) {
        this.f86135a = constraintLayout;
        this.f86136b = textView;
        this.f86137c = viewPager2PageIndicator;
        this.f86138d = tPTextView;
        this.f86139e = viewPager2;
        this.f86140f = imageButton;
        this.f86141g = gVar;
    }

    @NonNull
    public static wa a(@NonNull View view) {
        int i10 = R.id.place_guide_content;
        TextView textView = (TextView) d.a(view, R.id.place_guide_content);
        if (textView != null) {
            i10 = R.id.place_guide_indicator;
            ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.place_guide_indicator);
            if (viewPager2PageIndicator != null) {
                i10 = R.id.place_guide_title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.place_guide_title);
                if (tPTextView != null) {
                    i10 = R.id.place_guide_view_page;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.place_guide_view_page);
                    if (viewPager2 != null) {
                        i10 = R.id.primary_button;
                        ImageButton imageButton = (ImageButton) d.a(view, R.id.primary_button);
                        if (imageButton != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new wa((ConstraintLayout) view, textView, viewPager2PageIndicator, tPTextView, viewPager2, imageButton, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wa c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wa d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_cpe_place_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86135a;
    }
}

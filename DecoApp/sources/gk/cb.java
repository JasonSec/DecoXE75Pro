package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.button.TPProgressButton;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80990a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPProgressButton f80991b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80992c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2PageIndicator f80993d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f80994e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewPager2 f80995f;

    private cb(@NonNull ConstraintLayout constraintLayout, @NonNull TPProgressButton tPProgressButton, @NonNull TextView textView, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TPTextView tPTextView, @NonNull ViewPager2 viewPager2) {
        this.f80990a = constraintLayout;
        this.f80991b = tPProgressButton;
        this.f80992c = textView;
        this.f80993d = viewPager2PageIndicator;
        this.f80994e = tPTextView;
        this.f80995f = viewPager2;
    }

    @NonNull
    public static cb a(@NonNull View view) {
        int i10 = R.id.btn_progress;
        TPProgressButton tPProgressButton = (TPProgressButton) d.a(view, R.id.btn_progress);
        if (tPProgressButton != null) {
            i10 = R.id.content_tv;
            TextView textView = (TextView) d.a(view, R.id.content_tv);
            if (textView != null) {
                i10 = R.id.indicator;
                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.indicator);
                if (viewPager2PageIndicator != null) {
                    i10 = R.id.title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                    if (tPTextView != null) {
                        i10 = R.id.view_pager;
                        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.view_pager);
                        if (viewPager2 != null) {
                            return new cb((ConstraintLayout) view, tPProgressButton, textView, viewPager2PageIndicator, tPTextView, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_fast_switch_fap, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80990a;
    }
}

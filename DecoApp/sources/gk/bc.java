package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80741a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f80742b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f80743c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2PageIndicator f80744d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f80745e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f80746f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ViewPager2 f80747g;

    private bc(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull Button button2, @NonNull g gVar, @NonNull ViewPager2 viewPager2) {
        this.f80741a = constraintLayout;
        this.f80742b = button;
        this.f80743c = tPUnderlineButton;
        this.f80744d = viewPager2PageIndicator;
        this.f80745e = button2;
        this.f80746f = gVar;
        this.f80747g = viewPager2;
    }

    @NonNull
    public static bc a(@NonNull View view) {
        int i10 = R.id.ignore_btn;
        Button button = (Button) d.a(view, R.id.ignore_btn);
        if (button != null) {
            i10 = R.id.link_text_button;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.link_text_button);
            if (tPUnderlineButton != null) {
                i10 = R.id.page_indicator;
                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.page_indicator);
                if (viewPager2PageIndicator != null) {
                    i10 = R.id.retry_btn;
                    Button button2 = (Button) d.a(view, R.id.retry_btn);
                    if (button2 != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            g a11 = g.a(a10);
                            i10 = R.id.view_pager;
                            ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.view_pager);
                            if (viewPager2 != null) {
                                return new bc((ConstraintLayout) view, button, tPUnderlineButton, viewPager2PageIndicator, button2, a11, viewPager2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_re_onboarding_signal, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80741a;
    }
}

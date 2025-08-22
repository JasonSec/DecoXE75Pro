package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;
import t1.d;

public final class v1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47677a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f47678b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f47679c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2 f47680d;

    private v1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ViewPager2 viewPager2) {
        this.f47677a = constraintLayout;
        this.f47678b = button;
        this.f47679c = tPUnderlineButton;
        this.f47680d = viewPager2;
    }

    @NonNull
    public static v1 a(@NonNull View view) {
        int i10 = c.d.guide_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.guide_text_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
            if (tPUnderlineButton != null) {
                i10 = c.d.guide_viewpager;
                ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                if (viewPager2 != null) {
                    return new v1((ConstraintLayout) view, button, tPUnderlineButton, viewPager2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47677a;
    }
}

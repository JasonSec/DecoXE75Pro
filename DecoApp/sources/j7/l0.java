package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class l0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33434a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f33435b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f33436c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f33437d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f33438e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f33439f;

    private l0(@NonNull NestedScrollView nestedScrollView, @NonNull ViewPager2 viewPager2, @NonNull Button button, @NonNull Group group, @NonNull ImageView imageView, @NonNull TPTextView tPTextView) {
        this.f33434a = nestedScrollView;
        this.f33435b = viewPager2;
        this.f33436c = button;
        this.f33437d = group;
        this.f33438e = imageView;
        this.f33439f = tPTextView;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        int i10 = c.e.eco_guide_viewpager;
        ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
        if (viewPager2 != null) {
            i10 = c.e.ready_btn;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.e.ready_group;
                Group group = (Group) d.a(view, i10);
                if (group != null) {
                    i10 = c.e.ready_iv;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.e.ready_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new l0((NestedScrollView) view, viewPager2, button, group, imageView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_mode_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33434a;
    }
}

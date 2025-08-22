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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81395a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f81396b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f81397c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2 f81398d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81399e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f81400f;

    private dp(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull Button button, @NonNull ViewPager2 viewPager2, @NonNull TextView textView, @NonNull Button button2) {
        this.f81395a = constraintLayout;
        this.f81396b = view;
        this.f81397c = button;
        this.f81398d = viewPager2;
        this.f81399e = textView;
        this.f81400f = button2;
    }

    @NonNull
    public static dp a(@NonNull View view) {
        int i10 = R.id.anchor_view;
        View a10 = d.a(view, R.id.anchor_view);
        if (a10 != null) {
            i10 = R.id.home_mode_guide_btn;
            Button button = (Button) d.a(view, R.id.home_mode_guide_btn);
            if (button != null) {
                i10 = R.id.home_mode_guide_pager;
                ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.home_mode_guide_pager);
                if (viewPager2 != null) {
                    i10 = R.id.home_mode_guide_title;
                    TextView textView = (TextView) d.a(view, R.id.home_mode_guide_title);
                    if (textView != null) {
                        i10 = R.id.not_set_block_time_btn;
                        Button button2 = (Button) d.a(view, R.id.not_set_block_time_btn);
                        if (button2 != null) {
                            return new dp((ConstraintLayout) view, a10, button, viewPager2, textView, button2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static dp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_home_mode_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81395a;
    }
}

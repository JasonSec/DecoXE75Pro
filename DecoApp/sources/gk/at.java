package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class at implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80597a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f80598b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f80599c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f80600d;

    private at(@NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2 viewPager2, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f80597a = constraintLayout;
        this.f80598b = viewPager2;
        this.f80599c = tPTextView;
        this.f80600d = button;
    }

    @NonNull
    public static at a(@NonNull View view) {
        int i10 = R.id.guide_time_machine;
        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.guide_time_machine);
        if (viewPager2 != null) {
            i10 = R.id.how_to_time_machine;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.how_to_time_machine);
            if (tPTextView != null) {
                i10 = R.id.time_machine_next_btn;
                Button button = (Button) d.a(view, R.id.time_machine_next_btn);
                if (button != null) {
                    return new at((ConstraintLayout) view, viewPager2, tPTextView, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static at c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static at d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_time_machine_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80597a;
    }
}

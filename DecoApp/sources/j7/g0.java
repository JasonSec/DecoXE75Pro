package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class g0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33340a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f33341b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f33342c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final SlideTimePickerView f33343d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33344e;

    private g0(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull SlideTimePickerView slideTimePickerView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f33340a = nestedScrollView;
        this.f33341b = button;
        this.f33342c = tPTextView;
        this.f33343d = slideTimePickerView;
        this.f33344e = tPConstraintCardView;
    }

    @NonNull
    public static g0 a(@NonNull View view) {
        int i10 = c.e.deselect_all_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.e.off_time_tip_tv;
            TPTextView tPTextView = (TPTextView) d.a(view, i10);
            if (tPTextView != null) {
                i10 = c.e.slide_time_picker_view;
                SlideTimePickerView slideTimePickerView = (SlideTimePickerView) d.a(view, i10);
                if (slideTimePickerView != null) {
                    i10 = c.e.sync_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView != null) {
                        return new g0((NestedScrollView) view, button, tPTextView, slideTimePickerView, tPConstraintCardView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_guide_power_period_set, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33340a;
    }
}

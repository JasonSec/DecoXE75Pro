package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView;
import t1.c;
import t1.d;

public final class n0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33458a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f33459b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33460c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final SlideTimePickerView f33461d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f33462e;

    private n0(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull TextView textView, @NonNull SlideTimePickerView slideTimePickerView, @NonNull MaterialCardView materialCardView) {
        this.f33458a = linearLayout;
        this.f33459b = button;
        this.f33460c = textView;
        this.f33461d = slideTimePickerView;
        this.f33462e = materialCardView;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        int i10 = c.e.deselect_all_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.e.off_time_tip_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.slide_time_picker_view;
                SlideTimePickerView slideTimePickerView = (SlideTimePickerView) d.a(view, i10);
                if (slideTimePickerView != null) {
                    i10 = c.e.sync_cv;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
                    if (materialCardView != null) {
                        return new n0((LinearLayout) view, button, textView, slideTimePickerView, materialCardView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_mode_power_period_set, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33458a;
    }
}

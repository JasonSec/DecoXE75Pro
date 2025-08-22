package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePeriodPickerView;
import t1.c;
import t1.d;

public final class j0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47337a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f47338b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTimePeriodPickerView f47339c;

    private j0(@NonNull LinearLayout linearLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTimePeriodPickerView tPTimePeriodPickerView) {
        this.f47337a = linearLayout;
        this.f47338b = tPTwoLineItemView;
        this.f47339c = tPTimePeriodPickerView;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        int i10 = c.d.time_content_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.d.time_picker_view;
            TPTimePeriodPickerView tPTimePeriodPickerView = (TPTimePeriodPickerView) d.a(view, i10);
            if (tPTimePeriodPickerView != null) {
                return new j0((LinearLayout) view, tPTwoLineItemView, tPTimePeriodPickerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47337a;
    }
}

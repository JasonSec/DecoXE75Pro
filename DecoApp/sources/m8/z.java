package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.report.c;
import com.tplink.design.picker.TPDatePickerView;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48850a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48851b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPDatePickerView f48852c;

    private z(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPDatePickerView tPDatePickerView) {
        this.f48850a = constraintLayout;
        this.f48851b = button;
        this.f48852c = tPDatePickerView;
    }

    @NonNull
    public static z a(@NonNull View view) {
        int i10 = c.e.confirm_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.e.date_picker;
            TPDatePickerView tPDatePickerView = (TPDatePickerView) d.a(view, i10);
            if (tPDatePickerView != null) {
                return new z((ConstraintLayout) view, button, tPDatePickerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.sheet_parent_control_month_picker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48850a;
    }
}

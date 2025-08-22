package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.picker.TPDatePickerView;
import t1.c;
import t1.d;

public final class x1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47723a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f47724b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPDatePickerView f47725c;

    private x1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPDatePickerView tPDatePickerView) {
        this.f47723a = constraintLayout;
        this.f47724b = button;
        this.f47725c = tPDatePickerView;
    }

    @NonNull
    public static x1 a(@NonNull View view) {
        int i10 = c.d.confirm_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.date_picker;
            TPDatePickerView tPDatePickerView = (TPDatePickerView) d.a(view, i10);
            if (tPDatePickerView != null) {
                return new x1((ConstraintLayout) view, button, tPDatePickerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_month_picker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47723a;
    }
}

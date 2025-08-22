package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.picker.TPWheelView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84830a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84831b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPWheelView f84832c;

    private qq(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPWheelView tPWheelView) {
        this.f84830a = constraintLayout;
        this.f84831b = button;
        this.f84832c = tPWheelView;
    }

    @NonNull
    public static qq a(@NonNull View view) {
        int i10 = R.id.btn_confirm;
        Button button = (Button) d.a(view, R.id.btn_confirm);
        if (button != null) {
            i10 = R.id.picker;
            TPWheelView tPWheelView = (TPWheelView) d.a(view, R.id.picker);
            if (tPWheelView != null) {
                return new qq((ConstraintLayout) view, button, tPWheelView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static qq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_month_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84830a;
    }
}

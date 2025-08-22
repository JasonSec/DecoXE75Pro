package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class to implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85539a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85540b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPWheelView f85541c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f85542d;

    private to(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPWheelView tPWheelView, @NonNull TPTextView tPTextView) {
        this.f85539a = constraintLayout;
        this.f85540b = button;
        this.f85541c = tPWheelView;
        this.f85542d = tPTextView;
    }

    @NonNull
    public static to a(@NonNull View view) {
        int i10 = R.id.btn_confirm;
        Button button = (Button) d.a(view, R.id.btn_confirm);
        if (button != null) {
            i10 = R.id.picker;
            TPWheelView tPWheelView = (TPWheelView) d.a(view, R.id.picker);
            if (tPWheelView != null) {
                i10 = R.id.reward_time_tip;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.reward_time_tip);
                if (tPTextView != null) {
                    return new to((ConstraintLayout) view, button, tPWheelView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static to c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static to d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_extra_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85539a;
    }
}

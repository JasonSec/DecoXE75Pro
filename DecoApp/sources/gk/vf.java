package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85963a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f85964b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85965c;

    private vf(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView) {
        this.f85963a = constraintLayout;
        this.f85964b = tPTwoLineItemView;
        this.f85965c = textView;
    }

    @NonNull
    public static vf a(@NonNull View view) {
        int i10 = R.id.schedule_device;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.schedule_device);
        if (tPTwoLineItemView != null) {
            i10 = R.id.schedule_not_support_device_tip;
            TextView textView = (TextView) d.a(view, R.id.schedule_not_support_device_tip);
            if (textView != null) {
                return new vf((ConstraintLayout) view, tPTwoLineItemView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_led_schedule_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85963a;
    }
}

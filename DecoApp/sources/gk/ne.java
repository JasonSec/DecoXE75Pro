package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ne implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83905a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f83906b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f83907c;

    private ne(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f83905a = tPConstraintCardView;
        this.f83906b = tPIndeterminateProgressButton;
        this.f83907c = tPTwoLineItemView;
    }

    @NonNull
    public static ne a(@NonNull View view) {
        int i10 = R.id.device_alexa_enable_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.device_alexa_enable_btn);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.device_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.device_item);
            if (tPTwoLineItemView != null) {
                return new ne((TPConstraintCardView) view, tPIndeterminateProgressButton, tPTwoLineItemView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ne c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ne d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_avs_device_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83905a;
    }
}

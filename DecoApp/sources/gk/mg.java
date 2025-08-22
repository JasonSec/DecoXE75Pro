package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83710a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f83711b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f83712c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPIndeterminateProgressButton f83713d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f83714e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f83715f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f83716g;

    private mg(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Group group, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Button button) {
        this.f83710a = tPConstraintCardView;
        this.f83711b = tPIndeterminateProgressButton;
        this.f83712c = group;
        this.f83713d = tPIndeterminateProgressButton2;
        this.f83714e = tPConstraintCardView2;
        this.f83715f = tPTwoLineItemView;
        this.f83716g = button;
    }

    @NonNull
    public static mg a(@NonNull View view) {
        int i10 = R.id.approve_bt;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.approve_bt);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.approve_group;
            Group group = (Group) d.a(view, R.id.approve_group);
            if (group != null) {
                i10 = R.id.decline_bt;
                TPIndeterminateProgressButton tPIndeterminateProgressButton2 = (TPIndeterminateProgressButton) d.a(view, R.id.decline_bt);
                if (tPIndeterminateProgressButton2 != null) {
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                    i10 = R.id.message_lv;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.message_lv);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.upgrade_bt;
                        Button button = (Button) d.a(view, R.id.upgrade_bt);
                        if (button != null) {
                            return new mg(tPConstraintCardView, tPIndeterminateProgressButton, group, tPIndeterminateProgressButton2, tPConstraintCardView, tPTwoLineItemView, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static mg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_operation_message, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83710a;
    }
}

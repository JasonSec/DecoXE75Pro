package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ve implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85957a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f85958b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f85959c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPIndeterminateProgressButton f85960d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f85961e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f85962f;

    private ve(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Group group, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton2, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f85957a = constraintLayout;
        this.f85958b = tPIndeterminateProgressButton;
        this.f85959c = group;
        this.f85960d = tPIndeterminateProgressButton2;
        this.f85961e = constraintLayout2;
        this.f85962f = tPTwoLineItemView;
    }

    @NonNull
    public static ve a(@NonNull View view) {
        int i10 = R.id.approve_bt;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.approve_bt);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.approve_group;
            Group group = (Group) d.a(view, R.id.approve_group);
            if (group != null) {
                i10 = R.id.decline_bt;
                TPIndeterminateProgressButton tPIndeterminateProgressButton2 = (TPIndeterminateProgressButton) d.a(view, R.id.decline_bt);
                if (tPIndeterminateProgressButton2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = R.id.message_lv;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.message_lv);
                    if (tPTwoLineItemView != null) {
                        return new ve(constraintLayout, tPIndeterminateProgressButton, group, tPIndeterminateProgressButton2, constraintLayout, tPTwoLineItemView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ve c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ve d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_client_access_message, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85957a;
    }
}

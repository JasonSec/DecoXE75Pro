package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ud implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85710a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85711b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f85712c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f85713d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f85714e;

    private ud(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f85710a = constraintLayout;
        this.f85711b = textView;
        this.f85712c = tPTwoLineItemView;
        this.f85713d = tPTwoLineItemView2;
        this.f85714e = tPConstraintCardView;
    }

    @NonNull
    public static ud a(@NonNull View view) {
        int i10 = R.id.multi_server_learn_more_tv;
        TextView textView = (TextView) d.a(view, R.id.multi_server_learn_more_tv);
        if (textView != null) {
            i10 = R.id.multi_server_tw;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.multi_server_tw);
            if (tPTwoLineItemView != null) {
                i10 = R.id.single_server_tw;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.single_server_tw);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.test_server_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.test_server_cv);
                    if (tPConstraintCardView != null) {
                        return new ud((ConstraintLayout) view, textView, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ud c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ud d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_speed_test_select_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85710a;
    }
}

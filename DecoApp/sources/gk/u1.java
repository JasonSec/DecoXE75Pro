package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85604a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f85605b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85606c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f85607d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f85608e;

    private u1(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f85604a = constraintLayout;
        this.f85605b = tPBlankView;
        this.f85606c = tPConstraintCardView;
        this.f85607d = tPTwoLineItemView;
        this.f85608e = tPTwoLineItemView2;
    }

    @NonNull
    public static u1 a(@NonNull View view) {
        int i10 = R.id.connection_alerts_blank;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.connection_alerts_blank);
        if (tPBlankView != null) {
            i10 = R.id.connection_alerts_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.connection_alerts_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.known_device_alerts_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.known_device_alerts_item);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.new_device_alerts_item;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.new_device_alerts_item);
                    if (tPTwoLineItemView2 != null) {
                        return new u1((ConstraintLayout) view, tPBlankView, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_connection_alerts, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85604a;
    }
}

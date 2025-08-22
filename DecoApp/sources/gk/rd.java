package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85012a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f85013b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85014c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f85015d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f85016e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f85017f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f85018g;

    private rd(@NonNull NestedScrollView nestedScrollView, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3) {
        this.f85012a = nestedScrollView;
        this.f85013b = ekVar;
        this.f85014c = tPConstraintCardView;
        this.f85015d = tPSingleLineItemView;
        this.f85016e = tPConstraintCardView2;
        this.f85017f = tPSingleLineItemView2;
        this.f85018g = tPSingleLineItemView3;
    }

    @NonNull
    public static rd a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.new_message_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.new_message_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.new_message_tv;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.new_message_tv);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.sms_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.sms_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.sms_inbox;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.sms_inbox);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.sms_sent;
                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, R.id.sms_sent);
                            if (tPSingleLineItemView3 != null) {
                                return new rd((NestedScrollView) view, a11, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, tPSingleLineItemView2, tPSingleLineItemView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static rd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_sms_overview, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85012a;
    }
}

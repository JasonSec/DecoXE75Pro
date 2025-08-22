package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class b7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80682a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f80683b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f80684c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f80685d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPListSectionView f80686e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80687f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80688g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ek f80689h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f80690i;

    private b7(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ek ekVar, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f80682a = constraintLayout;
        this.f80683b = tPSingleLineItemView;
        this.f80684c = tPConstraintCardView;
        this.f80685d = recyclerView;
        this.f80686e = tPListSectionView;
        this.f80687f = textView;
        this.f80688g = textView2;
        this.f80689h = ekVar;
        this.f80690i = tPTwoLineItemView;
    }

    @NonNull
    public static b7 a(@NonNull View view) {
        int i10 = R.id.emergency_num_switch;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.emergency_num_switch);
        if (tPSingleLineItemView != null) {
            i10 = R.id.emergency_num_switch_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.emergency_num_switch_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.emergency_numbers_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.emergency_numbers_rv);
                if (recyclerView != null) {
                    i10 = R.id.emergency_numbers_title_tv;
                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.emergency_numbers_title_tv);
                    if (tPListSectionView != null) {
                        i10 = R.id.emergency_tip_tv;
                        TextView textView = (TextView) d.a(view, R.id.emergency_tip_tv);
                        if (textView != null) {
                            i10 = R.id.emergency_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.emergency_tv);
                            if (textView2 != null) {
                                i10 = R.id.manager_tip_layout;
                                View a10 = d.a(view, R.id.manager_tip_layout);
                                if (a10 != null) {
                                    ek a11 = ek.a(a10);
                                    i10 = R.id.operation_time;
                                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.operation_time);
                                    if (tPTwoLineItemView != null) {
                                        return new b7((ConstraintLayout) view, tPSingleLineItemView, tPConstraintCardView, recyclerView, tPListSectionView, textView, textView2, a11, tPTwoLineItemView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_voip_emergency, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80682a;
    }
}

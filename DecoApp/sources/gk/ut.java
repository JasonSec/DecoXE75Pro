package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ut implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85812a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f85813b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85814c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85815d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f85816e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f85817f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85818g;

    private ut(@NonNull NestedScrollView nestedScrollView, @NonNull MaterialDivider materialDivider, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView2) {
        this.f85812a = nestedScrollView;
        this.f85813b = materialDivider;
        this.f85814c = tPSingleLineItemView;
        this.f85815d = textView;
        this.f85816e = tPConstraintCardView;
        this.f85817f = tPSingleLineItemView2;
        this.f85818g = textView2;
    }

    @NonNull
    public static ut a(@NonNull View view) {
        int i10 = R.id.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.divider);
        if (materialDivider != null) {
            i10 = R.id.open_vpn;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.open_vpn);
            if (tPSingleLineItemView != null) {
                i10 = R.id.open_vpn_tip;
                TextView textView = (TextView) d.a(view, R.id.open_vpn_tip);
                if (textView != null) {
                    i10 = R.id.vpn_type_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.vpn_type_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.wire_guard_vpn;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.wire_guard_vpn);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.wire_guard_vpn_tip;
                            TextView textView2 = (TextView) d.a(view, R.id.wire_guard_vpn_tip);
                            if (textView2 != null) {
                                return new ut((NestedScrollView) view, materialDivider, tPSingleLineItemView, textView, tPConstraintCardView, tPSingleLineItemView2, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ut c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ut d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_vpn_type_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85812a;
    }
}

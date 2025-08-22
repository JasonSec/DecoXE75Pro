package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84916a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84917b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f84918c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f84919d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f84920e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f84921f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84922g;

    private r3(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView) {
        this.f84916a = constraintLayout;
        this.f84917b = tPConstraintCardView;
        this.f84918c = recyclerView;
        this.f84919d = tPListSectionView;
        this.f84920e = materialCardView;
        this.f84921f = tPSingleLineItemView;
        this.f84922g = textView;
    }

    @NonNull
    public static r3 a(@NonNull View view) {
        int i10 = R.id.connection_alert_list_blank_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.connection_alert_list_blank_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.connection_alert_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.connection_alert_list_rv);
            if (recyclerView != null) {
                i10 = R.id.connection_alerts_title;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.connection_alerts_title);
                if (tPListSectionView != null) {
                    i10 = R.id.known_device_alerts_card;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.known_device_alerts_card);
                    if (materialCardView != null) {
                        i10 = R.id.known_device_alerts_sw;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.known_device_alerts_sw);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.known_device_alerts_tv;
                            TextView textView = (TextView) d.a(view, R.id.known_device_alerts_tv);
                            if (textView != null) {
                                return new r3((ConstraintLayout) view, tPConstraintCardView, recyclerView, tPListSectionView, materialCardView, tPSingleLineItemView, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_known_device_alerts, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84916a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84623a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84624b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84625c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f84626d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f84627e;

    private q3(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull RecyclerView recyclerView) {
        this.f84623a = constraintLayout;
        this.f84624b = tPConstraintCardView;
        this.f84625c = tPConstraintCardView2;
        this.f84626d = tPSingleLineItemView;
        this.f84627e = recyclerView;
    }

    @NonNull
    public static q3 a(@NonNull View view) {
        int i10 = R.id.device_port_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.device_port_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.device_port_null_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.device_port_null_card);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.device_port_null_item;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.device_port_null_item);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.device_port_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.device_port_rv);
                    if (recyclerView != null) {
                        return new q3((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, tPSingleLineItemView, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_iptv_port_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84623a;
    }
}

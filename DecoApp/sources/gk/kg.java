package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83216a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83217b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f83218c;

    private kg(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f83216a = constraintLayout;
        this.f83217b = recyclerView;
        this.f83218c = tPTwoLineItemView;
    }

    @NonNull
    public static kg a(@NonNull View view) {
        int i10 = R.id.devices_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.devices_rv);
        if (recyclerView != null) {
            i10 = R.id.item_lv;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.item_lv);
            if (tPTwoLineItemView != null) {
                return new kg((ConstraintLayout) view, recyclerView, tPTwoLineItemView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_notification, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83216a;
    }
}

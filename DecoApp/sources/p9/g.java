package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPRefreshLayout f51418a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final p f51419b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f51420c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f51421d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f51422e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPRefreshLayout f51423f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f51424g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPLoadingIndicator f51425h;

    private g(@NonNull TPRefreshLayout tPRefreshLayout, @NonNull p pVar, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView2, @NonNull TPRefreshLayout tPRefreshLayout2, @NonNull RecyclerView recyclerView, @NonNull TPLoadingIndicator tPLoadingIndicator) {
        this.f51418a = tPRefreshLayout;
        this.f51419b = pVar;
        this.f51420c = materialCardView;
        this.f51421d = tPSingleLineItemView;
        this.f51422e = materialCardView2;
        this.f51423f = tPRefreshLayout2;
        this.f51424g = recyclerView;
        this.f51425h = tPLoadingIndicator;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i10 = c.C0358c.automation_empty_layout;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            p a11 = p.a(a10);
            i10 = c.C0358c.automation_history_cv;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
            if (materialCardView != null) {
                i10 = c.C0358c.automation_history_item;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                if (tPSingleLineItemView != null) {
                    i10 = c.C0358c.automation_list_cv;
                    MaterialCardView materialCardView2 = (MaterialCardView) d.a(view, i10);
                    if (materialCardView2 != null) {
                        TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) view;
                        i10 = c.C0358c.automation_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                        if (recyclerView != null) {
                            i10 = c.C0358c.loading_indicator;
                            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, i10);
                            if (tPLoadingIndicator != null) {
                                return new g(tPRefreshLayout, a11, materialCardView, tPSingleLineItemView, materialCardView2, tPRefreshLayout, recyclerView, tPLoadingIndicator);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_fragment_smart_automation_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPRefreshLayout getRoot() {
        return this.f51418a;
    }
}

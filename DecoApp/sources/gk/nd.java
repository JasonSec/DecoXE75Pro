package gk;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f83899a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f83900b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final h f83901c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f83902d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83903e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f83904f;

    private nd(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull h hVar, @NonNull MaterialCardView materialCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView) {
        this.f83899a = coordinatorLayout;
        this.f83900b = tPSingleLineItemView;
        this.f83901c = hVar;
        this.f83902d = materialCardView;
        this.f83903e = textView;
        this.f83904f = recyclerView;
    }

    @NonNull
    public static nd a(@NonNull View view) {
        int i10 = R.id.add_website_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.add_website_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.top_bar;
            View a10 = d.a(view, R.id.top_bar);
            if (a10 != null) {
                h a11 = h.a(a10);
                i10 = R.id.website_cv;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.website_cv);
                if (materialCardView != null) {
                    i10 = R.id.website_description_tv;
                    TextView textView = (TextView) d.a(view, R.id.website_description_tv);
                    if (textView != null) {
                        i10 = R.id.website_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.website_rv);
                        if (recyclerView != null) {
                            return new nd((CoordinatorLayout) view, tPSingleLineItemView, a11, materialCardView, textView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static nd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_parent_control_tm_website, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f83899a;
    }
}

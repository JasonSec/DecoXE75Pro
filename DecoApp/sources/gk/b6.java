package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class b6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80674a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f80675b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f80676c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f80677d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f80678e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f80679f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f80680g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f80681h;

    private b6(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull ek ekVar, @NonNull ek ekVar2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f80674a = constraintLayout;
        this.f80675b = tPBlankView;
        this.f80676c = ekVar;
        this.f80677d = ekVar2;
        this.f80678e = tPConstraintCardView;
        this.f80679f = tPSingleLineItemView;
        this.f80680g = recyclerView;
        this.f80681h = textView;
    }

    @NonNull
    public static b6 a(@NonNull View view) {
        int i10 = R.id.empty_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.empty_view);
        if (tPBlankView != null) {
            i10 = R.id.manager_empty_tip_layout;
            View a10 = d.a(view, R.id.manager_empty_tip_layout);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                i10 = R.id.manager_tip_layout;
                View a12 = d.a(view, R.id.manager_tip_layout);
                if (a12 != null) {
                    ek a13 = ek.a(a12);
                    i10 = R.id.service_status_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.service_status_cv);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.service_status_iv;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.service_status_iv);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.sip_info_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.sip_info_rv);
                            if (recyclerView != null) {
                                i10 = R.id.status_tip_tv;
                                TextView textView = (TextView) d.a(view, R.id.status_tip_tv);
                                if (textView != null) {
                                    return new b6((ConstraintLayout) view, tPBlankView, a11, a13, tPConstraintCardView, tPSingleLineItemView, recyclerView, textView);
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
    public static b6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_sip_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80674a;
    }
}

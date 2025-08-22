package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82778a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82779b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f82780c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82781d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f82782e;

    private j1(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull g gVar) {
        this.f82778a = constraintLayout;
        this.f82779b = tPConstraintCardView;
        this.f82780c = tPSingleLineItemView;
        this.f82781d = textView;
        this.f82782e = gVar;
    }

    @NonNull
    public static j1 a(@NonNull View view) {
        int i10 = R.id.mesh_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.mesh_ccv);
        if (tPConstraintCardView != null) {
            i10 = R.id.mesh_lv;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.mesh_lv);
            if (tPSingleLineItemView != null) {
                i10 = R.id.mesh_tips_tv;
                TextView textView = (TextView) d.a(view, R.id.mesh_tips_tv);
                if (textView != null) {
                    i10 = R.id.toolbar;
                    View a10 = d.a(view, R.id.toolbar);
                    if (a10 != null) {
                        return new j1((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, textView, g.a(a10));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_mesh_technology, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82778a;
    }
}

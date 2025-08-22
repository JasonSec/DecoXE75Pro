package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class n0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83827a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f83828b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f83829c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83830d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f83831e;

    private n0(@NonNull LinearLayout linearLayout, @NonNull TPBlankView tPBlankView, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f83827a = linearLayout;
        this.f83828b = tPBlankView;
        this.f83829c = ekVar;
        this.f83830d = tPConstraintCardView;
        this.f83831e = recyclerView;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        int i10 = R.id.call_forwarding_empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.call_forwarding_empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.manager_tip_layout;
            View a10 = d.a(view, R.id.manager_tip_layout);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                i10 = R.id.number_list_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.number_list_cv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.number_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.number_list_rv);
                    if (recyclerView != null) {
                        return new n0((LinearLayout) view, tPBlankView, a11, tPConstraintCardView, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_call_number_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83827a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class z6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86847a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f86848b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f86849c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f86850d;

    private z6(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull ek ekVar) {
        this.f86847a = constraintLayout;
        this.f86848b = tPBlankView;
        this.f86849c = recyclerView;
        this.f86850d = ekVar;
    }

    @NonNull
    public static z6 a(@NonNull View view) {
        int i10 = R.id.call_log_empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.call_log_empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.call_log_recycle_view;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.call_log_recycle_view);
            if (recyclerView != null) {
                i10 = R.id.manager_tip_layout;
                View a10 = d.a(view, R.id.manager_tip_layout);
                if (a10 != null) {
                    return new z6((ConstraintLayout) view, tPBlankView, recyclerView, ek.a(a10));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_voip_call_log, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86847a;
    }
}

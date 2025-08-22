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

public final class yl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86730a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f86731b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f86732c;

    private yl(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f86730a = constraintLayout;
        this.f86731b = tPBlankView;
        this.f86732c = recyclerView;
    }

    @NonNull
    public static yl a(@NonNull View view) {
        int i10 = R.id.blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.blank_view);
        if (tPBlankView != null) {
            i10 = R.id.clients_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.clients_rv);
            if (recyclerView != null) {
                return new yl((ConstraintLayout) view, tPBlankView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static yl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_access_client_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86730a;
    }
}

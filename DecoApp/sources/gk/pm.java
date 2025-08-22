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

public final class pm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84495a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f84496b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f84497c;

    private pm(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f84495a = constraintLayout;
        this.f84496b = tPBlankView;
        this.f84497c = recyclerView;
    }

    @NonNull
    public static pm a(@NonNull View view) {
        int i10 = R.id.call_log_empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.call_log_empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.existing_contacts_recycle_view;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.existing_contacts_recycle_view);
            if (recyclerView != null) {
                return new pm((ConstraintLayout) view, tPBlankView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_call_log_exist_contacts, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84495a;
    }
}

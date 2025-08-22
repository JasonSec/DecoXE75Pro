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

public final class js implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83054a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f83055b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83056c;

    private js(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f83054a = constraintLayout;
        this.f83055b = tPBlankView;
        this.f83056c = recyclerView;
    }

    @NonNull
    public static js a(@NonNull View view) {
        int i10 = R.id.blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.blank_view);
        if (tPBlankView != null) {
            i10 = R.id.vpn_client_device_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.vpn_client_device_list_rv);
            if (recyclerView != null) {
                return new js((ConstraintLayout) view, tPBlankView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static js c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static js d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_select_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83054a;
    }
}

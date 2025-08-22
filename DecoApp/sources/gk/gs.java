package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class gs implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f82226a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f82227b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f82228c;

    private gs(@NonNull LinearLayout linearLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f82226a = linearLayout;
        this.f82227b = tPBlankView;
        this.f82228c = recyclerView;
    }

    @NonNull
    public static gs a(@NonNull View view) {
        int i10 = R.id.empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.system_routes_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.system_routes_rv);
            if (recyclerView != null) {
                return new gs((LinearLayout) view, tPBlankView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gs c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gs d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_route_static_system, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f82226a;
    }
}

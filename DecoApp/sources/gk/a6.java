package gk;

import a7.g;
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

public final class a6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80437a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final g f80438b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f80439c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f80440d;

    private a6(@NonNull ConstraintLayout constraintLayout, @NonNull g gVar, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f80437a = constraintLayout;
        this.f80438b = gVar;
        this.f80439c = tPBlankView;
        this.f80440d = recyclerView;
    }

    @NonNull
    public static a6 a(@NonNull View view) {
        int i10 = R.id.toolbar;
        View a10 = d.a(view, R.id.toolbar);
        if (a10 != null) {
            g a11 = g.a(a10);
            int i11 = R.id.vpn_client_servers_bv;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.vpn_client_servers_bv);
            if (tPBlankView != null) {
                i11 = R.id.vpn_servers_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.vpn_servers_rv);
                if (recyclerView != null) {
                    return new a6((ConstraintLayout) view, a11, tPBlankView, recyclerView);
                }
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_server_manage, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80437a;
    }
}

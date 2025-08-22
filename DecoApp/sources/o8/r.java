package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49421a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f49422b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f49423c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f49424d;

    private r(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f49421a = constraintLayout;
        this.f49422b = tPUnderlineButton;
        this.f49423c = tPBlankView;
        this.f49424d = recyclerView;
    }

    @NonNull
    public static r a(@NonNull View view) {
        int i10 = c.C0341c.select_all_tv;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
        if (tPUnderlineButton != null) {
            i10 = c.C0341c.select_clients_bv;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.C0341c.select_clients_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                if (recyclerView != null) {
                    return new r((ConstraintLayout) view, tPUnderlineButton, tPBlankView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_allow_list_select_clients, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49421a;
    }
}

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

public final class o1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84030a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f84031b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f84032c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f84033d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ek f84034e;

    private o1(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView, @NonNull ek ekVar, @NonNull ek ekVar2) {
        this.f84030a = linearLayout;
        this.f84031b = recyclerView;
        this.f84032c = tPBlankView;
        this.f84033d = ekVar;
        this.f84034e = ekVar2;
    }

    @NonNull
    public static o1 a(@NonNull View view) {
        int i10 = R.id.combo_port_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.combo_port_list_rv);
        if (recyclerView != null) {
            i10 = R.id.empty_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.empty_view);
            if (tPBlankView != null) {
                i10 = R.id.manager_note_layout;
                View a10 = d.a(view, R.id.manager_note_layout);
                if (a10 != null) {
                    ek a11 = ek.a(a10);
                    i10 = R.id.manager_tip_layout;
                    View a12 = d.a(view, R.id.manager_tip_layout);
                    if (a12 != null) {
                        return new o1((LinearLayout) view, recyclerView, tPBlankView, a11, ek.a(a12));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_combo_port, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84030a;
    }
}

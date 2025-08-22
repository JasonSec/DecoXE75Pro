package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class e5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81549a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81550b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f81551c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f81552d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f81553e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPBlankView f81554f;

    private e5(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ek ekVar, @NonNull ek ekVar2, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView) {
        this.f81549a = constraintLayout;
        this.f81550b = tPConstraintCardView;
        this.f81551c = ekVar;
        this.f81552d = ekVar2;
        this.f81553e = recyclerView;
        this.f81554f = tPBlankView;
    }

    @NonNull
    public static e5 a(@NonNull View view) {
        int i10 = R.id.client_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.manager_note_layout;
            View a10 = d.a(view, R.id.manager_note_layout);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                i10 = R.id.manager_tip_layout;
                View a12 = d.a(view, R.id.manager_tip_layout);
                if (a12 != null) {
                    ek a13 = ek.a(a12);
                    i10 = R.id.port_forwarding_list;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.port_forwarding_list);
                    if (recyclerView != null) {
                        i10 = R.id.port_forwarding_list_empty;
                        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.port_forwarding_list_empty);
                        if (tPBlankView != null) {
                            return new e5((ConstraintLayout) view, tPConstraintCardView, a11, a13, recyclerView, tPBlankView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_port_forwarding, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81549a;
    }
}

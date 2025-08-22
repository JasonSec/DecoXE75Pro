package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class i6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82585a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82586b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f82587c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82588d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f82589e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialCardView f82590f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f82591g;

    private i6(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ek ekVar, @NonNull TextView textView2, @NonNull g gVar, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView) {
        this.f82585a = constraintLayout;
        this.f82586b = textView;
        this.f82587c = ekVar;
        this.f82588d = textView2;
        this.f82589e = gVar;
        this.f82590f = materialCardView;
        this.f82591g = recyclerView;
    }

    @NonNull
    public static i6 a(@NonNull View view) {
        int i10 = R.id.list_tv;
        TextView textView = (TextView) d.a(view, R.id.list_tv);
        if (textView != null) {
            i10 = R.id.manager_cannot_edit_layout;
            View a10 = d.a(view, R.id.manager_cannot_edit_layout);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                i10 = R.id.note_tv;
                TextView textView2 = (TextView) d.a(view, R.id.note_tv);
                if (textView2 != null) {
                    i10 = R.id.toolbar;
                    View a12 = d.a(view, R.id.toolbar);
                    if (a12 != null) {
                        g a13 = g.a(a12);
                        i10 = R.id.wan_port_cv;
                        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.wan_port_cv);
                        if (materialCardView != null) {
                            i10 = R.id.wan_port_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.wan_port_rv);
                            if (recyclerView != null) {
                                return new i6((ConstraintLayout) view, textView, a11, textView2, a13, materialCardView, recyclerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_speed_negotiation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82585a;
    }
}

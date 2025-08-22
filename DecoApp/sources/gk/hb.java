package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82397a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f82398b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f82399c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f82400d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f82401e;

    private hb(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f82397a = constraintLayout;
        this.f82398b = recyclerView;
        this.f82399c = tPUnderlineButton;
        this.f82400d = tPTextView;
        this.f82401e = gVar;
    }

    @NonNull
    public static hb a(@NonNull View view) {
        int i10 = R.id.mode_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.mode_list_rv);
        if (recyclerView != null) {
            i10 = R.id.mode_tip_tv;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.mode_tip_tv);
            if (tPUnderlineButton != null) {
                i10 = R.id.mode_title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.mode_title_tv);
                if (tPTextView != null) {
                    i10 = R.id.toolbar;
                    View a10 = d.a(view, R.id.toolbar);
                    if (a10 != null) {
                        return new hb((ConstraintLayout) view, recyclerView, tPUnderlineButton, tPTextView, g.a(a10));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static hb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_mode_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82397a;
    }
}

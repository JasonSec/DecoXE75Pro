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
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84957a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f84958b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f84959c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84960d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f84961e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f84962f;

    private r9(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f84957a = constraintLayout;
        this.f84958b = tPUnderlineButton;
        this.f84959c = recyclerView;
        this.f84960d = textView;
        this.f84961e = tPTextView;
        this.f84962f = gVar;
    }

    @NonNull
    public static r9 a(@NonNull View view) {
        int i10 = R.id.easy_mesh_guide_help;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.easy_mesh_guide_help);
        if (tPUnderlineButton != null) {
            i10 = R.id.easy_mesh_link_deco_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.easy_mesh_link_deco_rv);
            if (recyclerView != null) {
                i10 = R.id.easy_mesh_link_deco_tip;
                TextView textView = (TextView) d.a(view, R.id.easy_mesh_link_deco_tip);
                if (textView != null) {
                    i10 = R.id.easy_mesh_link_deco_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.easy_mesh_link_deco_title);
                    if (tPTextView != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            return new r9((ConstraintLayout) view, tPUnderlineButton, recyclerView, textView, tPTextView, g.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_link_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84957a;
    }
}

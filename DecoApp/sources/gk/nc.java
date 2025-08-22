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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83894a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final g f83895b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83896c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f83897d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f83898e;

    private nc(@NonNull ConstraintLayout constraintLayout, @NonNull g gVar, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView) {
        this.f83894a = constraintLayout;
        this.f83895b = gVar;
        this.f83896c = textView;
        this.f83897d = recyclerView;
        this.f83898e = tPTextView;
    }

    @NonNull
    public static nc a(@NonNull View view) {
        int i10 = R.id.toolbar;
        View a10 = d.a(view, R.id.toolbar);
        if (a10 != null) {
            g a11 = g.a(a10);
            i10 = R.id.tss_ap_select_content;
            TextView textView = (TextView) d.a(view, R.id.tss_ap_select_content);
            if (textView != null) {
                i10 = R.id.tss_ap_select_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.tss_ap_select_rv);
                if (recyclerView != null) {
                    i10 = R.id.tss_ap_select_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.tss_ap_select_title);
                    if (tPTextView != null) {
                        return new nc((ConstraintLayout) view, a11, textView, recyclerView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static nc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_tss_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83894a;
    }
}

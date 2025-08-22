package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class t9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85457a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final PAGView f85458b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85459c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85460d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f85461e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f85462f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f85463g;

    private t9(@NonNull ConstraintLayout constraintLayout, @NonNull PAGView pAGView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull g gVar) {
        this.f85457a = constraintLayout;
        this.f85458b = pAGView;
        this.f85459c = textView;
        this.f85460d = textView2;
        this.f85461e = tPTextView;
        this.f85462f = button;
        this.f85463g = gVar;
    }

    @NonNull
    public static t9 a(@NonNull View view) {
        int i10 = R.id.agent_pag_view;
        PAGView pAGView = (PAGView) d.a(view, R.id.agent_pag_view);
        if (pAGView != null) {
            i10 = R.id.easy_mesh_guide_note;
            TextView textView = (TextView) d.a(view, R.id.easy_mesh_guide_note);
            if (textView != null) {
                i10 = R.id.easy_mesh_guide_tip;
                TextView textView2 = (TextView) d.a(view, R.id.easy_mesh_guide_tip);
                if (textView2 != null) {
                    i10 = R.id.easy_mesh_guide_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.easy_mesh_guide_title);
                    if (tPTextView != null) {
                        i10 = R.id.next_btn;
                        Button button = (Button) d.a(view, R.id.next_btn);
                        if (button != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new t9((ConstraintLayout) view, pAGView, textView, textView2, tPTextView, button, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_tss_agent_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85457a;
    }
}

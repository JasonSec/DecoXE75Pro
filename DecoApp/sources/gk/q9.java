package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84690a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f84691b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f84692c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84693d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f84694e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageButton f84695f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f84696g;

    private q9(@NonNull ConstraintLayout constraintLayout, @NonNull RelativeLayout relativeLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull ImageButton imageButton, @NonNull g gVar) {
        this.f84690a = constraintLayout;
        this.f84691b = relativeLayout;
        this.f84692c = tPUnderlineButton;
        this.f84693d = textView;
        this.f84694e = tPTextView;
        this.f84695f = imageButton;
        this.f84696g = gVar;
    }

    @NonNull
    public static q9 a(@NonNull View view) {
        int i10 = R.id.controller_pag_view;
        RelativeLayout relativeLayout = (RelativeLayout) d.a(view, R.id.controller_pag_view);
        if (relativeLayout != null) {
            i10 = R.id.easy_mesh_guide_help;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.easy_mesh_guide_help);
            if (tPUnderlineButton != null) {
                i10 = R.id.easy_mesh_guide_tip;
                TextView textView = (TextView) d.a(view, R.id.easy_mesh_guide_tip);
                if (textView != null) {
                    i10 = R.id.easy_mesh_guide_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.easy_mesh_guide_title);
                    if (tPTextView != null) {
                        i10 = R.id.next_btn;
                        ImageButton imageButton = (ImageButton) d.a(view, R.id.next_btn);
                        if (imageButton != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new q9((ConstraintLayout) view, relativeLayout, tPUnderlineButton, textView, tPTextView, imageButton, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84690a;
    }
}

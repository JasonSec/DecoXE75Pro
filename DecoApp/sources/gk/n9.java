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
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class n9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83864a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83865b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f83866c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f83867d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f83868e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f83869f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f83870g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f83871h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f83872i;

    private n9(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextView tPTextView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar, @NonNull Button button) {
        this.f83864a = constraintLayout;
        this.f83865b = textView;
        this.f83866c = tPTextViewDrawable;
        this.f83867d = tPTextViewDrawable2;
        this.f83868e = tPTextViewDrawable3;
        this.f83869f = tPTextView;
        this.f83870g = tPUnderlineButton;
        this.f83871h = gVar;
        this.f83872i = button;
    }

    @NonNull
    public static n9 a(@NonNull View view) {
        int i10 = R.id.easy_mesh_fail_subtitle;
        TextView textView = (TextView) d.a(view, R.id.easy_mesh_fail_subtitle);
        if (textView != null) {
            i10 = R.id.easy_mesh_fail_tip1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.easy_mesh_fail_tip1);
            if (tPTextViewDrawable != null) {
                i10 = R.id.easy_mesh_fail_tip2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.easy_mesh_fail_tip2);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.easy_mesh_fail_tip3;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.easy_mesh_fail_tip3);
                    if (tPTextViewDrawable3 != null) {
                        i10 = R.id.easy_mesh_fail_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.easy_mesh_fail_title);
                        if (tPTextView != null) {
                            i10 = R.id.support_btn;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.support_btn);
                            if (tPUnderlineButton != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    g a11 = g.a(a10);
                                    i10 = R.id.try_again_btn;
                                    Button button = (Button) d.a(view, R.id.try_again_btn);
                                    if (button != null) {
                                        return new n9((ConstraintLayout) view, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextView, tPUnderlineButton, a11, button);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_agent_failed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83864a;
    }
}

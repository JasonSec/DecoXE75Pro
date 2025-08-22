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
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86142a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86143b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f86144c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f86145d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f86146e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f86147f;

    private wb(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull g gVar) {
        this.f86142a = constraintLayout;
        this.f86143b = textView;
        this.f86144c = tPUnderlineButton;
        this.f86145d = button;
        this.f86146e = tPTextViewDrawable;
        this.f86147f = gVar;
    }

    @NonNull
    public static wb a(@NonNull View view) {
        int i10 = R.id.help_tips_tv;
        TextView textView = (TextView) d.a(view, R.id.help_tips_tv);
        if (textView != null) {
            i10 = R.id.link_text_button;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.link_text_button);
            if (tPUnderlineButton != null) {
                i10 = R.id.ok_btn;
                Button button = (Button) d.a(view, R.id.ok_btn);
                if (button != null) {
                    i10 = R.id.title_text_view;
                    TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.title_text_view);
                    if (tPTextViewDrawable != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            return new wb((ConstraintLayout) view, textView, tPUnderlineButton, button, tPTextViewDrawable, g.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_re_onboarding_ap_no_internet, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86142a;
    }
}

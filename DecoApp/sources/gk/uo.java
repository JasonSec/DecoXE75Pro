package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class uo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85761a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85762b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85763c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PAGView f85764d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85765e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85766f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f85767g;

    private uo(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull PAGView pAGView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f85761a = constraintLayout;
        this.f85762b = button;
        this.f85763c = tPConstraintCardView;
        this.f85764d = pAGView;
        this.f85765e = textView;
        this.f85766f = tPTextView;
        this.f85767g = tPUnderlineButton;
    }

    @NonNull
    public static uo a(@NonNull View view) {
        int i10 = R.id.fing_authorize_btn;
        Button button = (Button) d.a(view, R.id.fing_authorize_btn);
        if (button != null) {
            i10 = R.id.fing_authorize_guide_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.fing_authorize_guide_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.fing_authorize_pag;
                PAGView pAGView = (PAGView) d.a(view, R.id.fing_authorize_pag);
                if (pAGView != null) {
                    i10 = R.id.fing_authorize_update_content1;
                    TextView textView = (TextView) d.a(view, R.id.fing_authorize_update_content1);
                    if (textView != null) {
                        i10 = R.id.fing_authorize_update_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.fing_authorize_update_title);
                        if (tPTextView != null) {
                            i10 = R.id.fing_not_authorize_btn;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.fing_not_authorize_btn);
                            if (tPUnderlineButton != null) {
                                return new uo((ConstraintLayout) view, button, tPConstraintCardView, pAGView, textView, tPTextView, tPUnderlineButton);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static uo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static uo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_fing_authorize_pp_update, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85761a;
    }
}

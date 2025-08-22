package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84808a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84809b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f84810c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84811d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f84812e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f84813f;

    private qo(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull Button button) {
        this.f84808a = constraintLayout;
        this.f84809b = textView;
        this.f84810c = tPTextView;
        this.f84811d = tPConstraintCardView;
        this.f84812e = tPTextField;
        this.f84813f = button;
    }

    @NonNull
    public static qo a(@NonNull View view) {
        int i10 = R.id.enter_new_email_description;
        TextView textView = (TextView) d.a(view, R.id.enter_new_email_description);
        if (textView != null) {
            i10 = R.id.enter_new_email_title;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.enter_new_email_title);
            if (tPTextView != null) {
                i10 = R.id.new_email_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.new_email_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.new_email_tf;
                    TPTextField tPTextField = (TPTextField) d.a(view, R.id.new_email_tf);
                    if (tPTextField != null) {
                        i10 = R.id.sheet_continue_btn;
                        Button button = (Button) d.a(view, R.id.sheet_continue_btn);
                        if (button != null) {
                            return new qo((ConstraintLayout) view, textView, tPTextView, tPConstraintCardView, tPTextField, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static qo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_enter_new_email, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84808a;
    }
}

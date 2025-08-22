package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85070a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85071b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85072c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85073d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f85074e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85075f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f85076g;

    private rp(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f85070a = constraintLayout;
        this.f85071b = button;
        this.f85072c = tPConstraintCardView;
        this.f85073d = textView;
        this.f85074e = recyclerView;
        this.f85075f = tPTextView;
        this.f85076g = tPUnderlineButton;
    }

    @NonNull
    public static rp a(@NonNull View view) {
        int i10 = R.id.done_btn;
        Button button = (Button) d.a(view, R.id.done_btn);
        if (button != null) {
            i10 = R.id.manage_trust_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.manage_trust_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.manage_trust_description;
                TextView textView = (TextView) d.a(view, R.id.manage_trust_description);
                if (textView != null) {
                    i10 = R.id.manage_trust_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.manage_trust_rv);
                    if (recyclerView != null) {
                        i10 = R.id.manage_trust_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.manage_trust_title);
                        if (tPTextView != null) {
                            i10 = R.id.skip_btn;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.skip_btn);
                            if (tPUnderlineButton != null) {
                                return new rp((ConstraintLayout) view, button, tPConstraintCardView, textView, recyclerView, tPTextView, tPUnderlineButton);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static rp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_manage_trusted_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85070a;
    }
}

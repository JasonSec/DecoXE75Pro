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
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86928a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86929b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86930c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86931d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86932e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f86933f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f86934g;

    private zm(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f86928a = constraintLayout;
        this.f86929b = button;
        this.f86930c = tPConstraintCardView;
        this.f86931d = textView;
        this.f86932e = textView2;
        this.f86933f = tPTextView;
        this.f86934g = tPTwoLineItemView;
    }

    @NonNull
    public static zm a(@NonNull View view) {
        int i10 = R.id.via_btn;
        Button button = (Button) d.a(view, R.id.via_btn);
        if (button != null) {
            i10 = R.id.via_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.via_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.via_description;
                TextView textView = (TextView) d.a(view, R.id.via_description);
                if (textView != null) {
                    i10 = R.id.via_tip_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.via_tip_tv);
                    if (textView2 != null) {
                        i10 = R.id.via_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.via_title);
                        if (tPTextView != null) {
                            i10 = R.id.via_tw;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.via_tw);
                            if (tPTwoLineItemView != null) {
                                return new zm((ConstraintLayout) view, button, tPConstraintCardView, textView, textView2, tPTextView, tPTwoLineItemView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_change_alternative_method, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86928a;
    }
}

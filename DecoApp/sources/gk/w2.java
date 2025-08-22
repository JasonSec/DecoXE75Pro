package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86086a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86087b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86088c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f86089d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f86090e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86091f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ek f86092g;

    private w2(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView2, @NonNull ek ekVar) {
        this.f86086a = constraintLayout;
        this.f86087b = tPConstraintCardView;
        this.f86088c = textView;
        this.f86089d = group;
        this.f86090e = tPSingleLineItemView;
        this.f86091f = textView2;
        this.f86092g = ekVar;
    }

    @NonNull
    public static w2 a(@NonNull View view) {
        int i10 = R.id.fing_authorize_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.fing_authorize_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.fing_authorize_content;
            TextView textView = (TextView) d.a(view, R.id.fing_authorize_content);
            if (textView != null) {
                i10 = R.id.fing_authorize_group;
                Group group = (Group) d.a(view, R.id.fing_authorize_group);
                if (group != null) {
                    i10 = R.id.fing_authorize_sw;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.fing_authorize_sw);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.fing_authorize_tip_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.fing_authorize_tip_tv);
                        if (textView2 != null) {
                            i10 = R.id.manager_tip_layout;
                            View a10 = d.a(view, R.id.manager_tip_layout);
                            if (a10 != null) {
                                return new w2((ConstraintLayout) view, tPConstraintCardView, textView, group, tPSingleLineItemView, textView2, ek.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_fing_authorize_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86086a;
    }
}

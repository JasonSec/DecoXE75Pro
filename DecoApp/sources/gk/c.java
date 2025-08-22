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
import com.tplink.design.text.TPIndicatorTextField;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80858a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80859b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f80860c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f80861d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f80862e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f80863f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80864g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f80865h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPIndicatorTextField f80866i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f80867j;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPIndicatorTextField tPIndicatorTextField, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f80858a = constraintLayout;
        this.f80859b = textView;
        this.f80860c = tPTextField;
        this.f80861d = tPConstraintCardView;
        this.f80862e = tPConstraintCardView2;
        this.f80863f = group;
        this.f80864g = textView2;
        this.f80865h = textView3;
        this.f80866i = tPIndicatorTextField;
        this.f80867j = tPSingleLineItemView;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i10 = R.id.access_account_note;
        TextView textView = (TextView) d.a(view, R.id.access_account_note);
        if (textView != null) {
            i10 = R.id.account_et;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.account_et);
            if (tPTextField != null) {
                i10 = R.id.authentication_name_card_tv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.authentication_name_card_tv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.content_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.content_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.group_account;
                        Group group = (Group) d.a(view, R.id.group_account);
                        if (group != null) {
                            i10 = R.id.introduction_title;
                            TextView textView2 = (TextView) d.a(view, R.id.introduction_title);
                            if (textView2 != null) {
                                i10 = R.id.introduction_tv;
                                TextView textView3 = (TextView) d.a(view, R.id.introduction_tv);
                                if (textView3 != null) {
                                    i10 = R.id.password_et;
                                    TPIndicatorTextField tPIndicatorTextField = (TPIndicatorTextField) d.a(view, R.id.password_et);
                                    if (tPIndicatorTextField != null) {
                                        i10 = R.id.usb_authentication;
                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.usb_authentication);
                                        if (tPSingleLineItemView != null) {
                                            return new c((ConstraintLayout) view, textView, tPTextField, tPConstraintCardView, tPConstraintCardView2, group, textView2, textView3, tPIndicatorTextField, tPSingleLineItemView);
                                        }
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
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_access_authentication, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80858a;
    }
}

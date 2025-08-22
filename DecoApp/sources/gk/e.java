package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f81462a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f81463b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f81464c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f81465d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81466e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f81467f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f81468g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f81469h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f81470i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f81471j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f81472k;

    private e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView3) {
        this.f81462a = coordinatorLayout;
        this.f81463b = tPSingleLineItemView;
        this.f81464c = tPTwoLineItemView;
        this.f81465d = tPTwoLineItemView2;
        this.f81466e = tPConstraintCardView;
        this.f81467f = tPSingleLineItemView2;
        this.f81468g = tPConstraintCardView2;
        this.f81469h = tPSingleLineItemView3;
        this.f81470i = tPTwoLineItemView3;
        this.f81471j = tPSingleLineItemView4;
        this.f81472k = tPConstraintCardView3;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = R.id.account_authentication_method;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.account_authentication_method);
        if (tPSingleLineItemView != null) {
            i10 = R.id.account_avatar_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.account_avatar_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.account_email_item;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.account_email_item);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.account_info_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.account_info_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.account_login_security;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.account_login_security);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.account_logout_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.account_logout_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.account_logout_item;
                                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, R.id.account_logout_item);
                                if (tPSingleLineItemView3 != null) {
                                    i10 = R.id.account_nickname_item;
                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.account_nickname_item);
                                    if (tPTwoLineItemView3 != null) {
                                        i10 = R.id.account_password_item;
                                        TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view, R.id.account_password_item);
                                        if (tPSingleLineItemView4 != null) {
                                            i10 = R.id.account_security_card;
                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.account_security_card);
                                            if (tPConstraintCardView3 != null) {
                                                return new e((CoordinatorLayout) view, tPSingleLineItemView, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView, tPSingleLineItemView2, tPConstraintCardView2, tPSingleLineItemView3, tPTwoLineItemView3, tPSingleLineItemView4, tPConstraintCardView3);
                                            }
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
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_account, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f81462a;
    }
}

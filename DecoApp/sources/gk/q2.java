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
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84608a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f84609b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84610c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f84611d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f84612e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f84613f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84614g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f84615h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f84616i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f84617j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ek f84618k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f84619l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Button f84620m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f84621n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextField f84622o;

    private q2(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull TPTextField tPTextField2, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull ek ekVar, @NonNull TPTextField tPTextField3, @NonNull Button button, @NonNull g gVar, @NonNull TPTextField tPTextField4) {
        this.f84608a = constraintLayout;
        this.f84609b = tPTextField;
        this.f84610c = tPConstraintCardView;
        this.f84611d = tPTwoLineItemView;
        this.f84612e = tPSingleLineItemView;
        this.f84613f = tPConstraintCardView2;
        this.f84614g = textView;
        this.f84615h = tPTextField2;
        this.f84616i = group;
        this.f84617j = tPSingleLineItemView2;
        this.f84618k = ekVar;
        this.f84619l = tPTextField3;
        this.f84620m = button;
        this.f84621n = gVar;
        this.f84622o = tPTextField4;
    }

    @NonNull
    public static q2 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.apn_edit;
        TPTextField tPTextField = (TPTextField) d.a(view2, R.id.apn_edit);
        if (tPTextField != null) {
            i10 = R.id.backup_modem_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.backup_modem_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.backup_modem_status;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.backup_modem_status);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.backup_switch;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.backup_switch);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.backup_switch_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.backup_switch_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.backup_tips_tv;
                            TextView textView = (TextView) d.a(view2, R.id.backup_tips_tv);
                            if (textView != null) {
                                i10 = R.id.dial_number_edit;
                                TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.dial_number_edit);
                                if (tPTextField2 != null) {
                                    i10 = R.id.dial_up_manually_group;
                                    Group group = (Group) d.a(view2, R.id.dial_up_manually_group);
                                    if (group != null) {
                                        i10 = R.id.dial_up_manually_switch;
                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.dial_up_manually_switch);
                                        if (tPSingleLineItemView2 != null) {
                                            i10 = R.id.manager_tip_layout;
                                            View a10 = d.a(view2, R.id.manager_tip_layout);
                                            if (a10 != null) {
                                                ek a11 = ek.a(a10);
                                                i10 = R.id.password_edit;
                                                TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.password_edit);
                                                if (tPTextField3 != null) {
                                                    i10 = R.id.save_btn;
                                                    Button button = (Button) d.a(view2, R.id.save_btn);
                                                    if (button != null) {
                                                        i10 = R.id.toolbar;
                                                        View a12 = d.a(view2, R.id.toolbar);
                                                        if (a12 != null) {
                                                            g a13 = g.a(a12);
                                                            i10 = R.id.username_edit;
                                                            TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.username_edit);
                                                            if (tPTextField4 != null) {
                                                                return new q2((ConstraintLayout) view2, tPTextField, tPConstraintCardView, tPTwoLineItemView, tPSingleLineItemView, tPConstraintCardView2, textView, tPTextField2, group, tPSingleLineItemView2, a11, tPTextField3, button, a13, tPTextField4);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_dsl_backup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84608a;
    }
}

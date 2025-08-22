package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83016a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83017b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f83018c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f83019d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPListSectionView f83020e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPBlankView f83021f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83022g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83023h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Barrier f83024i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPIndeterminateProgressButton f83025j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f83026k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f83027l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f83028m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f83029n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextField f83030o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f83031p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPListSectionView f83032q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPListSectionView f83033r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final Group f83034s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f83035t;

    private jo(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull Group group, @NonNull TPListSectionView tPListSectionView, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Barrier barrier, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Group group2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField3, @NonNull TextView textView3, @NonNull TPListSectionView tPListSectionView2, @NonNull TPListSectionView tPListSectionView3, @NonNull Group group3, @NonNull TextView textView4) {
        this.f83016a = constraintLayout;
        this.f83017b = tPConstraintCardView;
        this.f83018c = tPTextField;
        this.f83019d = group;
        this.f83020e = tPListSectionView;
        this.f83021f = tPBlankView;
        this.f83022g = textView;
        this.f83023h = textView2;
        this.f83024i = barrier;
        this.f83025j = tPIndeterminateProgressButton;
        this.f83026k = group2;
        this.f83027l = tPConstraintCardView2;
        this.f83028m = tPTextField2;
        this.f83029n = tPConstraintCardView3;
        this.f83030o = tPTextField3;
        this.f83031p = textView3;
        this.f83032q = tPListSectionView2;
        this.f83033r = tPListSectionView3;
        this.f83034s = group3;
        this.f83035t = textView4;
    }

    @NonNull
    public static jo a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.change_owner_name_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.change_owner_name_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.change_owner_name_et;
            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.change_owner_name_et);
            if (tPTextField != null) {
                i10 = R.id.change_owner_name_group;
                Group group = (Group) d.a(view2, R.id.change_owner_name_group);
                if (group != null) {
                    i10 = R.id.change_owner_name_tip;
                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.change_owner_name_tip);
                    if (tPListSectionView != null) {
                        i10 = R.id.change_owner_success_tv;
                        TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.change_owner_success_tv);
                        if (tPBlankView != null) {
                            i10 = R.id.change_owner_tip_tv;
                            TextView textView = (TextView) d.a(view2, R.id.change_owner_tip_tv);
                            if (textView != null) {
                                i10 = R.id.new_email_tv;
                                TextView textView2 = (TextView) d.a(view2, R.id.new_email_tv);
                                if (textView2 != null) {
                                    i10 = R.id.owner_action_barrier;
                                    Barrier barrier = (Barrier) d.a(view2, R.id.owner_action_barrier);
                                    if (barrier != null) {
                                        i10 = R.id.owner_action_btn;
                                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.owner_action_btn);
                                        if (tPIndeterminateProgressButton != null) {
                                            i10 = R.id.owner_change_confirm_group;
                                            Group group2 = (Group) d.a(view2, R.id.owner_change_confirm_group);
                                            if (group2 != null) {
                                                i10 = R.id.owner_name_cv;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.owner_name_cv);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.owner_name_tv;
                                                    TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.owner_name_tv);
                                                    if (tPTextField2 != null) {
                                                        i10 = R.id.owner_password_cv;
                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.owner_password_cv);
                                                        if (tPConstraintCardView3 != null) {
                                                            i10 = R.id.owner_password_et;
                                                            TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.owner_password_et);
                                                            if (tPTextField3 != null) {
                                                                i10 = R.id.owner_password_tip;
                                                                TextView textView3 = (TextView) d.a(view2, R.id.owner_password_tip);
                                                                if (textView3 != null) {
                                                                    i10 = R.id.owner_password_tv;
                                                                    TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.owner_password_tv);
                                                                    if (tPListSectionView2 != null) {
                                                                        i10 = R.id.owner_title_tv;
                                                                        TPListSectionView tPListSectionView3 = (TPListSectionView) d.a(view2, R.id.owner_title_tv);
                                                                        if (tPListSectionView3 != null) {
                                                                            i10 = R.id.owner_verify_group;
                                                                            Group group3 = (Group) d.a(view2, R.id.owner_verify_group);
                                                                            if (group3 != null) {
                                                                                i10 = R.id.send_email_title_tv;
                                                                                TextView textView4 = (TextView) d.a(view2, R.id.send_email_title_tv);
                                                                                if (textView4 != null) {
                                                                                    return new jo((ConstraintLayout) view2, tPConstraintCardView, tPTextField, group, tPListSectionView, tPBlankView, textView, textView2, barrier, tPIndeterminateProgressButton, group2, tPConstraintCardView2, tPTextField2, tPConstraintCardView3, tPTextField3, textView3, tPListSectionView2, tPListSectionView3, group3, textView4);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static jo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_device_ownership_transfer, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83016a;
    }
}

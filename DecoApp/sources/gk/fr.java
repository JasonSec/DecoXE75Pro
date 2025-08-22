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
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81952a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81953b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81954c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f81955d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81956e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPInnerErrorTextField f81957f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f81958g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Group f81959h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81960i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPInnerErrorTextField f81961j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f81962k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f81963l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPInnerErrorTextField f81964m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f81965n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPListSectionView f81966o;

    private fr(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView3, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group, @NonNull TextView textView4, @NonNull TPInnerErrorTextField tPInnerErrorTextField2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView5, @NonNull TPInnerErrorTextField tPInnerErrorTextField3, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPListSectionView tPListSectionView2) {
        this.f81952a = constraintLayout;
        this.f81953b = textView;
        this.f81954c = textView2;
        this.f81955d = tPListSectionView;
        this.f81956e = textView3;
        this.f81957f = tPInnerErrorTextField;
        this.f81958g = tPConstraintCardView;
        this.f81959h = group;
        this.f81960i = textView4;
        this.f81961j = tPInnerErrorTextField2;
        this.f81962k = tPConstraintCardView2;
        this.f81963l = textView5;
        this.f81964m = tPInnerErrorTextField3;
        this.f81965n = tPConstraintCardView3;
        this.f81966o = tPListSectionView2;
    }

    @NonNull
    public static fr a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.error_new_code;
        TextView textView = (TextView) d.a(view2, R.id.error_new_code);
        if (textView != null) {
            i10 = R.id.error_text_pin_puk_code;
            TextView textView2 = (TextView) d.a(view2, R.id.error_text_pin_puk_code);
            if (textView2 != null) {
                i10 = R.id.new_code_tip;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.new_code_tip);
                if (tPListSectionView != null) {
                    i10 = R.id.pin_enable_top_tip;
                    TextView textView3 = (TextView) d.a(view2, R.id.pin_enable_top_tip);
                    if (textView3 != null) {
                        i10 = R.id.sim_new_pin_code_et;
                        TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.sim_new_pin_code_et);
                        if (tPInnerErrorTextField != null) {
                            i10 = R.id.sim_new_pin_code_et_card;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.sim_new_pin_code_et_card);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.sim_new_pin_code_group;
                                Group group = (Group) d.a(view2, R.id.sim_new_pin_code_group);
                                if (group != null) {
                                    i10 = R.id.sim_unlock_attempts_tv;
                                    TextView textView4 = (TextView) d.a(view2, R.id.sim_unlock_attempts_tv);
                                    if (textView4 != null) {
                                        i10 = R.id.sim_unlock_et;
                                        TPInnerErrorTextField tPInnerErrorTextField2 = (TPInnerErrorTextField) d.a(view2, R.id.sim_unlock_et);
                                        if (tPInnerErrorTextField2 != null) {
                                            i10 = R.id.sim_unlock_et_card;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.sim_unlock_et_card);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.sim_unlock_note_tv;
                                                TextView textView5 = (TextView) d.a(view2, R.id.sim_unlock_note_tv);
                                                if (textView5 != null) {
                                                    i10 = R.id.sim_unlock_puk_et;
                                                    TPInnerErrorTextField tPInnerErrorTextField3 = (TPInnerErrorTextField) d.a(view2, R.id.sim_unlock_puk_et);
                                                    if (tPInnerErrorTextField3 != null) {
                                                        i10 = R.id.sim_unlock_puk_et_card;
                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.sim_unlock_puk_et_card);
                                                        if (tPConstraintCardView3 != null) {
                                                            i10 = R.id.top_tip;
                                                            TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.top_tip);
                                                            if (tPListSectionView2 != null) {
                                                                return new fr((ConstraintLayout) view2, textView, textView2, tPListSectionView, textView3, tPInnerErrorTextField, tPConstraintCardView, group, textView4, tPInnerErrorTextField2, tPConstraintCardView2, textView5, tPInnerErrorTextField3, tPConstraintCardView3, tPListSectionView2);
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
    public static fr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_pin_verify_modal, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81952a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zs implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86954a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86955b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86956c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f86957d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86958e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f86959f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPInnerErrorTextField f86960g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86961h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f86962i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86963j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPInnerErrorTextField f86964k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f86965l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f86966m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Group f86967n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f86968o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86969p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f86970q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ImageView f86971r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f86972s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f86973t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPInnerErrorTextField f86974u;

    private zs(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull Button button, @NonNull Button button2, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Group group, @NonNull TextView textView3, @NonNull TPInnerErrorTextField tPInnerErrorTextField2, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group2, @NonNull TextView textView5, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TPInnerErrorTextField tPInnerErrorTextField3) {
        this.f86954a = nestedScrollView;
        this.f86955b = textView;
        this.f86956c = button;
        this.f86957d = button2;
        this.f86958e = textView2;
        this.f86959f = tPConstraintCardView;
        this.f86960g = tPInnerErrorTextField;
        this.f86961h = tPIndeterminateProgressButton;
        this.f86962i = group;
        this.f86963j = textView3;
        this.f86964k = tPInnerErrorTextField2;
        this.f86965l = textView4;
        this.f86966m = tPConstraintCardView2;
        this.f86967n = group2;
        this.f86968o = textView5;
        this.f86969p = tPIndeterminateProgressButton2;
        this.f86970q = imageView;
        this.f86971r = imageView2;
        this.f86972s = textView6;
        this.f86973t = textView7;
        this.f86974u = tPInnerErrorTextField3;
    }

    @NonNull
    public static zs a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.error_tv;
        TextView textView = (TextView) d.a(view2, R.id.error_tv);
        if (textView != null) {
            i10 = R.id.has_account_btn;
            Button button = (Button) d.a(view2, R.id.has_account_btn);
            if (button != null) {
                i10 = R.id.no_account_btn;
                Button button2 = (Button) d.a(view2, R.id.no_account_btn);
                if (button2 != null) {
                    i10 = R.id.nord_vpn_help_btn;
                    TextView textView2 = (TextView) d.a(view2, R.id.nord_vpn_help_btn);
                    if (textView2 != null) {
                        i10 = R.id.nord_vpn_input_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.nord_vpn_input_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.nord_vpn_input_tf;
                            TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.nord_vpn_input_tf);
                            if (tPInnerErrorTextField != null) {
                                i10 = R.id.nord_vpn_login_btn;
                                TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.nord_vpn_login_btn);
                                if (tPIndeterminateProgressButton != null) {
                                    i10 = R.id.nord_vpn_login_group;
                                    Group group = (Group) d.a(view2, R.id.nord_vpn_login_group);
                                    if (group != null) {
                                        i10 = R.id.nord_vpn_tip;
                                        TextView textView3 = (TextView) d.a(view2, R.id.nord_vpn_tip);
                                        if (textView3 != null) {
                                            i10 = R.id.password_input;
                                            TPInnerErrorTextField tPInnerErrorTextField2 = (TPInnerErrorTextField) d.a(view2, R.id.password_input);
                                            if (tPInnerErrorTextField2 != null) {
                                                i10 = R.id.pure_vpn_tip;
                                                TextView textView4 = (TextView) d.a(view2, R.id.pure_vpn_tip);
                                                if (textView4 != null) {
                                                    i10 = R.id.surf_shark_input_card;
                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.surf_shark_input_card);
                                                    if (tPConstraintCardView2 != null) {
                                                        i10 = R.id.surf_shark_login_group;
                                                        Group group2 = (Group) d.a(view2, R.id.surf_shark_login_group);
                                                        if (group2 != null) {
                                                            i10 = R.id.surf_shark_tip;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.surf_shark_tip);
                                                            if (textView5 != null) {
                                                                i10 = R.id.third_party_vpn_login_btn;
                                                                TPIndeterminateProgressButton tPIndeterminateProgressButton2 = (TPIndeterminateProgressButton) d.a(view2, R.id.third_party_vpn_login_btn);
                                                                if (tPIndeterminateProgressButton2 != null) {
                                                                    i10 = R.id.third_party_vpn_logo;
                                                                    ImageView imageView = (ImageView) d.a(view2, R.id.third_party_vpn_logo);
                                                                    if (imageView != null) {
                                                                        i10 = R.id.third_party_vpn_tiny_logo;
                                                                        ImageView imageView2 = (ImageView) d.a(view2, R.id.third_party_vpn_tiny_logo);
                                                                        if (imageView2 != null) {
                                                                            i10 = R.id.third_party_vpn_tip;
                                                                            TextView textView6 = (TextView) d.a(view2, R.id.third_party_vpn_tip);
                                                                            if (textView6 != null) {
                                                                                i10 = R.id.token_expired_tip;
                                                                                TextView textView7 = (TextView) d.a(view2, R.id.token_expired_tip);
                                                                                if (textView7 != null) {
                                                                                    i10 = R.id.username_input;
                                                                                    TPInnerErrorTextField tPInnerErrorTextField3 = (TPInnerErrorTextField) d.a(view2, R.id.username_input);
                                                                                    if (tPInnerErrorTextField3 != null) {
                                                                                        return new zs((NestedScrollView) view2, textView, button, button2, textView2, tPConstraintCardView, tPInnerErrorTextField, tPIndeterminateProgressButton, group, textView3, tPInnerErrorTextField2, textView4, tPConstraintCardView2, group2, textView5, tPIndeterminateProgressButton2, imageView, imageView2, textView6, textView7, tPInnerErrorTextField3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zs c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zs d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_third_party_vpn_login, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86954a;
    }
}

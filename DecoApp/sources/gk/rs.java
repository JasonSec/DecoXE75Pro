package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rs implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85087a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f85088b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final EditText f85089c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final EditText f85090d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final EditText f85091e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final EditText f85092f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final EditText f85093g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final EditText f85094h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85095i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f85096j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f85097k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f85098l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f85099m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f85100n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f85101o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Group f85102p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f85103q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Button f85104r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f85105s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f85106t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f85107u;

    private rs(@NonNull NestedScrollView nestedScrollView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull EditText editText, @NonNull EditText editText2, @NonNull EditText editText3, @NonNull EditText editText4, @NonNull EditText editText5, @NonNull EditText editText6, @NonNull TextView textView, @NonNull Group group, @NonNull Button button, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull Group group2, @NonNull TextView textView6, @NonNull Button button2, @NonNull ImageView imageView, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f85087a = nestedScrollView;
        this.f85088b = tPIndeterminateProgressButton;
        this.f85089c = editText;
        this.f85090d = editText2;
        this.f85091e = editText3;
        this.f85092f = editText4;
        this.f85093g = editText5;
        this.f85094h = editText6;
        this.f85095i = textView;
        this.f85096j = group;
        this.f85097k = button;
        this.f85098l = textView2;
        this.f85099m = textView3;
        this.f85100n = textView4;
        this.f85101o = textView5;
        this.f85102p = group2;
        this.f85103q = textView6;
        this.f85104r = button2;
        this.f85105s = imageView;
        this.f85106t = textView7;
        this.f85107u = textView8;
    }

    @NonNull
    public static rs a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.code_confirm_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.code_confirm_btn);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.code_tv1;
            EditText editText = (EditText) d.a(view2, R.id.code_tv1);
            if (editText != null) {
                i10 = R.id.code_tv2;
                EditText editText2 = (EditText) d.a(view2, R.id.code_tv2);
                if (editText2 != null) {
                    i10 = R.id.code_tv3;
                    EditText editText3 = (EditText) d.a(view2, R.id.code_tv3);
                    if (editText3 != null) {
                        i10 = R.id.code_tv4;
                        EditText editText4 = (EditText) d.a(view2, R.id.code_tv4);
                        if (editText4 != null) {
                            i10 = R.id.code_tv5;
                            EditText editText5 = (EditText) d.a(view2, R.id.code_tv5);
                            if (editText5 != null) {
                                i10 = R.id.code_tv6;
                                EditText editText6 = (EditText) d.a(view2, R.id.code_tv6);
                                if (editText6 != null) {
                                    i10 = R.id.incorrect_code_tv;
                                    TextView textView = (TextView) d.a(view2, R.id.incorrect_code_tv);
                                    if (textView != null) {
                                        i10 = R.id.mfa_group;
                                        Group group = (Group) d.a(view2, R.id.mfa_group);
                                        if (group != null) {
                                            i10 = R.id.not_receive_code_btn;
                                            Button button = (Button) d.a(view2, R.id.not_receive_code_btn);
                                            if (button != null) {
                                                i10 = R.id.resend_code_timer_tv;
                                                TextView textView2 = (TextView) d.a(view2, R.id.resend_code_timer_tv);
                                                if (textView2 != null) {
                                                    i10 = R.id.resend_code_tv;
                                                    TextView textView3 = (TextView) d.a(view2, R.id.resend_code_tv);
                                                    if (textView3 != null) {
                                                        i10 = R.id.subscribe_expired_tip_tv;
                                                        TextView textView4 = (TextView) d.a(view2, R.id.subscribe_expired_tip_tv);
                                                        if (textView4 != null) {
                                                            i10 = R.id.subscribe_expired_tv;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.subscribe_expired_tv);
                                                            if (textView5 != null) {
                                                                i10 = R.id.subscribe_group;
                                                                Group group2 = (Group) d.a(view2, R.id.subscribe_group);
                                                                if (group2 != null) {
                                                                    i10 = R.id.subscribe_tv;
                                                                    TextView textView6 = (TextView) d.a(view2, R.id.subscribe_tv);
                                                                    if (textView6 != null) {
                                                                        i10 = R.id.surf_shark_login_btn;
                                                                        Button button2 = (Button) d.a(view2, R.id.surf_shark_login_btn);
                                                                        if (button2 != null) {
                                                                            i10 = R.id.third_party_vpn_logo;
                                                                            ImageView imageView = (ImageView) d.a(view2, R.id.third_party_vpn_logo);
                                                                            if (imageView != null) {
                                                                                i10 = R.id.verification_description;
                                                                                TextView textView7 = (TextView) d.a(view2, R.id.verification_description);
                                                                                if (textView7 != null) {
                                                                                    i10 = R.id.verification_email_tv;
                                                                                    TextView textView8 = (TextView) d.a(view2, R.id.verification_email_tv);
                                                                                    if (textView8 != null) {
                                                                                        return new rs((NestedScrollView) view2, tPIndeterminateProgressButton, editText, editText2, editText3, editText4, editText5, editText6, textView, group, button, textView2, textView3, textView4, textView5, group2, textView6, button2, imageView, textView7, textView8);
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
    public static rs c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rs d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_surf_shark_mfa, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85087a;
    }
}

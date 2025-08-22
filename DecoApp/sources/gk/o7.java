package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class o7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84102a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f84103b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCheckbox f84104c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84105d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Barrier f84106e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Barrier f84107f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f84108g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final View f84109h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f84110i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f84111j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f84112k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f84113l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Group f84114m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Group f84115n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f84116o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final View f84117p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f84118q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final PAGView f84119r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f84120s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPCheckbox f84121t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f84122u;

    private o7(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPCheckbox tPCheckbox, @NonNull TextView textView, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull ImageView imageView2, @NonNull View view, @NonNull Button button, @NonNull Button button2, @NonNull Button button3, @NonNull Button button4, @NonNull Group group, @NonNull Group group2, @NonNull ImageView imageView3, @NonNull View view2, @NonNull ImageView imageView4, @NonNull PAGView pAGView, @NonNull TextView textView2, @NonNull TPCheckbox tPCheckbox2, @NonNull TextView textView3) {
        this.f84102a = constraintLayout;
        this.f84103b = imageView;
        this.f84104c = tPCheckbox;
        this.f84105d = textView;
        this.f84106e = barrier;
        this.f84107f = barrier2;
        this.f84108g = imageView2;
        this.f84109h = view;
        this.f84110i = button;
        this.f84111j = button2;
        this.f84112k = button3;
        this.f84113l = button4;
        this.f84114m = group;
        this.f84115n = group2;
        this.f84116o = imageView3;
        this.f84117p = view2;
        this.f84118q = imageView4;
        this.f84119r = pAGView;
        this.f84120s = textView2;
        this.f84121t = tPCheckbox2;
        this.f84122u = textView3;
    }

    @NonNull
    public static o7 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.accessibility_iv;
        ImageView imageView = (ImageView) d.a(view2, R.id.accessibility_iv);
        if (imageView != null) {
            i10 = R.id.app_agreement;
            TPCheckbox tPCheckbox = (TPCheckbox) d.a(view2, R.id.app_agreement);
            if (tPCheckbox != null) {
                i10 = R.id.app_agreement_tv;
                TextView textView = (TextView) d.a(view2, R.id.app_agreement_tv);
                if (textView != null) {
                    i10 = R.id.barrier;
                    Barrier barrier = (Barrier) d.a(view2, R.id.barrier);
                    if (barrier != null) {
                        i10 = R.id.bottom_barrier;
                        Barrier barrier2 = (Barrier) d.a(view2, R.id.bottom_barrier);
                        if (barrier2 != null) {
                            i10 = R.id.bottom_bg;
                            ImageView imageView2 = (ImageView) d.a(view2, R.id.bottom_bg);
                            if (imageView2 != null) {
                                i10 = R.id.bottom_blur_bg;
                                View a10 = d.a(view2, R.id.bottom_blur_bg);
                                if (a10 != null) {
                                    i10 = R.id.btn_already_account;
                                    Button button = (Button) d.a(view2, R.id.btn_already_account);
                                    if (button != null) {
                                        i10 = R.id.btn_continue;
                                        Button button2 = (Button) d.a(view2, R.id.btn_continue);
                                        if (button2 != null) {
                                            i10 = R.id.btn_create_id;
                                            Button button3 = (Button) d.a(view2, R.id.btn_create_id);
                                            if (button3 != null) {
                                                i10 = R.id.btn_privacy_disagree;
                                                Button button4 = (Button) d.a(view2, R.id.btn_privacy_disagree);
                                                if (button4 != null) {
                                                    i10 = R.id.group_login;
                                                    Group group = (Group) d.a(view2, R.id.group_login);
                                                    if (group != null) {
                                                        i10 = R.id.group_privacy;
                                                        Group group2 = (Group) d.a(view2, R.id.group_privacy);
                                                        if (group2 != null) {
                                                            i10 = R.id.ic_deco;
                                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.ic_deco);
                                                            if (imageView3 != null) {
                                                                i10 = R.id.logo_divider;
                                                                View a11 = d.a(view2, R.id.logo_divider);
                                                                if (a11 != null) {
                                                                    i10 = R.id.logo_rise;
                                                                    ImageView imageView4 = (ImageView) d.a(view2, R.id.logo_rise);
                                                                    if (imageView4 != null) {
                                                                        i10 = R.id.pag_bottom;
                                                                        PAGView pAGView = (PAGView) d.a(view2, R.id.pag_bottom);
                                                                        if (pAGView != null) {
                                                                            i10 = R.id.str_welcome;
                                                                            TextView textView2 = (TextView) d.a(view2, R.id.str_welcome);
                                                                            if (textView2 != null) {
                                                                                i10 = R.id.user_experience;
                                                                                TPCheckbox tPCheckbox2 = (TPCheckbox) d.a(view2, R.id.user_experience);
                                                                                if (tPCheckbox2 != null) {
                                                                                    i10 = R.id.user_experience_tv;
                                                                                    TextView textView3 = (TextView) d.a(view2, R.id.user_experience_tv);
                                                                                    if (textView3 != null) {
                                                                                        return new o7((ConstraintLayout) view2, imageView, tPCheckbox, textView, barrier, barrier2, imageView2, a10, button, button2, button3, button4, group, group2, imageView3, a11, imageView4, pAGView, textView2, tPCheckbox2, textView3);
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
    public static o7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_welcome, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84102a;
    }
}

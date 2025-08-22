package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class v9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85883a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f85884b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f85885c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85886d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f85887e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f85888f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f85889g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f85890h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f85891i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RelativeLayout f85892j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f85893k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f85894l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f85895m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextViewDrawable f85896n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextViewDrawable f85897o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f85898p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Button f85899q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ImageView f85900r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final g f85901s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ConstraintLayout f85902t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final Group f85903u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final NestedScrollView f85904v;

    private v9(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull Button button, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextView tPTextView2, @NonNull Button button2, @NonNull ImageView imageView2, @NonNull g gVar, @NonNull ConstraintLayout constraintLayout2, @NonNull Group group2, @NonNull NestedScrollView nestedScrollView) {
        this.f85883a = constraintLayout;
        this.f85884b = group;
        this.f85885c = tPUnderlineButton;
        this.f85886d = textView;
        this.f85887e = tPTextViewDrawable;
        this.f85888f = tPTextViewDrawable2;
        this.f85889g = tPTextView;
        this.f85890h = textView2;
        this.f85891i = button;
        this.f85892j = relativeLayout;
        this.f85893k = imageView;
        this.f85894l = textView3;
        this.f85895m = textView4;
        this.f85896n = tPTextViewDrawable3;
        this.f85897o = tPTextViewDrawable4;
        this.f85898p = tPTextView2;
        this.f85899q = button2;
        this.f85900r = imageView2;
        this.f85901s = gVar;
        this.f85902t = constraintLayout2;
        this.f85903u = group2;
        this.f85904v = nestedScrollView;
    }

    @NonNull
    public static v9 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.controller_group;
        Group group = (Group) d.a(view2, R.id.controller_group);
        if (group != null) {
            i10 = R.id.easy_mesh_connection_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.easy_mesh_connection_btn);
            if (tPUnderlineButton != null) {
                i10 = R.id.easy_mesh_deco;
                TextView textView = (TextView) d.a(view2, R.id.easy_mesh_deco);
                if (textView != null) {
                    i10 = R.id.easy_mesh_fail_tip1;
                    TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_fail_tip1);
                    if (tPTextViewDrawable != null) {
                        i10 = R.id.easy_mesh_fail_tip2;
                        TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_fail_tip2);
                        if (tPTextViewDrawable2 != null) {
                            i10 = R.id.easy_mesh_fail_title;
                            TPTextView tPTextView = (TPTextView) d.a(view2, R.id.easy_mesh_fail_title);
                            if (tPTextView != null) {
                                i10 = R.id.easy_mesh_router_re;
                                TextView textView2 = (TextView) d.a(view2, R.id.easy_mesh_router_re);
                                if (textView2 != null) {
                                    i10 = R.id.easy_mesh_wps_prepare_btn;
                                    Button button = (Button) d.a(view2, R.id.easy_mesh_wps_prepare_btn);
                                    if (button != null) {
                                        i10 = R.id.easy_mesh_wps_prepare_iv1;
                                        RelativeLayout relativeLayout = (RelativeLayout) d.a(view2, R.id.easy_mesh_wps_prepare_iv1);
                                        if (relativeLayout != null) {
                                            i10 = R.id.easy_mesh_wps_prepare_iv2;
                                            ImageView imageView = (ImageView) d.a(view2, R.id.easy_mesh_wps_prepare_iv2);
                                            if (imageView != null) {
                                                i10 = R.id.easy_mesh_wps_prepare_note;
                                                TextView textView3 = (TextView) d.a(view2, R.id.easy_mesh_wps_prepare_note);
                                                if (textView3 != null) {
                                                    i10 = R.id.easy_mesh_wps_prepare_subtitle;
                                                    TextView textView4 = (TextView) d.a(view2, R.id.easy_mesh_wps_prepare_subtitle);
                                                    if (textView4 != null) {
                                                        i10 = R.id.easy_mesh_wps_prepare_tip1;
                                                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_wps_prepare_tip1);
                                                        if (tPTextViewDrawable3 != null) {
                                                            i10 = R.id.easy_mesh_wps_prepare_tip2;
                                                            TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_wps_prepare_tip2);
                                                            if (tPTextViewDrawable4 != null) {
                                                                i10 = R.id.easy_mesh_wps_prepare_title;
                                                                TPTextView tPTextView2 = (TPTextView) d.a(view2, R.id.easy_mesh_wps_prepare_title);
                                                                if (tPTextView2 != null) {
                                                                    i10 = R.id.exit_btn;
                                                                    Button button2 = (Button) d.a(view2, R.id.exit_btn);
                                                                    if (button2 != null) {
                                                                        i10 = R.id.guide_iv;
                                                                        ImageView imageView2 = (ImageView) d.a(view2, R.id.guide_iv);
                                                                        if (imageView2 != null) {
                                                                            i10 = R.id.toolbar;
                                                                            View a10 = d.a(view2, R.id.toolbar);
                                                                            if (a10 != null) {
                                                                                g a11 = g.a(a10);
                                                                                i10 = R.id.wired_connection_view;
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.wired_connection_view);
                                                                                if (constraintLayout != null) {
                                                                                    i10 = R.id.wps_guide_group;
                                                                                    Group group2 = (Group) d.a(view2, R.id.wps_guide_group);
                                                                                    if (group2 != null) {
                                                                                        i10 = R.id.wps_guide_view;
                                                                                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.wps_guide_view);
                                                                                        if (nestedScrollView != null) {
                                                                                            return new v9((ConstraintLayout) view2, group, tPUnderlineButton, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextView, textView2, button, relativeLayout, imageView, textView3, textView4, tPTextViewDrawable3, tPTextViewDrawable4, tPTextView2, button2, imageView2, a11, constraintLayout, group2, nestedScrollView);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_wps_prepare, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85883a;
    }
}

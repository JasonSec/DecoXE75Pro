package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class q0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53166a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f53167b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Barrier f53168c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewStub f53169d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewStub f53170e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f53171f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f53172g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f53173h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f53174i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ViewStub f53175j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f53176k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageButton f53177l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextViewDrawable f53178m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextViewDrawable f53179n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f53180o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f53181p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f53182q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f53183r;

    private q0(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull ViewStub viewStub, @NonNull ViewStub viewStub2, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TextView textView, @NonNull ViewStub viewStub3, @NonNull ImageView imageView, @NonNull ImageButton imageButton, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextViewDrawable tPTextViewDrawable5, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f53166a = constraintLayout;
        this.f53167b = barrier;
        this.f53168c = barrier2;
        this.f53169d = viewStub;
        this.f53170e = viewStub2;
        this.f53171f = tPTextViewDrawable;
        this.f53172g = tPTextViewDrawable2;
        this.f53173h = tPTextViewDrawable3;
        this.f53174i = textView;
        this.f53175j = viewStub3;
        this.f53176k = imageView;
        this.f53177l = imageButton;
        this.f53178m = tPTextViewDrawable4;
        this.f53179n = tPTextViewDrawable5;
        this.f53180o = textView2;
        this.f53181p = textView3;
        this.f53182q = textView4;
        this.f53183r = textView5;
    }

    @NonNull
    public static q0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.barrier_1;
        Barrier barrier = (Barrier) d.a(view2, i10);
        if (barrier != null) {
            i10 = c.d.barrier_2;
            Barrier barrier2 = (Barrier) d.a(view2, i10);
            if (barrier2 != null) {
                i10 = c.d.content_view_stub;
                ViewStub viewStub = (ViewStub) d.a(view2, i10);
                if (viewStub != null) {
                    i10 = c.d.floor_tip_view_stub;
                    ViewStub viewStub2 = (ViewStub) d.a(view2, i10);
                    if (viewStub2 != null) {
                        i10 = c.d.help_tips_first;
                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, i10);
                        if (tPTextViewDrawable != null) {
                            i10 = c.d.help_tips_second;
                            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, i10);
                            if (tPTextViewDrawable2 != null) {
                                i10 = c.d.help_tips_third;
                                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, i10);
                                if (tPTextViewDrawable3 != null) {
                                    i10 = c.d.link_text_button;
                                    TextView textView = (TextView) d.a(view2, i10);
                                    if (textView != null) {
                                        i10 = c.d.mesh_guide_view_stub;
                                        ViewStub viewStub3 = (ViewStub) d.a(view2, i10);
                                        if (viewStub3 != null) {
                                            i10 = c.d.navigate_back_image_view;
                                            ImageView imageView = (ImageView) d.a(view2, i10);
                                            if (imageView != null) {
                                                i10 = c.d.primary_button;
                                                ImageButton imageButton = (ImageButton) d.a(view2, i10);
                                                if (imageButton != null) {
                                                    i10 = c.d.tv_guide_drawable1;
                                                    TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view2, i10);
                                                    if (tPTextViewDrawable4 != null) {
                                                        i10 = c.d.tv_guide_drawable2;
                                                        TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view2, i10);
                                                        if (tPTextViewDrawable5 != null) {
                                                            i10 = c.d.tv_guide_sub_content;
                                                            TextView textView2 = (TextView) d.a(view2, i10);
                                                            if (textView2 != null) {
                                                                i10 = c.d.tv_guide_tip;
                                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                                if (textView3 != null) {
                                                                    i10 = c.d.tv_guide_tip_2;
                                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = c.d.tv_guide_title;
                                                                        TextView textView5 = (TextView) d.a(view2, i10);
                                                                        if (textView5 != null) {
                                                                            return new q0((ConstraintLayout) view2, barrier, barrier2, viewStub, viewStub2, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, textView, viewStub3, imageView, imageButton, tPTextViewDrawable4, tPTextViewDrawable5, textView2, textView3, textView4, textView5);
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
    public static q0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_onboarding_mesh_guide_generic, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53166a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class gd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82098a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f82099b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Barrier f82100c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Barrier f82101d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82102e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewStub f82103f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ViewStub f82104g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f82105h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f82106i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextViewDrawable f82107j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ViewStub f82108k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPUnderlineButton f82109l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f82110m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Barrier f82111n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f82112o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Button f82113p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final PAGView f82114q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ImageButton f82115r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f82116s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f82117t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f82118u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f82119v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f82120w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPTextView f82121x;

    private gd(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull Barrier barrier3, @NonNull TextView textView, @NonNull ViewStub viewStub, @NonNull ViewStub viewStub2, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull ViewStub viewStub3, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageView imageView, @NonNull Barrier barrier4, @NonNull ImageView imageView2, @NonNull Button button, @NonNull PAGView pAGView, @NonNull ImageButton imageButton, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPTextView tPTextView) {
        this.f82098a = constraintLayout;
        this.f82099b = barrier;
        this.f82100c = barrier2;
        this.f82101d = barrier3;
        this.f82102e = textView;
        this.f82103f = viewStub;
        this.f82104g = viewStub2;
        this.f82105h = tPTextViewDrawable;
        this.f82106i = tPTextViewDrawable2;
        this.f82107j = tPTextViewDrawable3;
        this.f82108k = viewStub3;
        this.f82109l = tPUnderlineButton;
        this.f82110m = imageView;
        this.f82111n = barrier4;
        this.f82112o = imageView2;
        this.f82113p = button;
        this.f82114q = pAGView;
        this.f82115r = imageButton;
        this.f82116s = textView2;
        this.f82117t = tPConstraintCardView;
        this.f82118u = textView3;
        this.f82119v = textView4;
        this.f82120w = textView5;
        this.f82121x = tPTextView;
    }

    @NonNull
    public static gd a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.barrier_1;
        Barrier barrier = (Barrier) d.a(view2, R.id.barrier_1);
        if (barrier != null) {
            i10 = R.id.barrier_2;
            Barrier barrier2 = (Barrier) d.a(view2, R.id.barrier_2);
            if (barrier2 != null) {
                i10 = R.id.barrier_3;
                Barrier barrier3 = (Barrier) d.a(view2, R.id.barrier_3);
                if (barrier3 != null) {
                    i10 = R.id.bottom_link_text;
                    TextView textView = (TextView) d.a(view2, R.id.bottom_link_text);
                    if (textView != null) {
                        i10 = R.id.content_view_stub;
                        ViewStub viewStub = (ViewStub) d.a(view2, R.id.content_view_stub);
                        if (viewStub != null) {
                            i10 = R.id.floor_tip_view_stub;
                            ViewStub viewStub2 = (ViewStub) d.a(view2, R.id.floor_tip_view_stub);
                            if (viewStub2 != null) {
                                i10 = R.id.help_tips_first;
                                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.help_tips_first);
                                if (tPTextViewDrawable != null) {
                                    i10 = R.id.help_tips_second;
                                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.help_tips_second);
                                    if (tPTextViewDrawable2 != null) {
                                        i10 = R.id.help_tips_third;
                                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, R.id.help_tips_third);
                                        if (tPTextViewDrawable3 != null) {
                                            i10 = R.id.led_guide_view_stub;
                                            ViewStub viewStub3 = (ViewStub) d.a(view2, R.id.led_guide_view_stub);
                                            if (viewStub3 != null) {
                                                i10 = R.id.link_text_button;
                                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.link_text_button);
                                                if (tPUnderlineButton != null) {
                                                    i10 = R.id.navigate_back_image_view;
                                                    ImageView imageView = (ImageView) d.a(view2, R.id.navigate_back_image_view);
                                                    if (imageView != null) {
                                                        i10 = R.id.navigate_barrier;
                                                        Barrier barrier4 = (Barrier) d.a(view2, R.id.navigate_barrier);
                                                        if (barrier4 != null) {
                                                            i10 = R.id.navigate_end_image_view;
                                                            ImageView imageView2 = (ImageView) d.a(view2, R.id.navigate_end_image_view);
                                                            if (imageView2 != null) {
                                                                i10 = R.id.next_button;
                                                                Button button = (Button) d.a(view2, R.id.next_button);
                                                                if (button != null) {
                                                                    i10 = R.id.pag_view;
                                                                    PAGView pAGView = (PAGView) d.a(view2, R.id.pag_view);
                                                                    if (pAGView != null) {
                                                                        i10 = R.id.primary_button;
                                                                        ImageButton imageButton = (ImageButton) d.a(view2, R.id.primary_button);
                                                                        if (imageButton != null) {
                                                                            i10 = R.id.single_line_text;
                                                                            TextView textView2 = (TextView) d.a(view2, R.id.single_line_text);
                                                                            if (textView2 != null) {
                                                                                i10 = R.id.single_line_view;
                                                                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.single_line_view);
                                                                                if (tPConstraintCardView != null) {
                                                                                    i10 = R.id.tv_guide_sub_content;
                                                                                    TextView textView3 = (TextView) d.a(view2, R.id.tv_guide_sub_content);
                                                                                    if (textView3 != null) {
                                                                                        i10 = R.id.tv_guide_tip;
                                                                                        TextView textView4 = (TextView) d.a(view2, R.id.tv_guide_tip);
                                                                                        if (textView4 != null) {
                                                                                            i10 = R.id.tv_guide_tip_2;
                                                                                            TextView textView5 = (TextView) d.a(view2, R.id.tv_guide_tip_2);
                                                                                            if (textView5 != null) {
                                                                                                i10 = R.id.tv_guide_title;
                                                                                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.tv_guide_title);
                                                                                                if (tPTextView != null) {
                                                                                                    return new gd((ConstraintLayout) view2, barrier, barrier2, barrier3, textView, viewStub, viewStub2, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, viewStub3, tPUnderlineButton, imageView, barrier4, imageView2, button, pAGView, imageButton, textView2, tPConstraintCardView, textView3, textView4, textView5, tPTextView);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_onboarding_mesh_guide_generic, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82098a;
    }
}

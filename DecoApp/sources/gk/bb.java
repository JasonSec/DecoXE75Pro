package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bb implements c {
    @NonNull
    public final TPTextViewDrawable A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TPTextView C;
    @NonNull
    public final Button D;
    @NonNull
    public final TPUnderlineButton E;
    @NonNull
    public final g F;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80715a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f80716b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f80717c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f80718d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f80719e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f80720f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80721g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f80722h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f80723i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f80724j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f80725k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f80726l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f80727m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f80728n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f80729o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextViewDrawable f80730p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f80731q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPUnderlineButton f80732r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTextViewDrawable f80733s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f80734t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPTextViewDrawable f80735u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f80736v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTextViewDrawable f80737w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f80738x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPTextViewDrawable f80739y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f80740z;

    private bb(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TextView textView7, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TextView textView8, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TextView textView9, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TextView textView10, @NonNull TPTextViewDrawable tPTextViewDrawable5, @NonNull TextView textView11, @NonNull TPTextViewDrawable tPTextViewDrawable6, @NonNull TextView textView12, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull g gVar) {
        this.f80715a = constraintLayout;
        this.f80716b = tPTwoLineItemView;
        this.f80717c = tPTwoLineItemView2;
        this.f80718d = tPTwoLineItemView3;
        this.f80719e = tPTwoLineItemView4;
        this.f80720f = tPTwoLineItemView5;
        this.f80721g = textView;
        this.f80722h = textView2;
        this.f80723i = textView3;
        this.f80724j = imageView;
        this.f80725k = tPConstraintCardView;
        this.f80726l = imageView2;
        this.f80727m = textView4;
        this.f80728n = textView5;
        this.f80729o = textView6;
        this.f80730p = tPTextViewDrawable;
        this.f80731q = textView7;
        this.f80732r = tPUnderlineButton;
        this.f80733s = tPTextViewDrawable2;
        this.f80734t = textView8;
        this.f80735u = tPTextViewDrawable3;
        this.f80736v = textView9;
        this.f80737w = tPTextViewDrawable4;
        this.f80738x = textView10;
        this.f80739y = tPTextViewDrawable5;
        this.f80740z = textView11;
        this.A = tPTextViewDrawable6;
        this.B = textView12;
        this.C = tPTextView;
        this.D = button;
        this.E = tPUnderlineButton2;
        this.F = gVar;
    }

    @NonNull
    public static bb a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.card_item_1;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.card_item_1);
        if (tPTwoLineItemView != null) {
            i10 = R.id.card_item_2;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.card_item_2);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.card_item_3;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.card_item_3);
                if (tPTwoLineItemView3 != null) {
                    i10 = R.id.card_item_4;
                    TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.card_item_4);
                    if (tPTwoLineItemView4 != null) {
                        i10 = R.id.card_item_5;
                        TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.card_item_5);
                        if (tPTwoLineItemView5 != null) {
                            i10 = R.id.edit_button;
                            TextView textView = (TextView) d.a(view2, R.id.edit_button);
                            if (textView != null) {
                                i10 = R.id.error_content_summary_1;
                                TextView textView2 = (TextView) d.a(view2, R.id.error_content_summary_1);
                                if (textView2 != null) {
                                    i10 = R.id.error_content_summary_2;
                                    TextView textView3 = (TextView) d.a(view2, R.id.error_content_summary_2);
                                    if (textView3 != null) {
                                        i10 = R.id.error_image_iv;
                                        ImageView imageView = (ImageView) d.a(view2, R.id.error_image_iv);
                                        if (imageView != null) {
                                            i10 = R.id.error_item_card;
                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.error_item_card);
                                            if (tPConstraintCardView != null) {
                                                i10 = R.id.error_iv;
                                                ImageView imageView2 = (ImageView) d.a(view2, R.id.error_iv);
                                                if (imageView2 != null) {
                                                    i10 = R.id.error_subtitle_1;
                                                    TextView textView4 = (TextView) d.a(view2, R.id.error_subtitle_1);
                                                    if (textView4 != null) {
                                                        i10 = R.id.error_subtitle_2;
                                                        TextView textView5 = (TextView) d.a(view2, R.id.error_subtitle_2);
                                                        if (textView5 != null) {
                                                            i10 = R.id.error_subtitle_summary;
                                                            TextView textView6 = (TextView) d.a(view2, R.id.error_subtitle_summary);
                                                            if (textView6 != null) {
                                                                i10 = R.id.error_tip_1;
                                                                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.error_tip_1);
                                                                if (tPTextViewDrawable != null) {
                                                                    i10 = R.id.error_tip_1_append;
                                                                    TextView textView7 = (TextView) d.a(view2, R.id.error_tip_1_append);
                                                                    if (textView7 != null) {
                                                                        i10 = R.id.error_tip_1_append_link;
                                                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.error_tip_1_append_link);
                                                                        if (tPUnderlineButton != null) {
                                                                            i10 = R.id.error_tip_2;
                                                                            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.error_tip_2);
                                                                            if (tPTextViewDrawable2 != null) {
                                                                                i10 = R.id.error_tip_2_append;
                                                                                TextView textView8 = (TextView) d.a(view2, R.id.error_tip_2_append);
                                                                                if (textView8 != null) {
                                                                                    i10 = R.id.error_tip_3;
                                                                                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, R.id.error_tip_3);
                                                                                    if (tPTextViewDrawable3 != null) {
                                                                                        i10 = R.id.error_tip_3_append;
                                                                                        TextView textView9 = (TextView) d.a(view2, R.id.error_tip_3_append);
                                                                                        if (textView9 != null) {
                                                                                            i10 = R.id.error_tip_4;
                                                                                            TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view2, R.id.error_tip_4);
                                                                                            if (tPTextViewDrawable4 != null) {
                                                                                                i10 = R.id.error_tip_4_append;
                                                                                                TextView textView10 = (TextView) d.a(view2, R.id.error_tip_4_append);
                                                                                                if (textView10 != null) {
                                                                                                    i10 = R.id.error_tip_5;
                                                                                                    TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view2, R.id.error_tip_5);
                                                                                                    if (tPTextViewDrawable5 != null) {
                                                                                                        i10 = R.id.error_tip_5_append;
                                                                                                        TextView textView11 = (TextView) d.a(view2, R.id.error_tip_5_append);
                                                                                                        if (textView11 != null) {
                                                                                                            i10 = R.id.error_tip_6;
                                                                                                            TPTextViewDrawable tPTextViewDrawable6 = (TPTextViewDrawable) d.a(view2, R.id.error_tip_6);
                                                                                                            if (tPTextViewDrawable6 != null) {
                                                                                                                i10 = R.id.error_tip_6_append;
                                                                                                                TextView textView12 = (TextView) d.a(view2, R.id.error_tip_6_append);
                                                                                                                if (textView12 != null) {
                                                                                                                    i10 = R.id.error_title;
                                                                                                                    TPTextView tPTextView = (TPTextView) d.a(view2, R.id.error_title);
                                                                                                                    if (tPTextView != null) {
                                                                                                                        i10 = R.id.primary_button;
                                                                                                                        Button button = (Button) d.a(view2, R.id.primary_button);
                                                                                                                        if (button != null) {
                                                                                                                            i10 = R.id.text_button;
                                                                                                                            TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view2, R.id.text_button);
                                                                                                                            if (tPUnderlineButton2 != null) {
                                                                                                                                i10 = R.id.toolbar;
                                                                                                                                View a10 = d.a(view2, R.id.toolbar);
                                                                                                                                if (a10 != null) {
                                                                                                                                    return new bb((ConstraintLayout) view2, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, textView, textView2, textView3, imageView, tPConstraintCardView, imageView2, textView4, textView5, textView6, tPTextViewDrawable, textView7, tPUnderlineButton, tPTextViewDrawable2, textView8, tPTextViewDrawable3, textView9, tPTextViewDrawable4, textView10, tPTextViewDrawable5, textView11, tPTextViewDrawable6, textView12, tPTextView, button, tPUnderlineButton2, g.a(a10));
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
    public static bb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_error_page, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80715a;
    }
}

package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull
    public final TextView A;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66711a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialToolbar f66712b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66713c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66714d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f66715e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f66716f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f66717g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f66718h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f66719i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f66720j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialCardView f66721k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f66722l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f66723m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f66724n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f66725o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f66726p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f66727q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f66728r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f66729s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f66730t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f66731u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f66732v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f66733w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f66734x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f66735y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f66736z;

    private r(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull MaterialCardView materialCardView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull MaterialCardView materialCardView2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13) {
        this.f66711a = constraintLayout;
        this.f66712b = materialToolbar;
        this.f66713c = textView;
        this.f66714d = textView2;
        this.f66715e = materialCardView;
        this.f66716f = tPConstraintCardView;
        this.f66717g = tPConstraintCardView2;
        this.f66718h = tPConstraintCardView3;
        this.f66719i = tPConstraintCardView4;
        this.f66720j = tPConstraintCardView5;
        this.f66721k = materialCardView2;
        this.f66722l = imageView;
        this.f66723m = imageView2;
        this.f66724n = imageView3;
        this.f66725o = imageView4;
        this.f66726p = imageView5;
        this.f66727q = textView3;
        this.f66728r = textView4;
        this.f66729s = textView5;
        this.f66730t = textView6;
        this.f66731u = textView7;
        this.f66732v = textView8;
        this.f66733w = textView9;
        this.f66734x = textView10;
        this.f66735y = textView11;
        this.f66736z = textView12;
        this.A = textView13;
    }

    @NonNull
    public static r a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.toolbar;
        MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view2, i10);
        if (materialToolbar != null) {
            i10 = c.i.tv_subtitle;
            TextView textView = (TextView) d.a(view2, i10);
            if (textView != null) {
                i10 = c.i.tv_title;
                TextView textView2 = (TextView) d.a(view2, i10);
                if (textView2 != null) {
                    i10 = c.i.vpn_button_purchase;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view2, i10);
                    if (materialCardView != null) {
                        i10 = c.i.vpn_card_anti_hacker;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.i.vpn_card_encryption;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                            if (tPConstraintCardView2 != null) {
                                i10 = c.i.vpn_card_geo_blocks;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                if (tPConstraintCardView3 != null) {
                                    i10 = c.i.vpn_card_hide_ip;
                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView4 != null) {
                                        i10 = c.i.vpn_card_mitm;
                                        TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, i10);
                                        if (tPConstraintCardView5 != null) {
                                            i10 = c.i.vpn_card_purchase;
                                            MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, i10);
                                            if (materialCardView2 != null) {
                                                i10 = c.i.vpn_iv_anti_hacker;
                                                ImageView imageView = (ImageView) d.a(view2, i10);
                                                if (imageView != null) {
                                                    i10 = c.i.vpn_iv_encryption;
                                                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                    if (imageView2 != null) {
                                                        i10 = c.i.vpn_iv_geo_blocks;
                                                        ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                        if (imageView3 != null) {
                                                            i10 = c.i.vpn_iv_hide_ip;
                                                            ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                            if (imageView4 != null) {
                                                                i10 = c.i.vpn_iv_mitm;
                                                                ImageView imageView5 = (ImageView) d.a(view2, i10);
                                                                if (imageView5 != null) {
                                                                    i10 = c.i.vpn_tv_content_anti_hacker1;
                                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                                    if (textView3 != null) {
                                                                        i10 = c.i.vpn_tv_content_anti_hacker2;
                                                                        TextView textView4 = (TextView) d.a(view2, i10);
                                                                        if (textView4 != null) {
                                                                            i10 = c.i.vpn_tv_content_encryption;
                                                                            TextView textView5 = (TextView) d.a(view2, i10);
                                                                            if (textView5 != null) {
                                                                                i10 = c.i.vpn_tv_content_geo_blocks;
                                                                                TextView textView6 = (TextView) d.a(view2, i10);
                                                                                if (textView6 != null) {
                                                                                    i10 = c.i.vpn_tv_content_hide_ip;
                                                                                    TextView textView7 = (TextView) d.a(view2, i10);
                                                                                    if (textView7 != null) {
                                                                                        i10 = c.i.vpn_tv_content_mitm;
                                                                                        TextView textView8 = (TextView) d.a(view2, i10);
                                                                                        if (textView8 != null) {
                                                                                            i10 = c.i.vpn_tv_title_anti_hacker;
                                                                                            TextView textView9 = (TextView) d.a(view2, i10);
                                                                                            if (textView9 != null) {
                                                                                                i10 = c.i.vpn_tv_title_encryption;
                                                                                                TextView textView10 = (TextView) d.a(view2, i10);
                                                                                                if (textView10 != null) {
                                                                                                    i10 = c.i.vpn_tv_title_geo_blocks;
                                                                                                    TextView textView11 = (TextView) d.a(view2, i10);
                                                                                                    if (textView11 != null) {
                                                                                                        i10 = c.i.vpn_tv_title_hide_ip;
                                                                                                        TextView textView12 = (TextView) d.a(view2, i10);
                                                                                                        if (textView12 != null) {
                                                                                                            i10 = c.i.vpn_tv_title_mitm;
                                                                                                            TextView textView13 = (TextView) d.a(view2, i10);
                                                                                                            if (textView13 != null) {
                                                                                                                return new r((ConstraintLayout) view2, materialToolbar, textView, textView2, materialCardView, tPConstraintCardView, tPConstraintCardView2, tPConstraintCardView3, tPConstraintCardView4, tPConstraintCardView5, materialCardView2, imageView, imageView2, imageView3, imageView4, imageView5, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13);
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
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_vpn, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66711a;
    }
}

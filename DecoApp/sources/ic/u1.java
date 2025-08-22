package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.widget.TPRatingBar;
import t1.c;
import t1.d;

public final class u1 implements c {
    @NonNull
    public final TPRatingBar A;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f66843a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f66844b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f66845c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66846d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f66847e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f66848f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageButton f66849g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f66850h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f66851i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f66852j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f66853k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ConstraintLayout f66854l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f66855m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66856n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66857o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f66858p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Layer f66859q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final RecyclerView f66860r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final NestedScrollView f66861s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f66862t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPConstraintCardView f66863u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f66864v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final ImageView f66865w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f66866x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final ImageView f66867y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f66868z;

    private u1(@NonNull NestedScrollView nestedScrollView, @NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button2, @NonNull ImageButton imageButton, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull Layer layer, @NonNull RecyclerView recyclerView, @NonNull NestedScrollView nestedScrollView2, @NonNull TextView textView7, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView8, @NonNull ImageView imageView3, @NonNull TextView textView9, @NonNull ImageView imageView4, @NonNull TextView textView10, @NonNull TPRatingBar tPRatingBar) {
        this.f66843a = nestedScrollView;
        this.f66844b = linearLayout;
        this.f66845c = button;
        this.f66846d = textView;
        this.f66847e = tPConstraintCardView;
        this.f66848f = button2;
        this.f66849g = imageButton;
        this.f66850h = textView2;
        this.f66851i = imageView;
        this.f66852j = textView3;
        this.f66853k = tPConstraintCardView2;
        this.f66854l = constraintLayout;
        this.f66855m = imageView2;
        this.f66856n = textView4;
        this.f66857o = textView5;
        this.f66858p = textView6;
        this.f66859q = layer;
        this.f66860r = recyclerView;
        this.f66861s = nestedScrollView2;
        this.f66862t = textView7;
        this.f66863u = tPConstraintCardView3;
        this.f66864v = textView8;
        this.f66865w = imageView3;
        this.f66866x = textView9;
        this.f66867y = imageView4;
        this.f66868z = textView10;
        this.A = tPRatingBar;
    }

    @NonNull
    public static u1 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.content;
        LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
        if (linearLayout != null) {
            i10 = c.i.diagnosis_btn;
            Button button = (Button) d.a(view2, i10);
            if (button != null) {
                i10 = c.i.down_speed_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.i.edu_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.i.edu_card1_btn;
                        Button button2 = (Button) d.a(view2, i10);
                        if (button2 != null) {
                            i10 = c.i.edu_card1_close;
                            ImageButton imageButton = (ImageButton) d.a(view2, i10);
                            if (imageButton != null) {
                                i10 = c.i.edu_card1_content_tv;
                                TextView textView2 = (TextView) d.a(view2, i10);
                                if (textView2 != null) {
                                    i10 = c.i.edu_card1_icon_img;
                                    ImageView imageView = (ImageView) d.a(view2, i10);
                                    if (imageView != null) {
                                        i10 = c.i.edu_card1_title_tv;
                                        TextView textView3 = (TextView) d.a(view2, i10);
                                        if (textView3 != null) {
                                            i10 = c.i.guide_card;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = c.i.guide_download_cl;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                                if (constraintLayout != null) {
                                                    i10 = c.i.guide_launcher_iv;
                                                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                    if (imageView2 != null) {
                                                        i10 = c.i.guide_tip;
                                                        TextView textView4 = (TextView) d.a(view2, i10);
                                                        if (textView4 != null) {
                                                            i10 = c.i.guide_title;
                                                            TextView textView5 = (TextView) d.a(view2, i10);
                                                            if (textView5 != null) {
                                                                i10 = c.i.last_diagnosis_tv;
                                                                TextView textView6 = (TextView) d.a(view2, i10);
                                                                if (textView6 != null) {
                                                                    i10 = c.i.ratingbar_ly;
                                                                    Layer layer = (Layer) d.a(view2, i10);
                                                                    if (layer != null) {
                                                                        i10 = c.i.recyclerView_toolkit;
                                                                        RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                                                                        if (recyclerView != null) {
                                                                            NestedScrollView nestedScrollView = (NestedScrollView) view2;
                                                                            i10 = c.i.up_speed_tv;
                                                                            TextView textView7 = (TextView) d.a(view2, i10);
                                                                            if (textView7 != null) {
                                                                                i10 = c.i.vpn_card;
                                                                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                                                if (tPConstraintCardView3 != null) {
                                                                                    i10 = c.i.vpn_content_tv;
                                                                                    TextView textView8 = (TextView) d.a(view2, i10);
                                                                                    if (textView8 != null) {
                                                                                        i10 = c.i.vpn_iv;
                                                                                        ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                                                        if (imageView3 != null) {
                                                                                            i10 = c.i.vpn_title_tv;
                                                                                            TextView textView9 = (TextView) d.a(view2, i10);
                                                                                            if (textView9 != null) {
                                                                                                i10 = c.i.wifi_icon_img;
                                                                                                ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                                                                if (imageView4 != null) {
                                                                                                    i10 = c.i.wifi_name_tv;
                                                                                                    TextView textView10 = (TextView) d.a(view2, i10);
                                                                                                    if (textView10 != null) {
                                                                                                        i10 = c.i.wifi_ratingbar;
                                                                                                        TPRatingBar tPRatingBar = (TPRatingBar) d.a(view2, i10);
                                                                                                        if (tPRatingBar != null) {
                                                                                                            return new u1(nestedScrollView, linearLayout, button, textView, tPConstraintCardView, button2, imageButton, textView2, imageView, textView3, tPConstraintCardView2, constraintLayout, imageView2, textView4, textView5, textView6, layer, recyclerView, nestedScrollView, textView7, tPConstraintCardView3, textView8, imageView3, textView9, imageView4, textView10, tPRatingBar);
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
    public static u1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_monitor_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f66843a;
    }
}

package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class d2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81182a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81183b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81184c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f81185d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81186e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f81187f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f81188g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Group f81189h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f81190i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81191j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f81192k;

    private d2(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Group group, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Group group2, @NonNull ImageView imageView, @NonNull TextView textView4, @NonNull g gVar) {
        this.f81182a = constraintLayout;
        this.f81183b = textView;
        this.f81184c = textView2;
        this.f81185d = group;
        this.f81186e = textView3;
        this.f81187f = tPConstraintCardView;
        this.f81188g = tPTwoLineItemView;
        this.f81189h = group2;
        this.f81190i = imageView;
        this.f81191j = textView4;
        this.f81192k = gVar;
    }

    @NonNull
    public static d2 a(@NonNull View view) {
        int i10 = R.id.dedicated_backhaul_5g_hint;
        TextView textView = (TextView) d.a(view, R.id.dedicated_backhaul_5g_hint);
        if (textView != null) {
            i10 = R.id.dedicated_backhaul_6g_describe;
            TextView textView2 = (TextView) d.a(view, R.id.dedicated_backhaul_6g_describe);
            if (textView2 != null) {
                i10 = R.id.dedicated_backhaul_6g_group;
                Group group = (Group) d.a(view, R.id.dedicated_backhaul_6g_group);
                if (group != null) {
                    i10 = R.id.dedicated_backhaul_6g_note;
                    TextView textView3 = (TextView) d.a(view, R.id.dedicated_backhaul_6g_note);
                    if (textView3 != null) {
                        i10 = R.id.dedicated_backhaul_enable_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.dedicated_backhaul_enable_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.dedicated_backhaul_enable_switch;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.dedicated_backhaul_enable_switch);
                            if (tPTwoLineItemView != null) {
                                i10 = R.id.dedicated_backhaul_group;
                                Group group2 = (Group) d.a(view, R.id.dedicated_backhaul_group);
                                if (group2 != null) {
                                    i10 = R.id.dedicated_backhaul_iv;
                                    ImageView imageView = (ImageView) d.a(view, R.id.dedicated_backhaul_iv);
                                    if (imageView != null) {
                                        i10 = R.id.dedicated_backhaul_tip_tv;
                                        TextView textView4 = (TextView) d.a(view, R.id.dedicated_backhaul_tip_tv);
                                        if (textView4 != null) {
                                            i10 = R.id.toolbar;
                                            View a10 = d.a(view, R.id.toolbar);
                                            if (a10 != null) {
                                                return new d2((ConstraintLayout) view, textView, textView2, group, textView3, tPConstraintCardView, tPTwoLineItemView, group2, imageView, textView4, g.a(a10));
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
    public static d2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_dedicated_backhaul, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81182a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82997a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82998b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f82999c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83000d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83001e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83002f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f83003g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f83004h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f83005i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f83006j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f83007k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f83008l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83009m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f83010n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Button f83011o;

    private jm(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull Group group, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull Button button2) {
        this.f82997a = nestedScrollView;
        this.f82998b = button;
        this.f82999c = group;
        this.f83000d = textView;
        this.f83001e = textView2;
        this.f83002f = tPConstraintCardView;
        this.f83003g = group2;
        this.f83004h = tPTwoLineItemView;
        this.f83005i = textView3;
        this.f83006j = textView4;
        this.f83007k = tPConstraintCardView2;
        this.f83008l = tPTwoLineItemView2;
        this.f83009m = textView5;
        this.f83010n = textView6;
        this.f83011o = button2;
    }

    @NonNull
    public static jm a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.auto_block_btn;
        Button button = (Button) d.a(view2, R.id.auto_block_btn);
        if (button != null) {
            i10 = R.id.auto_block_group;
            Group group = (Group) d.a(view2, R.id.auto_block_group);
            if (group != null) {
                i10 = R.id.auto_block_tip;
                TextView textView = (TextView) d.a(view2, R.id.auto_block_tip);
                if (textView != null) {
                    i10 = R.id.auto_block_title;
                    TextView textView2 = (TextView) d.a(view2, R.id.auto_block_title);
                    if (textView2 != null) {
                        i10 = R.id.block_schedule_cv;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.block_schedule_cv);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.block_schedule_group;
                            Group group2 = (Group) d.a(view2, R.id.block_schedule_group);
                            if (group2 != null) {
                                i10 = R.id.block_schedule_iv;
                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.block_schedule_iv);
                                if (tPTwoLineItemView != null) {
                                    i10 = R.id.block_schedule_tip;
                                    TextView textView3 = (TextView) d.a(view2, R.id.block_schedule_tip);
                                    if (textView3 != null) {
                                        i10 = R.id.block_schedule_title;
                                        TextView textView4 = (TextView) d.a(view2, R.id.block_schedule_title);
                                        if (textView4 != null) {
                                            i10 = R.id.block_when_connected_cv;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.block_when_connected_cv);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.block_when_connected_iv;
                                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.block_when_connected_iv);
                                                if (tPTwoLineItemView2 != null) {
                                                    i10 = R.id.home_mode_title;
                                                    TextView textView5 = (TextView) d.a(view2, R.id.home_mode_title);
                                                    if (textView5 != null) {
                                                        i10 = R.id.set_block_time_description;
                                                        TextView textView6 = (TextView) d.a(view2, R.id.set_block_time_description);
                                                        if (textView6 != null) {
                                                            i10 = R.id.set_schedule_btn;
                                                            Button button2 = (Button) d.a(view2, R.id.set_schedule_btn);
                                                            if (button2 != null) {
                                                                return new jm((NestedScrollView) view2, button, group, textView, textView2, tPConstraintCardView, group2, tPTwoLineItemView, textView3, textView4, tPConstraintCardView2, tPTwoLineItemView2, textView5, textView6, button2);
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
    public static jm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_block_time_set, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82997a;
    }
}

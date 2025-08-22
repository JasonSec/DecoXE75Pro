package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class f1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81764a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f81765b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f81766c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f81767d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81768e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f81769f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f81770g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Group f81771h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f81772i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81773j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f81774k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f81775l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f81776m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Group f81777n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ek f81778o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ek f81779p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f81780q;

    private f1(@NonNull LinearLayout linearLayout, @NonNull TPListSectionView tPListSectionView, @NonNull TPBlankView tPBlankView, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull Group group, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Group group2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Group group3, @NonNull ek ekVar, @NonNull ek ekVar2, @NonNull TextView textView3) {
        this.f81764a = linearLayout;
        this.f81765b = tPListSectionView;
        this.f81766c = tPBlankView;
        this.f81767d = button;
        this.f81768e = tPConstraintCardView;
        this.f81769f = tPConstraintCardView2;
        this.f81770g = recyclerView;
        this.f81771h = group;
        this.f81772i = imageView;
        this.f81773j = textView;
        this.f81774k = textView2;
        this.f81775l = group2;
        this.f81776m = tPSingleLineItemView;
        this.f81777n = group3;
        this.f81778o = ekVar;
        this.f81779p = ekVar2;
        this.f81780q = textView3;
    }

    @NonNull
    public static f1 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.add_client_title;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.add_client_title);
        if (tPListSectionView != null) {
            i10 = R.id.client_empty_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.client_empty_view);
            if (tPBlankView != null) {
                i10 = R.id.client_isolation_btn;
                Button button = (Button) d.a(view2, R.id.client_isolation_btn);
                if (button != null) {
                    i10 = R.id.client_isolation_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.client_isolation_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.client_item_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.client_item_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.client_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.client_rv);
                            if (recyclerView != null) {
                                i10 = R.id.disable_group;
                                Group group = (Group) d.a(view2, R.id.disable_group);
                                if (group != null) {
                                    i10 = R.id.disable_iv;
                                    ImageView imageView = (ImageView) d.a(view2, R.id.disable_iv);
                                    if (imageView != null) {
                                        i10 = R.id.disable_note;
                                        TextView textView = (TextView) d.a(view2, R.id.disable_note);
                                        if (textView != null) {
                                            i10 = R.id.disable_title;
                                            TextView textView2 = (TextView) d.a(view2, R.id.disable_title);
                                            if (textView2 != null) {
                                                i10 = R.id.enable_group;
                                                Group group2 = (Group) d.a(view2, R.id.enable_group);
                                                if (group2 != null) {
                                                    i10 = R.id.enable_sw;
                                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.enable_sw);
                                                    if (tPSingleLineItemView != null) {
                                                        i10 = R.id.enable_sw_group;
                                                        Group group3 = (Group) d.a(view2, R.id.enable_sw_group);
                                                        if (group3 != null) {
                                                            i10 = R.id.manager_note_layout;
                                                            View a10 = d.a(view2, R.id.manager_note_layout);
                                                            if (a10 != null) {
                                                                ek a11 = ek.a(a10);
                                                                i10 = R.id.manager_tip_layout;
                                                                View a12 = d.a(view2, R.id.manager_tip_layout);
                                                                if (a12 != null) {
                                                                    ek a13 = ek.a(a12);
                                                                    i10 = R.id.note_tv;
                                                                    TextView textView3 = (TextView) d.a(view2, R.id.note_tv);
                                                                    if (textView3 != null) {
                                                                        return new f1((LinearLayout) view2, tPListSectionView, tPBlankView, button, tPConstraintCardView, tPConstraintCardView2, recyclerView, group, imageView, textView, textView2, group2, tPSingleLineItemView, group3, a11, a13, textView3);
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
    public static f1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_isolation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81764a;
    }
}

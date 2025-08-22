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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class e3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81521a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81522b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f81523c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f81524d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f81525e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f81526f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f81527g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f81528h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPBlankView f81529i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f81530j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ek f81531k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextViewDrawable f81532l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextViewDrawable f81533m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextViewDrawable f81534n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextViewDrawable f81535o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextViewDrawable f81536p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f81537q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final g f81538r;

    private e3(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Group group, @NonNull Group group2, @NonNull Group group3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPBlankView tPBlankView, @NonNull ImageView imageView, @NonNull ek ekVar, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextViewDrawable tPTextViewDrawable5, @NonNull TextView textView2, @NonNull g gVar) {
        this.f81521a = constraintLayout;
        this.f81522b = textView;
        this.f81523c = group;
        this.f81524d = group2;
        this.f81525e = group3;
        this.f81526f = tPSingleLineItemView;
        this.f81527g = recyclerView;
        this.f81528h = tPConstraintCardView;
        this.f81529i = tPBlankView;
        this.f81530j = imageView;
        this.f81531k = ekVar;
        this.f81532l = tPTextViewDrawable;
        this.f81533m = tPTextViewDrawable2;
        this.f81534n = tPTextViewDrawable3;
        this.f81535o = tPTextViewDrawable4;
        this.f81536p = tPTextViewDrawable5;
        this.f81537q = textView2;
        this.f81538r = gVar;
    }

    @NonNull
    public static e3 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.common_note_tv;
        TextView textView = (TextView) d.a(view2, R.id.common_note_tv);
        if (textView != null) {
            i10 = R.id.disable_group;
            Group group = (Group) d.a(view2, R.id.disable_group);
            if (group != null) {
                i10 = R.id.disable_note_group;
                Group group2 = (Group) d.a(view2, R.id.disable_note_group);
                if (group2 != null) {
                    i10 = R.id.disable_wan_note_group;
                    Group group3 = (Group) d.a(view2, R.id.disable_wan_note_group);
                    if (group3 != null) {
                        i10 = R.id.enable_sw;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.enable_sw);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.feature_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.feature_rv);
                            if (recyclerView != null) {
                                i10 = R.id.hybrid_backup_card;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.hybrid_backup_card);
                                if (tPConstraintCardView != null) {
                                    i10 = R.id.hybrid_empty_view;
                                    TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.hybrid_empty_view);
                                    if (tPBlankView != null) {
                                        i10 = R.id.hybrid_mesh_iv;
                                        ImageView imageView = (ImageView) d.a(view2, R.id.hybrid_mesh_iv);
                                        if (imageView != null) {
                                            i10 = R.id.manager_tip_layout;
                                            View a10 = d.a(view2, R.id.manager_tip_layout);
                                            if (a10 != null) {
                                                ek a11 = ek.a(a10);
                                                i10 = R.id.note1_tv;
                                                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.note1_tv);
                                                if (tPTextViewDrawable != null) {
                                                    i10 = R.id.note1_wan_tv;
                                                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.note1_wan_tv);
                                                    if (tPTextViewDrawable2 != null) {
                                                        i10 = R.id.note2_tv;
                                                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, R.id.note2_tv);
                                                        if (tPTextViewDrawable3 != null) {
                                                            i10 = R.id.note2_wan_tv;
                                                            TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view2, R.id.note2_wan_tv);
                                                            if (tPTextViewDrawable4 != null) {
                                                                i10 = R.id.note3_wan_tv;
                                                                TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view2, R.id.note3_wan_tv);
                                                                if (tPTextViewDrawable5 != null) {
                                                                    i10 = R.id.tips_tv;
                                                                    TextView textView2 = (TextView) d.a(view2, R.id.tips_tv);
                                                                    if (textView2 != null) {
                                                                        i10 = R.id.toolbar;
                                                                        View a12 = d.a(view2, R.id.toolbar);
                                                                        if (a12 != null) {
                                                                            return new e3((ConstraintLayout) view2, textView, group, group2, group3, tPSingleLineItemView, recyclerView, tPConstraintCardView, tPBlankView, imageView, a11, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, tPTextViewDrawable5, textView2, g.a(a12));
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
    public static e3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_hybrid_mesh, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81521a;
    }
}

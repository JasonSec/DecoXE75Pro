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
import androidx.core.widget.NestedScrollView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82809a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f82810b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f82811c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f82812d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f82813e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f82814f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f82815g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f82816h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f82817i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f82818j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f82819k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82820l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f82821m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final NestedScrollView f82822n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final g f82823o;

    private j3(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout3, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull ImageView imageView2, @NonNull ConstraintLayout constraintLayout4, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull ImageView imageView3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull NestedScrollView nestedScrollView, @NonNull g gVar) {
        this.f82809a = constraintLayout;
        this.f82810b = constraintLayout2;
        this.f82811c = tPTwoLineItemView;
        this.f82812d = imageView;
        this.f82813e = constraintLayout3;
        this.f82814f = tPTwoLineItemView2;
        this.f82815g = imageView2;
        this.f82816h = constraintLayout4;
        this.f82817i = tPTwoLineItemView3;
        this.f82818j = imageView3;
        this.f82819k = textView;
        this.f82820l = textView2;
        this.f82821m = textView3;
        this.f82822n = nestedScrollView;
        this.f82823o = gVar;
    }

    @NonNull
    public static j3 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.cpe_backup_card;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.cpe_backup_card);
        if (constraintLayout != null) {
            i10 = R.id.cpe_backup_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.cpe_backup_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.cpe_backup_iv;
                ImageView imageView = (ImageView) d.a(view2, R.id.cpe_backup_iv);
                if (imageView != null) {
                    i10 = R.id.hotspot_backup_card;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.hotspot_backup_card);
                    if (constraintLayout2 != null) {
                        i10 = R.id.hotspot_backup_item;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.hotspot_backup_item);
                        if (tPTwoLineItemView2 != null) {
                            i10 = R.id.hotspot_backup_iv;
                            ImageView imageView2 = (ImageView) d.a(view2, R.id.hotspot_backup_iv);
                            if (imageView2 != null) {
                                i10 = R.id.hybrid_backup_card;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, R.id.hybrid_backup_card);
                                if (constraintLayout3 != null) {
                                    i10 = R.id.hybrid_backup_item;
                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.hybrid_backup_item);
                                    if (tPTwoLineItemView3 != null) {
                                        i10 = R.id.hybrid_backup_iv;
                                        ImageView imageView3 = (ImageView) d.a(view2, R.id.hybrid_backup_iv);
                                        if (imageView3 != null) {
                                            i10 = R.id.internet_backup_tip1;
                                            TextView textView = (TextView) d.a(view2, R.id.internet_backup_tip1);
                                            if (textView != null) {
                                                i10 = R.id.internet_backup_tip2;
                                                TextView textView2 = (TextView) d.a(view2, R.id.internet_backup_tip2);
                                                if (textView2 != null) {
                                                    i10 = R.id.introduce_title;
                                                    TextView textView3 = (TextView) d.a(view2, R.id.introduce_title);
                                                    if (textView3 != null) {
                                                        i10 = R.id.multi_backup_group;
                                                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.multi_backup_group);
                                                        if (nestedScrollView != null) {
                                                            i10 = R.id.toolbar;
                                                            View a10 = d.a(view2, R.id.toolbar);
                                                            if (a10 != null) {
                                                                return new j3((ConstraintLayout) view2, constraintLayout, tPTwoLineItemView, imageView, constraintLayout2, tPTwoLineItemView2, imageView2, constraintLayout3, tPTwoLineItemView3, imageView3, textView, textView2, textView3, nestedScrollView, g.a(a10));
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
    public static j3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_internet_backup_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82809a;
    }
}

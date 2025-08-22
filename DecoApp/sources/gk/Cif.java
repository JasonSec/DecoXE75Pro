package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

/* renamed from: gk.if  reason: invalid class name */
public final class Cif implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82684a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f82685b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82686c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f82687d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f82688e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f82689f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f82690g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f82691h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f82692i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f82693j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f82694k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82695l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextViewDrawable f82696m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82697n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f82698o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f82699p;

    private Cif(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull TextView textView, @NonNull MaterialDivider materialDivider, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f82684a = constraintLayout;
        this.f82685b = barrier;
        this.f82686c = textView;
        this.f82687d = materialDivider;
        this.f82688e = tPConstraintCardView;
        this.f82689f = tPConstraintCardView2;
        this.f82690g = tPConstraintCardView3;
        this.f82691h = tPConstraintCardView4;
        this.f82692i = textView2;
        this.f82693j = textView3;
        this.f82694k = textView4;
        this.f82695l = textView5;
        this.f82696m = tPTextViewDrawable;
        this.f82697n = textView6;
        this.f82698o = textView7;
        this.f82699p = textView8;
    }

    @NonNull
    public static Cif a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.port_info_barrier;
        Barrier barrier = (Barrier) d.a(view2, R.id.port_info_barrier);
        if (barrier != null) {
            i10 = R.id.port_info_bit_error_rate;
            TextView textView = (TextView) d.a(view2, R.id.port_info_bit_error_rate);
            if (textView != null) {
                i10 = R.id.port_info_divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.port_info_divider);
                if (materialDivider != null) {
                    i10 = R.id.port_info_error_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.port_info_error_cv);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.port_info_error_cv_iptv;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.port_info_error_cv_iptv);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.port_info_error_cv_voip;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.port_info_error_cv_voip);
                            if (tPConstraintCardView3 != null) {
                                i10 = R.id.port_info_error_cv_wan;
                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.port_info_error_cv_wan);
                                if (tPConstraintCardView4 != null) {
                                    i10 = R.id.port_info_error_tv;
                                    TextView textView2 = (TextView) d.a(view2, R.id.port_info_error_tv);
                                    if (textView2 != null) {
                                        i10 = R.id.port_info_error_tv_iptv;
                                        TextView textView3 = (TextView) d.a(view2, R.id.port_info_error_tv_iptv);
                                        if (textView3 != null) {
                                            i10 = R.id.port_info_error_tv_voip;
                                            TextView textView4 = (TextView) d.a(view2, R.id.port_info_error_tv_voip);
                                            if (textView4 != null) {
                                                i10 = R.id.port_info_error_tv_wan;
                                                TextView textView5 = (TextView) d.a(view2, R.id.port_info_error_tv_wan);
                                                if (textView5 != null) {
                                                    i10 = R.id.port_info_title;
                                                    TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.port_info_title);
                                                    if (tPTextViewDrawable != null) {
                                                        i10 = R.id.port_info_type;
                                                        TextView textView6 = (TextView) d.a(view2, R.id.port_info_type);
                                                        if (textView6 != null) {
                                                            i10 = R.id.port_info_type_iptv;
                                                            TextView textView7 = (TextView) d.a(view2, R.id.port_info_type_iptv);
                                                            if (textView7 != null) {
                                                                i10 = R.id.port_info_type_voip;
                                                                TextView textView8 = (TextView) d.a(view2, R.id.port_info_type_voip);
                                                                if (textView8 != null) {
                                                                    return new Cif((ConstraintLayout) view2, barrier, textView, materialDivider, tPConstraintCardView, tPConstraintCardView2, tPConstraintCardView3, tPConstraintCardView4, textView2, textView3, textView4, textView5, tPTextViewDrawable, textView6, textView7, textView8);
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
    public static Cif c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static Cif d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_device_port_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82684a;
    }
}

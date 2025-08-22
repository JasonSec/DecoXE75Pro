package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86255a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86256b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f86257c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86258d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f86259e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f86260f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f86261g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f86262h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f86263i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86264j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f86265k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f86266l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f86267m;

    private wp(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPSingleLineItemView tPSingleLineItemView5, @NonNull TextView textView2) {
        this.f86255a = nestedScrollView;
        this.f86256b = tPConstraintCardView;
        this.f86257c = tPSingleLineItemView;
        this.f86258d = tPConstraintCardView2;
        this.f86259e = tPSingleLineItemView2;
        this.f86260f = tPConstraintCardView3;
        this.f86261g = tPSingleLineItemView3;
        this.f86262h = tPConstraintCardView4;
        this.f86263i = tPSingleLineItemView4;
        this.f86264j = textView;
        this.f86265k = tPConstraintCardView5;
        this.f86266l = tPSingleLineItemView5;
        this.f86267m = textView2;
    }

    @NonNull
    public static wp a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.client;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.client);
        if (tPConstraintCardView != null) {
            i10 = R.id.client_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.client_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.homecare;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.homecare);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.homecare_item;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.homecare_item);
                    if (tPSingleLineItemView2 != null) {
                        i10 = R.id.iot;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.iot);
                        if (tPConstraintCardView3 != null) {
                            i10 = R.id.iot_item;
                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.iot_item);
                            if (tPSingleLineItemView3 != null) {
                                i10 = R.id.network;
                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.network);
                                if (tPConstraintCardView4 != null) {
                                    i10 = R.id.network_item;
                                    TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.network_item);
                                    if (tPSingleLineItemView4 != null) {
                                        i10 = R.id.note;
                                        TextView textView = (TextView) d.a(view2, R.id.note);
                                        if (textView != null) {
                                            i10 = R.id.parental_controls;
                                            TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.parental_controls);
                                            if (tPConstraintCardView5 != null) {
                                                i10 = R.id.parental_controls_item;
                                                TPSingleLineItemView tPSingleLineItemView5 = (TPSingleLineItemView) d.a(view2, R.id.parental_controls_item);
                                                if (tPSingleLineItemView5 != null) {
                                                    i10 = R.id.title;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.title);
                                                    if (textView2 != null) {
                                                        return new wp((NestedScrollView) view2, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, tPSingleLineItemView2, tPConstraintCardView3, tPSingleLineItemView3, tPConstraintCardView4, tPSingleLineItemView4, textView, tPConstraintCardView5, tPSingleLineItemView5, textView2);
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
    public static wp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_managers_privilege_helper, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86255a;
    }
}

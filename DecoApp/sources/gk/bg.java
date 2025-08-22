package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import m8.h;
import t1.c;
import t1.d;

public final class bg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f80770a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80771b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final h f80772c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final h f80773d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final h f80774e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final h f80775f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final h f80776g;

    private bg(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull h hVar, @NonNull h hVar2, @NonNull h hVar3, @NonNull h hVar4, @NonNull h hVar5) {
        this.f80770a = tPConstraintCardView;
        this.f80771b = textView;
        this.f80772c = hVar;
        this.f80773d = hVar2;
        this.f80774e = hVar3;
        this.f80775f = hVar4;
        this.f80776g = hVar5;
    }

    @NonNull
    public static bg a(@NonNull View view) {
        int i10 = R.id.client_history_title;
        TextView textView = (TextView) d.a(view, R.id.client_history_title);
        if (textView != null) {
            i10 = R.id.item_1;
            View a10 = d.a(view, R.id.item_1);
            if (a10 != null) {
                h a11 = h.a(a10);
                i10 = R.id.item_2;
                View a12 = d.a(view, R.id.item_2);
                if (a12 != null) {
                    h a13 = h.a(a12);
                    i10 = R.id.item_3;
                    View a14 = d.a(view, R.id.item_3);
                    if (a14 != null) {
                        h a15 = h.a(a14);
                        i10 = R.id.item_4;
                        View a16 = d.a(view, R.id.item_4);
                        if (a16 != null) {
                            h a17 = h.a(a16);
                            i10 = R.id.item_5;
                            View a18 = d.a(view, R.id.item_5);
                            if (a18 != null) {
                                return new bg((TPConstraintCardView) view, textView, a11, a13, a15, a17, h.a(a18));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_monthly_report_client_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f80770a;
    }
}

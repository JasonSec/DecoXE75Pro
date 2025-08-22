package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import b7.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import g8.j0;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public abstract class a extends RecyclerView.Adapter<C0329a> {

    /* renamed from: f  reason: collision with root package name */
    protected static final int f35694f = 60;

    /* renamed from: g  reason: collision with root package name */
    protected static final int f35695g = 15;

    /* renamed from: h  reason: collision with root package name */
    protected static final int f35696h = 16;

    /* renamed from: i  reason: collision with root package name */
    protected static final int f35697i = 8;

    /* renamed from: j  reason: collision with root package name */
    protected static final int f35698j = 2;

    /* renamed from: k  reason: collision with root package name */
    protected static final String f35699k = "0 m";

    /* renamed from: l  reason: collision with root package name */
    protected static final String f35700l = "15 m";

    /* renamed from: m  reason: collision with root package name */
    protected static final String f35701m = "30 m";

    /* renamed from: n  reason: collision with root package name */
    protected static final String f35702n = "45 m";

    /* renamed from: a  reason: collision with root package name */
    protected final List<Integer> f35703a = Arrays.asList(new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 10, 12, 14, 16});

    /* renamed from: b  reason: collision with root package name */
    protected final List<String> f35704b = Arrays.asList(new String[]{f35699k, f35700l, f35701m, f35702n});

    /* renamed from: c  reason: collision with root package name */
    protected final List<String> f35705c = Arrays.asList(new String[]{f35700l, f35701m, f35702n});

    /* renamed from: d  reason: collision with root package name */
    protected int f35706d;

    /* renamed from: e  reason: collision with root package name */
    protected View.OnClickListener f35707e;

    /* renamed from: com.tplink.apps.feature.parentalcontrols.athome.adapter.a$a  reason: collision with other inner class name */
    protected static class C0329a extends RecyclerView.a0 {
        protected final j0 I;

        public C0329a(@NotNull @NonNull View view) {
            super(view);
            this.I = j0.a(view);
        }
    }

    /* access modifiers changed from: protected */
    public String e(Context context, int i10) {
        return i10 > 0 ? b.b0(context, i10) : context.getString(c.h.parent_control_time_limit_no_limit);
    }

    /* access modifiers changed from: protected */
    public int f(int i10) {
        return this.f35703a.indexOf(Integer.valueOf(i10 / 60));
    }

    /* access modifiers changed from: protected */
    public int g(int i10) {
        return i10 / 60 == 0 ? (i10 / 15) - 1 : (i10 % 60) / 15;
    }

    /* access modifiers changed from: protected */
    public int h(int i10) {
        switch (i10) {
            case 33:
                return c.k.parent_control_time_control_workday;
            case 34:
                return c.h.family_care_time_mode_weekends;
            case 35:
                return c.k.parent_control_time_control_monday;
            case 36:
                return c.k.parent_control_time_control_tuesday;
            case 37:
                return c.k.parent_control_time_control_wednesday;
            case 38:
                return c.k.parent_control_time_control_thursday;
            case 39:
                return c.k.parent_control_time_control_friday;
            case 40:
                return c.k.parent_control_time_control_saturday;
            case 41:
                return c.k.parent_control_time_control_sunday;
            default:
                return c.h.parent_control_time_limit_daily_item_title;
        }
    }

    /* access modifiers changed from: protected */
    public boolean i(int i10) {
        if (i10 <= 0) {
            return false;
        }
        int i11 = i10 / 60;
        return (i11 != 16 || i10 % 60 == 0) && i11 <= 16;
    }

    @NotNull
    @NonNull
    /* renamed from: j */
    public C0329a onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return new C0329a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_time, viewGroup, false));
    }

    /* access modifiers changed from: protected */
    public void k(TPTwoLineItemView tPTwoLineItemView, boolean z10) {
        tPTwoLineItemView.setEnabled(z10);
        tPTwoLineItemView.getTitle().setEnabled(z10);
    }

    public void l(View.OnClickListener onClickListener) {
        this.f35707e = onClickListener;
    }
}

package com.tplink.apps.feature.parentalcontrols.athome.view.client;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.BaseFullScreenMaskDialog;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import pb.b;
import t1.c;

public abstract class ClientRandomMacDialog<T, AD extends RecyclerView.Adapter<?>, VB extends c> extends BaseFullScreenMaskDialog<VB> {

    /* renamed from: g  reason: collision with root package name */
    public static final String f36511g = "trigger_bean";

    /* renamed from: c  reason: collision with root package name */
    protected a<T, AD> f36512c;

    /* renamed from: d  reason: collision with root package name */
    protected T f36513d;

    /* renamed from: e  reason: collision with root package name */
    protected AD f36514e;

    /* renamed from: f  reason: collision with root package name */
    protected List<T> f36515f = new ArrayList();

    public interface a<T, AD> {
        void a(T t10);

        int b();

        RecyclerView c();

        List<T> d(T t10);

        List<String> e() {
            return new ArrayList();
        }

        AD f();
    }

    private int A0() {
        int C0;
        RecyclerView c10 = this.f36512c.c();
        if (c10 == null || (C0 = C0(y0(), this.f36513d)) == -1) {
            return 0;
        }
        RecyclerView.a0 findViewHolderForAdapterPosition = c10.findViewHolderForAdapterPosition(C0 + this.f36512c.b());
        int[] iArr = new int[2];
        if (findViewHolderForAdapterPosition != null) {
            findViewHolderForAdapterPosition.f13134a.getLocationOnScreen(iArr);
        }
        return iArr[1];
    }

    private int C0(List<T> list, T t10) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (Objects.equals(B0(list.get(i10)), B0(t10))) {
                return i10;
            }
        }
        return -1;
    }

    private void G0() {
        int C0 = C0(this.f36515f, this.f36513d);
        int i10 = 0;
        for (int i11 = 0; i11 < C0; i11++) {
            int z02 = z0(this.f36515f.get(i11));
            if (z02 > 0) {
                i10 += z02;
            }
        }
        int t02 = (i10 + t0()) - A0();
        RecyclerView c10 = this.f36512c.c();
        if (c10 != null) {
            c10.scrollBy(0, t02 * -1);
        }
    }

    private int t0() {
        RecyclerView c10 = this.f36512c.c();
        if (c10 == null) {
            return 0;
        }
        int[] iArr = new int[2];
        c10.getLocationOnScreen(iArr);
        return iArr[1];
    }

    private int v0(int i10) {
        int g10 = com.tplink.libtputility.platform.a.g(requireContext()) - (getResources().getDimensionPixelSize(b.f.tpds_card_view_margin_horizontal) * 2);
        return ((com.tplink.libtputility.platform.a.f(requireContext()) - com.tplink.libtputility.platform.a.b(requireContext(), 16.0f)) - i10) - u0(View.MeasureSpec.makeMeasureSpec(g10, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    private List<T> x0(List<T> list, int i10) {
        ArrayList arrayList = new ArrayList();
        int C0 = C0(list, this.f36513d);
        if (C0 == -1) {
            return new ArrayList();
        }
        for (int i11 = C0; i11 < list.size(); i11++) {
            T t10 = list.get(i11);
            int z02 = z0(t10);
            if (z02 > 0) {
                int i12 = i10 - z02;
                if (i12 <= 0) {
                    break;
                }
                arrayList.add(t10);
                i10 = i12;
            }
        }
        if (i10 > 0) {
            for (int i13 = C0 - 1; i13 >= 0; i13--) {
                T t11 = list.get(i13);
                int z03 = z0(t11);
                if (z03 > 0) {
                    i10 -= z03;
                    if (i10 <= 0) {
                        break;
                    }
                    arrayList.add(0, t11);
                }
            }
        }
        return arrayList;
    }

    private int z0(T t10) {
        RecyclerView c10 = this.f36512c.c();
        RecyclerView.Adapter adapter = (RecyclerView.Adapter) this.f36512c.f();
        List y02 = y0();
        if (c10 == null || adapter == null || y02 == null || y02.isEmpty()) {
            return -1;
        }
        int b10 = this.f36512c.b();
        int C0 = C0(y02, t10);
        RecyclerView.a0 findViewHolderForAdapterPosition = c10.findViewHolderForAdapterPosition(b10 + C0);
        if (findViewHolderForAdapterPosition != null) {
            return findViewHolderForAdapterPosition.f13134a.getHeight();
        }
        RecyclerView.a0 createViewHolder = adapter.createViewHolder(c10, adapter.getItemViewType(C0));
        createViewHolder.f13134a.measure(0, 0);
        return createViewHolder.f13134a.getMeasuredHeight();
    }

    /* access modifiers changed from: protected */
    public abstract String B0(T t10);

    /* access modifiers changed from: protected */
    public void D0(RecyclerView recyclerView) {
        int t02 = t0();
        H0(t02 - com.tplink.libtputility.platform.a.j(requireContext()));
        List<T> x02 = x0(this.f36512c.d(this.f36513d), v0(t02));
        this.f36515f = x02;
        AD w02 = w0(x02);
        this.f36514e = w02;
        recyclerView.setAdapter(w02);
        G0();
    }

    /* access modifiers changed from: protected */
    public void E0(a<T, AD> aVar) {
        this.f36512c = aVar;
    }

    /* access modifiers changed from: protected */
    public void F0(T t10) {
        this.f36513d = t10;
    }

    /* access modifiers changed from: protected */
    public abstract void H0(int i10);

    /* access modifiers changed from: protected */
    public abstract int u0(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract AD w0(List<T> list);

    /* access modifiers changed from: protected */
    public abstract List<T> y0();
}

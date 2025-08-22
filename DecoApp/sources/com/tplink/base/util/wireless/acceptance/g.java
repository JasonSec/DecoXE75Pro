package com.tplink.base.util.wireless.acceptance;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.base.util.WifiUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class g extends b {

    /* renamed from: g  reason: collision with root package name */
    private static final String f45596g = "g";

    /* renamed from: a  reason: collision with root package name */
    private int f45597a;

    /* renamed from: b  reason: collision with root package name */
    private int f45598b;

    /* renamed from: c  reason: collision with root package name */
    private List<Integer> f45599c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private a f45600d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f45601e = false;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<Context> f45602f;

    public interface a {
        void a(List<Integer> list);

        void onStart();
    }

    public g(Context context, int i10, int i11, @NonNull a aVar) {
        this.f45602f = new WeakReference<>(context);
        this.f45597a = i10;
        this.f45598b = i11;
        this.f45600d = aVar;
    }

    public void a() {
        this.f45601e = true;
    }

    public void b() {
        a aVar;
        a aVar2 = this.f45600d;
        if (aVar2 != null) {
            aVar2.onStart();
        }
        this.f45599c.clear();
        int i10 = 0;
        while (i10 < this.f45597a) {
            if (this.f45601e) {
                aVar = this.f45600d;
                if (aVar == null) {
                    return;
                }
            } else {
                this.f45599c.add(Integer.valueOf(WifiUtil.C(this.f45602f.get())));
                if (i10 == this.f45597a - 1) {
                    aVar = this.f45600d;
                    if (aVar == null) {
                        return;
                    }
                } else {
                    try {
                        Thread.sleep((long) this.f45598b);
                    } catch (Exception e10) {
                        td.a.l(f45596g, e10.getMessage());
                    }
                    i10++;
                }
            }
            aVar.a(this.f45599c);
            return;
        }
    }
}

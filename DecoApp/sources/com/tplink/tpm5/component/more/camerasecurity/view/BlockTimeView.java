package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.tplink.apps.extensions.talkback.c;
import com.tplink.apps.extensions.talkback.e;
import com.tplink.apps.extensions.talkback.f;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import e.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class BlockTimeView extends View {

    /* renamed from: r  reason: collision with root package name */
    private static final int f61525r = Color.parseColor("#FFD8DBDF");

    /* renamed from: s  reason: collision with root package name */
    private static final int f61526s = Color.parseColor("#FFFFA34B");

    /* renamed from: a  reason: collision with root package name */
    private List<Integer> f61527a;

    /* renamed from: b  reason: collision with root package name */
    private List<Integer> f61528b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f61529c;

    /* renamed from: d  reason: collision with root package name */
    private int f61530d;

    /* renamed from: e  reason: collision with root package name */
    private final Paint f61531e;

    /* renamed from: f  reason: collision with root package name */
    private final Paint f61532f;

    /* renamed from: g  reason: collision with root package name */
    private final Paint f61533g;

    /* renamed from: h  reason: collision with root package name */
    private final RectF f61534h;

    /* renamed from: i  reason: collision with root package name */
    private final Rect f61535i;

    /* renamed from: j  reason: collision with root package name */
    private int f61536j;

    /* renamed from: k  reason: collision with root package name */
    private int f61537k;

    /* renamed from: l  reason: collision with root package name */
    private Context f61538l;

    /* renamed from: m  reason: collision with root package name */
    private String f61539m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f61540n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f61541o;

    /* renamed from: p  reason: collision with root package name */
    protected c f61542p;

    /* renamed from: q  reason: collision with root package name */
    private final List<f> f61543q;

    public BlockTimeView(Context context) {
        this(context, (AttributeSet) null);
    }

    public BlockTimeView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BlockTimeView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f61529c = new ArrayList();
        this.f61531e = new Paint();
        this.f61532f = new Paint();
        this.f61533g = new Paint();
        this.f61534h = new RectF();
        this.f61535i = new Rect();
        this.f61539m = "12 AM";
        this.f61540n = a.b(getContext(), R.drawable.svg_cursor);
        this.f61541o = false;
        this.f61542p = null;
        this.f61543q = new ArrayList();
        this.f61527a = new ArrayList();
        this.f61528b = new ArrayList();
        this.f61538l = context;
        this.f61536j = com.tplink.libtputility.platform.a.b(context, 280.0f);
        this.f61537k = com.tplink.libtputility.platform.a.b(context, 60.0f);
        g();
    }

    private void a(float f10, List<f> list, int i10, int i11) {
        List<f> list2 = list;
        int i12 = i11;
        int i13 = 0;
        while (i13 < this.f61527a.size() - 1) {
            int e10 = e((this.f61530d * 60) + (this.f61527a.get(i13).intValue() / 60));
            int e11 = e((this.f61530d * 60) + (this.f61528b.get(i13).intValue() / 60));
            int i14 = i13 + 1;
            int e12 = e((this.f61530d * 60) + (this.f61527a.get(i14).intValue() / 60));
            int i15 = i10 + i12;
            Rect rect = new Rect((int) ((((float) this.f61527a.get(i13).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i12, (int) ((((float) this.f61528b.get(i13).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i15);
            Rect rect2 = new Rect((int) ((((float) this.f61528b.get(i13).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i12, (int) ((((float) this.f61527a.get(i14).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i15);
            String u10 = jk.a.u(this.f61538l, e10);
            String u11 = jk.a.u(this.f61538l, e11);
            String u12 = jk.a.u(this.f61538l, e11);
            String u13 = jk.a.u(this.f61538l, e12);
            list2.add(new f(list.size(), rect, g.s(this.f61538l.getString(R.string.camera_security_time_to_time, new Object[]{u10, u11}), this.f61538l.getString(R.string.family_care_owner_blocked))));
            list2.add(new f(list.size(), rect2, g.s(this.f61538l.getString(R.string.camera_security_time_to_time, new Object[]{u12, u13}), this.f61538l.getString(R.string.unblock))));
            i13 = i14;
        }
        List<Integer> list3 = this.f61528b;
        if (list3.get(list3.size() - 1).intValue() / 60 != this.f61530d * 60) {
            int size = this.f61528b.size() - 1;
            int e13 = e((this.f61530d * 60) + (this.f61527a.get(size).intValue() / 60));
            int e14 = e((this.f61530d * 60) + (this.f61528b.get(size).intValue() / 60));
            int i16 = i10 + i12;
            Rect rect3 = new Rect((int) ((((float) this.f61527a.get(size).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i12, (int) ((((float) this.f61528b.get(size).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i16);
            Rect rect4 = new Rect((int) ((((float) this.f61528b.get(size).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i12, this.f61536j - com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f), i16);
            String u14 = jk.a.u(this.f61538l, e13);
            String u15 = jk.a.u(this.f61538l, e14);
            String u16 = jk.a.u(this.f61538l, e14);
            String u17 = jk.a.u(this.f61538l, this.f61530d * 60);
            list2.add(new f(list.size(), rect3, g.s(this.f61538l.getString(R.string.camera_security_time_to_time, new Object[]{u14, u15}), this.f61538l.getString(R.string.family_care_owner_blocked))));
            list2.add(new f(list.size(), rect4, g.s(this.f61538l.getString(R.string.camera_security_time_to_time, new Object[]{u16, u17}), this.f61538l.getString(R.string.unblock))));
            return;
        }
        int size2 = this.f61528b.size() - 1;
        int e15 = e((this.f61530d * 60) + (this.f61527a.get(size2).intValue() / 60));
        int e16 = e((this.f61530d * 60) + (this.f61528b.get(size2).intValue() / 60));
        list2.add(new f(list.size(), new Rect((int) ((((float) this.f61527a.get(size2).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i12, (int) ((((float) this.f61528b.get(size2).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), i10 + i12), g.s(this.f61538l.getString(R.string.camera_security_time_to_time, new Object[]{jk.a.u(this.f61538l, e15), jk.a.u(this.f61538l, e16)}), this.f61538l.getString(R.string.family_care_owner_blocked))));
    }

    private void b(float f10) {
        int b10 = com.tplink.libtputility.platform.a.b(this.f61538l, 10.0f);
        int b11 = com.tplink.libtputility.platform.a.b(this.f61538l, 30.0f);
        Collections.sort(this.f61527a);
        Collections.sort(this.f61528b);
        ArrayList arrayList = new ArrayList();
        if (!this.f61527a.isEmpty()) {
            if (this.f61527a.get(0).intValue() / 60 != 0) {
                int i10 = this.f61530d;
                int i11 = i10 * 60;
                int e10 = e((i10 * 60) + (this.f61527a.get(0).intValue() / 60));
                Rect rect = new Rect(com.tplink.libtputility.platform.a.b(this.f61538l, 10.0f), b11, (int) ((((float) this.f61527a.get(0).intValue()) * f10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f))), b11 + b10);
                String u10 = jk.a.u(this.f61538l, i11);
                String u11 = jk.a.u(this.f61538l, e10);
                arrayList.add(new f(0, rect, g.s(this.f61538l.getString(R.string.camera_security_time_to_time, new Object[]{u10, u11}), this.f61538l.getString(R.string.unblock))));
            }
            a(f10, arrayList, b10, b11);
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (!e.b(this.f61543q, (f) arrayList.get(i12))) {
                    Iterator<f> it2 = this.f61543q.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        f next = it2.next();
                        if (next.i() == i12) {
                            this.f61543q.remove(next);
                            break;
                        }
                    }
                    this.f61543q.add((f) arrayList.get(i12));
                    this.f61542p.A0(this.f61543q);
                }
            }
        }
    }

    private void c(Canvas canvas, RectF rectF, float f10, float f11, Paint paint) {
        int b10 = com.tplink.libtputility.platform.a.b(this.f61538l, 10.0f);
        float b11 = (float) com.tplink.libtputility.platform.a.b(this.f61538l, 30.0f);
        rectF.set(f10, b11, f11, ((float) b10) + b11);
        canvas.drawRect(rectF, paint);
    }

    private void d(Canvas canvas, RectF rectF, float f10, float f11, Paint paint) {
        int b10 = com.tplink.libtputility.platform.a.b(this.f61538l, 6.0f);
        int b11 = com.tplink.libtputility.platform.a.b(this.f61538l, 10.0f);
        float b12 = (float) com.tplink.libtputility.platform.a.b(this.f61538l, 30.0f);
        rectF.set(f10, b12, f11, ((float) b11) + b12);
        float f12 = (float) b10;
        canvas.drawRoundRect(rectF, f12, f12, paint);
    }

    private int e(int i10) {
        return i10 > 1440 ? i10 - 1440 : i10;
    }

    private String f(int i10) {
        if (i10 == 0) {
            return this.f61541o ? "0:00" : "12 AM";
        }
        if (i10 < 12) {
            if (this.f61541o) {
                return i10 + ":00";
            }
            return i10 + " AM";
        } else if (i10 == 12) {
            return this.f61541o ? "12:00" : "12 PM";
        } else {
            if (this.f61541o) {
                return i10 + ":00";
            }
            return (i10 - 12) + " PM";
        }
    }

    private void g() {
        this.f61531e.setColor(f61525r);
        this.f61533g.setColor(f61526s);
        Paint paint = this.f61532f;
        Context context = this.f61538l;
        paint.setColor(ContextCompat.getColor(context, e7.c.c(context, 16842906)));
        i(14);
    }

    private void i(int i10) {
        this.f61541o = PlatformUtils.h(this.f61538l);
        this.f61530d = i10;
        this.f61529c.clear();
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = i10 - (i11 * 6);
            List<String> list = this.f61529c;
            if (i12 < 0) {
                i12 += 24;
            }
            list.add(f(i12));
        }
        this.f61539m = this.f61541o ? "0:00" : "12 AM";
    }

    public void h(List<Integer> list, List<Integer> list2, int i10, Context context) {
        this.f61527a = list;
        this.f61528b = list2;
        this.f61538l = context;
        i(i10);
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f61536j = getWidth();
        this.f61532f.setTextSize((float) com.tplink.libtputility.platform.a.b(getContext(), 12.0f));
        int i10 = this.f61536j;
        int i11 = i10 - ((this.f61530d * i10) / 24);
        Paint paint = this.f61532f;
        String str = this.f61539m;
        paint.getTextBounds(str, 0, str.length(), this.f61535i);
        canvas.drawText(this.f61539m, ((float) i11) - (((float) this.f61535i.width()) / 2.0f), (float) this.f61535i.height(), this.f61532f);
        Drawable drawable = this.f61540n;
        drawable.setBounds(i11 - (drawable.getIntrinsicWidth() / 2), com.tplink.libtputility.platform.a.b(this.f61538l, 14.0f), i11 + (this.f61540n.getIntrinsicWidth() / 2), this.f61535i.height() + this.f61540n.getIntrinsicHeight());
        this.f61540n.draw(canvas);
        float b10 = ((float) (this.f61536j - com.tplink.libtputility.platform.a.b(this.f61538l, 32.0f))) / 86400.0f;
        d(canvas, this.f61534h, (float) com.tplink.libtputility.platform.a.b(this.f61538l, 10.0f), ((float) this.f61536j) - ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 10.0f)), this.f61531e);
        for (int i12 = 0; i12 < this.f61527a.size(); i12++) {
            c(canvas, this.f61534h, (((float) this.f61527a.get(i12).intValue()) * b10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f)), (((float) this.f61528b.get(i12).intValue()) * b10) + ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 16.0f)), this.f61533g);
        }
        b(b10);
        int i13 = 0;
        for (int i14 = 0; i14 < 5; i14++) {
            String str2 = this.f61529c.get(4 - i14);
            this.f61532f.getTextBounds(str2, 0, str2.length(), this.f61535i);
            i13 = Math.max(this.f61535i.width(), i13);
            canvas.drawText(str2, (((float) i14) * ((((float) this.f61536j) - ((float) i13)) - ((float) com.tplink.libtputility.platform.a.b(this.f61538l, 2.0f)))) / 4.0f, (float) com.tplink.libtputility.platform.a.b(this.f61538l, 60.0f), this.f61532f);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f61542p == null) {
            c cVar = new c(this);
            this.f61542p = cVar;
            ViewCompat.B1(this, cVar);
            ViewCompat.R1(this, 1);
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            size = this.f61536j;
        } else if (mode == Integer.MIN_VALUE) {
            this.f61537k = size2;
            size = this.f61536j;
            setMeasuredDimension(size, size2);
        } else if (mode2 == Integer.MIN_VALUE) {
            this.f61536j = size;
        } else {
            return;
        }
        size2 = this.f61537k;
        setMeasuredDimension(size, size2);
    }
}

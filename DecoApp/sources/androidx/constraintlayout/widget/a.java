package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.e;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public class a {

    /* renamed from: h  reason: collision with root package name */
    public static final String f7693h = "ConstraintLayoutStates";

    /* renamed from: i  reason: collision with root package name */
    private static final boolean f7694i = false;

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f7695a;

    /* renamed from: b  reason: collision with root package name */
    c f7696b;

    /* renamed from: c  reason: collision with root package name */
    int f7697c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f7698d = -1;

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<C0050a> f7699e = new SparseArray<>();

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<c> f7700f = new SparseArray<>();

    /* renamed from: g  reason: collision with root package name */
    private d f7701g = null;

    /* renamed from: androidx.constraintlayout.widget.a$a  reason: collision with other inner class name */
    static class C0050a {

        /* renamed from: a  reason: collision with root package name */
        int f7702a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<b> f7703b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f7704c = -1;

        /* renamed from: d  reason: collision with root package name */
        c f7705d;

        public C0050a(Context context, XmlPullParser xmlPullParser) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.m.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.State_android_id) {
                    this.f7702a = obtainStyledAttributes.getResourceId(index, this.f7702a);
                } else if (index == e.m.State_constraints) {
                    this.f7704c = obtainStyledAttributes.getResourceId(index, this.f7704c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7704c);
                    context.getResources().getResourceName(this.f7704c);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f7705d = cVar;
                        cVar.G(context, this.f7704c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* access modifiers changed from: package-private */
        public void a(b bVar) {
            this.f7703b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f7703b.size(); i10++) {
                if (this.f7703b.get(i10).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        int f7706a;

        /* renamed from: b  reason: collision with root package name */
        float f7707b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        float f7708c = Float.NaN;

        /* renamed from: d  reason: collision with root package name */
        float f7709d = Float.NaN;

        /* renamed from: e  reason: collision with root package name */
        float f7710e = Float.NaN;

        /* renamed from: f  reason: collision with root package name */
        int f7711f = -1;

        /* renamed from: g  reason: collision with root package name */
        c f7712g;

        public b(Context context, XmlPullParser xmlPullParser) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.m.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.Variant_constraints) {
                    this.f7711f = obtainStyledAttributes.getResourceId(index, this.f7711f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7711f);
                    context.getResources().getResourceName(this.f7711f);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f7712g = cVar;
                        cVar.G(context, this.f7711f);
                    }
                } else if (index == e.m.Variant_region_heightLessThan) {
                    this.f7710e = obtainStyledAttributes.getDimension(index, this.f7710e);
                } else if (index == e.m.Variant_region_heightMoreThan) {
                    this.f7708c = obtainStyledAttributes.getDimension(index, this.f7708c);
                } else if (index == e.m.Variant_region_widthLessThan) {
                    this.f7709d = obtainStyledAttributes.getDimension(index, this.f7709d);
                } else if (index == e.m.Variant_region_widthMoreThan) {
                    this.f7707b = obtainStyledAttributes.getDimension(index, this.f7707b);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* access modifiers changed from: package-private */
        public boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f7707b) && f10 < this.f7707b) {
                return false;
            }
            if (!Float.isNaN(this.f7708c) && f11 < this.f7708c) {
                return false;
            }
            if (Float.isNaN(this.f7709d) || f10 <= this.f7709d) {
                return Float.isNaN(this.f7710e) || f11 <= this.f7710e;
            }
            return false;
        }
    }

    a(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f7695a = constraintLayout;
        a(context, i10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(android.content.Context r8, int r9) {
        /*
            r7 = this;
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.XmlResourceParser r9 = r0.getXml(r9)
            int r0 = r9.getEventType()     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            r1 = 0
        L_0x000d:
            r2 = 1
            if (r0 == r2) goto L_0x008b
            if (r0 == 0) goto L_0x007a
            r3 = 2
            if (r0 == r3) goto L_0x0017
            goto L_0x007d
        L_0x0017:
            java.lang.String r0 = r9.getName()     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            int r4 = r0.hashCode()     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            r5 = 4
            r6 = 3
            switch(r4) {
                case -1349929691: goto L_0x004c;
                case 80204913: goto L_0x0042;
                case 1382829617: goto L_0x0039;
                case 1657696882: goto L_0x002f;
                case 1901439077: goto L_0x0025;
                default: goto L_0x0024;
            }     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
        L_0x0024:
            goto L_0x0056
        L_0x0025:
            java.lang.String r2 = "Variant"
            boolean r0 = r0.equals(r2)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            if (r0 == 0) goto L_0x0056
            r2 = r6
            goto L_0x0057
        L_0x002f:
            java.lang.String r2 = "layoutDescription"
            boolean r0 = r0.equals(r2)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            if (r0 == 0) goto L_0x0056
            r2 = 0
            goto L_0x0057
        L_0x0039:
            java.lang.String r4 = "StateSet"
            boolean r0 = r0.equals(r4)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            if (r0 == 0) goto L_0x0056
            goto L_0x0057
        L_0x0042:
            java.lang.String r2 = "State"
            boolean r0 = r0.equals(r2)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            if (r0 == 0) goto L_0x0056
            r2 = r3
            goto L_0x0057
        L_0x004c:
            java.lang.String r2 = "ConstraintSet"
            boolean r0 = r0.equals(r2)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            if (r0 == 0) goto L_0x0056
            r2 = r5
            goto L_0x0057
        L_0x0056:
            r2 = -1
        L_0x0057:
            if (r2 == r3) goto L_0x006d
            if (r2 == r6) goto L_0x0062
            if (r2 == r5) goto L_0x005e
            goto L_0x007d
        L_0x005e:
            r7.c(r8, r9)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            goto L_0x007d
        L_0x0062:
            androidx.constraintlayout.widget.a$b r0 = new androidx.constraintlayout.widget.a$b     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            r0.<init>(r8, r9)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            if (r1 == 0) goto L_0x007d
            r1.a(r0)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            goto L_0x007d
        L_0x006d:
            androidx.constraintlayout.widget.a$a r1 = new androidx.constraintlayout.widget.a$a     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            r1.<init>(r8, r9)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            android.util.SparseArray<androidx.constraintlayout.widget.a$a> r0 = r7.f7699e     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            int r2 = r1.f7702a     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            r0.put(r2, r1)     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            goto L_0x007d
        L_0x007a:
            r9.getName()     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
        L_0x007d:
            int r0 = r9.next()     // Catch:{ XmlPullParserException -> 0x0087, IOException -> 0x0082 }
            goto L_0x000d
        L_0x0082:
            r8 = move-exception
            r8.printStackTrace()
            goto L_0x008b
        L_0x0087:
            r8 = move-exception
            r8.printStackTrace()
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.a.a(android.content.Context, int):void");
    }

    private void c(Context context, XmlPullParser xmlPullParser) {
        int i10;
        c cVar = new c();
        int attributeCount = xmlPullParser.getAttributeCount();
        int i11 = 0;
        while (i11 < attributeCount) {
            String attributeName = xmlPullParser.getAttributeName(i11);
            String attributeValue = xmlPullParser.getAttributeValue(i11);
            if (attributeName == null || attributeValue == null || !"id".equals(attributeName)) {
                i11++;
            } else {
                if (attributeValue.contains(com.tplink.tpm5.component.more.wan.b.K)) {
                    i10 = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                } else {
                    i10 = -1;
                }
                if (i10 == -1) {
                    if (attributeValue.length() > 1) {
                        i10 = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                cVar.x0(context, xmlPullParser);
                this.f7700f.put(i10, cVar);
                return;
            }
        }
    }

    public boolean b(int i10, float f10, float f11) {
        int i11 = this.f7697c;
        if (i11 != i10) {
            return true;
        }
        C0050a aVar = (C0050a) (i10 == -1 ? this.f7699e.valueAt(0) : this.f7699e.get(i11));
        int i12 = this.f7698d;
        return (i12 == -1 || !aVar.f7703b.get(i12).a(f10, f11)) && this.f7698d != aVar.b(f10, f11);
    }

    public void d(d dVar) {
        this.f7701g = dVar;
    }

    public void e(int i10, float f10, float f11) {
        int b10;
        int i11 = this.f7697c;
        if (i11 == i10) {
            C0050a aVar = (C0050a) (i10 == -1 ? this.f7699e.valueAt(0) : this.f7699e.get(i11));
            int i12 = this.f7698d;
            if ((i12 == -1 || !aVar.f7703b.get(i12).a(f10, f11)) && this.f7698d != (b10 = aVar.b(f10, f11))) {
                c cVar = b10 == -1 ? this.f7696b : aVar.f7703b.get(b10).f7712g;
                int i13 = b10 == -1 ? aVar.f7704c : aVar.f7703b.get(b10).f7711f;
                if (cVar != null) {
                    this.f7698d = b10;
                    d dVar = this.f7701g;
                    if (dVar != null) {
                        dVar.b(-1, i13);
                    }
                    cVar.r(this.f7695a);
                    d dVar2 = this.f7701g;
                    if (dVar2 != null) {
                        dVar2.a(-1, i13);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.f7697c = i10;
        C0050a aVar2 = this.f7699e.get(i10);
        int b11 = aVar2.b(f10, f11);
        c cVar2 = b11 == -1 ? aVar2.f7705d : aVar2.f7703b.get(b11).f7712g;
        int i14 = b11 == -1 ? aVar2.f7704c : aVar2.f7703b.get(b11).f7711f;
        if (cVar2 == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =" + f10 + ", " + f11);
            return;
        }
        this.f7698d = b11;
        d dVar3 = this.f7701g;
        if (dVar3 != null) {
            dVar3.b(i10, i14);
        }
        cVar2.r(this.f7695a);
        d dVar4 = this.f7701g;
        if (dVar4 != null) {
            dVar4.a(i10, i14);
        }
    }
}

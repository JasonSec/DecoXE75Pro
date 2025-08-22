package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.e;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

public class g {

    /* renamed from: h  reason: collision with root package name */
    public static final String f8000h = "ConstraintLayoutStates";

    /* renamed from: i  reason: collision with root package name */
    private static final boolean f8001i = false;

    /* renamed from: a  reason: collision with root package name */
    int f8002a = -1;

    /* renamed from: b  reason: collision with root package name */
    c f8003b;

    /* renamed from: c  reason: collision with root package name */
    int f8004c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f8005d = -1;

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<a> f8006e = new SparseArray<>();

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<c> f8007f = new SparseArray<>();

    /* renamed from: g  reason: collision with root package name */
    private d f8008g = null;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f8009a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<b> f8010b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f8011c = -1;

        /* renamed from: d  reason: collision with root package name */
        boolean f8012d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f8012d = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.m.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.State_android_id) {
                    this.f8009a = obtainStyledAttributes.getResourceId(index, this.f8009a);
                } else if (index == e.m.State_constraints) {
                    this.f8011c = obtainStyledAttributes.getResourceId(index, this.f8011c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f8011c);
                    context.getResources().getResourceName(this.f8011c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f8012d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* access modifiers changed from: package-private */
        public void a(b bVar) {
            this.f8010b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f8010b.size(); i10++) {
                if (this.f8010b.get(i10).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        int f8013a;

        /* renamed from: b  reason: collision with root package name */
        float f8014b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        float f8015c = Float.NaN;

        /* renamed from: d  reason: collision with root package name */
        float f8016d = Float.NaN;

        /* renamed from: e  reason: collision with root package name */
        float f8017e = Float.NaN;

        /* renamed from: f  reason: collision with root package name */
        int f8018f = -1;

        /* renamed from: g  reason: collision with root package name */
        boolean f8019g;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f8019g = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.m.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.Variant_constraints) {
                    this.f8018f = obtainStyledAttributes.getResourceId(index, this.f8018f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f8018f);
                    context.getResources().getResourceName(this.f8018f);
                    if ("layout".equals(resourceTypeName)) {
                        this.f8019g = true;
                    }
                } else if (index == e.m.Variant_region_heightLessThan) {
                    this.f8017e = obtainStyledAttributes.getDimension(index, this.f8017e);
                } else if (index == e.m.Variant_region_heightMoreThan) {
                    this.f8015c = obtainStyledAttributes.getDimension(index, this.f8015c);
                } else if (index == e.m.Variant_region_widthLessThan) {
                    this.f8016d = obtainStyledAttributes.getDimension(index, this.f8016d);
                } else if (index == e.m.Variant_region_widthMoreThan) {
                    this.f8014b = obtainStyledAttributes.getDimension(index, this.f8014b);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* access modifiers changed from: package-private */
        public boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f8014b) && f10 < this.f8014b) {
                return false;
            }
            if (!Float.isNaN(this.f8015c) && f11 < this.f8015c) {
                return false;
            }
            if (Float.isNaN(this.f8016d) || f10 <= this.f8016d) {
                return Float.isNaN(this.f8017e) || f11 <= this.f8017e;
            }
            return false;
        }
    }

    public g(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            r8 = this;
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r10)
            int[] r1 = androidx.constraintlayout.widget.e.m.StateSet
            android.content.res.TypedArray r0 = r9.obtainStyledAttributes(r0, r1)
            int r1 = r0.getIndexCount()
            r2 = 0
            r3 = r2
        L_0x0010:
            if (r3 >= r1) goto L_0x0025
            int r4 = r0.getIndex(r3)
            int r5 = androidx.constraintlayout.widget.e.m.StateSet_defaultState
            if (r4 != r5) goto L_0x0022
            int r5 = r8.f8002a
            int r4 = r0.getResourceId(r4, r5)
            r8.f8002a = r4
        L_0x0022:
            int r3 = r3 + 1
            goto L_0x0010
        L_0x0025:
            r0.recycle()
            int r0 = r10.getEventType()     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            r1 = 0
        L_0x002d:
            r3 = 1
            if (r0 == r3) goto L_0x00a6
            if (r0 == 0) goto L_0x0095
            java.lang.String r4 = "StateSet"
            r5 = 3
            r6 = 2
            if (r0 == r6) goto L_0x0046
            if (r0 == r5) goto L_0x003b
            goto L_0x0098
        L_0x003b:
            java.lang.String r0 = r10.getName()     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            boolean r0 = r4.equals(r0)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            if (r0 == 0) goto L_0x0098
            return
        L_0x0046:
            java.lang.String r0 = r10.getName()     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            int r7 = r0.hashCode()     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            switch(r7) {
                case 80204913: goto L_0x006d;
                case 1301459538: goto L_0x0063;
                case 1382829617: goto L_0x005c;
                case 1901439077: goto L_0x0052;
                default: goto L_0x0051;
            }     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
        L_0x0051:
            goto L_0x0077
        L_0x0052:
            java.lang.String r3 = "Variant"
            boolean r0 = r0.equals(r3)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            if (r0 == 0) goto L_0x0077
            r3 = r5
            goto L_0x0078
        L_0x005c:
            boolean r0 = r0.equals(r4)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            if (r0 == 0) goto L_0x0077
            goto L_0x0078
        L_0x0063:
            java.lang.String r3 = "LayoutDescription"
            boolean r0 = r0.equals(r3)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            if (r0 == 0) goto L_0x0077
            r3 = r2
            goto L_0x0078
        L_0x006d:
            java.lang.String r3 = "State"
            boolean r0 = r0.equals(r3)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            if (r0 == 0) goto L_0x0077
            r3 = r6
            goto L_0x0078
        L_0x0077:
            r3 = -1
        L_0x0078:
            if (r3 == r6) goto L_0x0088
            if (r3 == r5) goto L_0x007d
            goto L_0x0098
        L_0x007d:
            androidx.constraintlayout.widget.g$b r0 = new androidx.constraintlayout.widget.g$b     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            r0.<init>(r9, r10)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            if (r1 == 0) goto L_0x0098
            r1.a(r0)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            goto L_0x0098
        L_0x0088:
            androidx.constraintlayout.widget.g$a r1 = new androidx.constraintlayout.widget.g$a     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            r1.<init>(r9, r10)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            android.util.SparseArray<androidx.constraintlayout.widget.g$a> r0 = r8.f8006e     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            int r3 = r1.f8009a     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            r0.put(r3, r1)     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            goto L_0x0098
        L_0x0095:
            r10.getName()     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
        L_0x0098:
            int r0 = r10.next()     // Catch:{ XmlPullParserException -> 0x00a2, IOException -> 0x009d }
            goto L_0x002d
        L_0x009d:
            r9 = move-exception
            r9.printStackTrace()
            goto L_0x00a6
        L_0x00a2:
            r9 = move-exception
            r9.printStackTrace()
        L_0x00a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.g.b(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public int a(int i10, int i11, float f10, float f11) {
        a aVar = this.f8006e.get(i11);
        if (aVar == null) {
            return i11;
        }
        if (f10 != -1.0f && f11 != -1.0f) {
            Iterator<b> it2 = aVar.f8010b.iterator();
            b bVar = null;
            while (it2.hasNext()) {
                b next = it2.next();
                if (next.a(f10, f11)) {
                    if (i10 == next.f8018f) {
                        return i10;
                    }
                    bVar = next;
                }
            }
            return bVar != null ? bVar.f8018f : aVar.f8011c;
        } else if (aVar.f8011c == i10) {
            return i10;
        } else {
            Iterator<b> it3 = aVar.f8010b.iterator();
            while (it3.hasNext()) {
                if (i10 == it3.next().f8018f) {
                    return i10;
                }
            }
            return aVar.f8011c;
        }
    }

    public boolean c(int i10, float f10, float f11) {
        int i11 = this.f8004c;
        if (i11 != i10) {
            return true;
        }
        a aVar = (a) (i10 == -1 ? this.f8006e.valueAt(0) : this.f8006e.get(i11));
        int i12 = this.f8005d;
        return (i12 == -1 || !aVar.f8010b.get(i12).a(f10, f11)) && this.f8005d != aVar.b(f10, f11);
    }

    public void d(d dVar) {
        this.f8008g = dVar;
    }

    public int e(int i10, int i11, int i12) {
        return f(-1, i10, (float) i11, (float) i12);
    }

    public int f(int i10, int i11, float f10, float f11) {
        int b10;
        if (i10 == i11) {
            a aVar = (a) (i11 == -1 ? this.f8006e.valueAt(0) : this.f8006e.get(this.f8004c));
            if (aVar == null) {
                return -1;
            }
            return ((this.f8005d == -1 || !aVar.f8010b.get(i10).a(f10, f11)) && i10 != (b10 = aVar.b(f10, f11))) ? b10 == -1 ? aVar.f8011c : aVar.f8010b.get(b10).f8018f : i10;
        }
        a aVar2 = this.f8006e.get(i11);
        if (aVar2 == null) {
            return -1;
        }
        int b11 = aVar2.b(f10, f11);
        return b11 == -1 ? aVar2.f8011c : aVar2.f8010b.get(b11).f8018f;
    }
}

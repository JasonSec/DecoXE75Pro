package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

class c extends DataSetObservable {
    private static final Object A = new Object();
    private static final Map<String, c> B = new HashMap();

    /* renamed from: n  reason: collision with root package name */
    static final boolean f1378n = false;

    /* renamed from: o  reason: collision with root package name */
    static final String f1379o = "c";

    /* renamed from: p  reason: collision with root package name */
    static final String f1380p = "historical-records";

    /* renamed from: q  reason: collision with root package name */
    static final String f1381q = "historical-record";

    /* renamed from: r  reason: collision with root package name */
    static final String f1382r = "activity";

    /* renamed from: s  reason: collision with root package name */
    static final String f1383s = "time";

    /* renamed from: t  reason: collision with root package name */
    static final String f1384t = "weight";

    /* renamed from: u  reason: collision with root package name */
    public static final String f1385u = "activity_choser_model_history.xml";

    /* renamed from: v  reason: collision with root package name */
    public static final int f1386v = 50;

    /* renamed from: w  reason: collision with root package name */
    private static final int f1387w = 5;

    /* renamed from: x  reason: collision with root package name */
    private static final float f1388x = 1.0f;

    /* renamed from: y  reason: collision with root package name */
    private static final String f1389y = ".xml";

    /* renamed from: z  reason: collision with root package name */
    private static final int f1390z = -1;

    /* renamed from: a  reason: collision with root package name */
    private final Object f1391a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final List<b> f1392b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<e> f1393c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    final Context f1394d;

    /* renamed from: e  reason: collision with root package name */
    final String f1395e;

    /* renamed from: f  reason: collision with root package name */
    private Intent f1396f;

    /* renamed from: g  reason: collision with root package name */
    private C0014c f1397g = new d();

    /* renamed from: h  reason: collision with root package name */
    private int f1398h = 50;

    /* renamed from: i  reason: collision with root package name */
    boolean f1399i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1400j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f1401k = true;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1402l = false;

    /* renamed from: m  reason: collision with root package name */
    private f f1403m;

    public interface a {
        void setActivityChooserModel(c cVar);
    }

    public static final class b implements Comparable<b> {

        /* renamed from: a  reason: collision with root package name */
        public final ResolveInfo f1404a;

        /* renamed from: b  reason: collision with root package name */
        public float f1405b;

        public b(ResolveInfo resolveInfo) {
            this.f1404a = resolveInfo;
        }

        /* renamed from: a */
        public int compareTo(b bVar) {
            return Float.floatToIntBits(bVar.f1405b) - Float.floatToIntBits(this.f1405b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && b.class == obj.getClass() && Float.floatToIntBits(this.f1405b) == Float.floatToIntBits(((b) obj).f1405b);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f1405b) + 31;
        }

        public String toString() {
            return "[" + "resolveInfo:" + this.f1404a.toString() + "; weight:" + new BigDecimal((double) this.f1405b) + "]";
        }
    }

    /* renamed from: androidx.appcompat.widget.c$c  reason: collision with other inner class name */
    public interface C0014c {
        void a(Intent intent, List<b> list, List<e> list2);
    }

    private static final class d implements C0014c {

        /* renamed from: b  reason: collision with root package name */
        private static final float f1406b = 0.95f;

        /* renamed from: a  reason: collision with root package name */
        private final Map<ComponentName, b> f1407a = new HashMap();

        d() {
        }

        public void a(Intent intent, List<b> list, List<e> list2) {
            Map<ComponentName, b> map = this.f1407a;
            map.clear();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = list.get(i10);
                bVar.f1405b = 0.0f;
                ActivityInfo activityInfo = bVar.f1404a.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), bVar);
            }
            float f10 = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                e eVar = list2.get(size2);
                b bVar2 = map.get(eVar.f1408a);
                if (bVar2 != null) {
                    bVar2.f1405b += eVar.f1410c * f10;
                    f10 *= f1406b;
                }
            }
            Collections.sort(list);
        }
    }

    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final ComponentName f1408a;

        /* renamed from: b  reason: collision with root package name */
        public final long f1409b;

        /* renamed from: c  reason: collision with root package name */
        public final float f1410c;

        public e(ComponentName componentName, long j10, float f10) {
            this.f1408a = componentName;
            this.f1409b = j10;
            this.f1410c = f10;
        }

        public e(String str, long j10, float f10) {
            this(ComponentName.unflattenFromString(str), j10, f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            ComponentName componentName = this.f1408a;
            if (componentName == null) {
                if (eVar.f1408a != null) {
                    return false;
                }
            } else if (!componentName.equals(eVar.f1408a)) {
                return false;
            }
            return this.f1409b == eVar.f1409b && Float.floatToIntBits(this.f1410c) == Float.floatToIntBits(eVar.f1410c);
        }

        public int hashCode() {
            ComponentName componentName = this.f1408a;
            int hashCode = componentName == null ? 0 : componentName.hashCode();
            long j10 = this.f1409b;
            return ((((hashCode + 31) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Float.floatToIntBits(this.f1410c);
        }

        public String toString() {
            return "[" + "; activity:" + this.f1408a + "; time:" + this.f1409b + "; weight:" + new BigDecimal((double) this.f1410c) + "]";
        }
    }

    public interface f {
        boolean a(c cVar, Intent intent);
    }

    private final class g extends AsyncTask<Object, Void, Void> {
        g() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x006b, code lost:
            if (r15 != null) goto L_0x006d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
            r15.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0090, code lost:
            if (r15 == null) goto L_0x00d3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x00b0, code lost:
            if (r15 == null) goto L_0x00d3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00d0, code lost:
            if (r15 == null) goto L_0x00d3;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Void doInBackground(java.lang.Object... r15) {
            /*
                r14 = this;
                java.lang.String r0 = "historical-record"
                java.lang.String r1 = "historical-records"
                java.lang.String r2 = "Error writing historical record file: "
                r3 = 0
                r4 = r15[r3]
                java.util.List r4 = (java.util.List) r4
                r5 = 1
                r15 = r15[r5]
                java.lang.String r15 = (java.lang.String) r15
                r6 = 0
                androidx.appcompat.widget.c r7 = androidx.appcompat.widget.c.this     // Catch:{ FileNotFoundException -> 0x00de }
                android.content.Context r7 = r7.f1394d     // Catch:{ FileNotFoundException -> 0x00de }
                java.io.FileOutputStream r15 = r7.openFileOutput(r15, r3)     // Catch:{ FileNotFoundException -> 0x00de }
                org.xmlpull.v1.XmlSerializer r7 = android.util.Xml.newSerializer()
                r7.setOutput(r15, r6)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                java.lang.String r8 = "UTF-8"
                java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r7.startDocument(r8, r9)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r7.startTag(r6, r1)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                int r8 = r4.size()     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r9 = r3
            L_0x002f:
                if (r9 >= r8) goto L_0x0061
                java.lang.Object r10 = r4.remove(r3)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                androidx.appcompat.widget.c$e r10 = (androidx.appcompat.widget.c.e) r10     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r7.startTag(r6, r0)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                java.lang.String r11 = "activity"
                android.content.ComponentName r12 = r10.f1408a     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                java.lang.String r12 = r12.flattenToString()     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r7.attribute(r6, r11, r12)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                java.lang.String r11 = "time"
                long r12 = r10.f1409b     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r7.attribute(r6, r11, r12)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                java.lang.String r11 = "weight"
                float r10 = r10.f1410c     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r7.attribute(r6, r11, r10)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r7.endTag(r6, r0)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                int r9 = r9 + 1
                goto L_0x002f
            L_0x0061:
                r7.endTag(r6, r1)     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                r7.endDocument()     // Catch:{ IllegalArgumentException -> 0x00b3, IllegalStateException -> 0x0093, IOException -> 0x0073 }
                androidx.appcompat.widget.c r0 = androidx.appcompat.widget.c.this
                r0.f1399i = r5
                if (r15 == 0) goto L_0x00d3
            L_0x006d:
                r15.close()     // Catch:{ IOException -> 0x00d3 }
                goto L_0x00d3
            L_0x0071:
                r0 = move-exception
                goto L_0x00d4
            L_0x0073:
                r0 = move-exception
                java.lang.String r1 = androidx.appcompat.widget.c.f1379o     // Catch:{ all -> 0x0071 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0071 }
                r3.<init>()     // Catch:{ all -> 0x0071 }
                r3.append(r2)     // Catch:{ all -> 0x0071 }
                androidx.appcompat.widget.c r2 = androidx.appcompat.widget.c.this     // Catch:{ all -> 0x0071 }
                java.lang.String r2 = r2.f1395e     // Catch:{ all -> 0x0071 }
                r3.append(r2)     // Catch:{ all -> 0x0071 }
                java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0071 }
                android.util.Log.e(r1, r2, r0)     // Catch:{ all -> 0x0071 }
                androidx.appcompat.widget.c r0 = androidx.appcompat.widget.c.this
                r0.f1399i = r5
                if (r15 == 0) goto L_0x00d3
                goto L_0x006d
            L_0x0093:
                r0 = move-exception
                java.lang.String r1 = androidx.appcompat.widget.c.f1379o     // Catch:{ all -> 0x0071 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0071 }
                r3.<init>()     // Catch:{ all -> 0x0071 }
                r3.append(r2)     // Catch:{ all -> 0x0071 }
                androidx.appcompat.widget.c r2 = androidx.appcompat.widget.c.this     // Catch:{ all -> 0x0071 }
                java.lang.String r2 = r2.f1395e     // Catch:{ all -> 0x0071 }
                r3.append(r2)     // Catch:{ all -> 0x0071 }
                java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0071 }
                android.util.Log.e(r1, r2, r0)     // Catch:{ all -> 0x0071 }
                androidx.appcompat.widget.c r0 = androidx.appcompat.widget.c.this
                r0.f1399i = r5
                if (r15 == 0) goto L_0x00d3
                goto L_0x006d
            L_0x00b3:
                r0 = move-exception
                java.lang.String r1 = androidx.appcompat.widget.c.f1379o     // Catch:{ all -> 0x0071 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0071 }
                r3.<init>()     // Catch:{ all -> 0x0071 }
                r3.append(r2)     // Catch:{ all -> 0x0071 }
                androidx.appcompat.widget.c r2 = androidx.appcompat.widget.c.this     // Catch:{ all -> 0x0071 }
                java.lang.String r2 = r2.f1395e     // Catch:{ all -> 0x0071 }
                r3.append(r2)     // Catch:{ all -> 0x0071 }
                java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0071 }
                android.util.Log.e(r1, r2, r0)     // Catch:{ all -> 0x0071 }
                androidx.appcompat.widget.c r0 = androidx.appcompat.widget.c.this
                r0.f1399i = r5
                if (r15 == 0) goto L_0x00d3
                goto L_0x006d
            L_0x00d3:
                return r6
            L_0x00d4:
                androidx.appcompat.widget.c r1 = androidx.appcompat.widget.c.this
                r1.f1399i = r5
                if (r15 == 0) goto L_0x00dd
                r15.close()     // Catch:{ IOException -> 0x00dd }
            L_0x00dd:
                throw r0
            L_0x00de:
                r0 = move-exception
                java.lang.String r1 = androidx.appcompat.widget.c.f1379o
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r2)
                r3.append(r15)
                java.lang.String r15 = r3.toString()
                android.util.Log.e(r1, r15, r0)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.c.g.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }

    private c(Context context, String str) {
        this.f1394d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(f1389y)) {
            this.f1395e = str;
            return;
        }
        this.f1395e = str + f1389y;
    }

    private boolean a(e eVar) {
        boolean add = this.f1393c.add(eVar);
        if (add) {
            this.f1401k = true;
            n();
            m();
            v();
            notifyChanged();
        }
        return add;
    }

    private void c() {
        boolean l10 = l() | o();
        n();
        if (l10) {
            v();
            notifyChanged();
        }
    }

    public static c d(Context context, String str) {
        c cVar;
        synchronized (A) {
            Map<String, c> map = B;
            cVar = map.get(str);
            if (cVar == null) {
                cVar = new c(context, str);
                map.put(str, cVar);
            }
        }
        return cVar;
    }

    private boolean l() {
        if (!this.f1402l || this.f1396f == null) {
            return false;
        }
        this.f1402l = false;
        this.f1392b.clear();
        List<ResolveInfo> queryIntentActivities = this.f1394d.getPackageManager().queryIntentActivities(this.f1396f, 0);
        int size = queryIntentActivities.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f1392b.add(new b(queryIntentActivities.get(i10)));
        }
        return true;
    }

    private void m() {
        if (!this.f1400j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        } else if (this.f1401k) {
            this.f1401k = false;
            if (!TextUtils.isEmpty(this.f1395e)) {
                new g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[]{new ArrayList(this.f1393c), this.f1395e});
            }
        }
    }

    private void n() {
        int size = this.f1393c.size() - this.f1398h;
        if (size > 0) {
            this.f1401k = true;
            for (int i10 = 0; i10 < size; i10++) {
                e remove = this.f1393c.remove(0);
            }
        }
    }

    private boolean o() {
        if (!this.f1399i || !this.f1401k || TextUtils.isEmpty(this.f1395e)) {
            return false;
        }
        this.f1399i = false;
        this.f1400j = true;
        p();
        return true;
    }

    private void p() {
        try {
            FileInputStream openFileInput = this.f1394d.openFileInput(this.f1395e);
            try {
                XmlPullParser newPullParser = Xml.newPullParser();
                newPullParser.setInput(openFileInput, "UTF-8");
                int i10 = 0;
                while (i10 != 1 && i10 != 2) {
                    i10 = newPullParser.next();
                }
                if (f1380p.equals(newPullParser.getName())) {
                    List<e> list = this.f1393c;
                    list.clear();
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            if (openFileInput == null) {
                                return;
                            }
                        } else if (!(next == 3 || next == 4)) {
                            if (f1381q.equals(newPullParser.getName())) {
                                list.add(new e(newPullParser.getAttributeValue((String) null, f1382r), Long.parseLong(newPullParser.getAttributeValue((String) null, "time")), Float.parseFloat(newPullParser.getAttributeValue((String) null, f1384t))));
                            } else {
                                throw new XmlPullParserException("Share records file not well-formed.");
                            }
                        }
                    }
                    try {
                        openFileInput.close();
                    } catch (IOException unused) {
                    }
                } else {
                    throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                }
            } catch (XmlPullParserException e10) {
                String str = f1379o;
                Log.e(str, "Error reading historical recrod file: " + this.f1395e, e10);
                if (openFileInput == null) {
                }
            } catch (IOException e11) {
                String str2 = f1379o;
                Log.e(str2, "Error reading historical recrod file: " + this.f1395e, e11);
                if (openFileInput == null) {
                }
            } catch (Throwable th2) {
                if (openFileInput != null) {
                    try {
                        openFileInput.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th2;
            }
        } catch (FileNotFoundException unused3) {
        }
    }

    private boolean v() {
        if (this.f1397g == null || this.f1396f == null || this.f1392b.isEmpty() || this.f1393c.isEmpty()) {
            return false;
        }
        this.f1397g.a(this.f1396f, this.f1392b, Collections.unmodifiableList(this.f1393c));
        return true;
    }

    public Intent b(int i10) {
        synchronized (this.f1391a) {
            if (this.f1396f == null) {
                return null;
            }
            c();
            ActivityInfo activityInfo = this.f1392b.get(i10).f1404a.activityInfo;
            ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            Intent intent = new Intent(this.f1396f);
            intent.setComponent(componentName);
            if (this.f1403m != null) {
                if (this.f1403m.a(this, new Intent(intent))) {
                    return null;
                }
            }
            a(new e(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    public ResolveInfo e(int i10) {
        ResolveInfo resolveInfo;
        synchronized (this.f1391a) {
            c();
            resolveInfo = this.f1392b.get(i10).f1404a;
        }
        return resolveInfo;
    }

    public int f() {
        int size;
        synchronized (this.f1391a) {
            c();
            size = this.f1392b.size();
        }
        return size;
    }

    public int g(ResolveInfo resolveInfo) {
        synchronized (this.f1391a) {
            c();
            List<b> list = this.f1392b;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (list.get(i10).f1404a == resolveInfo) {
                    return i10;
                }
            }
            return -1;
        }
    }

    public ResolveInfo h() {
        synchronized (this.f1391a) {
            c();
            if (this.f1392b.isEmpty()) {
                return null;
            }
            ResolveInfo resolveInfo = this.f1392b.get(0).f1404a;
            return resolveInfo;
        }
    }

    public int i() {
        int i10;
        synchronized (this.f1391a) {
            i10 = this.f1398h;
        }
        return i10;
    }

    public int j() {
        int size;
        synchronized (this.f1391a) {
            c();
            size = this.f1393c.size();
        }
        return size;
    }

    public Intent k() {
        Intent intent;
        synchronized (this.f1391a) {
            intent = this.f1396f;
        }
        return intent;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0015, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void q(androidx.appcompat.widget.c.C0014c r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f1391a
            monitor-enter(r0)
            androidx.appcompat.widget.c$c r1 = r2.f1397g     // Catch:{ all -> 0x0016 }
            if (r1 != r3) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x0016 }
            return
        L_0x0009:
            r2.f1397g = r3     // Catch:{ all -> 0x0016 }
            boolean r3 = r2.v()     // Catch:{ all -> 0x0016 }
            if (r3 == 0) goto L_0x0014
            r2.notifyChanged()     // Catch:{ all -> 0x0016 }
        L_0x0014:
            monitor-exit(r0)     // Catch:{ all -> 0x0016 }
            return
        L_0x0016:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0016 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.c.q(androidx.appcompat.widget.c$c):void");
    }

    public void r(int i10) {
        synchronized (this.f1391a) {
            c();
            b bVar = this.f1392b.get(i10);
            b bVar2 = this.f1392b.get(0);
            float f10 = bVar2 != null ? (bVar2.f1405b - bVar.f1405b) + 5.0f : 1.0f;
            ActivityInfo activityInfo = bVar.f1404a.activityInfo;
            a(new e(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f10));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(int r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f1391a
            monitor-enter(r0)
            int r1 = r2.f1398h     // Catch:{ all -> 0x0019 }
            if (r1 != r3) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            return
        L_0x0009:
            r2.f1398h = r3     // Catch:{ all -> 0x0019 }
            r2.n()     // Catch:{ all -> 0x0019 }
            boolean r3 = r2.v()     // Catch:{ all -> 0x0019 }
            if (r3 == 0) goto L_0x0017
            r2.notifyChanged()     // Catch:{ all -> 0x0019 }
        L_0x0017:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            return
        L_0x0019:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.c.s(int):void");
    }

    public void t(Intent intent) {
        synchronized (this.f1391a) {
            if (this.f1396f != intent) {
                this.f1396f = intent;
                this.f1402l = true;
                c();
            }
        }
    }

    public void u(f fVar) {
        synchronized (this.f1391a) {
            this.f1403m = fVar;
        }
    }
}

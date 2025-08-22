package com.tplink.libtpnetwork.persistence.datastore;

import android.content.Context;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.a;
import androidx.datastore.preferences.rxjava2.RxPreferenceDataStoreBuilder;
import androidx.datastore.rxjava2.RxDataStore;
import io.reactivex.i0;
import io.reactivex.j;
import io.reactivex.o0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.c;
import xd.b;

public class m {

    /* renamed from: c  reason: collision with root package name */
    public static m f56930c = null;

    /* renamed from: d  reason: collision with root package name */
    private static final String f56931d = "deco_sp_file_key";

    /* renamed from: e  reason: collision with root package name */
    private static final String f56932e = "deco_sp_key";

    /* renamed from: f  reason: collision with root package name */
    private static final String f56933f = "deco_sp_vector";

    /* renamed from: a  reason: collision with root package name */
    protected final RxDataStore<androidx.datastore.preferences.core.a> f56934a;

    /* renamed from: b  reason: collision with root package name */
    private com.tplink.libtputility.security.a f56935b;

    public interface a {
        MutablePreferences a(MutablePreferences mutablePreferences);
    }

    public m(Context context, String str, String str2, Set<String> set, a aVar) {
        RxDataStore<androidx.datastore.preferences.core.a> c10 = new RxPreferenceDataStoreBuilder(context, str).a(new AppSharedPreferencesMigration(context, str2, d.a(), set, new i(), new j(this, aVar, context))).c();
        this.f56934a = c10;
        if (this.f56935b == null) {
            c10.e(new k(this, context)).i();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B(String str, String str2) throws Exception {
        return (this.f56935b == null || str2.equals(str)) ? str2 : this.f56935b.b(str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ androidx.datastore.preferences.core.a D(a aVar, Context context, o oVar, androidx.datastore.preferences.core.a aVar2, c cVar) {
        MutablePreferences d10 = d.b(oVar, aVar2).d();
        if (aVar != null) {
            d10 = aVar.a(d10);
        }
        h(context, d10);
        return d10.e();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ i0 E(Context context, androidx.datastore.preferences.core.a aVar) throws Exception {
        if (this.f56935b != null) {
            return i0.q0(aVar);
        }
        MutablePreferences d10 = aVar.d();
        h(context, d10);
        return i0.q0(d10.e());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ i0 F(a.C0089a aVar, Object obj, androidx.datastore.preferences.core.a aVar2) throws Exception {
        MutablePreferences d10 = aVar2.d();
        d10.o(aVar, obj);
        return i0.q0(d10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o0 G(String str, a.C0089a aVar) throws Exception {
        com.tplink.libtputility.security.a aVar2 = this.f56935b;
        if (!(aVar2 == null || str == null)) {
            str = aVar2.e(str);
        }
        return K(aVar, str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object H(a.C0089a aVar, Object obj, androidx.datastore.preferences.core.a aVar2) throws Exception {
        Object c10 = aVar2.c(aVar);
        return c10 == null ? obj : c10;
    }

    private <T> i0<androidx.datastore.preferences.core.a> K(a.C0089a<T> aVar, T t10) {
        return this.f56934a.e(new g(aVar, t10));
    }

    private <T> j<T> X(a.C0089a<T> aVar, T t10) {
        return this.f56934a.c().L3(new f(aVar, t10));
    }

    private <T> T Y(j<T> jVar, T t10) {
        return jVar.l7(30, TimeUnit.SECONDS).E4(t10).l(t10);
    }

    private void Z(MutablePreferences mutablePreferences, com.tplink.libtputility.security.a aVar) {
        for (Map.Entry next : mutablePreferences.a().entrySet()) {
            if (next.getValue() instanceof String) {
                try {
                    mutablePreferences.o(androidx.datastore.preferences.core.c.f(((a.C0089a) next.getKey()).a()), aVar.e((String) next.getValue()));
                } catch (Exception unused) {
                    mutablePreferences.n((a.C0089a) next.getKey());
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void h(android.content.Context r9, androidx.datastore.preferences.core.MutablePreferences r10) {
        /*
            r8 = this;
            com.tplink.libtputility.security.b r0 = com.tplink.libtputility.security.b.c()
            java.lang.String r1 = "deco_sp_key"
            androidx.datastore.preferences.core.a$a r1 = androidx.datastore.preferences.core.c.f(r1)
            java.lang.String r2 = "deco_sp_vector"
            androidx.datastore.preferences.core.a$a r2 = androidx.datastore.preferences.core.c.f(r2)
            java.lang.Object r3 = r10.c(r1)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r10.c(r2)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "deco_sp_file_key"
            boolean r6 = r0.f(r5)
            r7 = 0
            if (r6 == 0) goto L_0x0048
            if (r3 == 0) goto L_0x0048
            if (r4 == 0) goto L_0x0048
            java.lang.String r9 = r0.a(r3, r5)
            java.lang.String r3 = r0.a(r4, r5)
            r4 = 0
            if (r9 == 0) goto L_0x0053
            boolean r6 = r9.isEmpty()
            if (r6 != 0) goto L_0x0053
            if (r3 == 0) goto L_0x0053
            boolean r6 = r3.isEmpty()
            if (r6 != 0) goto L_0x0053
            com.tplink.libtputility.security.a r6 = new com.tplink.libtputility.security.a
            r6.<init>((java.lang.String) r9, (java.lang.String) r3)
            goto L_0x0054
        L_0x0048:
            r0.e(r9, r5)
            if (r3 != 0) goto L_0x004f
            if (r4 == 0) goto L_0x0052
        L_0x004f:
            r8.i(r10)
        L_0x0052:
            r4 = 1
        L_0x0053:
            r6 = r7
        L_0x0054:
            if (r6 != 0) goto L_0x0088
            com.tplink.libtputility.security.a r9 = new com.tplink.libtputility.security.a
            r9.<init>()
            java.lang.String r3 = r9.j()
            java.lang.String r3 = r0.b(r3, r5)
            java.lang.String r6 = r9.i()
            java.lang.String r0 = r0.b(r6, r5)
            if (r3 == 0) goto L_0x0089
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x0089
            if (r0 == 0) goto L_0x0089
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto L_0x0089
            if (r4 == 0) goto L_0x0080
            r8.Z(r10, r9)
        L_0x0080:
            r10.o(r1, r3)
            r10.o(r2, r0)
            r7 = r9
            goto L_0x0089
        L_0x0088:
            r7 = r6
        L_0x0089:
            if (r7 == 0) goto L_0x008d
            r8.f56935b = r7
        L_0x008d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.persistence.datastore.m.h(android.content.Context, androidx.datastore.preferences.core.MutablePreferences):void");
    }

    private void i(MutablePreferences mutablePreferences) {
        Iterator it2 = new ArrayList(mutablePreferences.a().entrySet()).iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (entry.getValue() instanceof String) {
                mutablePreferences.n((a.C0089a) entry.getKey());
            }
        }
    }

    public z<String> A(String str, String str2) {
        return x(str, str2).p2(str2).v1();
    }

    public void I(String str, Boolean bool) {
        J(str, bool).X0();
    }

    public i0<androidx.datastore.preferences.core.a> J(String str, Boolean bool) {
        return K(androidx.datastore.preferences.core.c.a(str), bool);
    }

    public void L(String str, Double d10) {
        M(str, d10).X0();
    }

    public i0<androidx.datastore.preferences.core.a> M(String str, Double d10) {
        return K(androidx.datastore.preferences.core.c.b(str), d10);
    }

    public void N(String str, Float f10) {
        O(str, f10).X0();
    }

    public i0<androidx.datastore.preferences.core.a> O(String str, Float f10) {
        return K(androidx.datastore.preferences.core.c.c(str), f10);
    }

    public void P(String str, Integer num) {
        Q(str, num).X0();
    }

    public i0<androidx.datastore.preferences.core.a> Q(String str, Integer num) {
        return K(androidx.datastore.preferences.core.c.d(str), num);
    }

    public void R(String str, Long l10) {
        S(str, l10).X0();
    }

    public i0<androidx.datastore.preferences.core.a> S(String str, Long l10) {
        return K(androidx.datastore.preferences.core.c.e(str), l10);
    }

    public void T(String str, String str2) {
        U(str, str2).X0();
    }

    public i0<androidx.datastore.preferences.core.a> U(String str, String str2) {
        if (this.f56935b != null && b.h(str)) {
            str = xd.a.r(str);
        }
        return i0.q0(androidx.datastore.preferences.core.c.f(str)).a0(new h(this, str2));
    }

    public void V(String str, Set<String> set) {
        W(str, set).X0();
    }

    public i0<androidx.datastore.preferences.core.a> W(String str, Set<String> set) {
        return K(androidx.datastore.preferences.core.c.g(str), set);
    }

    @Deprecated
    public boolean j(String str, boolean z10) {
        return ((Boolean) Y(k(str, z10), Boolean.valueOf(z10))).booleanValue();
    }

    public j<Boolean> k(String str, boolean z10) {
        return X(androidx.datastore.preferences.core.c.a(str), Boolean.valueOf(z10));
    }

    public z<Boolean> l(String str, boolean z10) {
        return k(str, z10).p2(Boolean.valueOf(z10)).v1();
    }

    @Deprecated
    public double m(String str, double d10) {
        return ((Double) Y(n(str, d10), Double.valueOf(d10))).doubleValue();
    }

    public j<Double> n(String str, double d10) {
        return X(androidx.datastore.preferences.core.c.b(str), Double.valueOf(d10));
    }

    @Deprecated
    public float o(String str, float f10) {
        return ((Float) Y(p(str, f10), Float.valueOf(f10))).floatValue();
    }

    public j<Float> p(String str, float f10) {
        return X(androidx.datastore.preferences.core.c.c(str), Float.valueOf(f10));
    }

    @Deprecated
    public int q(String str, int i10) {
        return ((Integer) Y(r(str, i10), Integer.valueOf(i10))).intValue();
    }

    public j<Integer> r(String str, int i10) {
        return X(androidx.datastore.preferences.core.c.d(str), Integer.valueOf(i10));
    }

    public z<Integer> s(String str, int i10) {
        return r(str, i10).p2(Integer.valueOf(i10)).v1();
    }

    @Deprecated
    public long t(String str, long j10) {
        return ((Long) Y(u(str, j10), Long.valueOf(j10))).longValue();
    }

    public j<Long> u(String str, long j10) {
        return X(androidx.datastore.preferences.core.c.e(str), Long.valueOf(j10));
    }

    public z<Long> v(String str, long j10) {
        return u(str, j10).p2(Long.valueOf(j10)).v1();
    }

    @Deprecated
    public String w(String str, String str2) {
        return (String) Y(x(str, str2), str2);
    }

    public j<String> x(String str, String str2) {
        if (this.f56935b != null && b.h(str)) {
            str = xd.a.r(str);
        }
        return X(androidx.datastore.preferences.core.c.f(str), str2).L3(new l(this, str2)).E4(str2);
    }

    public Set<String> y(String str) {
        return (Set) Y(z(str, Collections.emptySet()), Collections.emptySet());
    }

    public j<Set<String>> z(String str, Set<String> set) {
        return X(androidx.datastore.preferences.core.c.g(str), set);
    }
}

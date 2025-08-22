package kotlin.collections;

import gm.p;
import gm.q;
import gm.r;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032b\u0010\f\u001a^\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00018\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00020\u0004H\bø\u0001\u0000\u001a¹\u0001\u0010\u0012\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0016\b\u0003\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0011\u001a\u00028\u00032b\u0010\f\u001a^\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00018\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00020\u0004H\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a¿\u0001\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000326\u0010\u0015\u001a2\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u00142K\u0010\f\u001aG\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u0016H\bø\u0001\u0000\u001aÚ\u0001\u0010\u0018\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0016\b\u0003\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0011\u001a\u00028\u000326\u0010\u0015\u001a2\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u00142K\u0010\f\u001aG\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u0016H\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0001\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u000226\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u0014H\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0001\u0010\u001d\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0016\b\u0003\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0011\u001a\u00028\u00032\u0006\u0010\u001a\u001a\u00028\u000226\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u0014H\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0001\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u001f\"\b\b\u0001\u0010\u0000*\u00028\u0000\"\u0004\b\u0002\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00032K\u0010\f\u001aG\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00000\u0016H\bø\u0001\u0000\u001a¦\u0001\u0010!\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u001f\"\b\b\u0001\u0010\u0000*\u00028\u0000\"\u0004\b\u0002\u0010\u0001\"\u0016\b\u0003\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00000\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00032\u0006\u0010\u0011\u001a\u00028\u00032K\u0010\f\u001aG\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00000\u0016H\bø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001aK\u0010$\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0016\b\u0002\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0004\u0012\u00020#0\u000f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0011\u001a\u00028\u0002H\u0007¢\u0006\u0004\b$\u0010%\u0002\u0007\n\u0005\b20\u0001¨\u0006&"}, d2 = {"T", "K", "R", "Lkotlin/collections/f0;", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "key", "accumulator", "element", "", "first", "operation", "", "c", "", "M", "destination", "d", "(Lkotlin/collections/f0;Ljava/util/Map;Lgm/r;)Ljava/util/Map;", "Lkotlin/Function2;", "initialValueSelector", "Lkotlin/Function3;", "f", "h", "(Lkotlin/collections/f0;Ljava/util/Map;Lgm/p;Lgm/q;)Ljava/util/Map;", "initialValue", "g", "(Lkotlin/collections/f0;Ljava/lang/Object;Lgm/p;)Ljava/util/Map;", "i", "(Lkotlin/collections/f0;Ljava/util/Map;Ljava/lang/Object;Lgm/p;)Ljava/util/Map;", "S", "j", "k", "(Lkotlin/collections/f0;Ljava/util/Map;Lgm/q;)Ljava/util/Map;", "", "e", "(Lkotlin/collections/f0;Ljava/util/Map;)Ljava/util/Map;", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/GroupingKt")
class i0 extends h0 {
    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T, K, R> Map<K, R> c(@NotNull f0<T, ? extends K> f0Var, @NotNull r<? super K, ? super R, ? super T, ? super Boolean, ? extends R> rVar) {
        f0.p(f0Var, "<this>");
        f0.p(rVar, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> b10 = f0Var.b();
        while (b10.hasNext()) {
            T next = b10.next();
            Object a10 = f0Var.a(next);
            Object obj = linkedHashMap.get(a10);
            linkedHashMap.put(a10, rVar.invoke(a10, obj, next, Boolean.valueOf(obj == null && !linkedHashMap.containsKey(a10))));
        }
        return linkedHashMap;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T, K, R, M extends Map<? super K, R>> M d(@NotNull f0<T, ? extends K> f0Var, @NotNull M m10, @NotNull r<? super K, ? super R, ? super T, ? super Boolean, ? extends R> rVar) {
        f0.p(f0Var, "<this>");
        f0.p(m10, RtspHeaders.Values.DESTINATION);
        f0.p(rVar, "operation");
        Iterator<T> b10 = f0Var.b();
        while (b10.hasNext()) {
            T next = b10.next();
            Object a10 = f0Var.a(next);
            Object obj = m10.get(a10);
            m10.put(a10, rVar.invoke(a10, obj, next, Boolean.valueOf(obj == null && !m10.containsKey(a10))));
        }
        return m10;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T, K, M extends Map<? super K, Integer>> M e(@NotNull f0<T, ? extends K> f0Var, @NotNull M m10) {
        f0.p(f0Var, "<this>");
        f0.p(m10, RtspHeaders.Values.DESTINATION);
        Iterator<T> b10 = f0Var.b();
        while (b10.hasNext()) {
            Object a10 = f0Var.a(b10.next());
            Object obj = m10.get(a10);
            if (obj == null && !m10.containsKey(a10)) {
                obj = 0;
            }
            m10.put(a10, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return m10;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T, K, R> Map<K, R> f(@NotNull f0<T, ? extends K> f0Var, @NotNull p<? super K, ? super T, ? extends R> pVar, @NotNull q<? super K, ? super R, ? super T, ? extends R> qVar) {
        f0.p(f0Var, "<this>");
        f0.p(pVar, "initialValueSelector");
        f0.p(qVar, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> b10 = f0Var.b();
        while (b10.hasNext()) {
            T next = b10.next();
            Object a10 = f0Var.a(next);
            Object obj = linkedHashMap.get(a10);
            if (obj == null && !linkedHashMap.containsKey(a10)) {
                obj = pVar.invoke(a10, next);
            }
            linkedHashMap.put(a10, qVar.invoke(a10, obj, next));
        }
        return linkedHashMap;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T, K, R> Map<K, R> g(@NotNull f0<T, ? extends K> f0Var, R r10, @NotNull p<? super R, ? super T, ? extends R> pVar) {
        f0.p(f0Var, "<this>");
        f0.p(pVar, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> b10 = f0Var.b();
        while (b10.hasNext()) {
            T next = b10.next();
            Object a10 = f0Var.a(next);
            R r11 = linkedHashMap.get(a10);
            if (r11 == null && !linkedHashMap.containsKey(a10)) {
                r11 = r10;
            }
            linkedHashMap.put(a10, pVar.invoke(r11, next));
        }
        return linkedHashMap;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T, K, R, M extends Map<? super K, R>> M h(@NotNull f0<T, ? extends K> f0Var, @NotNull M m10, @NotNull p<? super K, ? super T, ? extends R> pVar, @NotNull q<? super K, ? super R, ? super T, ? extends R> qVar) {
        f0.p(f0Var, "<this>");
        f0.p(m10, RtspHeaders.Values.DESTINATION);
        f0.p(pVar, "initialValueSelector");
        f0.p(qVar, "operation");
        Iterator<T> b10 = f0Var.b();
        while (b10.hasNext()) {
            T next = b10.next();
            Object a10 = f0Var.a(next);
            Object obj = m10.get(a10);
            if (obj == null && !m10.containsKey(a10)) {
                obj = pVar.invoke(a10, next);
            }
            m10.put(a10, qVar.invoke(a10, obj, next));
        }
        return m10;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T, K, R, M extends Map<? super K, R>> M i(@NotNull f0<T, ? extends K> f0Var, @NotNull M m10, R r10, @NotNull p<? super R, ? super T, ? extends R> pVar) {
        f0.p(f0Var, "<this>");
        f0.p(m10, RtspHeaders.Values.DESTINATION);
        f0.p(pVar, "operation");
        Iterator<T> b10 = f0Var.b();
        while (b10.hasNext()) {
            T next = b10.next();
            Object a10 = f0Var.a(next);
            R r11 = m10.get(a10);
            if (r11 == null && !m10.containsKey(a10)) {
                r11 = r10;
            }
            m10.put(a10, pVar.invoke(r11, next));
        }
        return m10;
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [gm.q, java.lang.Object, gm.q<? super K, ? super S, ? super T, ? extends S>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @org.jetbrains.annotations.NotNull
    @kotlin.SinceKotlin(version = "1.1")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <S, T extends S, K> java.util.Map<K, S> j(@org.jetbrains.annotations.NotNull kotlin.collections.f0<T, ? extends K> r6, @org.jetbrains.annotations.NotNull gm.q<? super K, ? super S, ? super T, ? extends S> r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.f0.p(r7, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Iterator r1 = r6.b()
        L_0x0013:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x003b
            java.lang.Object r2 = r1.next()
            java.lang.Object r3 = r6.a(r2)
            java.lang.Object r4 = r0.get(r3)
            if (r4 != 0) goto L_0x002f
            boolean r5 = r0.containsKey(r3)
            if (r5 != 0) goto L_0x002f
            r5 = 1
            goto L_0x0030
        L_0x002f:
            r5 = 0
        L_0x0030:
            if (r5 == 0) goto L_0x0033
            goto L_0x0037
        L_0x0033:
            java.lang.Object r2 = r7.invoke(r3, r4, r2)
        L_0x0037:
            r0.put(r3, r2)
            goto L_0x0013
        L_0x003b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.i0.j(kotlin.collections.f0, gm.q):java.util.Map");
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [gm.q, java.lang.Object, gm.q<? super K, ? super S, ? super T, ? extends S>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @org.jetbrains.annotations.NotNull
    @kotlin.SinceKotlin(version = "1.1")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <S, T extends S, K, M extends java.util.Map<? super K, S>> M k(@org.jetbrains.annotations.NotNull kotlin.collections.f0<T, ? extends K> r5, @org.jetbrains.annotations.NotNull M r6, @org.jetbrains.annotations.NotNull gm.q<? super K, ? super S, ? super T, ? extends S> r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r5, r0)
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.f0.p(r7, r0)
            java.util.Iterator r0 = r5.b()
        L_0x0013:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x003b
            java.lang.Object r1 = r0.next()
            java.lang.Object r2 = r5.a(r1)
            java.lang.Object r3 = r6.get(r2)
            if (r3 != 0) goto L_0x002f
            boolean r4 = r6.containsKey(r2)
            if (r4 != 0) goto L_0x002f
            r4 = 1
            goto L_0x0030
        L_0x002f:
            r4 = 0
        L_0x0030:
            if (r4 == 0) goto L_0x0033
            goto L_0x0037
        L_0x0033:
            java.lang.Object r1 = r7.invoke(r2, r3, r1)
        L_0x0037:
            r6.put(r2, r1)
            goto L_0x0013
        L_0x003b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.i0.k(kotlin.collections.f0, java.util.Map, gm.q):java.util.Map");
    }
}

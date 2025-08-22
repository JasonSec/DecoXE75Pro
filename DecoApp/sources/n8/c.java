package n8;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import b7.a;
import com.tplink.apps.data.security.homeshield.model.g;
import com.tplink.apps.data.security.homeshield.model.h;
import com.tplink.apps.data.security.homeshield.model.i;
import com.tplink.apps.data.security.homeshield.model.p;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.c;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

public class c {

    /* renamed from: m  reason: collision with root package name */
    private static final List<String> f48905m;

    /* renamed from: n  reason: collision with root package name */
    private static final List<String> f48906n;

    /* renamed from: a  reason: collision with root package name */
    private String f48907a;

    /* renamed from: b  reason: collision with root package name */
    private String f48908b;

    /* renamed from: c  reason: collision with root package name */
    private String f48909c;

    /* renamed from: d  reason: collision with root package name */
    private List<p> f48910d;

    /* renamed from: e  reason: collision with root package name */
    private String f48911e;

    /* renamed from: f  reason: collision with root package name */
    private String f48912f;

    /* renamed from: g  reason: collision with root package name */
    private i f48913g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f48914h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f48915i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f48916j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f48917k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f48918l;

    static {
        ArrayList arrayList = new ArrayList();
        f48905m = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f48906n = arrayList2;
        arrayList.add("wireless_encryption");
        arrayList.add("wifi_password");
        arrayList.add("wireless_encryption_6g");
        arrayList.add("wifi_password_6g");
        arrayList.add("wireless_encryption_mlo");
        arrayList.add("wifi_password_mlo");
        arrayList.add("wireless_encryption_iot");
        arrayList.add("wifi_password_iot");
        arrayList.add("guest_network");
        arrayList.add("guest_network_6g");
        arrayList.add("multi_ssid");
        arrayList2.add("firmware_ver");
        arrayList2.add("wan_web_access");
        arrayList2.add("wan_ping");
        arrayList2.add("port_forwarding");
        arrayList2.add("virtual_server");
        arrayList2.add("port_trigger");
        arrayList2.add("upnp");
        arrayList2.add("dmz");
    }

    public c(i iVar) {
        this.f48914h = false;
        this.f48915i = false;
        this.f48916j = false;
        this.f48917k = true;
        this.f48918l = true;
        this.f48913g = iVar;
    }

    public c(String str, String str2) {
        this.f48914h = false;
        this.f48915i = false;
        this.f48916j = false;
        this.f48917k = true;
        this.f48918l = true;
        this.f48907a = str;
        this.f48908b = str2;
    }

    public c(String str, String str2, String str3) {
        this.f48914h = false;
        this.f48915i = false;
        this.f48916j = false;
        this.f48917k = true;
        this.f48918l = true;
        this.f48907a = str;
        this.f48908b = str2;
        this.f48909c = str3;
    }

    public c(String str, String str2, String str3, boolean z10) {
        this.f48914h = false;
        this.f48915i = false;
        this.f48916j = false;
        this.f48917k = true;
        this.f48907a = str;
        this.f48908b = str2;
        this.f48909c = str3;
        this.f48918l = z10;
    }

    public c(String str, String str2, List<p> list) {
        this.f48914h = false;
        this.f48915i = false;
        this.f48916j = false;
        this.f48917k = true;
        this.f48918l = true;
        this.f48907a = str;
        this.f48908b = str2;
        this.f48910d = list;
    }

    public c(String str, String str2, boolean z10) {
        this.f48914h = false;
        this.f48915i = false;
        this.f48916j = false;
        this.f48917k = true;
        this.f48918l = true;
        this.f48907a = str;
        this.f48908b = str2;
        if ("dmz".equals(str)) {
            this.f48916j = z10;
        } else if ("port_forwarding".equals(str)) {
            this.f48917k = z10;
        } else if ("wifi_password".equals(str)) {
            this.f48918l = z10;
        }
    }

    public c(String str, String str2, boolean z10, boolean z11) {
        this.f48916j = false;
        this.f48917k = true;
        this.f48918l = true;
        this.f48907a = str;
        this.f48908b = str2;
        this.f48914h = z10;
        this.f48915i = z11;
    }

    public c(String str, String str2, boolean z10, boolean z11, boolean z12) {
        this.f48916j = false;
        this.f48917k = true;
        this.f48907a = str;
        this.f48908b = str2;
        this.f48914h = z10;
        this.f48915i = z11;
        this.f48918l = z12;
    }

    /* JADX WARNING: Removed duplicated region for block: B:80:0x01db  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<n8.c> A(com.tplink.apps.data.security.homeshield.model.g r20, java.util.List<java.lang.String> r21, boolean r22, boolean r23, boolean r24) {
        /*
            r8 = r20
            r9 = r21
            r10 = r24
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            if (r8 == 0) goto L_0x0239
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            java.util.List r1 = r20.q()
            java.lang.String r3 = "wireless_encryption_6g"
            java.lang.String r4 = "wireless_encryption"
            r6 = 0
            if (r1 == 0) goto L_0x006f
            boolean r7 = r1.isEmpty()
            if (r7 != 0) goto L_0x006f
            java.util.Iterator r1 = r1.iterator()
            r7 = 0
        L_0x0028:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto L_0x006d
            java.lang.Object r12 = r1.next()
            com.tplink.apps.data.security.homeshield.model.p r12 = (com.tplink.apps.data.security.homeshield.model.p) r12
            if (r12 == 0) goto L_0x0028
            java.lang.String r13 = r12.h()
            if (r13 != 0) goto L_0x003d
            goto L_0x0028
        L_0x003d:
            java.lang.String r13 = r12.h()
            java.lang.String r14 = "6G"
            boolean r13 = r13.contains(r14)
            if (r13 == 0) goto L_0x005f
            if (r7 != 0) goto L_0x0054
            boolean r6 = r12.i()
            if (r6 == 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r6 = 0
            goto L_0x0055
        L_0x0054:
            r6 = 1
        L_0x0055:
            java.lang.String r7 = r12.j()
            r0.put(r3, r7)
            r7 = r6
            r6 = r12
            goto L_0x0028
        L_0x005f:
            boolean r13 = r12.i()
            if (r13 == 0) goto L_0x0028
            java.lang.String r12 = r12.j()
            L(r0, r4, r12)
            goto L_0x0028
        L_0x006d:
            r12 = r7
            goto L_0x0070
        L_0x006f:
            r12 = 0
        L_0x0070:
            java.util.List r1 = r20.k()
            java.lang.String r7 = "wireless_encryption_mlo"
            if (r1 == 0) goto L_0x00a1
            boolean r13 = r1.isEmpty()
            if (r13 != 0) goto L_0x00a1
            java.util.Iterator r1 = r1.iterator()
            r13 = 0
        L_0x0083:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L_0x00a2
            java.lang.Object r14 = r1.next()
            com.tplink.apps.data.security.homeshield.model.p r14 = (com.tplink.apps.data.security.homeshield.model.p) r14
            boolean r15 = r14.i()
            if (r15 == 0) goto L_0x0083
            boolean r13 = r14.i()
            java.lang.String r14 = r14.j()
            L(r0, r7, r14)
            goto L_0x0083
        L_0x00a1:
            r13 = 0
        L_0x00a2:
            java.util.List r1 = r20.j()
            java.lang.String r14 = "wireless_encryption_iot"
            if (r1 == 0) goto L_0x00d3
            boolean r15 = r1.isEmpty()
            if (r15 != 0) goto L_0x00d3
            java.util.Iterator r1 = r1.iterator()
            r15 = 0
        L_0x00b5:
            boolean r16 = r1.hasNext()
            if (r16 == 0) goto L_0x00d4
            java.lang.Object r16 = r1.next()
            com.tplink.apps.data.security.homeshield.model.p r16 = (com.tplink.apps.data.security.homeshield.model.p) r16
            boolean r17 = r16.i()
            if (r17 == 0) goto L_0x00b5
            boolean r15 = r16.i()
            java.lang.String r2 = r16.j()
            L(r0, r14, r2)
            goto L_0x00b5
        L_0x00d3:
            r15 = 0
        L_0x00d4:
            boolean r1 = r9.contains(r4)
            if (r1 == 0) goto L_0x00ec
            java.lang.Object r1 = r0.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            n8.c r2 = new n8.c
            java.lang.String r5 = p(r8, r1)
            r2.<init>((java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r1, (boolean) r10)
            r11.add(r2)
        L_0x00ec:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r1 = r20.l()
            java.lang.String r4 = "wifi_password"
            java.lang.String r2 = "abort"
            if (r1 == 0) goto L_0x0187
            java.util.List r1 = r20.l()
            r5.addAll(r1)
            boolean r1 = r9.contains(r3)
            if (r1 == 0) goto L_0x0130
            if (r12 == 0) goto L_0x0130
            java.lang.Object r1 = r0.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            r18 = r5
            n8.c r5 = new n8.c
            r19 = r12
            r8 = 0
            java.lang.String r12 = n(r1, r8)
            r5.<init>((java.lang.String) r3, (java.lang.String) r12, (java.lang.String) r1)
            r11.add(r5)
            n8.c r1 = new n8.c
            java.lang.String r3 = "wifi_password_6g"
            java.util.List r5 = java.util.Collections.singletonList(r6)
            r1.<init>((java.lang.String) r3, (java.lang.String) r2, (java.util.List<com.tplink.apps.data.security.homeshield.model.p>) r5)
            r11.add(r1)
            goto L_0x0134
        L_0x0130:
            r18 = r5
            r19 = r12
        L_0x0134:
            boolean r1 = r9.contains(r14)
            if (r1 == 0) goto L_0x015d
            if (r15 == 0) goto L_0x015d
            java.lang.Object r1 = r0.get(r14)
            java.lang.String r1 = (java.lang.String) r1
            n8.c r3 = new n8.c
            r5 = 1
            java.lang.String r5 = n(r1, r5)
            r3.<init>((java.lang.String) r14, (java.lang.String) r5, (java.lang.String) r1)
            r11.add(r3)
            n8.c r1 = new n8.c
            java.lang.String r3 = "wifi_password_iot"
            java.util.List r5 = r20.j()
            r1.<init>((java.lang.String) r3, (java.lang.String) r2, (java.util.List<com.tplink.apps.data.security.homeshield.model.p>) r5)
            r11.add(r1)
        L_0x015d:
            boolean r1 = r9.contains(r7)
            if (r1 == 0) goto L_0x01ce
            if (r13 == 0) goto L_0x01ce
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            n8.c r1 = new n8.c
            r3 = 0
            java.lang.String r3 = n(r0, r3)
            r1.<init>((java.lang.String) r7, (java.lang.String) r3, (java.lang.String) r0)
            r11.add(r1)
            n8.c r0 = new n8.c
            java.lang.String r1 = "wifi_password_mlo"
            java.util.List r3 = r20.k()
            r0.<init>((java.lang.String) r1, (java.lang.String) r2, (java.util.List<com.tplink.apps.data.security.homeshield.model.p>) r3)
            r11.add(r0)
            goto L_0x01ce
        L_0x0187:
            r18 = r5
            r19 = r12
            n8.c r0 = new n8.c
            java.lang.String r6 = "checking"
            r0.<init>((java.lang.String) r4, (java.lang.String) r6, (boolean) r10)
            boolean r1 = r20.s()
            if (r1 == 0) goto L_0x019b
            r0.I(r2)
        L_0x019b:
            r11.add(r0)
            java.lang.String r0 = "guest_network"
            boolean r0 = r9.contains(r0)
            if (r0 == 0) goto L_0x01ce
            n8.c r7 = new n8.c
            java.lang.String r1 = "guest_network"
            java.lang.String r3 = "checking"
            boolean r5 = D(r20)
            r0 = r7
            r8 = r2
            r2 = r3
            r3 = r22
            r12 = r4
            r4 = r5
            r13 = r18
            r5 = r24
            r0.<init>(r1, r2, r3, r4, r5)
            boolean r0 = r20.s()
            if (r0 == 0) goto L_0x01c6
            r2 = r8
            goto L_0x01c7
        L_0x01c6:
            r2 = r6
        L_0x01c7:
            r7.I(r2)
            r11.add(r7)
            goto L_0x01d1
        L_0x01ce:
            r12 = r4
            r13 = r18
        L_0x01d1:
            java.util.Iterator r8 = r13.iterator()
        L_0x01d5:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x0239
            java.lang.Object r0 = r8.next()
            r3 = r0
            com.tplink.apps.data.security.homeshield.model.h r3 = (com.tplink.apps.data.security.homeshield.model.h) r3
            java.lang.String r0 = r3.f()
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L_0x020a
            n8.c r0 = new n8.c
            java.lang.String r1 = r3.f()
            java.lang.String r2 = r3.e()
            r0.<init>((java.lang.String) r1, (java.lang.String) r2, (boolean) r10)
            java.util.List r1 = r20.q()
            r13 = r23
            java.util.List r1 = a(r1, r13)
            r0.H(r1)
            r11.add(r0)
            goto L_0x020c
        L_0x020a:
            r13 = r23
        L_0x020c:
            java.lang.String r0 = "multi_ssid"
            java.lang.String r1 = r3.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0228
            n8.c r0 = new n8.c
            java.lang.String r1 = r3.f()
            java.lang.String r2 = r3.e()
            r0.<init>(r1, r2)
            r11.add(r0)
        L_0x0228:
            r0 = r11
            r1 = r21
            r2 = r20
            r4 = r19
            r5 = r22
            r6 = r23
            r7 = r24
            b(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x01d5
        L_0x0239:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.c.A(com.tplink.apps.data.security.homeshield.model.g, java.util.List, boolean, boolean, boolean):java.util.List");
    }

    private static boolean D(g gVar) {
        return (gVar == null || gVar.i() == null || gVar.i().isEmpty()) ? false : true;
    }

    private static void L(TreeMap<String, String> treeMap, String str, @Nullable String str2) {
        String str3 = "none";
        if (str2 == null) {
            str2 = str3;
        }
        if (treeMap.containsKey(str)) {
            String str4 = treeMap.get(str);
            if (str4 != null) {
                str3 = str4;
            }
            if (m(str2) >= m(str3)) {
                return;
            }
        }
        treeMap.put(str, str2);
    }

    private static List<p> a(List<p> list, boolean z10) {
        if (!z10) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (p next : list) {
                if (!(next == null || next.h() == null || next.h().contains("6G"))) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    private static void b(List<c> list, List<String> list2, g gVar, h hVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        c cVar;
        List<c> list3 = list;
        List<String> list4 = list2;
        c cVar2 = null;
        if (!"guest_network".equals(hVar.f()) || !list2.contains(hVar.f())) {
            cVar = null;
        } else {
            cVar = new c(hVar.f(), hVar.e(), z11, D(gVar), z13);
        }
        if ("guest_network_6g".equals(hVar.f()) && list2.contains(hVar.f()) && z10) {
            cVar2 = new c("guest_network_6g", hVar.e());
        }
        List<p> i10 = gVar.i();
        if (D(gVar) && i10 != null) {
            if ("guest_network".equals(hVar.f()) && list2.contains(hVar.f())) {
                List<p> a10 = a(i10, z12);
                c cVar3 = new c("guest_network", hVar.e(), z11, true, z13);
                cVar3.H(a10);
                cVar3.I(o(a10));
                cVar = cVar3;
            }
            Iterator<p> it2 = i10.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                p next = it2.next();
                if (next != null) {
                    if (next.h() != null) {
                        if (next.h().contains("6G") && "guest_network_6g".equals(hVar.f()) && list2.contains(hVar.f()) && z10) {
                            cVar2 = new c("guest_network_6g", hVar.e(), z11, true);
                            cVar2.H(Collections.singletonList(next));
                            cVar2.I(o(Collections.singletonList(next)));
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                boolean z14 = z11;
            }
        }
        if (cVar != null) {
            list.add(cVar);
        }
        if (cVar2 != null) {
            list.add(cVar2);
        }
    }

    private String l(Context context) {
        int i10;
        String str = this.f48909c;
        if (str == null) {
            return "";
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1020489334:
                if (str.equals("wpa3+wpa2")) {
                    c10 = 0;
                    break;
                }
                break;
            case 110461:
                if (str.equals("owe")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3655818:
                if (str.equals("wpa2")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3655819:
                if (str.equals("wpa3")) {
                    c10 = 4;
                    break;
                }
                break;
            case 381799463:
                if (str.equals("wpa2+wpa")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i10 = c.k.wireless_encryption_simple_wpa3_wpa2;
                break;
            case 1:
                i10 = c.k.wireless_encryption_simple_owe;
                break;
            case 2:
                i10 = c.k.wireless_encryption_simple_none;
                break;
            case 3:
                i10 = c.k.wireless_encryption_simple_wpa2;
                break;
            case 4:
                i10 = c.k.wireless_encryption_simple_wpa3;
                break;
            case 5:
                i10 = c.k.wireless_encryption_simple_wpa2_wpa;
                break;
            default:
                return "";
        }
        return context.getString(i10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int m(java.lang.String r5) {
        /*
            int r0 = r5.hashCode()
            r1 = 0
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1020489334: goto L_0x003e;
                case 110461: goto L_0x0034;
                case 3387192: goto L_0x002a;
                case 3655818: goto L_0x0020;
                case 3655819: goto L_0x0016;
                case 381799463: goto L_0x000c;
                default: goto L_0x000b;
            }
        L_0x000b:
            goto L_0x0048
        L_0x000c:
            java.lang.String r0 = "wpa2+wpa"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0048
            r5 = r1
            goto L_0x0049
        L_0x0016:
            java.lang.String r0 = "wpa3"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0048
            r5 = r3
            goto L_0x0049
        L_0x0020:
            java.lang.String r0 = "wpa2"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0048
            r5 = r4
            goto L_0x0049
        L_0x002a:
            java.lang.String r0 = "none"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0048
            r5 = 4
            goto L_0x0049
        L_0x0034:
            java.lang.String r0 = "owe"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0048
            r5 = 5
            goto L_0x0049
        L_0x003e:
            java.lang.String r0 = "wpa3+wpa2"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0048
            r5 = r2
            goto L_0x0049
        L_0x0048:
            r5 = -1
        L_0x0049:
            if (r5 == 0) goto L_0x0053
            if (r5 == r4) goto L_0x0052
            if (r5 == r3) goto L_0x0052
            if (r5 == r2) goto L_0x0052
            return r1
        L_0x0052:
            return r3
        L_0x0053:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.c.m(java.lang.String):int");
    }

    private static String n(String str, boolean z10) {
        if (str == null) {
            return "unknown";
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1020489334:
                if (str.equals("wpa3+wpa2")) {
                    c10 = 0;
                    break;
                }
                break;
            case 110461:
                if (str.equals("owe")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3655818:
                if (str.equals("wpa2")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3655819:
                if (str.equals("wpa3")) {
                    c10 = 4;
                    break;
                }
                break;
            case 381799463:
                if (str.equals("wpa2+wpa")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 3:
            case 4:
                return "safe";
            case 1:
            case 2:
                return "unsafe";
            case 5:
                return z10 ? "safe" : "unsafe";
            default:
                return "unknown";
        }
    }

    private static String o(List<p> list) {
        if (list == null || list.isEmpty()) {
            return "unknown";
        }
        for (p next : list) {
            if (next != null && next.i()) {
                return n(next.j(), true);
            }
        }
        return "safe";
    }

    private static String p(g gVar, String str) {
        return gVar.q() == null ? "scanning".equals(gVar.n()) ? "checking" : "waiting".equals(gVar.n()) ? "waiting" : "abort".equals(gVar.n()) ? "abort" : "unknown" : n(str, false);
    }

    public static List<c> r(g gVar, List<String> list, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (!(gVar == null || gVar.l() == null)) {
            for (h hVar : new ArrayList(gVar.l())) {
                if (!"wifi_password".equals(hVar.f()) && !"guest_network".equals(hVar.f()) && list.contains(hVar.f())) {
                    arrayList.add("dmz".equals(hVar.f()) ? new c(hVar.f(), hVar.e(), z10) : "port_forwarding".equals(hVar.f()) ? new c(hVar.f(), hVar.e(), z11) : new c(hVar.f(), hVar.e()));
                }
            }
        }
        if (arrayList.isEmpty()) {
            for (String cVar : list) {
                c cVar2 = new c(cVar, "checking");
                if (gVar != null && gVar.s()) {
                    cVar2.I("abort");
                }
                arrayList.add(cVar2);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String t(android.content.Context r7) {
        /*
            r6 = this;
            java.lang.String r0 = r6.f48907a
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0007
            return r1
        L_0x0007:
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = 1
            r4 = 0
            r5 = -1
            switch(r2) {
                case -1599450093: goto L_0x00c5;
                case -1599446347: goto L_0x00ba;
                case -1448440124: goto L_0x00af;
                case -1255126167: goto L_0x00a4;
                case -638425979: goto L_0x0099;
                case -425387273: goto L_0x008e;
                case 99601: goto L_0x0083;
                case 182441194: goto L_0x0078;
                case 369925613: goto L_0x006a;
                case 529782471: goto L_0x005c;
                case 697948959: goto L_0x004e;
                case 838566906: goto L_0x0040;
                case 1056781900: goto L_0x0032;
                case 1249592001: goto L_0x0024;
                case 1461020027: goto L_0x0016;
                default: goto L_0x0014;
            }
        L_0x0014:
            goto L_0x00cf
        L_0x0016:
            java.lang.String r2 = "port_forwarding"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0020
            goto L_0x00cf
        L_0x0020:
            r5 = 14
            goto L_0x00cf
        L_0x0024:
            java.lang.String r2 = "multi_ssid"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x002e
            goto L_0x00cf
        L_0x002e:
            r5 = 13
            goto L_0x00cf
        L_0x0032:
            java.lang.String r2 = "wireless_encryption_6g"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x003c
            goto L_0x00cf
        L_0x003c:
            r5 = 12
            goto L_0x00cf
        L_0x0040:
            java.lang.String r2 = "port_trigger"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x004a
            goto L_0x00cf
        L_0x004a:
            r5 = 11
            goto L_0x00cf
        L_0x004e:
            java.lang.String r2 = "firmware_ver"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0058
            goto L_0x00cf
        L_0x0058:
            r5 = 10
            goto L_0x00cf
        L_0x005c:
            java.lang.String r2 = "guest_network"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0066
            goto L_0x00cf
        L_0x0066:
            r5 = 9
            goto L_0x00cf
        L_0x006a:
            java.lang.String r2 = "wan_ping"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0074
            goto L_0x00cf
        L_0x0074:
            r5 = 8
            goto L_0x00cf
        L_0x0078:
            java.lang.String r2 = "wan_web_access"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0081
            goto L_0x00cf
        L_0x0081:
            r5 = 7
            goto L_0x00cf
        L_0x0083:
            java.lang.String r2 = "dmz"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x008c
            goto L_0x00cf
        L_0x008c:
            r5 = 6
            goto L_0x00cf
        L_0x008e:
            java.lang.String r2 = "virtual_server"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0097
            goto L_0x00cf
        L_0x0097:
            r5 = 5
            goto L_0x00cf
        L_0x0099:
            java.lang.String r2 = "wifi_password"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00a2
            goto L_0x00cf
        L_0x00a2:
            r5 = 4
            goto L_0x00cf
        L_0x00a4:
            java.lang.String r2 = "guest_network_6g"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00ad
            goto L_0x00cf
        L_0x00ad:
            r5 = 3
            goto L_0x00cf
        L_0x00af:
            java.lang.String r2 = "wireless_encryption"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00b8
            goto L_0x00cf
        L_0x00b8:
            r5 = 2
            goto L_0x00cf
        L_0x00ba:
            java.lang.String r2 = "wireless_encryption_mlo"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00c3
            goto L_0x00cf
        L_0x00c3:
            r5 = r3
            goto L_0x00cf
        L_0x00c5:
            java.lang.String r2 = "wireless_encryption_iot"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00ce
            goto L_0x00cf
        L_0x00ce:
            r5 = r4
        L_0x00cf:
            switch(r5) {
                case 0: goto L_0x00fc;
                case 1: goto L_0x00fc;
                case 2: goto L_0x00fc;
                case 3: goto L_0x00e0;
                case 4: goto L_0x00dd;
                case 5: goto L_0x00da;
                case 6: goto L_0x00da;
                case 7: goto L_0x00da;
                case 8: goto L_0x00da;
                case 9: goto L_0x00e0;
                case 10: goto L_0x00d3;
                case 11: goto L_0x00da;
                case 12: goto L_0x00fc;
                case 13: goto L_0x00da;
                case 14: goto L_0x00da;
                default: goto L_0x00d2;
            }
        L_0x00d2:
            return r1
        L_0x00d3:
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_firmware_version_safe_content
        L_0x00d5:
            java.lang.String r7 = r7.getString(r0)
            return r7
        L_0x00da:
            int r0 = com.tplink.apps.design.c.k.common_disabled
            goto L_0x00d5
        L_0x00dd:
            int r0 = com.tplink.apps.design.c.k.homecare_scan_pwd_strength_result_high
            goto L_0x00d5
        L_0x00e0:
            boolean r0 = r6.f48915i
            if (r0 == 0) goto L_0x00da
            java.util.List<com.tplink.apps.data.security.homeshield.model.p> r0 = r6.f48910d
            if (r0 == 0) goto L_0x00da
            com.tplink.apps.data.security.homeshield.model.p r0 = r6.z()
            if (r0 == 0) goto L_0x00f5
            boolean r0 = r0.i()
            if (r0 == 0) goto L_0x00f5
            goto L_0x00f6
        L_0x00f5:
            r3 = r4
        L_0x00f6:
            if (r3 != 0) goto L_0x00f9
            goto L_0x00da
        L_0x00f9:
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_guest_network_safe_encrypt_content
            goto L_0x00d5
        L_0x00fc:
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_wireless_encryption_safe_content
            goto L_0x00d5
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.c.t(android.content.Context):java.lang.String");
    }

    private String y(Context context) {
        int i10;
        String str = this.f48907a;
        if (str == null) {
            return "";
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1599450093:
                if (str.equals("wireless_encryption_iot")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1599446347:
                if (str.equals("wireless_encryption_mlo")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1448440124:
                if (str.equals("wireless_encryption")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1255126167:
                if (str.equals("guest_network_6g")) {
                    c10 = 3;
                    break;
                }
                break;
            case -638425979:
                if (str.equals("wifi_password")) {
                    c10 = 4;
                    break;
                }
                break;
            case -425387273:
                if (str.equals("virtual_server")) {
                    c10 = 5;
                    break;
                }
                break;
            case 99601:
                if (str.equals("dmz")) {
                    c10 = 6;
                    break;
                }
                break;
            case 182441194:
                if (str.equals("wan_web_access")) {
                    c10 = 7;
                    break;
                }
                break;
            case 369925613:
                if (str.equals("wan_ping")) {
                    c10 = 8;
                    break;
                }
                break;
            case 529782471:
                if (str.equals("guest_network")) {
                    c10 = 9;
                    break;
                }
                break;
            case 697948959:
                if (str.equals("firmware_ver")) {
                    c10 = 10;
                    break;
                }
                break;
            case 838566906:
                if (str.equals("port_trigger")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1056781900:
                if (str.equals("wireless_encryption_6g")) {
                    c10 = 12;
                    break;
                }
                break;
            case 1249592001:
                if (str.equals("multi_ssid")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 1461020027:
                if (str.equals("port_forwarding")) {
                    c10 = 14;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
            case 12:
                if ("none".equals(this.f48909c)) {
                    return context.getString(c.f.security_scan_wireless_encryption_unsafe_content_none);
                }
                return context.getString(c.f.security_scan_wireless_encryption_unsafe_content_add, new Object[]{l(context)});
            case 3:
            case 9:
                return context.getString(this.f48915i ? c.f.security_scan_guest_network_unsafe_no_password_content : c.f.security_scan_guest_network_unsafe_content);
            case 4:
                i10 = c.k.network_client_signal_weak;
                break;
            case 5:
            case 14:
                return context.getString(this.f48917k ? c.f.security_scan_guest_network_unsafe_content : c.f.security_scan_port_forwarding_unsafe_content);
            case 6:
                return context.getString(this.f48916j ? c.f.security_scan_guest_network_unsafe_content : c.f.security_scan_dmz_unsafe_content);
            case 7:
                i10 = c.f.security_scan_wan_web_access_unsafe_content;
                break;
            case 8:
                i10 = c.f.security_scan_wan_ping_unsafe_content;
                break;
            case 10:
                i10 = c.f.security_scan_firmware_version_unsafe_content;
                break;
            case 11:
                i10 = c.f.security_scan_port_trigger_unsafe_content;
                break;
            case 13:
                i10 = c.f.security_scan_multi_ssid_unsafe_content;
                break;
            default:
                return "";
        }
        return context.getString(i10);
    }

    private p z() {
        List<p> list = this.f48910d;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (p next : this.f48910d) {
            if (next.i()) {
                return next;
            }
        }
        return this.f48910d.get(0);
    }

    public String B() {
        return this.f48909c;
    }

    public int C() {
        String str = this.f48907a;
        if (str == null) {
            return -1;
        }
        List<String> list = f48905m;
        if (list.contains(str)) {
            return list.indexOf(this.f48907a);
        }
        return -1;
    }

    public void E(i iVar) {
        this.f48913g = iVar;
    }

    public void F(String str) {
        this.f48911e = str;
    }

    public void G(String str) {
        this.f48912f = str;
    }

    public void H(List<p> list) {
        this.f48910d = list;
    }

    public void I(String str) {
        this.f48908b = str;
    }

    public void J(String str) {
        this.f48907a = str;
    }

    public void K(String str) {
        this.f48909c = str;
    }

    public String c() {
        return TextUtils.isEmpty(h()) ? u().i() : h();
    }

    public int d() {
        i iVar = this.f48913g;
        if (iVar == null || iVar.j() == null) {
            return -1;
        }
        String f10 = this.f48913g.j().f();
        f10.hashCode();
        if (!f10.equals("medium")) {
            return !f10.equals("high") ? 3 : 2;
        }
        return 1;
    }

    public int e() {
        return a.c(k());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String f(android.content.Context r7) {
        /*
            r6 = this;
            java.lang.String r0 = r6.f48907a
            if (r0 == 0) goto L_0x0074
            java.lang.String r0 = r6.f48908b
            if (r0 != 0) goto L_0x000a
            goto L_0x0074
        L_0x000a:
            int r1 = r0.hashCode()
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r1) {
                case -840246874: goto L_0x0048;
                case -284840886: goto L_0x003e;
                case 3522445: goto L_0x0034;
                case 92611376: goto L_0x002a;
                case 1116313165: goto L_0x0020;
                case 1536898522: goto L_0x0016;
                default: goto L_0x0015;
            }
        L_0x0015:
            goto L_0x0052
        L_0x0016:
            java.lang.String r1 = "checking"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0052
            r0 = 0
            goto L_0x0053
        L_0x0020:
            java.lang.String r1 = "waiting"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0052
            r0 = r5
            goto L_0x0053
        L_0x002a:
            java.lang.String r1 = "abort"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0052
            r0 = 5
            goto L_0x0053
        L_0x0034:
            java.lang.String r1 = "safe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0052
            r0 = r4
            goto L_0x0053
        L_0x003e:
            java.lang.String r1 = "unknown"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0052
            r0 = r2
            goto L_0x0053
        L_0x0048:
            java.lang.String r1 = "unsafe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0052
            r0 = r3
            goto L_0x0053
        L_0x0052:
            r0 = -1
        L_0x0053:
            if (r0 == 0) goto L_0x0071
            if (r0 == r5) goto L_0x0071
            if (r0 == r4) goto L_0x006c
            if (r0 == r3) goto L_0x0067
            if (r0 == r2) goto L_0x0064
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_to_be_detect
        L_0x005f:
            java.lang.String r7 = r7.getString(r0)
            return r7
        L_0x0064:
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_failed_to_detect
            goto L_0x005f
        L_0x0067:
            java.lang.String r7 = r6.y(r7)
            return r7
        L_0x006c:
            java.lang.String r7 = r6.t(r7)
            return r7
        L_0x0071:
            int r0 = com.tplink.apps.design.c.k.homecare_scan_detecting
            goto L_0x005f
        L_0x0074:
            java.lang.String r7 = ""
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.c.f(android.content.Context):java.lang.String");
    }

    public String g(Context context) {
        int i10;
        String str = this.f48907a;
        if (str == null) {
            return "";
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1599450093:
                if (str.equals("wireless_encryption_iot")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1599446347:
                if (str.equals("wireless_encryption_mlo")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1448440124:
                if (str.equals("wireless_encryption")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1255126167:
                if (str.equals("guest_network_6g")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1233060629:
                if (str.equals("wifi_password_6g")) {
                    c10 = 4;
                    break;
                }
                break;
            case -638425979:
                if (str.equals("wifi_password")) {
                    c10 = 5;
                    break;
                }
                break;
            case -425387273:
                if (str.equals("virtual_server")) {
                    c10 = 6;
                    break;
                }
                break;
            case 99601:
                if (str.equals("dmz")) {
                    c10 = 7;
                    break;
                }
                break;
            case 182441194:
                if (str.equals("wan_web_access")) {
                    c10 = 8;
                    break;
                }
                break;
            case 369925613:
                if (str.equals("wan_ping")) {
                    c10 = 9;
                    break;
                }
                break;
            case 429875540:
                if (str.equals("wifi_password_iot")) {
                    c10 = 10;
                    break;
                }
                break;
            case 429879286:
                if (str.equals("wifi_password_mlo")) {
                    c10 = 11;
                    break;
                }
                break;
            case 529782471:
                if (str.equals("guest_network")) {
                    c10 = 12;
                    break;
                }
                break;
            case 697948959:
                if (str.equals("firmware_ver")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 838566906:
                if (str.equals("port_trigger")) {
                    c10 = 14;
                    break;
                }
                break;
            case 1056781900:
                if (str.equals("wireless_encryption_6g")) {
                    c10 = 15;
                    break;
                }
                break;
            case 1249592001:
                if (str.equals("multi_ssid")) {
                    c10 = 16;
                    break;
                }
                break;
            case 1461020027:
                if (str.equals("port_forwarding")) {
                    c10 = 17;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
            case 15:
                String str2 = this.f48909c;
                if (str2 != null && !"none".equals(str2)) {
                    i10 = c.f.security_scan_wifi_encryption_detail;
                    break;
                } else {
                    i10 = c.f.security_scan_wifi_encryption_detail_none;
                    break;
                }
            case 3:
            case 12:
                return context.getString(this.f48915i ? c.f.security_scan_wifi_password_detail : c.f.security_scan_common_detail);
            case 4:
            case 5:
            case 10:
            case 11:
                i10 = c.f.security_scan_wifi_password_detail;
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 14:
            case 16:
            case 17:
                i10 = c.f.security_scan_common_detail;
                break;
            case 13:
                i10 = c.k.update_now_tip;
                break;
            default:
                return "";
        }
        return context.getString(i10);
    }

    public String h() {
        String str = this.f48911e;
        return str == null ? "" : str;
    }

    public String i() {
        i iVar = this.f48913g;
        if (iVar == null || iVar.j() == null) {
            return null;
        }
        return this.f48913g.j().f();
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0063  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String j(android.content.Context r6) {
        /*
            r5 = this;
            com.tplink.apps.data.security.homeshield.model.i r0 = r5.f48913g
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0066
            com.tplink.apps.data.security.homeshield.model.b r0 = r0.j()
            if (r0 == 0) goto L_0x0066
            com.tplink.apps.data.security.homeshield.model.i r0 = r5.f48913g
            com.tplink.apps.data.security.homeshield.model.b r0 = r0.j()
            java.lang.String r0 = r0.f()
            if (r0 != 0) goto L_0x0019
            goto L_0x0066
        L_0x0019:
            com.tplink.apps.data.security.homeshield.model.i r0 = r5.f48913g
            com.tplink.apps.data.security.homeshield.model.b r0 = r0.j()
            java.lang.String r0 = r0.f()
            int r2 = r0.hashCode()
            r3 = -1078030475(0xffffffffbfbe8f75, float:-1.488753)
            r4 = 1
            if (r2 == r3) goto L_0x004c
            r3 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r2 == r3) goto L_0x0042
            r3 = 3202466(0x30dda2, float:4.48761E-39)
            if (r2 == r3) goto L_0x0038
            goto L_0x0056
        L_0x0038:
            java.lang.String r2 = "high"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0056
            r0 = 0
            goto L_0x0057
        L_0x0042:
            java.lang.String r2 = "normal"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0056
            r0 = 2
            goto L_0x0057
        L_0x004c:
            java.lang.String r2 = "medium"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0056
            r0 = r4
            goto L_0x0057
        L_0x0056:
            r0 = -1
        L_0x0057:
            if (r0 == 0) goto L_0x0063
            if (r0 == r4) goto L_0x005c
            return r1
        L_0x005c:
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_device_risk_medium
        L_0x005e:
            java.lang.String r6 = r6.getString(r0)
            return r6
        L_0x0063:
            int r0 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_device_risk_high
            goto L_0x005e
        L_0x0066:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.c.j(android.content.Context):java.lang.String");
    }

    public String k() {
        return this.f48912f;
    }

    public List<p> q() {
        return this.f48910d;
    }

    public int s() {
        String str = this.f48907a;
        if (str == null) {
            return -1;
        }
        List<String> list = f48906n;
        if (list.contains(str)) {
            return list.indexOf(this.f48907a);
        }
        return -1;
    }

    public i u() {
        return this.f48913g;
    }

    public String v() {
        return this.f48908b;
    }

    public String w() {
        return this.f48907a;
    }

    public String x(Context context) {
        String str = this.f48907a;
        if (str == null) {
            return "";
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1599450093:
                if (str.equals("wireless_encryption_iot")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1599446347:
                if (str.equals("wireless_encryption_mlo")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1448440124:
                if (str.equals("wireless_encryption")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1255126167:
                if (str.equals("guest_network_6g")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1233060629:
                if (str.equals("wifi_password_6g")) {
                    c10 = 4;
                    break;
                }
                break;
            case -638425979:
                if (str.equals("wifi_password")) {
                    c10 = 5;
                    break;
                }
                break;
            case -425387273:
                if (str.equals("virtual_server")) {
                    c10 = 6;
                    break;
                }
                break;
            case 99601:
                if (str.equals("dmz")) {
                    c10 = 7;
                    break;
                }
                break;
            case 182441194:
                if (str.equals("wan_web_access")) {
                    c10 = 8;
                    break;
                }
                break;
            case 369925613:
                if (str.equals("wan_ping")) {
                    c10 = 9;
                    break;
                }
                break;
            case 429875540:
                if (str.equals("wifi_password_iot")) {
                    c10 = 10;
                    break;
                }
                break;
            case 429879286:
                if (str.equals("wifi_password_mlo")) {
                    c10 = 11;
                    break;
                }
                break;
            case 529782471:
                if (str.equals("guest_network")) {
                    c10 = 12;
                    break;
                }
                break;
            case 697948959:
                if (str.equals("firmware_ver")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 838566906:
                if (str.equals("port_trigger")) {
                    c10 = 14;
                    break;
                }
                break;
            case 1056781900:
                if (str.equals("wireless_encryption_6g")) {
                    c10 = 15;
                    break;
                }
                break;
            case 1249592001:
                if (str.equals("multi_ssid")) {
                    c10 = 16;
                    break;
                }
                break;
            case 1461020027:
                if (str.equals("port_forwarding")) {
                    c10 = 17;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return context.getString(c.f.security_scan_wireless_encryption_add, new Object[]{context.getString(c.k.wireless_iot_network)});
            case 1:
                return context.getString(c.f.security_scan_wireless_encryption_add, new Object[]{context.getString(c.k.onboarding_mlo_network_title)});
            case 2:
                if (!this.f48918l) {
                    return context.getString(c.f.security_scan_note_wireless_encryption_title);
                }
                return context.getString(c.f.security_scan_wireless_encryption_add, new Object[]{context.getString(c.k.wireless_main_network)});
            case 3:
                return context.getString(c.f.security_scan_wireless_guest_network_6);
            case 4:
                return context.getString(c.f.security_scan_wireless_password_add, new Object[]{context.getString(c.k.wireless_band_6_network)});
            case 5:
                if (!this.f48918l) {
                    return context.getString(c.f.security_scan_network_password_strength_no_explain);
                }
                return context.getString(c.f.security_scan_wireless_password_add, new Object[]{context.getString(c.k.wireless_main_network)});
            case 6:
                return context.getString(c.f.common_virtual_server);
            case 7:
                return context.getString(c.k.common_dmz);
            case 8:
                return context.getString(c.k.common_wan_web_access);
            case 9:
                return context.getString(c.k.common_wan_ping);
            case 10:
                return context.getString(c.f.security_scan_wireless_password_add, new Object[]{context.getString(c.k.wireless_iot_network)});
            case 11:
                return context.getString(c.f.security_scan_wireless_password_add, new Object[]{context.getString(c.k.onboarding_mlo_network_title)});
            case 12:
                return context.getString((!this.f48914h || !this.f48918l) ? c.k.wireless_guest_network : c.f.security_scan_wireless_guest_network_2_4);
            case 13:
                return context.getString(c.k.common_fw_version);
            case 14:
                return context.getString(c.k.common_port_triggering);
            case 15:
                return context.getString(c.f.security_scan_wireless_encryption_add, new Object[]{context.getString(c.k.wireless_band_6_network)});
            case 16:
                return context.getString(c.f.common_multi_ssid);
            case 17:
                return context.getString(c.k.port_forwarding_title);
            default:
                return "";
        }
    }
}

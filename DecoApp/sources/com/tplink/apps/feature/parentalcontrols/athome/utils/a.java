package com.tplink.apps.feature.parentalcontrols.athome.utils;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime;
import com.tplink.apps.data.parentalcontrols.athome.model.d;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.data.parentalcontrols.athome.model.j;
import com.tplink.apps.data.parentalcontrols.athome.model.l;
import com.tplink.apps.data.parentalcontrols.athome.model.m;
import com.tplink.apps.data.parentalcontrols.athome.model.o;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.n;

public class a {
    private a() {
    }

    private static d a(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = i10 * 60;
        int i15 = i11 * 60;
        int i16 = i12 * 60;
        int i17 = i13 * 60;
        d dVar = new d();
        dVar.t(Boolean.valueOf(z10));
        dVar.u("daily");
        dVar.s(new ProfileBedClockTime((Boolean) null, Integer.valueOf(i14), Integer.valueOf(i15)));
        Boolean bool = Boolean.TRUE;
        dVar.w(new ProfileBedClockTime(bool, Integer.valueOf(i14), Integer.valueOf(i15)));
        dVar.v(new ProfileBedClockTime(bool, Integer.valueOf(i16), Integer.valueOf(i17)));
        dVar.r(new ArrayList(Arrays.asList(new ProfileBedClockTime[]{new ProfileBedClockTime(bool, Integer.valueOf(i14), Integer.valueOf(i15)), new ProfileBedClockTime(bool, Integer.valueOf(i14), Integer.valueOf(i15)), new ProfileBedClockTime(bool, Integer.valueOf(i14), Integer.valueOf(i15)), new ProfileBedClockTime(bool, Integer.valueOf(i14), Integer.valueOf(i15)), new ProfileBedClockTime(bool, Integer.valueOf(i14), Integer.valueOf(i15)), new ProfileBedClockTime(bool, Integer.valueOf(i16), Integer.valueOf(i17)), new ProfileBedClockTime(bool, Integer.valueOf(i16), Integer.valueOf(i17))})));
        return dVar;
    }

    private static com.tplink.apps.data.parentalcontrols.athome.model.a b(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        aVar.Y0(h(false, 8.0f, 8.0f));
        aVar.M0(a(false, 0, 5, 0, 5));
        aVar.U0(e());
        aVar.N0(new ArrayList());
        return aVar;
    }

    private static com.tplink.apps.data.parentalcontrols.athome.model.a c(boolean z10, com.tplink.apps.data.parentalcontrols.athome.model.a aVar, boolean z11) {
        aVar.Y0(h(z10, 1.0f, 1.0f));
        aVar.M0(a(true, 19, 9, 19, 9));
        aVar.U0(e());
        if (z11) {
            m mVar = new m();
            mVar.e(new ArrayList(Arrays.asList(new String[]{"mature_content", "chat_messaging", "social", "online_shopping", "streaming_media", "file_sharing", "gaming"})));
            aVar.b1(mVar);
        } else {
            aVar.N0(new ArrayList(Arrays.asList(new String[]{"adult_content", "gambling", "sex_education", "online_communications", "social_network", "pay_to_surf", "media", "download", "games"})));
        }
        return aVar;
    }

    private static com.tplink.apps.data.parentalcontrols.athome.model.a d(boolean z10, com.tplink.apps.data.parentalcontrols.athome.model.a aVar, boolean z11) {
        aVar.Y0(h(z10, 2.0f, 2.0f));
        aVar.M0(a(true, 21, 7, 21, 7));
        aVar.U0(e());
        if (z11) {
            m mVar = new m();
            mVar.e(new ArrayList(Arrays.asList(new String[]{"mature_content", "chat_messaging"})));
            aVar.b1(mVar);
        } else {
            aVar.N0(new ArrayList(Arrays.asList(new String[]{"adult_content", "gambling", "online_communications"})));
        }
        return aVar;
    }

    private static i e() {
        i iVar = new i();
        Boolean bool = Boolean.FALSE;
        iVar.A(bool);
        iVar.E("daily");
        iVar.z(new ArrayList(Arrays.asList(new Short[]{(short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0})));
        iVar.D(bool);
        iVar.G(new ArrayList(Arrays.asList(new Short[]{(short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0})));
        iVar.C(bool);
        iVar.F(new ArrayList(Arrays.asList(new Short[]{(short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0})));
        iVar.B(Byte.valueOf(n.f92537c));
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 7; i10++) {
            arrayList.add(new ArrayList(Arrays.asList(new Short[]{(short) 0, (short) 0, (short) 0, (short) 0, (short) 0, (short) 0})));
        }
        iVar.y(arrayList);
        return iVar;
    }

    private static com.tplink.apps.data.parentalcontrols.athome.model.a f(boolean z10, com.tplink.apps.data.parentalcontrols.athome.model.a aVar, boolean z11) {
        aVar.Y0(h(z10, 1.5f, 1.5f));
        aVar.M0(a(true, 20, 7, 20, 7));
        aVar.U0(e());
        if (z11) {
            m mVar = new m();
            mVar.e(new ArrayList(Arrays.asList(new String[]{"mature_content", "chat_messaging", "social", "online_shopping", "file_sharing"})));
            aVar.b1(mVar);
        } else {
            aVar.N0(new ArrayList(Arrays.asList(new String[]{"adult_content", "gambling", "online_communications", "social_network", "pay_to_surf", "download"})));
        }
        return aVar;
    }

    private static com.tplink.apps.data.parentalcontrols.athome.model.a g(boolean z10, com.tplink.apps.data.parentalcontrols.athome.model.a aVar, boolean z11) {
        aVar.Y0(h(z10, 2.0f, 2.0f));
        aVar.M0(a(true, 21, 7, 21, 7));
        aVar.U0(e());
        if (z11) {
            m mVar = new m();
            mVar.e(new ArrayList(Arrays.asList(new String[]{"mature_content", "chat_messaging", "online_shopping"})));
            aVar.b1(mVar);
        } else {
            aVar.N0(new ArrayList(Arrays.asList(new String[]{"adult_content", "gambling", "online_communications", "pay_to_surf"})));
        }
        return aVar;
    }

    private static l h(boolean z10, float f10, float f11) {
        int round = Math.round(f10 * 60.0f);
        int round2 = Math.round(f11 * 60.0f);
        l lVar = new l();
        lVar.C(Boolean.valueOf(z10));
        lVar.E("daily");
        lVar.B(Integer.valueOf(round));
        Boolean bool = Boolean.TRUE;
        lVar.I(bool);
        lVar.H(Integer.valueOf(round));
        lVar.G(bool);
        lVar.F(Integer.valueOf(round2));
        lVar.D(Byte.valueOf(n.f92537c));
        lVar.A(new ArrayList(Arrays.asList(new Integer[]{Integer.valueOf(round2), Integer.valueOf(round), Integer.valueOf(round), Integer.valueOf(round), Integer.valueOf(round), Integer.valueOf(round2), Integer.valueOf(round2)})));
        return lVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int i(java.lang.String r6) {
        /*
            int r0 = r6.hashCode()
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r0) {
                case -1838436441: goto L_0x0049;
                case -1156811743: goto L_0x003f;
                case 97740: goto L_0x0035;
                case 107866: goto L_0x002b;
                case 3173020: goto L_0x0021;
                case 113313666: goto L_0x0017;
                case 1544803905: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0053
        L_0x000d:
            java.lang.String r0 = "default"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0053
            r6 = 6
            goto L_0x0054
        L_0x0017:
            java.lang.String r0 = "woman"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0053
            r6 = r1
            goto L_0x0054
        L_0x0021:
            java.lang.String r0 = "girl"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0053
            r6 = r5
            goto L_0x0054
        L_0x002b:
            java.lang.String r0 = "man"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0053
            r6 = r2
            goto L_0x0054
        L_0x0035:
            java.lang.String r0 = "boy"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0053
            r6 = 0
            goto L_0x0054
        L_0x003f:
            java.lang.String r0 = "teenageGirl"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0053
            r6 = r3
            goto L_0x0054
        L_0x0049:
            java.lang.String r0 = "teenageBoy"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0053
            r6 = r4
            goto L_0x0054
        L_0x0053:
            r6 = -1
        L_0x0054:
            if (r6 == 0) goto L_0x0072
            if (r6 == r5) goto L_0x006f
            if (r6 == r4) goto L_0x006c
            if (r6 == r3) goto L_0x0069
            if (r6 == r2) goto L_0x0066
            if (r6 == r1) goto L_0x0063
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_default
            return r6
        L_0x0063:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_woman
            return r6
        L_0x0066:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_man
            return r6
        L_0x0069:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_teenage_girl
            return r6
        L_0x006c:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_teenage_boy
            return r6
        L_0x006f:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_girl
            return r6
        L_0x0072:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_boy
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(java.lang.String):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String j(android.content.Context r5, java.lang.String r6) {
        /*
            int r0 = r6.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1838436441: goto L_0x003e;
                case -1156811743: goto L_0x0034;
                case 97740: goto L_0x002a;
                case 107866: goto L_0x0020;
                case 3173020: goto L_0x0016;
                case 113313666: goto L_0x000c;
                default: goto L_0x000b;
            }
        L_0x000b:
            goto L_0x0048
        L_0x000c:
            java.lang.String r0 = "woman"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = r1
            goto L_0x0049
        L_0x0016:
            java.lang.String r0 = "girl"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = r4
            goto L_0x0049
        L_0x0020:
            java.lang.String r0 = "man"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = r2
            goto L_0x0049
        L_0x002a:
            java.lang.String r0 = "boy"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = 0
            goto L_0x0049
        L_0x0034:
            java.lang.String r0 = "teenageGirl"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = r3
            goto L_0x0049
        L_0x003e:
            java.lang.String r0 = "teenageBoy"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0048
            r6 = 5
            goto L_0x0049
        L_0x0048:
            r6 = -1
        L_0x0049:
            if (r6 == 0) goto L_0x0066
            if (r6 == r4) goto L_0x0063
            if (r6 == r3) goto L_0x0060
            if (r6 == r2) goto L_0x005d
            if (r6 == r1) goto L_0x005a
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_dad
        L_0x0055:
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x005a:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_grandma
            goto L_0x0055
        L_0x005d:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_grandpa
            goto L_0x0055
        L_0x0060:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_mum
            goto L_0x0055
        L_0x0063:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_daughter
            goto L_0x0055
        L_0x0066:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_son
            goto L_0x0055
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.utils.a.j(android.content.Context, java.lang.String):java.lang.String");
    }

    public static com.tplink.apps.data.parentalcontrols.athome.model.a k(boolean z10, boolean z11, boolean z12, boolean z13, ProfileBasicInfoBean profileBasicInfoBean) {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a();
        aVar.W0((String) null);
        aVar.T0(profileBasicInfoBean.getProfileName());
        aVar.f1((byte) 62);
        aVar.c1(new ArrayList());
        aVar.e1(new ArrayList());
        boolean z14 = true;
        if (z12) {
            aVar.X0(new j(z10 && profileBasicInfoBean.getAgeWheelPosition().intValue() < 17));
        }
        if (z13) {
            if (!z10 || profileBasicInfoBean.getAgeWheelPosition().intValue() >= 17) {
                z14 = false;
            }
            aVar.g1(new o(z14));
        }
        return profileBasicInfoBean.getAgeWheelPosition().intValue() < 5 ? c(z10, aVar, z11) : profileBasicInfoBean.getAgeWheelPosition().intValue() < 10 ? f(z10, aVar, z11) : profileBasicInfoBean.getAgeWheelPosition().intValue() < 13 ? g(z10, aVar, z11) : profileBasicInfoBean.getAgeWheelPosition().intValue() < 17 ? d(z10, aVar, z11) : b(aVar);
    }
}

package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.google.android.gms.maps.model.LatLng;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.data.parentalcontrols.athome.model.j;
import com.tplink.apps.data.parentalcontrols.athome.model.l;
import com.tplink.apps.data.parentalcontrols.athome.model.o;
import com.tplink.apps.data.parentalcontrols.athome.repository.g0;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting.AdvancedSetupCardFragment;
import com.tplink.nbu.bean.kidshield.ProfileAppAccessBean;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileAppMetaData;
import com.tplink.nbu.bean.kidshield.ProfileBedTimeBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfileInternetContentBean;
import com.tplink.nbu.bean.kidshield.ProfileOffTimeBean;
import com.tplink.nbu.bean.kidshield.ProfileSystemPermissionBean;
import com.tplink.nbu.bean.kidshield.ProfileTimeLimitBean;
import com.tplink.nbu.bean.kidshield.ProfileTimeRestrictionBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import com.tplink.nbu.exception.NbuCloudException;
import dagger.hilt.android.lifecycle.HiltViewModel;
import h8.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import q4.d;

@HiltViewModel
public class OnTheGoProfileDetailViewModel extends AtHomeProfileDetailViewModel {
    public static final int O2 = 4;
    public static final float V1 = -1.0f;
    public static final String Y = "others";
    public static final int Z = -1440;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f38106b1 = 1440;

    /* renamed from: b2  reason: collision with root package name */
    public static final float f38107b2 = -0.5f;

    /* renamed from: i1  reason: collision with root package name */
    public static final int f38108i1 = 1440;

    /* renamed from: i2  reason: collision with root package name */
    public static final float f38109i2 = 0.5f;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f38110v1 = -1440;

    /* renamed from: v2  reason: collision with root package name */
    public static final float f38111v2 = 1.0f;

    /* renamed from: w2  reason: collision with root package name */
    public static final float f38112w2 = 2.0f;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f38113x1 = 0;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f38114x2 = 1;

    /* renamed from: y1  reason: collision with root package name */
    public static final float f38115y1 = -2.0f;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f38116y2 = 2;
    private final f0<String> I = new f0<>();
    private final HashMap<String, Integer> J = new HashMap<>();
    private final f0<k<a>> K = new f0<>();
    private final f0<k<a>> L = new f0<>();
    private final f0<n<Boolean, Integer>> M = new f0<>();
    private String P = "";
    private String Q = "";
    private String S = "";
    protected final v0 W;
    private b X = null;

    @Inject
    public OnTheGoProfileDetailViewModel(@NonNull m0 m0Var, g0 g0Var, d dVar, v0 v0Var) {
        super(m0Var, g0Var, dVar);
        this.W = v0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A5() throws Exception {
        this.f37442g.n(Boolean.TRUE);
    }

    private List<String> B4(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it2 = new ArrayList(list).iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B5(Throwable th2) throws Exception {
        this.f37442g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C5() throws Exception {
        this.f37440e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D5(Throwable th2) throws Exception {
        this.f37440e.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E5() throws Exception {
        this.M.n(new n(Boolean.TRUE, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F5(Throwable th2) throws Exception {
        if (th2 instanceof NbuCloudException) {
            this.M.n(new n(Boolean.FALSE, Integer.valueOf(((NbuCloudException) th2).getErrorCode())));
        } else {
            this.M.n(new n(Boolean.FALSE, -1));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G5() throws Exception {
        this.f37282u.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H5(Throwable th2) throws Exception {
        this.f37282u.n(Boolean.FALSE);
    }

    private ProfileUpdateParams J4(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        ProfileTimeRestrictionBean profileTimeRestrictionBean;
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(aVar.g0());
        profileUpdateParams.setTerminalId(this.P);
        if (aVar.L() == null && aVar.i0() == null && aVar.V() == null) {
            profileTimeRestrictionBean = null;
        } else {
            profileTimeRestrictionBean = new ProfileTimeRestrictionBean();
            if (aVar.L() != null) {
                profileTimeRestrictionBean.setBedTime(V5(aVar.L()));
            }
            if (aVar.V() != null) {
                profileTimeRestrictionBean.setOffTime(a6(aVar.V()));
            }
            if (aVar.i0() != null) {
                profileTimeRestrictionBean.setTimeLimit(c6(aVar.i0()));
            }
        }
        if (profileTimeRestrictionBean != null) {
            profileUpdateParams.setTimeRestriction(profileTimeRestrictionBean);
        }
        if (aVar.A0() != null) {
            profileUpdateParams.setWorkday(aVar.A0());
        }
        if (!(aVar.x0() == null && aVar.z0() == null && aVar.h0() == null && aVar.B0() == null)) {
            profileUpdateParams.setInternetContent(y4(aVar));
        }
        return profileUpdateParams;
    }

    private io.reactivex.a J5(ProfileUpdateParams profileUpdateParams, a aVar) {
        return this.W.A(profileUpdateParams).R(new w(this, aVar));
    }

    private com.tplink.apps.data.parentalcontrols.athome.model.a L4(ProfileSummaryBean profileSummaryBean) {
        if (profileSummaryBean == null) {
            return null;
        }
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a();
        aVar.W0(profileSummaryBean.getProfileId());
        String profileName = profileSummaryBean.getProfileName();
        if (profileName == null) {
            profileName = "";
        }
        aVar.T0(profileName);
        if (profileSummaryBean.getProfileDetailBean() != null) {
            if (profileSummaryBean.getProfileDetailBean().getTimeRestriction() != null) {
                aVar.M0(U5(profileSummaryBean.getProfileDetailBean().getTimeRestriction().getBedTime()));
                aVar.U0(Z5(profileSummaryBean.getProfileDetailBean().getTimeRestriction().getOffTime()));
                aVar.Y0(b6(profileSummaryBean.getProfileDetailBean().getTimeRestriction().getTimeLimit()));
            }
            aVar.f1(profileSummaryBean.getProfileDetailBean().getWorkday() == null ? (byte) 62 : profileSummaryBean.getProfileDetailBean().getWorkday());
            Y5(profileSummaryBean.getProfileDetailBean().getInternetContent(), aVar);
        }
        return aVar;
    }

    private io.reactivex.a L5(ProfileUpdateParams profileUpdateParams, int i10, a aVar) {
        return this.W.A(profileUpdateParams).R(new u(this, i10, aVar));
    }

    private io.reactivex.a M5(ProfileUpdateParams profileUpdateParams) {
        return this.W.x(profileUpdateParams).M(new i(this)).O(new j(this));
    }

    private String S5(String str) {
        if (str == null) {
            return null;
        }
        String str2 = "daily";
        if (!str.equals(str2)) {
            str2 = "workday";
            if (!str.equals(str2)) {
                return "custom";
            }
        }
        return str2;
    }

    private String T5(String str) {
        if (str == null) {
            return null;
        }
        String str2 = "daily";
        if (!str.equals(str2)) {
            str2 = "workday";
            if (!str.equals(str2)) {
                return "custom";
            }
        }
        return str2;
    }

    private com.tplink.apps.data.parentalcontrols.athome.model.d U5(ProfileBedTimeBean profileBedTimeBean) {
        com.tplink.apps.data.parentalcontrols.athome.model.d dVar = new com.tplink.apps.data.parentalcontrols.athome.model.d();
        if (profileBedTimeBean == null) {
            dVar.t(Boolean.FALSE);
            dVar.u("workday");
            return dVar;
        }
        dVar.u(T5(profileBedTimeBean.getMode()));
        dVar.t(profileBedTimeBean.getEnable());
        dVar.v(W5(profileBedTimeBean.getWeekendBedTime()));
        dVar.w(W5(profileBedTimeBean.getWorkdayBedTime()));
        dVar.s(W5(profileBedTimeBean.getDailyBedTime()));
        if (profileBedTimeBean.getCustomBedTime() == null) {
            dVar.r((List<ProfileBedClockTime>) null);
        } else {
            ArrayList arrayList = new ArrayList();
            for (ProfileBedTimeBean.ClockTimeBean W5 : profileBedTimeBean.getCustomBedTime()) {
                arrayList.add(W5(W5));
            }
            dVar.r(arrayList);
        }
        return dVar;
    }

    private ProfileBedTimeBean V5(com.tplink.apps.data.parentalcontrols.athome.model.d dVar) {
        ProfileBedTimeBean profileBedTimeBean = new ProfileBedTimeBean();
        if (dVar == null) {
            return profileBedTimeBean;
        }
        profileBedTimeBean.setMode(S5(dVar.m()));
        profileBedTimeBean.setEnable(dVar.l());
        profileBedTimeBean.setWeekendBedTime(X5(dVar.n()));
        profileBedTimeBean.setWorkdayBedTime(X5(dVar.o()));
        profileBedTimeBean.setDailyBedTime(X5(dVar.k()));
        if (dVar.j() == null) {
            profileBedTimeBean.setCustomBedTime((List<ProfileBedTimeBean.ClockTimeBean>) null);
        } else {
            ArrayList arrayList = new ArrayList();
            for (ProfileBedClockTime X5 : dVar.j()) {
                arrayList.add(X5(X5));
            }
            profileBedTimeBean.setCustomBedTime(arrayList);
        }
        return profileBedTimeBean;
    }

    private ProfileBedClockTime W5(ProfileBedTimeBean.ClockTimeBean clockTimeBean) {
        ProfileBedClockTime profileBedClockTime = new ProfileBedClockTime();
        if (clockTimeBean == null) {
            return profileBedClockTime;
        }
        profileBedClockTime.t(clockTimeBean.getEnable());
        profileBedClockTime.s(clockTimeBean.getBegin());
        profileBedClockTime.u(clockTimeBean.getEnd());
        return profileBedClockTime;
    }

    private ProfileBedTimeBean.ClockTimeBean X5(ProfileBedClockTime profileBedClockTime) {
        ProfileBedTimeBean.ClockTimeBean clockTimeBean = new ProfileBedTimeBean.ClockTimeBean();
        if (profileBedClockTime == null) {
            return clockTimeBean;
        }
        clockTimeBean.setEnable(profileBedClockTime.n());
        clockTimeBean.setBegin(profileBedClockTime.k());
        clockTimeBean.setEnd(profileBedClockTime.o());
        return clockTimeBean;
    }

    private void Y5(ProfileInternetContentBean profileInternetContentBean, com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        if (profileInternetContentBean == null) {
            aVar.c1(new ArrayList());
            aVar.e1(new ArrayList());
            return;
        }
        aVar.c1(B4(profileInternetContentBean.getBlackWebSiteList()));
        aVar.e1(B4(profileInternetContentBean.getWhiteWebSiteList()));
        boolean z10 = true;
        aVar.X0(new j(profileInternetContentBean.getSafeSearch() != null && profileInternetContentBean.getSafeSearch().booleanValue()));
        if (profileInternetContentBean.getYouTubeRestricted() == null || !profileInternetContentBean.getYouTubeRestricted().booleanValue()) {
            z10 = false;
        }
        aVar.g1(new o(z10));
    }

    private i Z5(ProfileOffTimeBean profileOffTimeBean) {
        i iVar = new i();
        if (profileOffTimeBean == null) {
            iVar.A(Boolean.FALSE);
            iVar.E("workday");
            return iVar;
        }
        iVar.A(profileOffTimeBean.getEnable());
        iVar.E(T5(profileOffTimeBean.getMode()));
        iVar.B(profileOffTimeBean.getEnableCustomDay());
        iVar.C(profileOffTimeBean.getEnableWeekend());
        iVar.D(profileOffTimeBean.getEnableWorkday());
        iVar.z(profileOffTimeBean.getDailyOffTime());
        iVar.F(profileOffTimeBean.getWeekendOffTime());
        iVar.G(profileOffTimeBean.getWorkdayOffTime());
        iVar.y(profileOffTimeBean.getCustomOffTime());
        return iVar;
    }

    private ProfileOffTimeBean a6(i iVar) {
        ProfileOffTimeBean profileOffTimeBean = new ProfileOffTimeBean();
        if (iVar == null) {
            return profileOffTimeBean;
        }
        profileOffTimeBean.setEnable(iVar.o());
        profileOffTimeBean.setMode(S5(iVar.s()));
        profileOffTimeBean.setEnableCustomDay(iVar.p());
        profileOffTimeBean.setEnableWeekend(iVar.q());
        profileOffTimeBean.setEnableWorkday(iVar.r());
        profileOffTimeBean.setDailyOffTime(iVar.n());
        profileOffTimeBean.setWeekendOffTime(iVar.t());
        profileOffTimeBean.setWorkdayOffTime(iVar.u());
        profileOffTimeBean.setCustomOffTime(iVar.l());
        return profileOffTimeBean;
    }

    private l b6(ProfileTimeLimitBean profileTimeLimitBean) {
        l lVar = new l();
        if (profileTimeLimitBean == null) {
            lVar.C(Boolean.FALSE);
            lVar.E("workday");
            return lVar;
        }
        lVar.C(profileTimeLimitBean.getEnable());
        lVar.E(T5(profileTimeLimitBean.getMode()));
        lVar.G(profileTimeLimitBean.getEnableWeekend());
        lVar.I(profileTimeLimitBean.getEnableWorkday());
        lVar.D(profileTimeLimitBean.getEnableCustomDay());
        lVar.B(profileTimeLimitBean.getDailyTime());
        lVar.F(profileTimeLimitBean.getWeekendTime());
        lVar.H(profileTimeLimitBean.getWorkdayTime());
        lVar.A(profileTimeLimitBean.getCustomDailyTimeList());
        return lVar;
    }

    private ProfileTimeLimitBean c6(l lVar) {
        ProfileTimeLimitBean profileTimeLimitBean = new ProfileTimeLimitBean();
        if (lVar == null) {
            return profileTimeLimitBean;
        }
        profileTimeLimitBean.setEnable(lVar.o());
        profileTimeLimitBean.setMode(S5(lVar.q()));
        profileTimeLimitBean.setEnableWeekend(lVar.s());
        profileTimeLimitBean.setEnableWorkday(lVar.u());
        profileTimeLimitBean.setEnableCustomDay(lVar.p());
        profileTimeLimitBean.setDailyTime(lVar.n());
        profileTimeLimitBean.setWeekendTime(lVar.r());
        profileTimeLimitBean.setWorkdayTime(lVar.t());
        profileTimeLimitBean.setCustomDailyTimeList(lVar.l());
        return profileTimeLimitBean;
    }

    private boolean h5(List<Short> list, String str) {
        if (list == null || list.isEmpty() || list.size() < 6) {
            return false;
        }
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone(str));
        int i10 = ((instance.get(11) * 60) + instance.get(12)) / 30;
        boolean[] zArr = new boolean[48];
        for (int i11 = 0; i11 < 6; i11++) {
            for (int i12 = 0; i12 < 8; i12++) {
                int i13 = (i11 * 8) + i12;
                boolean z10 = true;
                if (((list.get(i11).shortValue() >> i12) & 1) != 1) {
                    z10 = false;
                }
                zArr[i13] = z10;
            }
        }
        return zArr[i10];
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x02b7, code lost:
        r8 = r13.intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02bc, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x02bd, code lost:
        if (r3 > r8) goto L_0x02c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x02bf, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x02c0, code lost:
        if (r5 >= r6) goto L_0x02c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x02c2, code lost:
        if (r3 < r5) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02c4, code lost:
        if (r3 > r6) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02c8, code lost:
        if (r5 <= r6) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02ca, code lost:
        if (r3 >= r5) goto L_0x02ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02cc, code lost:
        if (r3 > r6) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:?, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean i5(com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r13) {
        /*
            r12 = this;
            r0 = 0
            if (r13 == 0) goto L_0x02cf
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r1 = r13.getProfileDetailBean()
            if (r1 != 0) goto L_0x000b
            goto L_0x02cf
        L_0x000b:
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r1 = r13.getProfileDetailBean()
            com.tplink.nbu.bean.kidshield.ProfileTimeRestrictionBean r1 = r1.getTimeRestriction()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean r1 = r1.getBedTime()
            if (r1 == 0) goto L_0x02cf
            java.lang.String r2 = r13.getTerminalTimeZone()
            if (r2 != 0) goto L_0x0021
            goto L_0x02cf
        L_0x0021:
            java.lang.String r2 = r13.getTerminalTimeZone()
            java.util.TimeZone r2 = java.util.TimeZone.getTimeZone(r2)
            java.util.Calendar r2 = java.util.Calendar.getInstance(r2)
            r3 = 11
            int r3 = r2.get(r3)
            int r3 = r3 * 60
            r4 = 12
            int r4 = r2.get(r4)
            int r3 = r3 + r4
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            java.lang.Boolean r5 = r1.getEnable()
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0049
            return r0
        L_0x0049:
            java.lang.Long r5 = r1.getUnlockBedTimeLimitEnd()
            if (r5 == 0) goto L_0x0060
            java.lang.Long r5 = r1.getUnlockBedTimeLimitEnd()
            long r5 = r5.longValue()
            long r7 = r2.getTimeInMillis()
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L_0x0060
            return r0
        L_0x0060:
            java.lang.String r5 = r1.getMode()
            r5.hashCode()
            int r6 = r5.hashCode()
            r7 = 2
            r8 = -1
            r9 = 1
            switch(r6) {
                case -1349088399: goto L_0x0089;
                case 95346201: goto L_0x007e;
                case 1525159659: goto L_0x0073;
                default: goto L_0x0071;
            }
        L_0x0071:
            r5 = r8
            goto L_0x0093
        L_0x0073:
            java.lang.String r6 = "workday"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x007c
            goto L_0x0071
        L_0x007c:
            r5 = r7
            goto L_0x0093
        L_0x007e:
            java.lang.String r6 = "daily"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0087
            goto L_0x0071
        L_0x0087:
            r5 = r9
            goto L_0x0093
        L_0x0089:
            java.lang.String r6 = "custom"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0092
            goto L_0x0071
        L_0x0092:
            r5 = r0
        L_0x0093:
            r6 = 1440(0x5a0, float:2.018E-42)
            r10 = 7
            switch(r5) {
                case 0: goto L_0x022f;
                case 1: goto L_0x0215;
                case 2: goto L_0x009d;
                default: goto L_0x0099;
            }
        L_0x0099:
            r5 = r0
            r6 = r5
            goto L_0x02bd
        L_0x009d:
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r5 = r13.getProfileDetailBean()
            java.lang.Byte r5 = r5.getWorkday()
            byte r5 = r5.byteValue()
            int r7 = r2.get(r10)
            boolean r5 = r12.l5(r5, r7)
            if (r5 == 0) goto L_0x0162
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r5 = r1.getWorkdayBedTime()
            java.lang.Boolean r5 = r5.getEnable()
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x0101
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r5 = r1.getWorkdayBedTime()
            java.lang.Integer r5 = r5.getBegin()
            int r5 = r5.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r7 = r1.getWorkdayBedTime()
            java.lang.Integer r7 = r7.getEnd()
            int r7 = r7.intValue()
            if (r5 >= r7) goto L_0x00f4
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r5 = r1.getWorkdayBedTime()
            java.lang.Integer r5 = r5.getBegin()
            int r5 = r5.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r6 = r1.getWorkdayBedTime()
            java.lang.Integer r6 = r6.getEnd()
            int r6 = r6.intValue()
            goto L_0x0103
        L_0x00f4:
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r5 = r1.getWorkdayBedTime()
            java.lang.Integer r5 = r5.getBegin()
            int r5 = r5.intValue()
            goto L_0x0103
        L_0x0101:
            r5 = r0
            r6 = r5
        L_0x0103:
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r13 = r13.getProfileDetailBean()
            java.lang.Byte r13 = r13.getWorkday()
            byte r13 = r13.byteValue()
            int r2 = r2.get(r10)
            int r2 = r2 - r9
            boolean r13 = r12.l5(r13, r2)
            if (r13 != 0) goto L_0x02bd
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getWeekendBedTime()
            java.lang.Boolean r13 = r13.getEnable()
            boolean r13 = r4.equals(r13)
            if (r13 == 0) goto L_0x02bd
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getWeekendBedTime()
            java.lang.Integer r13 = r13.getBegin()
            int r13 = r13.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r2 = r1.getWeekendBedTime()
            java.lang.Integer r2 = r2.getEnd()
            int r2 = r2.intValue()
            if (r13 <= r2) goto L_0x02bd
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getWeekendBedTime()
            java.lang.Integer r13 = r13.getEnd()
            int r13 = r13.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r2 = r1.getWorkdayBedTime()
            java.lang.Integer r2 = r2.getBegin()
            int r2 = r2.intValue()
            if (r13 >= r2) goto L_0x02bc
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getWeekendBedTime()
            goto L_0x020f
        L_0x0162:
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r5 = r1.getWeekendBedTime()
            java.lang.Boolean r5 = r5.getEnable()
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x01b0
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r5 = r1.getWeekendBedTime()
            java.lang.Integer r5 = r5.getBegin()
            int r5 = r5.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r7 = r1.getWeekendBedTime()
            java.lang.Integer r7 = r7.getEnd()
            int r7 = r7.intValue()
            if (r5 >= r7) goto L_0x01a3
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r5 = r1.getWeekendBedTime()
            java.lang.Integer r5 = r5.getBegin()
            int r5 = r5.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r6 = r1.getWeekendBedTime()
            java.lang.Integer r6 = r6.getEnd()
            int r6 = r6.intValue()
            goto L_0x01b2
        L_0x01a3:
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r5 = r1.getWeekendBedTime()
            java.lang.Integer r5 = r5.getBegin()
            int r5 = r5.intValue()
            goto L_0x01b2
        L_0x01b0:
            r5 = r0
            r6 = r5
        L_0x01b2:
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r13 = r13.getProfileDetailBean()
            java.lang.Byte r13 = r13.getWorkday()
            byte r13 = r13.byteValue()
            int r2 = r2.get(r10)
            int r2 = r2 - r9
            boolean r13 = r12.l5(r13, r2)
            if (r13 == 0) goto L_0x02bd
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getWorkdayBedTime()
            java.lang.Boolean r13 = r13.getEnable()
            boolean r13 = r4.equals(r13)
            if (r13 == 0) goto L_0x02bd
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getWorkdayBedTime()
            java.lang.Integer r13 = r13.getBegin()
            int r13 = r13.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r2 = r1.getWorkdayBedTime()
            java.lang.Integer r2 = r2.getEnd()
            int r2 = r2.intValue()
            if (r13 <= r2) goto L_0x02bd
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getWorkdayBedTime()
            java.lang.Integer r13 = r13.getEnd()
            int r13 = r13.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r2 = r1.getWeekendBedTime()
            java.lang.Integer r2 = r2.getBegin()
            int r2 = r2.intValue()
            if (r13 >= r2) goto L_0x02bc
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getWorkdayBedTime()
        L_0x020f:
            java.lang.Integer r13 = r13.getEnd()
            goto L_0x02b7
        L_0x0215:
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getDailyBedTime()
            java.lang.Integer r13 = r13.getBegin()
            int r5 = r13.intValue()
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = r1.getDailyBedTime()
            java.lang.Integer r13 = r13.getEnd()
            int r6 = r13.intValue()
            goto L_0x02bd
        L_0x022f:
            java.util.List r13 = r1.getCustomBedTime()
            int r5 = r2.get(r10)
            int r5 = r5 - r9
            java.lang.Object r13 = r13.get(r5)
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r13 = (com.tplink.nbu.bean.kidshield.ProfileBedTimeBean.ClockTimeBean) r13
            java.lang.Boolean r5 = r13.getEnable()
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x0274
            java.lang.Integer r5 = r13.getBegin()
            int r5 = r5.intValue()
            java.lang.Integer r11 = r13.getEnd()
            int r11 = r11.intValue()
            if (r5 >= r11) goto L_0x026b
            java.lang.Integer r5 = r13.getBegin()
            int r5 = r5.intValue()
            java.lang.Integer r6 = r13.getEnd()
            int r6 = r6.intValue()
            goto L_0x0276
        L_0x026b:
            java.lang.Integer r5 = r13.getBegin()
            int r5 = r5.intValue()
            goto L_0x0276
        L_0x0274:
            r5 = r0
            r6 = r5
        L_0x0276:
            java.util.List r1 = r1.getCustomBedTime()
            int r2 = r2.get(r10)
            int r2 = r2 - r7
            java.lang.Object r1 = r1.get(r2)
            com.tplink.nbu.bean.kidshield.ProfileBedTimeBean$ClockTimeBean r1 = (com.tplink.nbu.bean.kidshield.ProfileBedTimeBean.ClockTimeBean) r1
            java.lang.Boolean r2 = r1.getEnable()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x02bd
            java.lang.Integer r2 = r1.getBegin()
            int r2 = r2.intValue()
            java.lang.Integer r4 = r1.getEnd()
            int r4 = r4.intValue()
            if (r2 <= r4) goto L_0x02bd
            java.lang.Integer r2 = r1.getEnd()
            int r2 = r2.intValue()
            java.lang.Integer r13 = r13.getBegin()
            int r13 = r13.intValue()
            if (r2 >= r13) goto L_0x02bc
            java.lang.Integer r13 = r1.getEnd()
        L_0x02b7:
            int r8 = r13.intValue()
            goto L_0x02bd
        L_0x02bc:
            r5 = r0
        L_0x02bd:
            if (r3 > r8) goto L_0x02c0
            return r9
        L_0x02c0:
            if (r5 >= r6) goto L_0x02c8
            if (r3 < r5) goto L_0x02c7
            if (r3 > r6) goto L_0x02c7
            r0 = r9
        L_0x02c7:
            return r0
        L_0x02c8:
            if (r5 <= r6) goto L_0x02cf
            if (r3 >= r5) goto L_0x02ce
            if (r3 > r6) goto L_0x02cf
        L_0x02ce:
            r0 = r9
        L_0x02cf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel.i5(com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean):boolean");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0084, code lost:
        if (r5.equals("custom") == false) goto L_0x0066;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean j5(com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L_0x00e1
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r1 = r10.getProfileDetailBean()
            if (r1 != 0) goto L_0x000b
            goto L_0x00e1
        L_0x000b:
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r1 = r10.getProfileDetailBean()
            com.tplink.nbu.bean.kidshield.ProfileTimeRestrictionBean r1 = r1.getTimeRestriction()
            com.tplink.nbu.bean.kidshield.ProfileOffTimeBean r1 = r1.getOffTime()
            if (r1 == 0) goto L_0x00e1
            java.lang.String r2 = r10.getTerminalTimeZone()
            if (r2 != 0) goto L_0x0021
            goto L_0x00e1
        L_0x0021:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Boolean r3 = r1.getEnable()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x002e
            return r0
        L_0x002e:
            java.lang.String r3 = r10.getTerminalTimeZone()
            java.util.TimeZone r3 = java.util.TimeZone.getTimeZone(r3)
            java.util.Calendar r3 = java.util.Calendar.getInstance(r3)
            java.lang.Long r4 = r1.getUnlockOffTimeLimitEnd()
            if (r4 == 0) goto L_0x0051
            java.lang.Long r4 = r1.getUnlockOffTimeLimitEnd()
            long r4 = r4.longValue()
            long r6 = r3.getTimeInMillis()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L_0x0051
            return r0
        L_0x0051:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r5 = r1.getMode()
            r5.hashCode()
            int r6 = r5.hashCode()
            r7 = 1
            r8 = -1
            switch(r6) {
                case -1349088399: goto L_0x007e;
                case 95346201: goto L_0x0073;
                case 1525159659: goto L_0x0068;
                default: goto L_0x0066;
            }
        L_0x0066:
            r0 = r8
            goto L_0x0087
        L_0x0068:
            java.lang.String r0 = "workday"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L_0x0071
            goto L_0x0066
        L_0x0071:
            r0 = 2
            goto L_0x0087
        L_0x0073:
            java.lang.String r0 = "daily"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L_0x007c
            goto L_0x0066
        L_0x007c:
            r0 = r7
            goto L_0x0087
        L_0x007e:
            java.lang.String r6 = "custom"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0087
            goto L_0x0066
        L_0x0087:
            r5 = 7
            switch(r0) {
                case 0: goto L_0x00c8;
                case 1: goto L_0x00c0;
                case 2: goto L_0x008c;
                default: goto L_0x008b;
            }
        L_0x008b:
            goto L_0x00d8
        L_0x008c:
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r0 = r10.getProfileDetailBean()
            java.lang.Byte r0 = r0.getWorkday()
            byte r0 = r0.byteValue()
            int r3 = r3.get(r5)
            boolean r0 = r9.l5(r0, r3)
            if (r0 == 0) goto L_0x00b1
            java.lang.Boolean r0 = r1.getEnableWorkday()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x00d8
            java.util.List r0 = r1.getWorkdayOffTime()
            goto L_0x00c4
        L_0x00b1:
            java.lang.Boolean r0 = r1.getEnableWeekend()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x00d8
            java.util.List r0 = r1.getWeekendOffTime()
            goto L_0x00c4
        L_0x00c0:
            java.util.List r0 = r1.getDailyOffTime()
        L_0x00c4:
            r4.addAll(r0)
            goto L_0x00d8
        L_0x00c8:
            java.util.List r0 = r1.getCustomOffTime()
            int r1 = r3.get(r5)
            int r1 = r1 - r7
            java.lang.Object r0 = r0.get(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            goto L_0x00c4
        L_0x00d8:
            java.lang.String r10 = r10.getTerminalTimeZone()
            boolean r10 = r9.h5(r4, r10)
            return r10
        L_0x00e1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel.j5(com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean):boolean");
    }

    private boolean l5(byte b10, int i10) {
        int i11 = 1 << (7 - i10);
        return (b10 & i11) == i11;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m5() throws Exception {
        this.f37281t.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n5(Throwable th2) throws Exception {
        this.f37281t.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o5() throws Exception {
        this.J.remove(this.Q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p5(a aVar) throws Exception {
        this.J.remove(this.Q);
        this.K.n(k.m(aVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q5(a aVar, Throwable th2) throws Exception {
        this.K.n(k.a(aVar, new Exception()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r5(Context context, LatLng latLng) throws Exception {
        this.I.n(z4(context, latLng));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t5(a aVar, Throwable th2) throws Exception {
        this.L.n(k.a(aVar, new Exception()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u5() throws Exception {
        this.J.remove(this.Q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v5(a aVar) throws Exception {
        this.J.remove(this.Q);
        this.L.n(k.m(aVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w5(a aVar, b bVar) throws Exception {
        this.J.remove(this.Q);
        this.J.put(this.Q, Integer.valueOf(c.f.kid_shield_adjusting_time));
        this.K.n(k.k(aVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x5() throws Exception {
        this.f37442g.n(Boolean.TRUE);
    }

    private ProfileInternetContentBean y4(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        ProfileInternetContentBean profileInternetContentBean = new ProfileInternetContentBean();
        profileInternetContentBean.setBlackWebSiteList(aVar.x0());
        profileInternetContentBean.setWhiteWebSiteList(aVar.z0());
        if (aVar.h0() != null) {
            profileInternetContentBean.setSafeSearch(Boolean.valueOf(aVar.h0().d()));
        }
        if (aVar.B0() != null) {
            profileInternetContentBean.setYouTubeRestricted(Boolean.valueOf(aVar.B0().d()));
        }
        return profileInternetContentBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y5(Throwable th2) throws Exception {
        this.f37442g.n(Boolean.FALSE);
    }

    private String z4(Context context, LatLng latLng) {
        Geocoder geocoder = new Geocoder(context, Locale.getDefault());
        td.a.f("Geocoder is present: " + Geocoder.isPresent());
        try {
            List<Address> fromLocation = geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1);
            return (fromLocation == null || fromLocation.isEmpty() || fromLocation.get(0) == null) ? "" : fromLocation.get(0).getAddressLine(0);
        } catch (IOException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z5(int i10, a aVar, b bVar) throws Exception {
        this.J.remove(this.Q);
        this.J.put(this.Q, Integer.valueOf(i10 == 0 ? c.f.kid_shield_unlocking_device : c.f.kid_shield_locking_device));
        this.L.n(k.k(aVar));
    }

    public void A4(Context context, LatLng latLng) {
        io.reactivex.a.V(new v(this, context, latLng)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public boolean C0() {
        return false;
    }

    public int C4(ProfileAppAccessBean profileAppAccessBean) {
        int i10 = 0;
        if (profileAppAccessBean == null) {
            return 0;
        }
        if (profileAppAccessBean.getCategoryList() == null) {
            profileAppAccessBean.setCategoryList(new ArrayList());
        }
        if (profileAppAccessBean.getAppId() == null) {
            profileAppAccessBean.setAppId(new ArrayList());
        }
        for (String str : profileAppAccessBean.getCategoryList()) {
            CategoryAndAppBean categoryAndAppBean = this.f37283v.get(str);
            if (categoryAndAppBean != null) {
                i10 += categoryAndAppBean.getAppIdList().size();
            }
        }
        return i10 + profileAppAccessBean.getAppId().size();
    }

    public boolean D0() {
        return false;
    }

    public LiveData<String> D4() {
        return this.I;
    }

    public LiveData<k<a>> E4() {
        return this.K;
    }

    public LiveData<k<Long>> F4() {
        return this.W.u();
    }

    public LiveData<k<a>> G4() {
        return this.L;
    }

    public String H4() {
        ProfileSummaryBean P4 = P4(this.S);
        return P4 != null ? P4.getProfileName() : "";
    }

    public boolean I0() {
        return false;
    }

    public LiveData<n<Boolean, Integer>> I4() {
        return this.M;
    }

    public void I5(int i10) {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.Q);
        profileUpdateParams.setTerminalId(this.P);
        ProfileTimeRestrictionBean profileTimeRestrictionBean = new ProfileTimeRestrictionBean();
        if (i10 != 0) {
            profileTimeRestrictionBean.setBlockTime(Long.valueOf(System.currentTimeMillis()));
        }
        profileTimeRestrictionBean.setBlockDuration(Integer.valueOf(i10));
        profileUpdateParams.setTimeRestriction(profileTimeRestrictionBean);
        a aVar = new a();
        aVar.d(c0(this.Q).getName());
        aVar.c(Integer.valueOf(i10));
        ArrayList arrayList = new ArrayList();
        arrayList.add(L5(profileUpdateParams, i10, aVar).d1());
        arrayList.add(this.W.B(this.Q, this.P));
        z.concat(arrayList).doOnTerminate(new p(this)).doOnComplete(new q(this, aVar)).doOnError(new r(this, aVar)).subscribe();
    }

    public boolean J0() {
        return false;
    }

    public boolean K0() {
        return false;
    }

    public Map<String, Integer> K4() {
        return this.J;
    }

    public void K5(String str, String str2, ProfileAppManagementBean profileAppManagementBean) {
        this.W.w(str, str2, profileAppManagementBean).L0(new n(this), new o(this));
    }

    /* access modifiers changed from: protected */
    public void L2() {
    }

    public void M3(String str, String str2) {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(str);
        profileUpdateParams.setTerminalId(this.P);
        ProfileInternetContentBean profileInternetContentBean = new ProfileInternetContentBean();
        com.tplink.apps.data.parentalcontrols.athome.model.a c02 = c0(str);
        ArrayList arrayList = c02.z0() != null ? new ArrayList(c02.z0()) : new ArrayList();
        arrayList.remove(str2);
        profileInternetContentBean.setWhiteWebSiteList(arrayList);
        profileUpdateParams.setInternetContent(profileInternetContentBean);
        M5(profileUpdateParams).L0(new s(this), new t(this));
    }

    public String M4() {
        return this.Q;
    }

    public LiveData<ProfileDetailBean> N4() {
        return this.W.E();
    }

    public void N5(ProfileUpdateParams profileUpdateParams) {
        M5(profileUpdateParams).J0();
    }

    public void O4() {
        this.W.B(this.Q, this.P).subscribe();
    }

    public void O5(ProfileSystemPermissionBean profileSystemPermissionBean) {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.Q);
        profileUpdateParams.setTerminalId(this.P);
        profileUpdateParams.setSystemPermission(profileSystemPermissionBean);
        M5(profileUpdateParams).J0();
    }

    public boolean P2(String str) {
        return false;
    }

    public ProfileSummaryBean P4(String str) {
        return this.W.i(str);
    }

    public void P5(String str) {
        this.W.c(str).J0();
    }

    public String Q(String str) {
        ProfileSummaryBean P4 = P4(str);
        return (P4.getProfileDetailBean() != null ? P4.getProfileDetailBean().getProfileInfo() : P4.getProfileBean().getProfileInfo()).getAvatarId();
    }

    public boolean Q2() {
        return false;
    }

    public String Q4(Context context, int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        return b7.b.g0(context, i10);
    }

    public void Q5(String str) {
        this.S = str;
        this.W.F(str).M(new k(this)).O(new l(this)).J0();
    }

    public boolean R2() {
        return true;
    }

    public LiveData<String> R4() {
        return this.W.s();
    }

    public void R5() {
        b bVar = this.X;
        if (bVar != null) {
            bVar.dispose();
            this.X = null;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int S(java.lang.String r6) {
        /*
            r5 = this;
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r6 = r5.P4(r6)
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r0 = r6.getProfileDetailBean()
            if (r0 == 0) goto L_0x0013
            com.tplink.nbu.bean.kidshield.ProfileDetailBean r6 = r6.getProfileDetailBean()
            com.tplink.nbu.bean.kidshield.ProfileInfoBean r6 = r6.getProfileInfo()
            goto L_0x001b
        L_0x0013:
            com.tplink.nbu.bean.kidshield.ProfileBean r6 = r6.getProfileBean()
            com.tplink.nbu.bean.kidshield.ProfileInfoBean r6 = r6.getProfileInfo()
        L_0x001b:
            java.lang.String r6 = r6.getAgeGroup()
            r0 = 3
            if (r6 != 0) goto L_0x0023
            return r0
        L_0x0023:
            int r1 = r6.hashCode()
            r2 = 0
            r3 = 2
            r4 = 1
            switch(r1) {
                case -1552749267: goto L_0x004c;
                case 92676538: goto L_0x0042;
                case 319795440: goto L_0x0038;
                case 1659526655: goto L_0x002e;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x0056
        L_0x002e:
            java.lang.String r1 = "children"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0056
            r6 = r2
            goto L_0x0057
        L_0x0038:
            java.lang.String r1 = "preTeenager"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0056
            r6 = r4
            goto L_0x0057
        L_0x0042:
            java.lang.String r1 = "adult"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0056
            r6 = r0
            goto L_0x0057
        L_0x004c:
            java.lang.String r1 = "teenager"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0056
            r6 = r3
            goto L_0x0057
        L_0x0056:
            r6 = -1
        L_0x0057:
            if (r6 == 0) goto L_0x0060
            if (r6 == r4) goto L_0x005f
            if (r6 == r3) goto L_0x005e
            return r0
        L_0x005e:
            return r3
        L_0x005f:
            return r4
        L_0x0060:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel.S(java.lang.String):int");
    }

    public void S1(String str, String str2) {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(str);
        profileUpdateParams.setTerminalId(this.P);
        ProfileInternetContentBean profileInternetContentBean = new ProfileInternetContentBean();
        com.tplink.apps.data.parentalcontrols.athome.model.a c02 = c0(str);
        ArrayList arrayList = c02.z0() != null ? new ArrayList(c02.z0()) : new ArrayList();
        arrayList.add(str2);
        profileInternetContentBean.setWhiteWebSiteList(arrayList);
        profileUpdateParams.setInternetContent(profileInternetContentBean);
        M5(profileUpdateParams).L0(new f(this), new g(this));
    }

    public LiveData<Boolean> S4() {
        return this.W.H();
    }

    public String T4() {
        return this.P;
    }

    public boolean U2() {
        return true;
    }

    public void U4(boolean z10) {
        R5();
        this.X = this.W.L(this.P, z10).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public boolean V2() {
        return false;
    }

    public TerminalLocationBean V4() {
        k<TerminalLocationBean> n10 = this.W.n(this.P);
        if (n10 == null) {
            return null;
        }
        return n10.c();
    }

    public boolean W2() {
        return false;
    }

    public LiveData<k<TerminalLocationBean>> W4() {
        return this.W.e();
    }

    public boolean X2(String str) {
        return false;
    }

    public String X4(Context context, String str, CharSequence charSequence) {
        try {
            float parseFloat = Float.parseFloat(str);
            if (parseFloat < 0.0f) {
                int i10 = c.f.parent_control_adjust_time_reduce;
                return context.getString(i10, new Object[]{String.valueOf(Math.abs(parseFloat)) + charSequence});
            }
            int i11 = c.f.parent_control_adjust_time_add;
            return context.getString(i11, new Object[]{str + charSequence});
        } catch (Exception unused) {
            return str + charSequence;
        }
    }

    public boolean Y2() {
        return false;
    }

    public void Y4(List<ProfileAppMetaData> list, List<String> list2, List<String> list3) {
        if (list2 != null) {
            Iterator<String> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!this.f37283v.containsKey(it2.next())) {
                    it2.remove();
                }
            }
        }
        if (list3 != null) {
            Iterator<String> it3 = list3.iterator();
            while (it3.hasNext()) {
                String next = it3.next();
                boolean z10 = true;
                for (ProfileAppMetaData appId : list) {
                    if (appId.getAppId().equals(next)) {
                        z10 = false;
                    }
                }
                if (z10) {
                    it3.remove();
                }
            }
        }
    }

    public boolean Z2() {
        return true;
    }

    public void Z4(int i10, List<String> list, String str) {
        int i11;
        if (i10 == 0 && !TerminalInfoBean.TerminalStatus.LOCKED.equals(str)) {
            i11 = -1440;
        } else if (i10 == list.size() - 1) {
            i11 = 1440;
        } else {
            float parseFloat = Float.parseFloat(list.get(i10)) * 60.0f;
            td.a.g("adjustTime", String.valueOf(parseFloat));
            i11 = (int) parseFloat;
        }
        x4(i11);
    }

    public void a5(FragmentManager fragmentManager, String str) {
        fragmentManager.u().C(c.C0331c.advanced_ll, AdvancedSetupCardFragment.t1(str)).q();
    }

    public boolean b3() {
        return false;
    }

    public void b5(List<ProfileAppMetaData> list) {
        ArrayList<ProfileAppMetaData> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (ProfileAppMetaData next : list) {
            if (next != null && !xd.b.i(next.getCategory()) && !xd.b.i(next.getName())) {
                if ("others".equalsIgnoreCase(next.getCategory()) && !arrayList3.contains(next.getName())) {
                    next.setCategory("Others");
                    arrayList2.add(next);
                } else if (!arrayList3.contains(next.getName())) {
                    arrayList.add(next);
                }
                arrayList3.add(next.getName());
            }
        }
        Collections.sort(arrayList, new h());
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(arrayList2);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        for (ProfileAppMetaData profileAppMetaData : arrayList) {
            String category = profileAppMetaData.getCategory();
            if (!xd.b.i(category)) {
                CategoryAndAppBean categoryAndAppBean = (CategoryAndAppBean) linkedHashMap.get(category);
                if (categoryAndAppBean == null) {
                    categoryAndAppBean = new CategoryAndAppBean(category, category);
                }
                if (categoryAndAppBean.getAppList() == null) {
                    categoryAndAppBean.setAppList(new ArrayList());
                }
                if (categoryAndAppBean.getAppIdList() == null) {
                    categoryAndAppBean.setAppIdList(new ArrayList());
                }
                categoryAndAppBean.getAppList().add(new ProfileAppMetadata(profileAppMetaData.getCategory(), profileAppMetaData.getCategory(), profileAppMetaData.getAppId(), profileAppMetaData.getName(), profileAppMetaData.getIconURL()));
                categoryAndAppBean.getAppIdList().add(profileAppMetaData.getAppId());
                linkedHashMap.put(category, categoryAndAppBean);
            }
            arrayList4.add(new ProfileAppMetadata(profileAppMetaData.getCategory(), profileAppMetaData.getCategory(), profileAppMetaData.getAppId(), profileAppMetaData.getName(), profileAppMetaData.getIconURL()));
        }
        this.f37284w.clear();
        this.f37284w.addAll(arrayList4);
        Collections.sort(this.f37284w);
        this.f37283v.clear();
        this.f37283v.putAll(linkedHashMap);
    }

    public com.tplink.apps.data.parentalcontrols.athome.model.a c0(String str) {
        return L4(this.W.i(str));
    }

    public boolean c3(String str) {
        return false;
    }

    public void c5(String str) {
        if (str != null) {
            this.Q = str;
        }
    }

    public boolean d3() {
        return false;
    }

    public List<String> d5(Context context, ProfileSummaryBean profileSummaryBean, boolean z10) {
        int i10;
        ArrayList arrayList = new ArrayList();
        if (z10) {
            if (!TerminalInfoBean.TerminalStatus.LOCKED.equals(profileSummaryBean.getTerminalStatus())) {
                arrayList.add(context.getString(c.f.kid_shield_lock_for_today));
            }
            float intValue = (float) (profileSummaryBean.getTodayScreenTimeLimit().intValue() - profileSummaryBean.getTodayScreenTimeUsed().intValue());
            if (intValue >= Math.abs(-2.0f) * 60.0f) {
                arrayList.add(String.valueOf(-2.0f));
            }
            if (intValue >= Math.abs(-1.0f) * 60.0f) {
                arrayList.add(String.valueOf(-1.0f));
            }
            if (intValue >= Math.abs(-0.5f) * 60.0f) {
                arrayList.add(String.valueOf(-0.5f));
            }
            Calendar instance = Calendar.getInstance(TimeZone.getTimeZone(profileSummaryBean.getTerminalTimeZone()));
            int i11 = instance.get(11);
            int i12 = instance.get(12);
            if (i11 < 23 || i12 <= 30) {
                arrayList.add(String.valueOf(0.5f));
            }
            if (i11 < 23 || i12 == 0) {
                arrayList.add(String.valueOf(1.0f));
            }
            if (i11 < 22 || (i11 == 22 && i12 == 0)) {
                arrayList.add(String.valueOf(2.0f));
            }
            i10 = c.h.parent_control_insights_no_limit_for_today;
        } else {
            arrayList.add(context.getString(c.k.thermostat_fan_time_hour, new Object[]{1}));
            int i13 = c.k.thermostat_fan_time_hours;
            arrayList.add(context.getString(i13, new Object[]{2}));
            arrayList.add(context.getString(i13, new Object[]{4}));
            arrayList.add(context.getString(c.f.kid_shield_lock_for_today));
            i10 = c.f.kid_shield_lock_lock_until_allow;
        }
        arrayList.add(context.getString(i10));
        return arrayList;
    }

    public boolean e3() {
        return true;
    }

    public void e5(String str) {
        if (str != null) {
            this.P = str;
            this.W.z(str);
        }
    }

    /* renamed from: f1 */
    public void n(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        N5(J4(aVar));
    }

    public boolean f5() {
        k<TerminalLocationBean> n10 = this.W.n(this.P);
        return n10 != null && (n10.d() instanceof NbuCloudException) && ((NbuCloudException) n10.d()).getErrorCode() == -16106;
    }

    /* renamed from: g1 */
    public void o(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        N5(J4(aVar));
    }

    public boolean g5(ProfileSummaryBean profileSummaryBean) {
        return i5(profileSummaryBean) || j5(profileSummaryBean);
    }

    /* renamed from: h1 */
    public void p(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        if (aVar.g0() == null) {
            this.f37440e.n(Boolean.TRUE);
        } else {
            this.W.F(aVar.g0()).M(new b(this)).O(new m(this)).J0();
        }
    }

    public int i() {
        return 128;
    }

    public int j() {
        return 16;
    }

    public int k() {
        return 128;
    }

    public boolean k5() {
        return this.W.I();
    }

    public boolean m() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        R5();
    }

    public boolean u0() {
        return false;
    }

    public boolean x0() {
        return false;
    }

    public void x4(int i10) {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.Q);
        profileUpdateParams.setTerminalId(this.P);
        ProfileTimeRestrictionBean profileTimeRestrictionBean = new ProfileTimeRestrictionBean();
        profileTimeRestrictionBean.setAdjustTime(Integer.valueOf(i10));
        profileUpdateParams.setTimeRestriction(profileTimeRestrictionBean);
        a aVar = new a();
        aVar.d(c0(this.Q) == null ? "" : c0(this.Q).getName());
        aVar.c(Integer.valueOf(i10));
        ArrayList arrayList = new ArrayList();
        arrayList.add(J5(profileUpdateParams, aVar).d1());
        arrayList.add(this.W.B(this.Q, this.P));
        z.concat(arrayList).doOnTerminate(new c(this)).doOnComplete(new d(this, aVar)).doOnError(new e(this, aVar)).subscribe();
    }

    public boolean z0() {
        return true;
    }
}

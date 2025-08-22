package com.tplink.base.util.wireless;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import cb.g;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceInfo;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceScanResult;
import com.tplink.base.util.WifiUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private Context f45642a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public List<ScanResult> f45643b;

    /* renamed from: c  reason: collision with root package name */
    private WifiInfo f45644c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public volatile d f45645d = null;

    /* renamed from: e  reason: collision with root package name */
    private boolean f45646e;

    /* renamed from: f  reason: collision with root package name */
    private Timer f45647f;

    /* renamed from: g  reason: collision with root package name */
    private int f45648g = 10000;

    /* renamed from: h  reason: collision with root package name */
    private WifiUtil.b f45649h = new b();

    class a extends TimerTask {
        a() {
        }

        public void run() {
            if (f.this.f45645d != null) {
                f.this.f45645d.c();
            }
            f.this.n();
        }
    }

    class b implements WifiUtil.b {
        b() {
        }

        public void a(int i10) {
        }

        public void b(Boolean bool) {
            if (!bool.booleanValue() && f.this.f45645d != null) {
                f.this.f45645d.c();
                d unused = f.this.f45645d = null;
            }
        }

        public void c(WifiInfo wifiInfo) {
        }

        public void d(List<ScanResult> list) {
            List unused = f.this.f45643b = list;
            f.this.g();
        }

        public void e(WifiInfo wifiInfo) {
        }

        public void f(Boolean bool) {
        }

        public void g(WifiManager wifiManager, Intent intent) {
        }

        public void h() {
            if (f.this.f45645d != null) {
                f.this.f45645d.c();
                d unused = f.this.f45645d = null;
            }
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f45652a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.base.util.WifiUtil$SignalBand[] r0 = com.tplink.base.util.WifiUtil.SignalBand.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f45652a = r0
                com.tplink.base.util.WifiUtil$SignalBand r1 = com.tplink.base.util.WifiUtil.SignalBand.band2G     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f45652a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.base.util.WifiUtil$SignalBand r1 = com.tplink.base.util.WifiUtil.SignalBand.band5GB1B2     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f45652a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.base.util.WifiUtil$SignalBand r1 = com.tplink.base.util.WifiUtil.SignalBand.band5GB4     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f45652a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.base.util.WifiUtil$SignalBand r1 = com.tplink.base.util.WifiUtil.SignalBand.band6G     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.f.c.<clinit>():void");
        }
    }

    public interface d {
        void a(InterferenceData interferenceData);

        void b(List<InterferenceInfo> list);

        void c();
    }

    public f(Context context) {
        this.f45642a = context;
        this.f45646e = false;
    }

    private int e(ScanResult scanResult) {
        boolean R = WifiUtil.R(scanResult.frequency);
        int i10 = scanResult.frequency;
        int i11 = scanResult.centerFreq0;
        return i10 < i11 ? R ? 8 : 2 : i10 > i11 ? R ? 4 : 1 : R ? 4 : 1;
    }

    private int f(ScanResult scanResult) {
        boolean R = WifiUtil.R(scanResult.frequency);
        int i10 = scanResult.frequency;
        int i11 = scanResult.centerFreq0;
        return i10 < i11 ? R ? 4 : 1 : i10 > i11 ? R ? 8 : 2 : R ? 4 : 1;
    }

    /* access modifiers changed from: private */
    @TargetApi(21)
    public void g() {
        if (this.f45643b != null && this.f45644c != null) {
            InterferenceData interferenceData = new InterferenceData();
            interferenceData.setSelfWifiInfo(this.f45644c);
            j(WifiUtil.F(this.f45644c.getFrequency()), interferenceData);
            ArrayList arrayList = new ArrayList();
            k(arrayList);
            if (this.f45645d != null) {
                this.f45645d.a(interferenceData);
            }
            if (this.f45645d != null) {
                this.f45645d.b(arrayList);
            }
            n();
        } else if (this.f45645d != null) {
            this.f45645d.c();
        }
    }

    private List<Integer> h(WifiUtil.SignalBand signalBand) {
        ArrayList arrayList = new ArrayList();
        int i10 = c.f45652a[signalBand.ordinal()];
        if (i10 == 1) {
            for (Map.Entry next : g.f35672j.entrySet()) {
                if (((Integer) next.getKey()).intValue() >= 2400 && ((Integer) next.getKey()).intValue() <= 2500) {
                    arrayList.add((Integer) next.getValue());
                }
            }
        } else if (i10 == 2) {
            for (Map.Entry next2 : g.f35673k.entrySet()) {
                if (((Integer) next2.getKey()).intValue() >= 5175 && ((Integer) next2.getKey()).intValue() <= 5400) {
                    arrayList.add((Integer) next2.getValue());
                }
            }
        } else if (i10 == 3) {
            for (Map.Entry next3 : g.f35673k.entrySet()) {
                if (((Integer) next3.getKey()).intValue() >= 5740 && ((Integer) next3.getKey()).intValue() <= 5900) {
                    arrayList.add((Integer) next3.getValue());
                }
            }
        } else if (i10 == 4) {
            for (Map.Entry next4 : g.f35674l.entrySet()) {
                if (((Integer) next4.getKey()).intValue() >= 5925 && ((Integer) next4.getKey()).intValue() <= 7125) {
                    arrayList.add((Integer) next4.getValue());
                }
            }
        }
        return arrayList;
    }

    @TargetApi(21)
    private void j(WifiUtil.SignalBand signalBand, InterferenceData interferenceData) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<ScanResult> list = this.f45643b;
        if (list != null && !list.isEmpty()) {
            for (ScanResult next : this.f45643b) {
                int i10 = next.level;
                if (i10 >= -100 && i10 <= 0 && signalBand == WifiUtil.F(next.frequency)) {
                    if (this.f45644c.getBSSID() != null && this.f45644c.getBSSID().equals(next.BSSID)) {
                        interferenceData.setSelfScanResult(next);
                        interferenceData.setSelfInterferenceScanResult(new InterferenceScanResult(next));
                    } else if (this.f45644c.getFrequency() == next.frequency) {
                        arrayList.add(new InterferenceScanResult(next));
                    } else {
                        arrayList2.add(new InterferenceScanResult(next));
                    }
                }
            }
        }
        interferenceData.setIdenticalFrequencies(arrayList);
        interferenceData.setIdenticalFrequencyCount(Integer.valueOf(arrayList.size()));
        interferenceData.setAdjacentFrequencies(arrayList2);
        interferenceData.setAdjacentFrequencyCount(Integer.valueOf(arrayList2.size()));
        i(interferenceData, signalBand);
    }

    private void k(List<InterferenceInfo> list) {
        InterferenceData interferenceData = new InterferenceData();
        j(WifiUtil.SignalBand.band2G, interferenceData);
        list.add(new InterferenceInfo("2.4G", interferenceData));
        InterferenceData interferenceData2 = new InterferenceData();
        j(WifiUtil.SignalBand.band5GB1B2, interferenceData2);
        list.add(new InterferenceInfo("5GB1B2", interferenceData2));
        InterferenceData interferenceData3 = new InterferenceData();
        j(WifiUtil.SignalBand.band5GB4, interferenceData3);
        list.add(new InterferenceInfo("5GB4", interferenceData3));
        InterferenceData interferenceData4 = new InterferenceData();
        j(WifiUtil.SignalBand.band6G, interferenceData3);
        list.add(new InterferenceInfo("6G", interferenceData4));
    }

    public void i(InterferenceData interferenceData, WifiUtil.SignalBand signalBand) {
        if (interferenceData.getChannelDirtyLevel() == null && interferenceData.getIdenticalFrequencies() != null && interferenceData.getAdjacentFrequencies() != null) {
            List<Integer> h10 = h(signalBand);
            if (!h10.isEmpty()) {
                Collections.sort(h10);
                int size = h10.size();
                Integer[] numArr = new Integer[size];
                for (int i10 = 0; i10 < size; i10++) {
                    numArr[i10] = 0;
                }
                ArrayList<InterferenceScanResult> arrayList = new ArrayList<>();
                for (InterferenceScanResult add : interferenceData.getIdenticalFrequencies()) {
                    arrayList.add(add);
                }
                for (InterferenceScanResult add2 : interferenceData.getAdjacentFrequencies()) {
                    arrayList.add(add2);
                }
                for (InterferenceScanResult interferenceScanResult : arrayList) {
                    Integer channel = interferenceScanResult.getChannel();
                    if (channel != null && h10.contains(channel)) {
                        int indexOf = h10.indexOf(channel);
                        numArr[indexOf] = Integer.valueOf(numArr[indexOf].intValue() + Integer.valueOf(interferenceScanResult.getRssi().intValue() >= -50 ? 90 : interferenceScanResult.getRssi().intValue() <= -80 ? 70 : 80).intValue());
                        int i11 = indexOf + 1;
                        while (i11 <= e(interferenceScanResult.getScanResult()) + indexOf && i11 < h10.size() && h10.get(i11).intValue() - h10.get(i11 - 1).intValue() <= 4) {
                            numArr[i11] = Integer.valueOf(numArr[i11].intValue() + (((9 - i11) + indexOf) * 4));
                            i11++;
                        }
                        int i12 = indexOf - 1;
                        while (i12 >= indexOf - f(interferenceScanResult.getScanResult()) && i12 >= 0) {
                            if (h10.get(i12 + 1).intValue() - h10.get(i12).intValue() <= 4) {
                                numArr[i12] = Integer.valueOf(numArr[i12].intValue() + (((9 - indexOf) + i12) * 4));
                            }
                            i12--;
                        }
                    }
                }
                float size2 = ((float) h10.size()) * 50.0f;
                Integer num = 0;
                for (int i13 = 0; i13 < size; i13++) {
                    num = Integer.valueOf(num.intValue() + numArr[i13].intValue());
                }
                if (num.intValue() == 0) {
                    num = 1;
                }
                for (int i14 = 0; i14 < size; i14++) {
                    numArr[i14] = Integer.valueOf(Math.round((((float) numArr[i14].intValue()) / ((float) num.intValue())) * size2));
                }
                HashMap hashMap = new HashMap();
                for (int i15 = 0; i15 < h10.size(); i15++) {
                    hashMap.put(h10.get(i15), numArr[i15]);
                }
                interferenceData.setChannelDirtyLevel(hashMap);
            }
        }
    }

    public void l(d dVar) {
        this.f45645d = dVar;
    }

    public void m() {
        WifiUtil.c0(this.f45642a, this.f45649h);
        if (WifiUtil.h(this.f45642a)) {
            this.f45644c = WifiUtil.H(this.f45642a);
            WifiUtil.k0(this.f45642a);
            Timer timer = new Timer();
            this.f45647f = timer;
            timer.schedule(new a(), (long) this.f45648g);
        } else if (this.f45645d != null) {
            this.f45645d.c();
        }
    }

    public void n() {
        if (!this.f45646e) {
            this.f45644c = null;
            this.f45643b = null;
            this.f45645d = null;
            this.f45646e = true;
            WifiUtil.l0(this.f45642a, this.f45649h);
            Timer timer = this.f45647f;
            if (timer != null) {
                timer.cancel();
                this.f45647f = null;
            }
        }
    }
}

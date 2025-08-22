package cb;

import java.util.HashMap;
import java.util.Map;
import jcifs.smb.e1;
import org.apache.commons.net.ftp.l;
import org.xbill.DNS.WKSRecord;
import tj.a;

public class g {

    /* renamed from: a  reason: collision with root package name */
    public static final int f35663a = -100;

    /* renamed from: b  reason: collision with root package name */
    public static final int f35664b = 2400;

    /* renamed from: c  reason: collision with root package name */
    public static final int f35665c = 2500;

    /* renamed from: d  reason: collision with root package name */
    public static final int f35666d = 5175;

    /* renamed from: e  reason: collision with root package name */
    public static final int f35667e = 5400;

    /* renamed from: f  reason: collision with root package name */
    public static final int f35668f = 5740;

    /* renamed from: g  reason: collision with root package name */
    public static final int f35669g = 5900;

    /* renamed from: h  reason: collision with root package name */
    public static final int f35670h = 5925;

    /* renamed from: i  reason: collision with root package name */
    public static final int f35671i = 7125;

    /* renamed from: j  reason: collision with root package name */
    public static final Map<Integer, Integer> f35672j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    public static final Map<Integer, Integer> f35673k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    public static final Map<Integer, Integer> f35674l = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f35675m = {2412, 2417, 2422, 2427, 2432, 2437, 2442, 2447, 2452, 2457, 2462, 2467, 2472};

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f35676n = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};

    /* renamed from: o  reason: collision with root package name */
    private static final int[] f35677o = {5035, 5040, 5045, 5055, 5060, 5080, 5170, 5180, 5190, 5200, 5210, 5220, 5230, 5240, 5260, 5280, 5300, 5320, 5500, 5520, 5540, 5560, 5580, 5600, 5620, 5640, 5660, 5680, 5700, 5745, 5765, 5785, 5805, 5825, 4915, 4920, 4925, 4935, 4940, 4945, 4960, 4980};

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f35678p = {7, 8, 9, 11, 12, 16, 34, 36, 38, 40, 42, 44, 46, 48, 52, 56, 60, 64, 100, 104, 108, 112, 116, 120, 124, 128, WKSRecord.Service.CISCO_SYS, WKSRecord.Service.PROFILE, 140, 149, 153, 157, a.K, 165, 183, 184, 185, a.B, 188, 189, 192, 196};

    /* renamed from: q  reason: collision with root package name */
    private static final int[] f35679q = {5955, 5975, 5995, 6015, 6035, 6055, 6075, 6095, 6115, 6135, 6155, 6175, 6195, 6215, 6235, 6255, 6275, 6295, 6315, 6335, 6355, 6375, 6395, 6415, 6435, 6455, 6475, 6495, 6515, 6535, 6555, 6575, 6595, 6615, 6635, 6655, 6675, 6695, 6715, 6735, 6755, 6775, 6795, 6815, 6835, 6855, 6875, 6895, 6915, 6935, 6955, 6975, 6995, 7015, 7035, 7055, 7075, 7095, 7115};

    /* renamed from: r  reason: collision with root package name */
    private static final int[] f35680r = {1, 5, 9, 13, 17, 21, 25, 29, 33, 37, 41, 45, 49, 53, 57, 61, 65, 69, 73, 77, 81, 85, 89, 93, 97, 101, 105, 109, 113, 117, 121, 125, 129, WKSRecord.Service.STATSRV, WKSRecord.Service.NETBIOS_NS, WKSRecord.Service.EMFIS_CNTL, 145, 149, 153, 157, a.K, 165, 169, 173, 177, 181, 185, 189, 193, 197, 201, 205, 209, l.f94881i, 217, 221, l.f94886n, l.f94889q, e1.Z2};

    static {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = f35675m;
            if (i11 >= iArr.length) {
                break;
            }
            f35672j.put(Integer.valueOf(iArr[i11]), Integer.valueOf(f35676n[i11]));
            i11++;
        }
        int i12 = 0;
        while (true) {
            int[] iArr2 = f35677o;
            if (i12 >= iArr2.length) {
                break;
            }
            f35673k.put(Integer.valueOf(iArr2[i12]), Integer.valueOf(f35678p[i12]));
            i12++;
        }
        while (true) {
            int[] iArr3 = f35679q;
            if (i10 < iArr3.length) {
                f35674l.put(Integer.valueOf(iArr3[i10]), Integer.valueOf(f35680r[i10]));
                i10++;
            } else {
                return;
            }
        }
    }
}

package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import java.lang.reflect.Array;
import jcifs.internal.smb1.c;
import kotlin.jvm.internal.n;
import org.apache.commons.net.ftp.l;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.util.o;
import pe.h;

public class a implements f {

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f49676e = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, c.f91086e1, -2, jcifs.internal.smb1.trans.a.f91199i2, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, c.f91100s1, -81, -100, c.f91098q1, c.f91093l1, -64, -73, -3, -109, 38, 54, 63, -9, -52, c.f91091j1, -91, -27, -15, c.f91092k1, -40, 49, BinaryMemcacheOpcodes.INCREMENTQ, 4, -57, 35, -61, BinaryMemcacheOpcodes.FLUSHQ, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, c.f91096o1, 9, -125, HttpConstants.COMMA, BinaryMemcacheOpcodes.PREPENDQ, 27, 110, 90, c.f91097p1, 82, HttpConstants.SEMICOLON, -42, -77, 41, -29, c.f91089h1, -124, jcifs.internal.smb1.trans.a.f91201k2, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, n.f92537c, 80, 60, -97, -88, 81, -93, h.J, -113, -110, -99, 56, -11, u.f67656t, -74, -38, BinaryMemcacheOpcodes.SASL_AUTH, 16, -1, -13, -46, -51, 12, BinaryMemcacheOpcodes.REPLACEQ, -20, 95, -105, 68, BinaryMemcacheOpcodes.QUITQ, -60, -89, 126, HttpConstants.EQUALS, 100, 93, BinaryMemcacheOpcodes.APPENDQ, c.f91094m1, 96, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 79, -36, 34, c.f91085d1, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, c.f91090i1, HttpConstants.COLON, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, c.f91083b1, c.f91088g1, BinaryMemcacheOpcodes.TOUCH, -90, -76, -58, -24, -35, c.f91095n1, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, BinaryMemcacheOpcodes.APPEND, 97, 53, 87, -71, -122, -63, BinaryMemcacheOpcodes.GAT, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, BinaryMemcacheOpcodes.GATQ, -121, -23, -50, 85, 40, -33, -116, c.f91099r1, -119, 13, -65, -26, 66, jcifs.internal.smb1.trans.a.f91198h2, 65, -103, c.f91087f1, BinaryMemcacheOpcodes.PREPEND, -80, jcifs.internal.smb1.trans.a.f91202l2, -69, BinaryMemcacheOpcodes.DECREMENTQ};

    /* renamed from: f  reason: collision with root package name */
    private static final byte[] f49677f = {82, 9, 106, -43, 48, 54, -91, 56, -65, h.J, -93, -98, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -13, jcifs.internal.smb1.trans.a.f91199i2, -5, 124, -29, 57, -126, -101, c.f91089h1, -1, -121, c.f91091j1, -114, 67, 68, -60, -34, -23, -53, jcifs.internal.smb1.trans.a.f91202l2, 123, -108, c.f91090i1, -90, -62, 35, HttpConstants.EQUALS, -18, 76, -107, 11, 66, -6, -61, 78, 8, c.f91088g1, c.f91099r1, 102, 40, -39, 36, -78, 118, 91, c.f91100s1, 73, 109, -117, -47, c.f91083b1, c.f91093l1, -8, -10, 100, -122, jcifs.internal.smb1.trans.a.f91198h2, -104, BinaryMemcacheOpcodes.DECREMENTQ, -44, c.f91098q1, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, BinaryMemcacheOpcodes.INCREMENTQ, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, u.f67656t, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, HttpConstants.COMMA, BinaryMemcacheOpcodes.GATQ, -113, -54, 63, BinaryMemcacheOpcodes.PREPEND, 2, -63, -81, -67, 3, 1, BinaryMemcacheOpcodes.REPLACEQ, -118, 107, HttpConstants.COLON, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, c.f91094m1, -106, -84, c.f91095n1, 34, -25, -83, 53, -123, -30, -7, 55, -24, BinaryMemcacheOpcodes.TOUCH, c.f91096o1, -33, 110, 71, -15, BinaryMemcacheOpcodes.PREPENDQ, c.f91092k1, BinaryMemcacheOpcodes.GAT, 41, -59, -119, 111, -73, 98, BinaryMemcacheOpcodes.APPEND, -86, BinaryMemcacheOpcodes.FLUSHQ, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, Byte.MIN_VALUE, -20, 95, 96, 81, n.f92537c, -87, BinaryMemcacheOpcodes.APPENDQ, -75, 74, 13, c.f91087f1, -27, 122, -97, -109, -55, -100, -17, c.f91097p1, -32, HttpConstants.SEMICOLON, 77, -82, c.f91085d1, -11, -80, -56, -21, -69, 60, -125, jcifs.internal.smb1.trans.a.f91201k2, -103, 97, BinaryMemcacheOpcodes.QUITQ, c.f91086e1, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, BinaryMemcacheOpcodes.SASL_AUTH, 12, 125};

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f49678g = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, l.f94880h, 179, 125, 250, org.apache.commons.net.telnet.f.f95301r, 197, 145};

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f49679h = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f49680i = {1353184337, 1399144830, -1012656358, -1772214470, -882136261, -247096033, -1420232020, -1828461749, 1442459680, -160598355, -1854485368, 625738485, -52959921, -674551099, -2143013594, -1885117771, 1230680542, 1729870373, -1743852987, -507445667, 41234371, 317738113, -1550367091, -956705941, -413167869, -1784901099, -344298049, -631680363, 763608788, -752782248, 694804553, 1154009486, 1787413109, 2021232372, 1799248025, -579749593, -1236278850, 397248752, 1722556617, -1271214467, 407560035, -2110711067, 1613975959, 1165972322, -529046351, -2068943941, 480281086, -1809118983, 1483229296, 436028815, -2022908268, -1208452270, 601060267, -503166094, 1468997603, 715871590, 120122290, 63092015, -1703164538, -1526188077, -226023376, -1297760477, -1167457534, 1552029421, 723308426, -1833666137, -252573709, -1578997426, -839591323, -708967162, 526529745, -1963022652, -1655493068, -1604979806, 853641733, 1978398372, 971801355, -1427152832, 111112542, 1360031421, -108388034, 1023860118, -1375387939, 1186850381, -1249028975, 90031217, 1876166148, -15380384, 620468249, -1746289194, -868007799, 2006899047, -1119688528, -2004121337, 945494503, -605108103, 1191869601, -384875908, -920746760, 0, -2088337399, 1223502642, -1401941730, 1316117100, -67170563, 1446544655, 517320253, 658058550, 1691946762, 564550760, -783000677, 976107044, -1318647284, 266819475, -761860428, -1634624741, 1338359936, -1574904735, 1766553434, 370807324, 179999714, -450191168, 1138762300, 488053522, 185403662, -1379431438, -1180125651, -928440812, -2061897385, 1275557295, -1143105042, -44007517, -1624899081, -1124765092, -985962940, 880737115, 1982415755, -590994485, 1761406390, 1676797112, -891538985, 277177154, 1076008723, 538035844, 2099530373, -130171950, 288553390, 1839278535, 1261411869, -214912292, -330136051, -790380169, 1813426987, -1715900247, -95906799, 577038663, -997393240, 440397984, -668172970, -275762398, -951170681, -1043253031, -22885748, 906744984, -813566554, 685669029, 646887386, -1530942145, -459458004, 227702864, -1681105046, 1648787028, -1038905866, -390539120, 1593260334, -173030526, -1098883681, 2090061929, -1456614033, -1290656305, 999926984, -1484974064, 1852021992, 2075868123, 158869197, -199730834, 28809964, -1466282109, 1701746150, 2129067946, 147831841, -420997649, -644094022, -835293366, -737566742, -696471511, -1347247055, 824393514, 815048134, -1067015627, 935087732, -1496677636, -1328508704, 366520115, 1251476721, -136647615, 240176511, 804688151, -1915335306, 1303441219, 1414376140, -553347356, -474623586, 461924940, -1205916479, 2136040774, 82468509, 1563790337, 1937016826, 776014843, 1511876531, 1389550482, 861278441, 323475053, -1939744870, 2047648055, -1911228327, -1992551445, -299390514, 902390199, -303751967, 1018251130, 1507840668, 1064563285, 2043548696, -1086863501, -355600557, 1537932639, 342834655, -2032450440, -2114736182, 1053059257, 741614648, 1598071746, 1925389590, 203809468, -1958134744, 1100287487, 1895934009, -558691320, -1662733096, -1866377628, 1636092795, 1890988757, 1952214088, 1113045200};

    /* renamed from: j  reason: collision with root package name */
    private static final int f49681j = -2139062144;

    /* renamed from: k  reason: collision with root package name */
    private static final int f49682k = 2139062143;

    /* renamed from: l  reason: collision with root package name */
    private static final int f49683l = 27;

    /* renamed from: m  reason: collision with root package name */
    private static final int f49684m = -1061109568;

    /* renamed from: n  reason: collision with root package name */
    private static final int f49685n = 1061109567;

    /* renamed from: o  reason: collision with root package name */
    private static final int f49686o = 16;

    /* renamed from: a  reason: collision with root package name */
    private int f49687a;

    /* renamed from: b  reason: collision with root package name */
    private int[][] f49688b = null;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49689c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f49690d;

    private static int c(int i10) {
        return (((i10 & f49681j) >>> 7) * 27) ^ ((f49682k & i10) << 1);
    }

    private static int e(int i10) {
        int i11 = i10 & f49684m;
        int i12 = i11 ^ (i11 >>> 1);
        return (i12 >>> 5) ^ (((f49685n & i10) << 2) ^ (i12 >>> 2));
    }

    private void f(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        int r10 = o.r(bArr3, i10 + 0);
        int r11 = o.r(bArr3, i10 + 4);
        int r12 = o.r(bArr3, i10 + 8);
        int r13 = o.r(bArr3, i10 + 12);
        int i12 = this.f49687a;
        int[] iArr2 = iArr[i12];
        char c10 = 0;
        int i13 = r10 ^ iArr2[0];
        int i14 = r11 ^ iArr2[1];
        int i15 = r12 ^ iArr2[2];
        int i16 = i12 - 1;
        int i17 = r13 ^ iArr2[3];
        for (int i18 = 1; i16 > i18; i18 = 1) {
            int[] iArr3 = f49680i;
            int j10 = (((j(iArr3[(i17 >> 8) & 255], 24) ^ iArr3[i13 & 255]) ^ j(iArr3[(i15 >> 16) & 255], 16)) ^ j(iArr3[(i14 >> 24) & 255], 8)) ^ iArr[i16][c10];
            int j11 = (((j(iArr3[(i13 >> 8) & 255], 24) ^ iArr3[i14 & 255]) ^ j(iArr3[(i17 >> 16) & 255], 16)) ^ j(iArr3[(i15 >> 24) & 255], 8)) ^ iArr[i16][i18];
            int j12 = (((j(iArr3[(i14 >> 8) & 255], 24) ^ iArr3[i15 & 255]) ^ j(iArr3[(i13 >> 16) & 255], 16)) ^ j(iArr3[(i17 >> 24) & 255], 8)) ^ iArr[i16][2];
            int j13 = ((iArr3[i17 & 255] ^ j(iArr3[(i15 >> 8) & 255], 24)) ^ j(iArr3[(i14 >> 16) & 255], 16)) ^ j(iArr3[(i13 >> 24) & 255], 8);
            int i19 = i16 - 1;
            int i20 = j13 ^ iArr[i16][3];
            int j14 = (((iArr3[j10 & 255] ^ j(iArr3[(i20 >> 8) & 255], 24)) ^ j(iArr3[(j12 >> 16) & 255], 16)) ^ j(iArr3[(j11 >> 24) & 255], 8)) ^ iArr[i19][0];
            int j15 = (((iArr3[j11 & 255] ^ j(iArr3[(j10 >> 8) & 255], 24)) ^ j(iArr3[(i20 >> 16) & 255], 16)) ^ j(iArr3[(j12 >> 24) & 255], 8)) ^ iArr[i19][1];
            int i21 = i19 - 1;
            i17 = (((iArr3[i20 & 255] ^ j(iArr3[(j12 >> 8) & 255], 24)) ^ j(iArr3[(j11 >> 16) & 255], 16)) ^ j(iArr3[(j10 >> 24) & 255], 8)) ^ iArr[i19][3];
            i13 = j14;
            i14 = j15;
            i15 = (((iArr3[j12 & 255] ^ j(iArr3[(j11 >> 8) & 255], 24)) ^ j(iArr3[(j10 >> 16) & 255], 16)) ^ j(iArr3[(i20 >> 24) & 255], 8)) ^ iArr[i19][2];
            i16 = i21;
            c10 = 0;
        }
        int[] iArr4 = f49680i;
        int j16 = (((iArr4[i13 & 255] ^ j(iArr4[(i17 >> 8) & 255], 24)) ^ j(iArr4[(i15 >> 16) & 255], 16)) ^ j(iArr4[(i14 >> 24) & 255], 8)) ^ iArr[i16][0];
        int j17 = (((iArr4[i14 & 255] ^ j(iArr4[(i13 >> 8) & 255], 24)) ^ j(iArr4[(i17 >> 16) & 255], 16)) ^ j(iArr4[(i15 >> 24) & 255], 8)) ^ iArr[i16][1];
        int j18 = (((iArr4[i15 & 255] ^ j(iArr4[(i14 >> 8) & 255], 24)) ^ j(iArr4[(i13 >> 16) & 255], 16)) ^ j(iArr4[(i17 >> 24) & 255], 8)) ^ iArr[i16][2];
        int j19 = (((iArr4[i17 & 255] ^ j(iArr4[(i15 >> 8) & 255], 24)) ^ j(iArr4[(i14 >> 16) & 255], 16)) ^ j(iArr4[(i13 >> 24) & 255], 8)) ^ iArr[i16][3];
        byte[] bArr5 = f49677f;
        byte[] bArr6 = this.f49690d;
        int[] iArr5 = iArr[0];
        byte b10 = ((((bArr5[j16 & 255] & 255) ^ ((bArr6[(j19 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(j18 >> 16) & 255] & 255) << 16)) ^ (bArr5[(j17 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[0];
        byte b11 = ((((bArr6[j17 & 255] & 255) ^ ((bArr6[(j16 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(j19 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j18 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[1];
        int i22 = (bArr5[(j17 >> 8) & 255] & 255) << 8;
        byte b12 = ((((bArr5[j19 & 255] & 255) ^ ((bArr6[(j18 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(j17 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j16 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[3];
        o.m(b10, bArr4, i11 + 0);
        o.m(b11, bArr4, i11 + 4);
        o.m((((i22 ^ (bArr6[j18 & 255] & 255)) ^ ((bArr5[(j16 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j19 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[2], bArr4, i11 + 8);
        o.m(b12, bArr4, i11 + 12);
    }

    private void g(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        int r10 = o.r(bArr3, i10 + 0);
        int r11 = o.r(bArr3, i10 + 4);
        int r12 = o.r(bArr3, i10 + 8);
        int r13 = o.r(bArr3, i10 + 12);
        char c10 = 0;
        int[] iArr2 = iArr[0];
        int i12 = r10 ^ iArr2[0];
        int i13 = 1;
        int i14 = r11 ^ iArr2[1];
        int i15 = r12 ^ iArr2[2];
        int i16 = r13 ^ iArr2[3];
        int i17 = 1;
        while (i17 < this.f49687a - i13) {
            int[] iArr3 = f49679h;
            int j10 = (((j(iArr3[(i14 >> 8) & 255], 24) ^ iArr3[i12 & 255]) ^ j(iArr3[(i15 >> 16) & 255], 16)) ^ j(iArr3[(i16 >> 24) & 255], 8)) ^ iArr[i17][c10];
            int j11 = (((j(iArr3[(i15 >> 8) & 255], 24) ^ iArr3[i14 & 255]) ^ j(iArr3[(i16 >> 16) & 255], 16)) ^ j(iArr3[(i12 >> 24) & 255], 8)) ^ iArr[i17][i13];
            int j12 = (((j(iArr3[(i16 >> 8) & 255], 24) ^ iArr3[i15 & 255]) ^ j(iArr3[(i12 >> 16) & 255], 16)) ^ j(iArr3[(i14 >> 24) & 255], 8)) ^ iArr[i17][2];
            int j13 = ((iArr3[i16 & 255] ^ j(iArr3[(i12 >> 8) & 255], 24)) ^ j(iArr3[(i14 >> 16) & 255], 16)) ^ j(iArr3[(i15 >> 24) & 255], 8);
            int i18 = i17 + 1;
            int i19 = j13 ^ iArr[i17][3];
            int j14 = (((iArr3[j10 & 255] ^ j(iArr3[(j11 >> 8) & 255], 24)) ^ j(iArr3[(j12 >> 16) & 255], 16)) ^ j(iArr3[(i19 >> 24) & 255], 8)) ^ iArr[i18][0];
            int j15 = (((iArr3[j11 & 255] ^ j(iArr3[(j12 >> 8) & 255], 24)) ^ j(iArr3[(i19 >> 16) & 255], 16)) ^ j(iArr3[(j10 >> 24) & 255], 8)) ^ iArr[i18][1];
            int j16 = ((iArr3[i19 & 255] ^ j(iArr3[(j10 >> 8) & 255], 24)) ^ j(iArr3[(j11 >> 16) & 255], 16)) ^ j(iArr3[(j12 >> 24) & 255], 8);
            int i20 = i18 + 1;
            i16 = j16 ^ iArr[i18][3];
            i12 = j14;
            i14 = j15;
            i15 = (((iArr3[j12 & 255] ^ j(iArr3[(i19 >> 8) & 255], 24)) ^ j(iArr3[(j10 >> 16) & 255], 16)) ^ j(iArr3[(j11 >> 24) & 255], 8)) ^ iArr[i18][2];
            i13 = 1;
            i17 = i20;
            c10 = 0;
        }
        int[] iArr4 = f49679h;
        int j17 = (((iArr4[i12 & 255] ^ j(iArr4[(i14 >> 8) & 255], 24)) ^ j(iArr4[(i15 >> 16) & 255], 16)) ^ j(iArr4[(i16 >> 24) & 255], 8)) ^ iArr[i17][0];
        int j18 = (((iArr4[i14 & 255] ^ j(iArr4[(i15 >> 8) & 255], 24)) ^ j(iArr4[(i16 >> 16) & 255], 16)) ^ j(iArr4[(i12 >> 24) & 255], 8)) ^ iArr[i17][1];
        int j19 = (((iArr4[i15 & 255] ^ j(iArr4[(i16 >> 8) & 255], 24)) ^ j(iArr4[(i12 >> 16) & 255], 16)) ^ j(iArr4[(i14 >> 24) & 255], 8)) ^ iArr[i17][2];
        int j20 = (((iArr4[i16 & 255] ^ j(iArr4[(i12 >> 8) & 255], 24)) ^ j(iArr4[(i14 >> 16) & 255], 16)) ^ j(iArr4[(i15 >> 24) & 255], 8)) ^ iArr[i17][3];
        byte[] bArr5 = f49676e;
        byte b10 = (bArr5[j17 & 255] & 255) ^ ((bArr5[(j18 >> 8) & 255] & 255) << 8);
        byte[] bArr6 = this.f49690d;
        int[] iArr5 = iArr[i17 + 1];
        byte b11 = ((b10 ^ ((bArr6[(j19 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j20 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[0];
        byte b12 = ((((bArr6[j18 & 255] & 255) ^ ((bArr5[(j19 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(j20 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j17 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[1];
        int i21 = (bArr5[(j20 >> 8) & 255] & 255) << 8;
        byte b13 = ((((bArr6[j20 & 255] & 255) ^ ((bArr6[(j17 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(j18 >> 16) & 255] & 255) << 16)) ^ (bArr5[(j19 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[3];
        o.m(b11, bArr4, i11 + 0);
        o.m(b12, bArr4, i11 + 4);
        o.m((((i21 ^ (bArr6[j19 & 255] & 255)) ^ ((bArr5[(j17 >> 16) & 255] & 255) << 16)) ^ (bArr5[(j18 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr5[2], bArr4, i11 + 8);
        o.m(b13, bArr4, i11 + 12);
    }

    private int[][] h(byte[] bArr, boolean z10) {
        byte[] bArr2 = bArr;
        int length = bArr2.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i10 = length >>> 2;
        int i11 = i10 + 6;
        this.f49687a = i11;
        int[] iArr = new int[2];
        iArr[1] = 4;
        iArr[0] = i11 + 1;
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        int i12 = 8;
        char c10 = 3;
        if (i10 == 4) {
            int r10 = o.r(bArr2, 0);
            iArr2[0][0] = r10;
            int r11 = o.r(bArr2, 4);
            iArr2[0][1] = r11;
            int r12 = o.r(bArr2, 8);
            iArr2[0][2] = r12;
            int r13 = o.r(bArr2, 12);
            iArr2[0][3] = r13;
            for (int i13 = 1; i13 <= 10; i13++) {
                r10 ^= k(j(r13, 8)) ^ f49678g[i13 - 1];
                int[] iArr3 = iArr2[i13];
                iArr3[0] = r10;
                r11 ^= r10;
                iArr3[1] = r11;
                r12 ^= r11;
                iArr3[2] = r12;
                r13 ^= r12;
                iArr3[3] = r13;
            }
        } else if (i10 == 6) {
            int r14 = o.r(bArr2, 0);
            iArr2[0][0] = r14;
            int r15 = o.r(bArr2, 4);
            iArr2[0][1] = r15;
            int r16 = o.r(bArr2, 8);
            iArr2[0][2] = r16;
            int r17 = o.r(bArr2, 12);
            iArr2[0][3] = r17;
            int r18 = o.r(bArr2, 16);
            int r19 = o.r(bArr2, 20);
            int i14 = 1;
            int i15 = 1;
            while (true) {
                int[] iArr4 = iArr2[i14];
                iArr4[0] = r18;
                iArr4[1] = r19;
                int k10 = k(j(r19, 8)) ^ i15;
                int i16 = i15 << 1;
                int i17 = r14 ^ k10;
                int[] iArr5 = iArr2[i14];
                iArr5[2] = i17;
                int i18 = r15 ^ i17;
                iArr5[3] = i18;
                int i19 = r16 ^ i18;
                int[] iArr6 = iArr2[i14 + 1];
                iArr6[0] = i19;
                int i20 = r17 ^ i19;
                iArr6[1] = i20;
                int i21 = r18 ^ i20;
                iArr6[2] = i21;
                int i22 = r19 ^ i21;
                iArr6[3] = i22;
                int k11 = k(j(i22, 8)) ^ i16;
                i15 = i16 << 1;
                r14 = i17 ^ k11;
                int[] iArr7 = iArr2[i14 + 2];
                iArr7[0] = r14;
                r15 = i18 ^ r14;
                iArr7[1] = r15;
                r16 = i19 ^ r15;
                iArr7[2] = r16;
                r17 = i20 ^ r16;
                iArr7[3] = r17;
                i14 += 3;
                if (i14 >= 13) {
                    break;
                }
                r18 = i21 ^ r17;
                r19 = i22 ^ r18;
            }
        } else if (i10 == 8) {
            int r20 = o.r(bArr2, 0);
            iArr2[0][0] = r20;
            int r21 = o.r(bArr2, 4);
            iArr2[0][1] = r21;
            int r22 = o.r(bArr2, 8);
            iArr2[0][2] = r22;
            int r23 = o.r(bArr2, 12);
            iArr2[0][3] = r23;
            int r24 = o.r(bArr2, 16);
            iArr2[1][0] = r24;
            int r25 = o.r(bArr2, 20);
            iArr2[1][1] = r25;
            int r26 = o.r(bArr2, 24);
            iArr2[1][2] = r26;
            int r27 = o.r(bArr2, 28);
            iArr2[1][3] = r27;
            int i23 = 2;
            int i24 = 1;
            while (true) {
                int k12 = k(j(r27, i12)) ^ i24;
                i24 <<= 1;
                r20 ^= k12;
                int[] iArr8 = iArr2[i23];
                iArr8[0] = r20;
                r21 ^= r20;
                iArr8[1] = r21;
                r22 ^= r21;
                iArr8[2] = r22;
                r23 ^= r22;
                iArr8[c10] = r23;
                int i25 = i23 + 1;
                if (i25 >= 15) {
                    break;
                }
                r24 ^= k(r23);
                int[] iArr9 = iArr2[i25];
                iArr9[0] = r24;
                r25 ^= r24;
                iArr9[1] = r25;
                r26 ^= r25;
                iArr9[2] = r26;
                r27 ^= r26;
                iArr9[3] = r27;
                i23 = i25 + 1;
                i12 = 8;
                c10 = 3;
            }
        } else {
            throw new IllegalStateException("Should never get here");
        }
        if (!z10) {
            for (int i26 = 1; i26 < this.f49687a; i26++) {
                for (int i27 = 0; i27 < 4; i27++) {
                    int[] iArr10 = iArr2[i26];
                    iArr10[i27] = i(iArr10[i27]);
                }
            }
        }
        return iArr2;
    }

    private static int i(int i10) {
        int j10 = j(i10, 8) ^ i10;
        int c10 = i10 ^ c(j10);
        int e10 = j10 ^ e(c10);
        return c10 ^ (e10 ^ j(e10, 16));
    }

    private static int j(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private static int k(int i10) {
        byte[] bArr = f49676e;
        return (bArr[(i10 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10 & 255] & 255) | ((bArr[(i10 >> 8) & 255] & 255) << 8) | ((bArr[(i10 >> 16) & 255] & 255) << 16);
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            this.f49688b = h(((n1) kVar).a(), z10);
            this.f49689c = z10;
            if (z10) {
                this.f49690d = org.bouncycastle.util.a.p(f49676e);
            } else {
                this.f49690d = org.bouncycastle.util.a.p(f49677f);
            }
        } else {
            throw new IllegalArgumentException("invalid parameter passed to AES init - " + kVar.getClass().getName());
        }
    }

    public String b() {
        return "AES";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[][] iArr = this.f49688b;
        if (iArr == null) {
            throw new IllegalStateException("AES engine not initialised");
        } else if (i10 > bArr.length - 16) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 <= bArr2.length - 16) {
            if (this.f49689c) {
                g(bArr, i10, bArr2, i11, iArr);
            } else {
                f(bArr, i10, bArr2, i11, iArr);
            }
            return 16;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int getBlockSize() {
        return 16;
    }

    public void reset() {
    }
}

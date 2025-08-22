package org.bouncycastle.crypto.engines;

import androidx.core.app.FrameMetricsAggregator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import java.lang.reflect.Array;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.apache.commons.net.ftp.l;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.signers.u;
import pe.h;

public class b1 implements f {

    /* renamed from: m  reason: collision with root package name */
    private static final int f49717m = 14;

    /* renamed from: n  reason: collision with root package name */
    private static final int f49718n = 64;

    /* renamed from: o  reason: collision with root package name */
    private static final byte[] f49719o = {0, 0, BinaryMemcacheOpcodes.APPENDQ, 1, c.f91090i1, 2, BinaryMemcacheOpcodes.PREPENDQ, -58, 75, -57, 27, a.f91198h2, 51, -18, -33, 3, 100, 4, -32, BinaryMemcacheOpcodes.APPEND, c.f91091j1, -115, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -17, 76, c.f91092k1, 8, -56, -8, 105, BinaryMemcacheOpcodes.TOUCH, -63, 125, -62, BinaryMemcacheOpcodes.GAT, -75, -7, -71, 39, 106, 77, -28, -90, c.f91093l1, -102, -55, 9, 120, 101, c.f91089h1, -118, 5, BinaryMemcacheOpcodes.SASL_AUTH, BinaryMemcacheOpcodes.PREPEND, -31, 36, 18, -16, -126, 69, 53, -109, -38, -114, -106, -113, -37, -67, 54, -48, -50, -108, BinaryMemcacheOpcodes.REPLACEQ, 92, -46, -15, h.J, 70, -125, 56, 102, -35, -3, 48, -65, 6, -117, 98, -77, c.f91083b1, -30, -104, 34, -120, -111, 16, 126, 110, 72, -61, -93, -74, BinaryMemcacheOpcodes.GATQ, 66, HttpConstants.COLON, 107, 40, a.f91202l2, -6, -123, HttpConstants.EQUALS, -70, c.f91086e1, 121, 10, BinaryMemcacheOpcodes.INCREMENTQ, -101, -97, 94, -54, 78, -44, -84, -27, -13, c.f91094m1, -89, 87, -81, 88, -88, 80, -12, -22, -42, c.f91095n1, 79, -82, -23, -43, -25, -26, -83, -24, HttpConstants.COMMA, a.f91199i2, c.f91096o1, 122, -21, BinaryMemcacheOpcodes.DECREMENTQ, 11, -11, 89, -53, 95, -80, -100, -87, 81, c.f91097p1, n.f92537c, 12, -10, 111, BinaryMemcacheOpcodes.QUITQ, -60, 73, -20, -40, 67, 31, c.f91087f1, c.f91098q1, 118, 123, -73, -52, -69, 62, 90, -5, 96, -79, -122, HttpConstants.SEMICOLON, 82, c.f91099r1, 108, -86, 85, 41, -99, -105, -78, -121, -112, 97, -66, -36, -4, u.f67656t, -107, -49, -51, 55, 63, 91, -47, a.f91201k2, 57, -124, 60, 65, c.f91100s1, 109, 71, 20, c.f91085d1, -98, 93, 86, -14, -45, -85, 68, 17, -110, -39, 35, 32, c.f91088g1, -119, -76, 124, -72, 38, 119, -103, -29, -91, 103, 74, -19, -34, -59, 49, -2, BinaryMemcacheOpcodes.FLUSHQ, 13, 99, -116, Byte.MIN_VALUE, -64, -9, 112, 7};

    /* renamed from: p  reason: collision with root package name */
    private static final byte[] f49720p;

    /* renamed from: q  reason: collision with root package name */
    private static final byte[] f49721q = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, c.f91086e1, -2, a.f91199i2, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, c.f91100s1, -81, -100, c.f91098q1, c.f91093l1, -64, -73, -3, -109, 38, 54, 63, -9, -52, c.f91091j1, -91, -27, -15, c.f91092k1, -40, 49, BinaryMemcacheOpcodes.INCREMENTQ, 4, -57, 35, -61, BinaryMemcacheOpcodes.FLUSHQ, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, c.f91096o1, 9, -125, HttpConstants.COMMA, BinaryMemcacheOpcodes.PREPENDQ, 27, 110, 90, c.f91097p1, 82, HttpConstants.SEMICOLON, -42, -77, 41, -29, c.f91089h1, -124, a.f91201k2, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, n.f92537c, 80, 60, -97, -88, 81, -93, h.J, -113, -110, -99, 56, -11, u.f67656t, -74, -38, BinaryMemcacheOpcodes.SASL_AUTH, 16, -1, -13, -46, -51, 12, BinaryMemcacheOpcodes.REPLACEQ, -20, 95, -105, 68, BinaryMemcacheOpcodes.QUITQ, -60, -89, 126, HttpConstants.EQUALS, 100, 93, BinaryMemcacheOpcodes.APPENDQ, c.f91094m1, 96, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 79, -36, 34, c.f91085d1, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, c.f91090i1, HttpConstants.COLON, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, c.f91083b1, c.f91088g1, BinaryMemcacheOpcodes.TOUCH, -90, -76, -58, -24, -35, c.f91095n1, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, BinaryMemcacheOpcodes.APPEND, 97, 53, 87, -71, -122, -63, BinaryMemcacheOpcodes.GAT, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, BinaryMemcacheOpcodes.GATQ, -121, -23, -50, 85, 40, -33, -116, c.f91099r1, -119, 13, -65, -26, 66, a.f91198h2, 65, -103, c.f91087f1, BinaryMemcacheOpcodes.PREPEND, -80, a.f91202l2, -69, BinaryMemcacheOpcodes.DECREMENTQ};

    /* renamed from: r  reason: collision with root package name */
    private static final byte[] f49722r = {82, 9, 106, -43, 48, 54, -91, 56, -65, h.J, -93, -98, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -13, a.f91199i2, -5, 124, -29, 57, -126, -101, c.f91089h1, -1, -121, c.f91091j1, -114, 67, 68, -60, -34, -23, -53, a.f91202l2, 123, -108, c.f91090i1, -90, -62, 35, HttpConstants.EQUALS, -18, 76, -107, 11, 66, -6, -61, 78, 8, c.f91088g1, c.f91099r1, 102, 40, -39, 36, -78, 118, 91, c.f91100s1, 73, 109, -117, -47, c.f91083b1, c.f91093l1, -8, -10, 100, -122, a.f91198h2, -104, BinaryMemcacheOpcodes.DECREMENTQ, -44, c.f91098q1, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, BinaryMemcacheOpcodes.INCREMENTQ, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, u.f67656t, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, HttpConstants.COMMA, BinaryMemcacheOpcodes.GATQ, -113, -54, 63, BinaryMemcacheOpcodes.PREPEND, 2, -63, -81, -67, 3, 1, BinaryMemcacheOpcodes.REPLACEQ, -118, 107, HttpConstants.COLON, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, c.f91094m1, -106, -84, c.f91095n1, 34, -25, -83, 53, -123, -30, -7, 55, -24, BinaryMemcacheOpcodes.TOUCH, c.f91096o1, -33, 110, 71, -15, BinaryMemcacheOpcodes.PREPENDQ, c.f91092k1, BinaryMemcacheOpcodes.GAT, 41, -59, -119, 111, -73, 98, BinaryMemcacheOpcodes.APPEND, -86, BinaryMemcacheOpcodes.FLUSHQ, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, Byte.MIN_VALUE, -20, 95, 96, 81, n.f92537c, -87, BinaryMemcacheOpcodes.APPENDQ, -75, 74, 13, c.f91087f1, -27, 122, -97, -109, -55, -100, -17, c.f91097p1, -32, HttpConstants.SEMICOLON, 77, -82, c.f91085d1, -11, -80, -56, -21, -69, 60, -125, a.f91201k2, -103, 97, BinaryMemcacheOpcodes.QUITQ, c.f91086e1, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, BinaryMemcacheOpcodes.SASL_AUTH, 12, 125};

    /* renamed from: s  reason: collision with root package name */
    private static final int[] f49723s = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, l.f94880h, 179, 125, 250, org.apache.commons.net.telnet.f.f95301r, 197, 145};

    /* renamed from: t  reason: collision with root package name */
    static byte[][] f49724t = {new byte[]{0, 8, 16, BinaryMemcacheOpcodes.FLUSHQ}, new byte[]{0, 8, 16, BinaryMemcacheOpcodes.FLUSHQ}, new byte[]{0, 8, 16, BinaryMemcacheOpcodes.FLUSHQ}, new byte[]{0, 8, 16, 32}, new byte[]{0, 8, BinaryMemcacheOpcodes.FLUSHQ, 32}};

    /* renamed from: u  reason: collision with root package name */
    static byte[][] f49725u = {new byte[]{0, BinaryMemcacheOpcodes.FLUSHQ, 16, 8}, new byte[]{0, 32, BinaryMemcacheOpcodes.FLUSHQ, 16}, new byte[]{0, 40, 32, BinaryMemcacheOpcodes.FLUSHQ}, new byte[]{0, 48, 40, BinaryMemcacheOpcodes.FLUSHQ}, new byte[]{0, 56, 40, 32}};

    /* renamed from: a  reason: collision with root package name */
    private int f49726a;

    /* renamed from: b  reason: collision with root package name */
    private long f49727b;

    /* renamed from: c  reason: collision with root package name */
    private int f49728c;

    /* renamed from: d  reason: collision with root package name */
    private int f49729d;

    /* renamed from: e  reason: collision with root package name */
    private long[][] f49730e;

    /* renamed from: f  reason: collision with root package name */
    private long f49731f;

    /* renamed from: g  reason: collision with root package name */
    private long f49732g;

    /* renamed from: h  reason: collision with root package name */
    private long f49733h;

    /* renamed from: i  reason: collision with root package name */
    private long f49734i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f49735j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f49736k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f49737l;

    static {
        byte[] bArr = new byte[FrameMetricsAggregator.f8108u];
        // fill-array-data instruction
        bArr[0] = 0;
        bArr[1] = 3;
        bArr[2] = 5;
        bArr[3] = 15;
        bArr[4] = 17;
        bArr[5] = 51;
        bArr[6] = 85;
        bArr[7] = -1;
        bArr[8] = 26;
        bArr[9] = 46;
        bArr[10] = 114;
        bArr[11] = -106;
        bArr[12] = -95;
        bArr[13] = -8;
        bArr[14] = 19;
        bArr[15] = 53;
        bArr[16] = 95;
        bArr[17] = -31;
        bArr[18] = 56;
        bArr[19] = 72;
        bArr[20] = -40;
        bArr[21] = 115;
        bArr[22] = -107;
        bArr[23] = -92;
        bArr[24] = -9;
        bArr[25] = 2;
        bArr[26] = 6;
        bArr[27] = 10;
        bArr[28] = 30;
        bArr[29] = 34;
        bArr[30] = 102;
        bArr[31] = -86;
        bArr[32] = -27;
        bArr[33] = 52;
        bArr[34] = 92;
        bArr[35] = -28;
        bArr[36] = 55;
        bArr[37] = 89;
        bArr[38] = -21;
        bArr[39] = 38;
        bArr[40] = 106;
        bArr[41] = -66;
        bArr[42] = -39;
        bArr[43] = 112;
        bArr[44] = -112;
        bArr[45] = -85;
        bArr[46] = -26;
        bArr[47] = 49;
        bArr[48] = 83;
        bArr[49] = -11;
        bArr[50] = 4;
        bArr[51] = 12;
        bArr[52] = 20;
        bArr[53] = 60;
        bArr[54] = 68;
        bArr[55] = -52;
        bArr[56] = 79;
        bArr[57] = -47;
        bArr[58] = 104;
        bArr[59] = -72;
        bArr[60] = -45;
        bArr[61] = 110;
        bArr[62] = -78;
        bArr[63] = -51;
        bArr[64] = 76;
        bArr[65] = -44;
        bArr[66] = 103;
        bArr[67] = -87;
        bArr[68] = -32;
        bArr[69] = 59;
        bArr[70] = 77;
        bArr[71] = -41;
        bArr[72] = 98;
        bArr[73] = -90;
        bArr[74] = -15;
        bArr[75] = 8;
        bArr[76] = 24;
        bArr[77] = 40;
        bArr[78] = 120;
        bArr[79] = -120;
        bArr[80] = -125;
        bArr[81] = -98;
        bArr[82] = -71;
        bArr[83] = -48;
        bArr[84] = 107;
        bArr[85] = -67;
        bArr[86] = -36;
        bArr[87] = 127;
        bArr[88] = -127;
        bArr[89] = -104;
        bArr[90] = -77;
        bArr[91] = -50;
        bArr[92] = 73;
        bArr[93] = -37;
        bArr[94] = 118;
        bArr[95] = -102;
        bArr[96] = -75;
        bArr[97] = -60;
        bArr[98] = 87;
        bArr[99] = -7;
        bArr[100] = 16;
        bArr[101] = 48;
        bArr[102] = 80;
        bArr[103] = -16;
        bArr[104] = 11;
        bArr[105] = 29;
        bArr[106] = 39;
        bArr[107] = 105;
        bArr[108] = -69;
        bArr[109] = -42;
        bArr[110] = 97;
        bArr[111] = -93;
        bArr[112] = -2;
        bArr[113] = 25;
        bArr[114] = 43;
        bArr[115] = 125;
        bArr[116] = -121;
        bArr[117] = -110;
        bArr[118] = -83;
        bArr[119] = -20;
        bArr[120] = 47;
        bArr[121] = 113;
        bArr[122] = -109;
        bArr[123] = -82;
        bArr[124] = -23;
        bArr[125] = 32;
        bArr[126] = 96;
        bArr[127] = -96;
        bArr[128] = -5;
        bArr[129] = 22;
        bArr[130] = 58;
        bArr[131] = 78;
        bArr[132] = -46;
        bArr[133] = 109;
        bArr[134] = -73;
        bArr[135] = -62;
        bArr[136] = 93;
        bArr[137] = -25;
        bArr[138] = 50;
        bArr[139] = 86;
        bArr[140] = -6;
        bArr[141] = 21;
        bArr[142] = 63;
        bArr[143] = 65;
        bArr[144] = -61;
        bArr[145] = 94;
        bArr[146] = -30;
        bArr[147] = 61;
        bArr[148] = 71;
        bArr[149] = -55;
        bArr[150] = 64;
        bArr[151] = -64;
        bArr[152] = 91;
        bArr[153] = -19;
        bArr[154] = 44;
        bArr[155] = 116;
        bArr[156] = -100;
        bArr[157] = -65;
        bArr[158] = -38;
        bArr[159] = 117;
        bArr[160] = -97;
        bArr[161] = -70;
        bArr[162] = -43;
        bArr[163] = 100;
        bArr[164] = -84;
        bArr[165] = -17;
        bArr[166] = 42;
        bArr[167] = 126;
        bArr[168] = -126;
        bArr[169] = -99;
        bArr[170] = -68;
        bArr[171] = -33;
        bArr[172] = 122;
        bArr[173] = -114;
        bArr[174] = -119;
        bArr[175] = -128;
        bArr[176] = -101;
        bArr[177] = -74;
        bArr[178] = -63;
        bArr[179] = 88;
        bArr[180] = -24;
        bArr[181] = 35;
        bArr[182] = 101;
        bArr[183] = -81;
        bArr[184] = -22;
        bArr[185] = 37;
        bArr[186] = 111;
        bArr[187] = -79;
        bArr[188] = -56;
        bArr[189] = 67;
        bArr[190] = -59;
        bArr[191] = 84;
        bArr[192] = -4;
        bArr[193] = 31;
        bArr[194] = 33;
        bArr[195] = 99;
        bArr[196] = -91;
        bArr[197] = -12;
        bArr[198] = 7;
        bArr[199] = 9;
        bArr[200] = 27;
        bArr[201] = 45;
        bArr[202] = 119;
        bArr[203] = -103;
        bArr[204] = -80;
        bArr[205] = -53;
        bArr[206] = 70;
        bArr[207] = -54;
        bArr[208] = 69;
        bArr[209] = -49;
        bArr[210] = 74;
        bArr[211] = -34;
        bArr[212] = 121;
        bArr[213] = -117;
        bArr[214] = -122;
        bArr[215] = -111;
        bArr[216] = -88;
        bArr[217] = -29;
        bArr[218] = 62;
        bArr[219] = 66;
        bArr[220] = -58;
        bArr[221] = 81;
        bArr[222] = -13;
        bArr[223] = 14;
        bArr[224] = 18;
        bArr[225] = 54;
        bArr[226] = 90;
        bArr[227] = -18;
        bArr[228] = 41;
        bArr[229] = 123;
        bArr[230] = -115;
        bArr[231] = -116;
        bArr[232] = -113;
        bArr[233] = -118;
        bArr[234] = -123;
        bArr[235] = -108;
        bArr[236] = -89;
        bArr[237] = -14;
        bArr[238] = 13;
        bArr[239] = 23;
        bArr[240] = 57;
        bArr[241] = 75;
        bArr[242] = -35;
        bArr[243] = 124;
        bArr[244] = -124;
        bArr[245] = -105;
        bArr[246] = -94;
        bArr[247] = -3;
        bArr[248] = 28;
        bArr[249] = 36;
        bArr[250] = 108;
        bArr[251] = -76;
        bArr[252] = -57;
        bArr[253] = 82;
        bArr[254] = -10;
        bArr[255] = 1;
        bArr[256] = 3;
        bArr[257] = 5;
        bArr[258] = 15;
        bArr[259] = 17;
        bArr[260] = 51;
        bArr[261] = 85;
        bArr[262] = -1;
        bArr[263] = 26;
        bArr[264] = 46;
        bArr[265] = 114;
        bArr[266] = -106;
        bArr[267] = -95;
        bArr[268] = -8;
        bArr[269] = 19;
        bArr[270] = 53;
        bArr[271] = 95;
        bArr[272] = -31;
        bArr[273] = 56;
        bArr[274] = 72;
        bArr[275] = -40;
        bArr[276] = 115;
        bArr[277] = -107;
        bArr[278] = -92;
        bArr[279] = -9;
        bArr[280] = 2;
        bArr[281] = 6;
        bArr[282] = 10;
        bArr[283] = 30;
        bArr[284] = 34;
        bArr[285] = 102;
        bArr[286] = -86;
        bArr[287] = -27;
        bArr[288] = 52;
        bArr[289] = 92;
        bArr[290] = -28;
        bArr[291] = 55;
        bArr[292] = 89;
        bArr[293] = -21;
        bArr[294] = 38;
        bArr[295] = 106;
        bArr[296] = -66;
        bArr[297] = -39;
        bArr[298] = 112;
        bArr[299] = -112;
        bArr[300] = -85;
        bArr[301] = -26;
        bArr[302] = 49;
        bArr[303] = 83;
        bArr[304] = -11;
        bArr[305] = 4;
        bArr[306] = 12;
        bArr[307] = 20;
        bArr[308] = 60;
        bArr[309] = 68;
        bArr[310] = -52;
        bArr[311] = 79;
        bArr[312] = -47;
        bArr[313] = 104;
        bArr[314] = -72;
        bArr[315] = -45;
        bArr[316] = 110;
        bArr[317] = -78;
        bArr[318] = -51;
        bArr[319] = 76;
        bArr[320] = -44;
        bArr[321] = 103;
        bArr[322] = -87;
        bArr[323] = -32;
        bArr[324] = 59;
        bArr[325] = 77;
        bArr[326] = -41;
        bArr[327] = 98;
        bArr[328] = -90;
        bArr[329] = -15;
        bArr[330] = 8;
        bArr[331] = 24;
        bArr[332] = 40;
        bArr[333] = 120;
        bArr[334] = -120;
        bArr[335] = -125;
        bArr[336] = -98;
        bArr[337] = -71;
        bArr[338] = -48;
        bArr[339] = 107;
        bArr[340] = -67;
        bArr[341] = -36;
        bArr[342] = 127;
        bArr[343] = -127;
        bArr[344] = -104;
        bArr[345] = -77;
        bArr[346] = -50;
        bArr[347] = 73;
        bArr[348] = -37;
        bArr[349] = 118;
        bArr[350] = -102;
        bArr[351] = -75;
        bArr[352] = -60;
        bArr[353] = 87;
        bArr[354] = -7;
        bArr[355] = 16;
        bArr[356] = 48;
        bArr[357] = 80;
        bArr[358] = -16;
        bArr[359] = 11;
        bArr[360] = 29;
        bArr[361] = 39;
        bArr[362] = 105;
        bArr[363] = -69;
        bArr[364] = -42;
        bArr[365] = 97;
        bArr[366] = -93;
        bArr[367] = -2;
        bArr[368] = 25;
        bArr[369] = 43;
        bArr[370] = 125;
        bArr[371] = -121;
        bArr[372] = -110;
        bArr[373] = -83;
        bArr[374] = -20;
        bArr[375] = 47;
        bArr[376] = 113;
        bArr[377] = -109;
        bArr[378] = -82;
        bArr[379] = -23;
        bArr[380] = 32;
        bArr[381] = 96;
        bArr[382] = -96;
        bArr[383] = -5;
        bArr[384] = 22;
        bArr[385] = 58;
        bArr[386] = 78;
        bArr[387] = -46;
        bArr[388] = 109;
        bArr[389] = -73;
        bArr[390] = -62;
        bArr[391] = 93;
        bArr[392] = -25;
        bArr[393] = 50;
        bArr[394] = 86;
        bArr[395] = -6;
        bArr[396] = 21;
        bArr[397] = 63;
        bArr[398] = 65;
        bArr[399] = -61;
        bArr[400] = 94;
        bArr[401] = -30;
        bArr[402] = 61;
        bArr[403] = 71;
        bArr[404] = -55;
        bArr[405] = 64;
        bArr[406] = -64;
        bArr[407] = 91;
        bArr[408] = -19;
        bArr[409] = 44;
        bArr[410] = 116;
        bArr[411] = -100;
        bArr[412] = -65;
        bArr[413] = -38;
        bArr[414] = 117;
        bArr[415] = -97;
        bArr[416] = -70;
        bArr[417] = -43;
        bArr[418] = 100;
        bArr[419] = -84;
        bArr[420] = -17;
        bArr[421] = 42;
        bArr[422] = 126;
        bArr[423] = -126;
        bArr[424] = -99;
        bArr[425] = -68;
        bArr[426] = -33;
        bArr[427] = 122;
        bArr[428] = -114;
        bArr[429] = -119;
        bArr[430] = -128;
        bArr[431] = -101;
        bArr[432] = -74;
        bArr[433] = -63;
        bArr[434] = 88;
        bArr[435] = -24;
        bArr[436] = 35;
        bArr[437] = 101;
        bArr[438] = -81;
        bArr[439] = -22;
        bArr[440] = 37;
        bArr[441] = 111;
        bArr[442] = -79;
        bArr[443] = -56;
        bArr[444] = 67;
        bArr[445] = -59;
        bArr[446] = 84;
        bArr[447] = -4;
        bArr[448] = 31;
        bArr[449] = 33;
        bArr[450] = 99;
        bArr[451] = -91;
        bArr[452] = -12;
        bArr[453] = 7;
        bArr[454] = 9;
        bArr[455] = 27;
        bArr[456] = 45;
        bArr[457] = 119;
        bArr[458] = -103;
        bArr[459] = -80;
        bArr[460] = -53;
        bArr[461] = 70;
        bArr[462] = -54;
        bArr[463] = 69;
        bArr[464] = -49;
        bArr[465] = 74;
        bArr[466] = -34;
        bArr[467] = 121;
        bArr[468] = -117;
        bArr[469] = -122;
        bArr[470] = -111;
        bArr[471] = -88;
        bArr[472] = -29;
        bArr[473] = 62;
        bArr[474] = 66;
        bArr[475] = -58;
        bArr[476] = 81;
        bArr[477] = -13;
        bArr[478] = 14;
        bArr[479] = 18;
        bArr[480] = 54;
        bArr[481] = 90;
        bArr[482] = -18;
        bArr[483] = 41;
        bArr[484] = 123;
        bArr[485] = -115;
        bArr[486] = -116;
        bArr[487] = -113;
        bArr[488] = -118;
        bArr[489] = -123;
        bArr[490] = -108;
        bArr[491] = -89;
        bArr[492] = -14;
        bArr[493] = 13;
        bArr[494] = 23;
        bArr[495] = 57;
        bArr[496] = 75;
        bArr[497] = -35;
        bArr[498] = 124;
        bArr[499] = -124;
        bArr[500] = -105;
        bArr[501] = -94;
        bArr[502] = -3;
        bArr[503] = 28;
        bArr[504] = 36;
        bArr[505] = 108;
        bArr[506] = -76;
        bArr[507] = -57;
        bArr[508] = 82;
        bArr[509] = -10;
        bArr[510] = 1;
        f49720p = bArr;
    }

    public b1() {
        this(128);
    }

    public b1(int i10) {
        if (i10 == 128) {
            this.f49726a = 32;
            this.f49727b = 4294967295L;
            this.f49736k = f49724t[0];
            this.f49737l = f49725u[0];
        } else if (i10 == 160) {
            this.f49726a = 40;
            this.f49727b = 1099511627775L;
            this.f49736k = f49724t[1];
            this.f49737l = f49725u[1];
        } else if (i10 == 192) {
            this.f49726a = 48;
            this.f49727b = 281474976710655L;
            this.f49736k = f49724t[2];
            this.f49737l = f49725u[2];
        } else if (i10 == 224) {
            this.f49726a = 56;
            this.f49727b = 72057594037927935L;
            this.f49736k = f49724t[3];
            this.f49737l = f49725u[3];
        } else if (i10 == 256) {
            this.f49726a = 64;
            this.f49727b = -1;
            this.f49736k = f49724t[4];
            this.f49737l = f49725u[4];
        } else {
            throw new IllegalArgumentException("unknown blocksize to Rijndael");
        }
        this.f49729d = i10;
    }

    private void c() {
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        for (int i10 = 0; i10 < this.f49726a; i10 += 8) {
            int i11 = (int) ((this.f49731f >> i10) & 255);
            int i12 = (int) ((this.f49732g >> i10) & 255);
            int i13 = (int) ((this.f49733h >> i10) & 255);
            long j14 = j12;
            int i14 = (int) ((this.f49734i >> i10) & 255);
            byte b10 = -1;
            byte b11 = i11 != 0 ? f49719o[i11 & 255] & 255 : -1;
            byte b12 = i12 != 0 ? f49719o[i12 & 255] & 255 : -1;
            byte b13 = i13 != 0 ? f49719o[i13 & 255] & 255 : -1;
            if (i14 != 0) {
                b10 = f49719o[i14 & 255] & 255;
            }
            j10 |= ((long) ((((r(b11) ^ p(b12)) ^ q(b13)) ^ o(b10)) & 255)) << i10;
            j13 |= ((long) ((((r(b12) ^ p(b13)) ^ q(b10)) ^ o(b11)) & 255)) << i10;
            j11 |= ((long) ((((r(b13) ^ p(b10)) ^ q(b11)) ^ o(b12)) & 255)) << i10;
            j12 = (((long) ((((r(b10) ^ p(b11)) ^ q(b12)) ^ o(b13)) & 255)) << i10) | j14;
        }
        this.f49731f = j10;
        this.f49732g = j13;
        this.f49733h = j11;
        this.f49734i = j12;
    }

    private void e(long[] jArr) {
        this.f49731f ^= jArr[0];
        this.f49732g ^= jArr[1];
        this.f49733h ^= jArr[2];
        this.f49734i ^= jArr[3];
    }

    private void f() {
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        for (int i10 = 0; i10 < this.f49726a; i10 += 8) {
            int i11 = (int) ((this.f49731f >> i10) & 255);
            int i12 = (int) ((this.f49732g >> i10) & 255);
            int i13 = (int) ((this.f49733h >> i10) & 255);
            long j14 = j12;
            int i14 = (int) ((this.f49734i >> i10) & 255);
            j10 |= ((long) ((((m(i11) ^ n(i12)) ^ i13) ^ i14) & 255)) << i10;
            j13 |= ((long) ((((m(i12) ^ n(i13)) ^ i14) ^ i11) & 255)) << i10;
            j11 |= ((long) ((((m(i13) ^ n(i14)) ^ i11) ^ i12) & 255)) << i10;
            j12 = (((long) ((((m(i14) ^ n(i11)) ^ i12) ^ i13) & 255)) << i10) | j14;
        }
        this.f49731f = j10;
        this.f49732g = j13;
        this.f49733h = j11;
        this.f49734i = j12;
    }

    private void g(byte[] bArr) {
        this.f49732g = t(this.f49732g, bArr[1]);
        this.f49733h = t(this.f49733h, bArr[2]);
        this.f49734i = t(this.f49734i, bArr[3]);
    }

    private void h(byte[] bArr) {
        this.f49731f = i(this.f49731f, bArr);
        this.f49732g = i(this.f49732g, bArr);
        this.f49733h = i(this.f49733h, bArr);
        this.f49734i = i(this.f49734i, bArr);
    }

    private long i(long j10, byte[] bArr) {
        long j11 = 0;
        for (int i10 = 0; i10 < this.f49726a; i10 += 8) {
            j11 |= ((long) (bArr[(int) ((j10 >> i10) & 255)] & 255)) << i10;
        }
        return j11;
    }

    private void j(long[][] jArr) {
        e(jArr[this.f49728c]);
        h(f49722r);
        g(this.f49737l);
        for (int i10 = this.f49728c - 1; i10 > 0; i10--) {
            e(jArr[i10]);
            c();
            h(f49722r);
            g(this.f49737l);
        }
        e(jArr[0]);
    }

    private void k(long[][] jArr) {
        e(jArr[0]);
        for (int i10 = 1; i10 < this.f49728c; i10++) {
            h(f49721q);
            g(this.f49736k);
            f();
            e(jArr[i10]);
        }
        h(f49721q);
        g(this.f49736k);
        e(jArr[this.f49728c]);
    }

    private long[][] l(byte[] bArr) {
        int i10;
        int i11;
        byte[] bArr2 = bArr;
        int i12 = 8;
        int length = bArr2.length * 8;
        byte[][] bArr3 = (byte[][]) Array.newInstance(Byte.TYPE, new int[]{4, 64});
        long[][] jArr = (long[][]) Array.newInstance(Long.TYPE, new int[]{15, 4});
        int i13 = 4;
        if (length == 128) {
            i10 = 4;
        } else if (length == 160) {
            i10 = 5;
        } else if (length == 192) {
            i10 = 6;
        } else if (length == 224) {
            i10 = 7;
        } else if (length == 256) {
            i10 = 8;
        } else {
            throw new IllegalArgumentException("Key length not 128/160/192/224/256 bits.");
        }
        this.f49728c = length >= this.f49729d ? i10 + 6 : (this.f49726a / 8) + 6;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i15 < bArr2.length) {
            bArr3[i15 % 4][i15 / 4] = bArr2[i16];
            i15++;
            i16++;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < i10 && i18 < (this.f49728c + 1) * (this.f49726a / 8)) {
            int i19 = 0;
            while (i19 < i13) {
                int i20 = this.f49726a;
                long[] jArr2 = jArr[i18 / (i20 / 8)];
                jArr2[i19] = (((long) (bArr3[i19][i17] & 255)) << ((i18 * 8) % i20)) | jArr2[i19];
                i19++;
                i13 = 4;
            }
            i17++;
            i18++;
            i13 = 4;
        }
        int i21 = 0;
        while (i18 < (this.f49728c + 1) * (this.f49726a / i12)) {
            int i22 = i14;
            while (i22 < 4) {
                byte[] bArr4 = bArr3[i22];
                i22++;
                bArr4[i14] = (byte) (bArr4[i14] ^ f49721q[bArr3[i22 % 4][i10 - 1] & 255]);
            }
            byte[] bArr5 = bArr3[i14];
            int i23 = i21 + 1;
            bArr5[i14] = (byte) (f49723s[i21] ^ bArr5[i14]);
            int i24 = 1;
            if (i10 <= 6) {
                while (i24 < i10) {
                    for (int i25 = i14; i25 < 4; i25++) {
                        byte[] bArr6 = bArr3[i25];
                        bArr6[i24] = (byte) (bArr6[i24] ^ bArr6[i24 - 1]);
                    }
                    i24++;
                }
            } else {
                while (true) {
                    i11 = 4;
                    if (i24 >= 4) {
                        break;
                    }
                    int i26 = i14;
                    while (i26 < i11) {
                        byte[] bArr7 = bArr3[i26];
                        bArr7[i24] = (byte) (bArr7[i24] ^ bArr7[i24 - 1]);
                        i26++;
                        i11 = 4;
                    }
                    i24++;
                }
                for (int i27 = i14; i27 < 4; i27++) {
                    byte[] bArr8 = bArr3[i27];
                    bArr8[4] = (byte) (bArr8[4] ^ f49721q[bArr8[3] & 255]);
                }
                int i28 = 5;
                while (i28 < i10) {
                    int i29 = i14;
                    while (i29 < i11) {
                        byte[] bArr9 = bArr3[i29];
                        bArr9[i28] = (byte) (bArr9[i28] ^ bArr9[i28 - 1]);
                        i29++;
                        i11 = 4;
                    }
                    i28++;
                    i11 = 4;
                }
            }
            int i30 = i14;
            while (i30 < i10 && i18 < (this.f49728c + 1) * (this.f49726a / i12)) {
                for (int i31 = i14; i31 < 4; i31++) {
                    int i32 = this.f49726a;
                    long[] jArr3 = jArr[i18 / (i32 / 8)];
                    jArr3[i31] = (((long) (bArr3[i31][i30] & 255)) << ((i18 * 8) % i32)) | jArr3[i31];
                }
                i30++;
                i18++;
                i14 = 0;
                i12 = 8;
            }
            i21 = i23;
            i14 = 0;
            i12 = 8;
        }
        return jArr;
    }

    private byte m(int i10) {
        if (i10 != 0) {
            return f49720p[(f49719o[i10] & 255) + BinaryMemcacheOpcodes.APPENDQ];
        }
        return 0;
    }

    private byte n(int i10) {
        if (i10 != 0) {
            return f49720p[(f49719o[i10] & 255) + 1];
        }
        return 0;
    }

    private byte o(int i10) {
        if (i10 >= 0) {
            return f49720p[i10 + 199];
        }
        return 0;
    }

    private byte p(int i10) {
        if (i10 >= 0) {
            return f49720p[i10 + 104];
        }
        return 0;
    }

    private byte q(int i10) {
        if (i10 >= 0) {
            return f49720p[i10 + org.apache.commons.net.telnet.f.f95302s];
        }
        return 0;
    }

    private byte r(int i10) {
        if (i10 >= 0) {
            return f49720p[i10 + org.apache.commons.net.nntp.h.f95111k];
        }
        return 0;
    }

    private void s(byte[] bArr, int i10) {
        for (int i11 = 0; i11 != this.f49726a; i11 += 8) {
            int i12 = i10 + 1;
            bArr[i10] = (byte) ((int) (this.f49731f >> i11));
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((int) (this.f49732g >> i11));
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((int) (this.f49733h >> i11));
            i10 = i14 + 1;
            bArr[i14] = (byte) ((int) (this.f49734i >> i11));
        }
    }

    private long t(long j10, int i10) {
        return ((j10 << (this.f49726a - i10)) | (j10 >>> i10)) & this.f49727b;
    }

    private void u(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        this.f49731f = (long) (bArr[i10] & 255);
        int i12 = i11 + 1;
        this.f49732g = (long) (bArr[i11] & 255);
        int i13 = i12 + 1;
        this.f49733h = (long) (bArr[i12] & 255);
        int i14 = i13 + 1;
        this.f49734i = (long) (bArr[i13] & 255);
        for (int i15 = 8; i15 != this.f49726a; i15 += 8) {
            int i16 = i14 + 1;
            this.f49731f |= ((long) (bArr[i14] & 255)) << i15;
            int i17 = i16 + 1;
            this.f49732g |= ((long) (bArr[i16] & 255)) << i15;
            int i18 = i17 + 1;
            this.f49733h |= ((long) (bArr[i17] & 255)) << i15;
            i14 = i18 + 1;
            this.f49734i |= ((long) (bArr[i18] & 255)) << i15;
        }
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            this.f49730e = l(((n1) kVar).a());
            this.f49735j = z10;
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to Rijndael init - " + kVar.getClass().getName());
    }

    public String b() {
        return "Rijndael";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.f49730e != null) {
            int i12 = this.f49726a;
            if ((i12 / 2) + i10 > bArr.length) {
                throw new DataLengthException("input buffer too short");
            } else if ((i12 / 2) + i11 <= bArr2.length) {
                boolean z10 = this.f49735j;
                u(bArr, i10);
                long[][] jArr = this.f49730e;
                if (z10) {
                    k(jArr);
                } else {
                    j(jArr);
                }
                s(bArr2, i11);
                return this.f49726a / 2;
            } else {
                throw new OutputLengthException("output buffer too short");
            }
        } else {
            throw new IllegalStateException("Rijndael engine not initialised");
        }
    }

    public int getBlockSize() {
        return this.f49726a / 2;
    }

    public void reset() {
    }
}

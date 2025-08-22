package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.util.o;
import pe.h;

public class v implements f {

    /* renamed from: h  reason: collision with root package name */
    private static final int f50209h = 10;

    /* renamed from: i  reason: collision with root package name */
    private static final int f50210i = 14;

    /* renamed from: j  reason: collision with root package name */
    private static final int f50211j = 18;

    /* renamed from: k  reason: collision with root package name */
    private static final byte[] f50212k = {-88, 67, 95, 6, 107, c.f91096o1, 108, 89, c.f91092k1, -33, -121, -107, BinaryMemcacheOpcodes.QUITQ, -16, -40, 9, 109, -13, BinaryMemcacheOpcodes.GAT, -53, -55, 77, HttpConstants.COMMA, -81, 121, -32, -105, -3, 111, 75, 69, 57, 62, -35, -93, 79, -76, -74, -102, BinaryMemcacheOpcodes.APPEND, 31, -65, BinaryMemcacheOpcodes.INCREMENTQ, -31, 73, -46, -109, -58, -110, c.f91093l1, -98, 97, -47, 99, -6, -18, -12, BinaryMemcacheOpcodes.APPENDQ, -43, -83, 88, c.f91098q1, -69, c.f91099r1, -36, -14, -125, 55, 66, -28, 122, c.f91090i1, -100, -52, -85, 74, -113, 110, 4, 39, c.f91088g1, -25, -30, 90, -106, BinaryMemcacheOpcodes.DECREMENTQ, 35, c.f91086e1, -62, 101, 102, BinaryMemcacheOpcodes.PREPEND, u.f67656t, -87, 71, 65, c.f91091j1, 72, -4, -73, 106, -120, -91, a.f91201k2, -122, -7, 91, -37, 56, 123, -61, BinaryMemcacheOpcodes.GATQ, 34, 51, 36, 40, 54, -57, -78, HttpConstants.SEMICOLON, -114, 119, -70, -11, 20, -97, 8, 85, -101, 76, -2, 96, 92, -38, BinaryMemcacheOpcodes.FLUSHQ, 70, -51, 125, BinaryMemcacheOpcodes.SASL_AUTH, -80, 63, 27, -119, -1, -21, -124, 105, HttpConstants.COLON, -99, a.f91199i2, -45, 112, 103, h.J, -75, -34, 93, 48, -111, -79, 120, 17, 1, -27, 0, a.f91198h2, -104, c.f91097p1, -59, 2, -90, c.f91095n1, c.f91087f1, 11, c.f91100s1, 118, -77, -66, -50, -67, -82, -23, -118, 49, BinaryMemcacheOpcodes.TOUCH, -20, -15, -103, -108, -86, -10, 38, c.f91089h1, -17, -24, -116, 53, 3, -44, n.f92537c, -5, 5, -63, 94, -112, 32, HttpConstants.EQUALS, -126, -9, -22, 10, 13, 126, -8, 80, BinaryMemcacheOpcodes.PREPENDQ, -60, 7, 87, -72, 60, 98, -29, -56, -84, 82, 100, 16, -48, -39, BinaryMemcacheOpcodes.REPLACEQ, 12, 18, 41, 81, -71, -49, -42, c.f91094m1, -115, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, a.f91202l2, -64, -19, 78, 68, -89, c.f91085d1, -123, c.f91083b1, -26, -54, 124, -117, 86, Byte.MIN_VALUE};

    /* renamed from: l  reason: collision with root package name */
    private static final byte[] f50213l = {-50, -69, -21, -110, -22, -53, BinaryMemcacheOpcodes.REPLACEQ, -63, -23, HttpConstants.COLON, -42, -78, -46, -112, BinaryMemcacheOpcodes.QUITQ, -8, 66, BinaryMemcacheOpcodes.INCREMENTQ, 86, -76, 101, BinaryMemcacheOpcodes.TOUCH, -120, 67, -59, 92, 54, -70, -11, 87, 103, -115, 49, -10, 100, 88, -98, -12, 34, -86, c.f91096o1, BinaryMemcacheOpcodes.PREPEND, 2, -79, -33, 109, c.f91094m1, 77, 124, 38, c.f91088g1, -9, 8, 93, 68, 62, -97, 20, -56, -82, a.f91202l2, 16, -40, u.f67656t, BinaryMemcacheOpcodes.PREPENDQ, 107, 105, -13, -67, 51, -85, -6, -47, -101, a.f91198h2, 78, BinaryMemcacheOpcodes.DECREMENTQ, -107, -111, -18, 76, 99, -114, 91, -52, 60, BinaryMemcacheOpcodes.APPENDQ, c.f91099r1, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 73, 123, -39, 111, 55, 96, -54, -25, c.f91086e1, 72, -3, -106, 69, -4, 65, 18, 13, 121, -27, -119, -116, -29, 32, 48, -36, -73, 108, 74, -75, 63, -105, -44, 98, c.f91087f1, 6, c.f91098q1, -91, -125, 95, c.f91085d1, -38, -55, 0, 126, c.f91100s1, 85, -65, 17, -43, -100, -49, BinaryMemcacheOpcodes.APPEND, 10, HttpConstants.EQUALS, 81, 125, -109, 27, -2, -60, 71, 9, -122, 11, -113, -99, 106, 7, -71, -80, -104, BinaryMemcacheOpcodes.FLUSHQ, c.f91090i1, c.f91092k1, 75, -17, HttpConstants.SEMICOLON, 112, c.f91097p1, -28, h.J, -1, -61, -87, -26, 120, -7, -117, 70, Byte.MIN_VALUE, BinaryMemcacheOpcodes.GATQ, 56, -31, -72, -88, -32, 12, 35, 118, BinaryMemcacheOpcodes.GAT, c.f91083b1, 36, 5, -15, 110, -108, 40, -102, -124, -24, -93, 79, 119, -45, -123, -30, 82, -14, -126, 80, 122, c.f91089h1, c.f91095n1, a.f91201k2, -77, 97, -81, 57, 53, -34, -51, 31, -103, -84, -83, c.f91093l1, HttpConstants.COMMA, -35, -48, -121, -66, 94, -90, -20, 4, -58, 3, c.f91091j1, -5, -37, 89, -74, -62, 1, -16, 90, -19, -89, 102, BinaryMemcacheOpcodes.SASL_AUTH, n.f92537c, -118, 39, -57, -64, 41, a.f91199i2};

    /* renamed from: m  reason: collision with root package name */
    private static final byte[] f50214m = {-109, -39, -102, -75, -104, 34, 69, -4, -70, 106, -33, 2, -97, -36, 81, 89, 74, BinaryMemcacheOpcodes.QUITQ, c.f91086e1, -62, -108, -12, -69, -93, 98, -28, c.f91092k1, -44, -51, 112, BinaryMemcacheOpcodes.DECREMENTQ, -31, 73, 60, -64, -40, 92, -101, -83, -123, a.f91201k2, c.f91099r1, 122, -56, c.f91087f1, -32, -47, c.f91093l1, -90, HttpConstants.COMMA, -60, -29, 118, 120, -73, -76, 9, HttpConstants.SEMICOLON, BinaryMemcacheOpcodes.APPEND, 65, 76, -34, -78, -112, c.f91083b1, -91, a.f91199i2, 3, 17, 0, -61, c.f91088g1, -110, -17, 78, 18, -99, 125, -53, 53, 16, -43, 79, -98, 77, -87, 85, -58, -48, 123, BinaryMemcacheOpcodes.FLUSHQ, -105, -45, 54, -26, 72, 86, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -113, 119, -52, -100, -71, -30, -84, -72, c.f91089h1, BinaryMemcacheOpcodes.INCREMENTQ, c.f91098q1, 124, -38, 56, BinaryMemcacheOpcodes.GATQ, 11, 5, -42, 20, 110, 108, 126, 102, -3, -79, -27, 96, -81, 94, 51, -121, -55, -16, 93, 109, 63, -120, -115, -57, -9, BinaryMemcacheOpcodes.GAT, -23, -20, -19, Byte.MIN_VALUE, 41, 39, -49, -103, -88, 80, BinaryMemcacheOpcodes.PREPEND, 55, 36, 40, 48, -107, -46, 62, 91, h.J, -125, -77, 105, 87, 31, 7, BinaryMemcacheOpcodes.TOUCH, -118, u.f67656t, 32, -21, -50, -114, -85, -18, 49, c.f91100s1, c.f91094m1, -7, -54, HttpConstants.COLON, BinaryMemcacheOpcodes.PREPENDQ, -5, 13, -63, -2, -6, -14, 111, -67, -106, -35, 67, 82, -74, 8, -13, -82, -66, BinaryMemcacheOpcodes.APPENDQ, -119, c.f91090i1, 38, -80, -22, 75, 100, -124, -126, 107, -11, 121, -65, 1, 95, c.f91096o1, 99, 27, 35, HttpConstants.EQUALS, a.f91198h2, c.f91085d1, 101, -24, -111, -10, -1, BinaryMemcacheOpcodes.REPLACEQ, 88, -15, 71, 10, n.f92537c, -59, -89, -25, 97, 90, 6, 70, 68, 66, 4, c.f91097p1, -37, 57, -122, a.f91202l2, -86, -116, c.f91091j1, BinaryMemcacheOpcodes.SASL_AUTH, -117, -8, 12, c.f91095n1, 103};

    /* renamed from: n  reason: collision with root package name */
    private static final byte[] f50215n = {a.f91198h2, -115, -54, 77, c.f91094m1, 75, 78, c.f91085d1, -44, 82, 38, -77, a.f91202l2, BinaryMemcacheOpcodes.GATQ, BinaryMemcacheOpcodes.APPENDQ, 31, 34, 3, 70, HttpConstants.EQUALS, c.f91087f1, 74, a.f91201k2, -125, BinaryMemcacheOpcodes.REPLACEQ, -118, -73, -43, c.f91083b1, 121, -11, -67, 88, c.f91089h1, 13, 2, -19, 81, -98, 17, -14, 62, 85, 94, -47, BinaryMemcacheOpcodes.DECREMENTQ, 60, 102, 112, 93, -13, 69, h.J, -52, -24, -108, 86, 8, -50, BinaryMemcacheOpcodes.PREPENDQ, HttpConstants.COLON, -46, -31, -33, -75, 56, 110, BinaryMemcacheOpcodes.APPEND, -27, -12, -7, -122, -23, 79, -42, -123, 35, -49, c.f91090i1, -103, 49, 20, -82, -18, -56, 72, -45, 48, c.f91099r1, -110, 65, -79, BinaryMemcacheOpcodes.FLUSHQ, -60, HttpConstants.COMMA, c.f91092k1, c.f91093l1, 68, BinaryMemcacheOpcodes.INCREMENTQ, -3, 55, -66, 95, -86, -101, -120, -40, -85, -119, -100, -6, 96, -22, u.f67656t, 98, 12, 36, -90, -88, -20, 103, 32, -37, 124, 40, -35, -84, 91, c.f91091j1, 126, 16, -15, 123, -113, 99, c.f91097p1, 5, -102, 67, 119, BinaryMemcacheOpcodes.SASL_AUTH, -65, 39, 9, -61, -97, -74, a.f91199i2, 41, -62, -21, -64, c.f91098q1, -117, -116, BinaryMemcacheOpcodes.GAT, -5, -1, -63, -78, -105, c.f91088g1, -8, 101, -10, c.f91096o1, 7, 4, 73, 51, -28, -39, -71, -48, 66, -57, 108, -112, 0, -114, 111, 80, 1, -59, -38, 71, 63, -51, 105, c.f91100s1, -30, 122, -89, -58, -109, BinaryMemcacheOpcodes.PREPEND, 10, 6, -26, c.f91086e1, -106, -93, BinaryMemcacheOpcodes.TOUCH, -81, 106, 18, -124, 57, -25, -80, -126, -9, -2, -99, -121, 92, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 53, -34, -76, -91, -4, Byte.MIN_VALUE, -17, -53, -69, 107, 118, -70, 90, 125, 120, 11, -107, -29, -83, c.f91095n1, -104, HttpConstants.SEMICOLON, 54, 100, 109, -36, -16, 89, -87, 76, BinaryMemcacheOpcodes.QUITQ, n.f92537c, -111, -72, -55, 87, 27, -32, 97};

    /* renamed from: o  reason: collision with root package name */
    private static final byte[] f50216o = {c.f91098q1, c.f91100s1, -87, -59, 78, -55, 3, -39, 126, BinaryMemcacheOpcodes.PREPEND, -46, -83, -25, -45, 39, 91, -29, c.f91099r1, -24, -26, 124, c.f91085d1, 85, 12, -122, 57, a.f91199i2, -115, -72, 18, 111, 40, -51, -118, 112, 86, c.f91093l1, -7, -65, 79, c.f91094m1, -23, -9, 87, BinaryMemcacheOpcodes.DECREMENTQ, -84, 80, -64, -99, -73, 71, c.f91092k1, 96, -60, c.f91095n1, 67, 108, 31, -109, 119, -36, -50, 32, -116, -103, 95, 68, 1, -11, BinaryMemcacheOpcodes.GATQ, -121, 94, 97, HttpConstants.COMMA, 75, BinaryMemcacheOpcodes.GAT, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, BinaryMemcacheOpcodes.INCREMENTQ, -12, 35, -42, -22, -31, 103, -15, n.f92537c, -2, -38, 60, 7, a.f91201k2, 106, -124, -100, -53, 2, -125, 51, -35, 53, -30, 89, 90, -104, -91, -110, 100, 4, 6, 16, 77, BinaryMemcacheOpcodes.TOUCH, -105, 8, 49, -18, -85, 5, -81, 121, c.f91097p1, BinaryMemcacheOpcodes.FLUSHQ, 70, 109, -4, -119, -44, -57, -1, -16, -49, 66, -111, -8, a.f91198h2, 10, 101, -114, -74, -3, -61, -17, 120, 76, -52, -98, 48, c.f91088g1, u.f67656t, 11, a.f91202l2, BinaryMemcacheOpcodes.PREPENDQ, -90, -69, 38, Byte.MIN_VALUE, 72, -108, c.f91090i1, 125, -89, 63, -82, 34, HttpConstants.EQUALS, 102, -86, -10, 0, 93, -67, 74, -32, HttpConstants.SEMICOLON, -76, BinaryMemcacheOpcodes.QUITQ, -117, -97, 118, -80, 36, -102, c.f91083b1, 99, -37, -21, 122, 62, 92, -77, -79, 41, -14, -54, 88, 110, -40, -88, c.f91089h1, c.f91096o1, -33, 20, -5, BinaryMemcacheOpcodes.REPLACEQ, 73, -120, -78, -20, -28, c.f91091j1, c.f91087f1, -106, -58, HttpConstants.COLON, -19, -107, BinaryMemcacheOpcodes.APPEND, -27, -123, 107, h.J, BinaryMemcacheOpcodes.SASL_AUTH, -101, 9, BinaryMemcacheOpcodes.APPENDQ, c.f91086e1, 82, -34, 69, -93, -6, 81, -62, -75, -47, -112, -71, -13, 55, -63, 13, -70, 65, 17, 56, 123, -66, -48, -43, 105, 54, -56, 98, 27, -126, -113};

    /* renamed from: p  reason: collision with root package name */
    private static final byte[] f50217p = {-125, -14, c.f91085d1, -21, -23, -65, 123, -100, c.f91091j1, -106, -115, -104, -71, 105, -116, 41, HttpConstants.EQUALS, -120, a.f91198h2, 6, 57, 17, 76, BinaryMemcacheOpcodes.APPEND, c.f91097p1, 86, h.J, -110, BinaryMemcacheOpcodes.INCREMENTQ, u.f67656t, -77, -36, 111, -8, 38, -70, -66, -67, 49, -5, -61, -2, Byte.MIN_VALUE, 97, -31, 122, c.f91090i1, -46, 112, 32, c.f91099r1, 69, -20, -39, BinaryMemcacheOpcodes.PREPENDQ, 93, -76, -40, 9, -91, 85, -114, 55, 118, -87, 103, 16, BinaryMemcacheOpcodes.QUITQ, 54, 101, -79, -107, 98, 89, c.f91095n1, -93, 80, c.f91089h1, 75, -56, -48, -113, -51, -44, 60, -122, 18, BinaryMemcacheOpcodes.GAT, 35, -17, -12, a.f91201k2, BinaryMemcacheOpcodes.APPENDQ, 53, -26, n.f92537c, 94, -42, 121, 81, 34, 20, -9, BinaryMemcacheOpcodes.GATQ, 74, 66, -101, 65, c.f91094m1, c.f91087f1, -63, 92, -90, c.f91100s1, -32, c.f91088g1, -45, 40, -69, -55, -82, 106, -47, 90, 48, -112, -124, -7, -78, 88, -49, 126, -59, -53, -105, -28, BinaryMemcacheOpcodes.DECREMENTQ, 108, -6, -80, 109, 31, 82, -103, 13, 78, 3, -111, -62, 77, 100, 119, -97, -35, -60, 73, -118, -102, 36, 56, -89, 87, -123, -57, 124, 125, -25, -10, -73, -84, 39, 70, -34, -33, HttpConstants.SEMICOLON, a.f91199i2, -98, c.f91086e1, 11, -43, BinaryMemcacheOpcodes.REPLACEQ, c.f91096o1, -16, c.f91093l1, -74, -99, 27, 1, 63, 68, -27, -121, -3, 7, -15, -85, -108, BinaryMemcacheOpcodes.FLUSHQ, -22, -4, HttpConstants.COLON, -126, 95, 5, a.f91202l2, -37, 0, -117, -29, 72, 12, -54, 120, -119, 10, -1, 62, 91, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -18, c.f91092k1, -30, -38, HttpConstants.COMMA, -72, -75, -52, 110, -88, 107, -83, 96, -58, 8, 4, 2, -24, -11, 79, c.f91098q1, -13, -64, -50, 67, c.f91083b1, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.SASL_AUTH, 51, BinaryMemcacheOpcodes.PREPEND, -81, 71, -19, 102, 99, -109, -86};

    /* renamed from: q  reason: collision with root package name */
    private static final byte[] f50218q = {69, -44, 11, 67, -15, c.f91093l1, -19, c.f91098q1, -62, 56, -26, c.f91092k1, -3, -74, HttpConstants.COLON, -107, 80, 68, 75, -30, c.f91095n1, 107, BinaryMemcacheOpcodes.GATQ, 17, 90, -58, -76, -40, -91, -118, 112, -93, -88, -6, 5, -39, -105, h.J, -55, -112, -104, -113, -36, 18, 49, HttpConstants.COMMA, 71, 106, -103, -82, -56, n.f92537c, -7, 79, 93, -106, 111, -12, -77, 57, BinaryMemcacheOpcodes.SASL_AUTH, -38, -100, -123, -98, HttpConstants.SEMICOLON, -16, -65, -17, 6, -18, -27, 95, 32, 16, -52, 60, a.f91202l2, 74, 82, -108, BinaryMemcacheOpcodes.APPEND, -64, 40, -10, 86, 96, c.f91100s1, -29, BinaryMemcacheOpcodes.PREPEND, -20, -99, 36, -125, 126, -43, 124, -21, BinaryMemcacheOpcodes.FLUSHQ, a.f91199i2, -51, -35, 120, -1, -37, c.f91099r1, 9, -48, 118, -124, c.f91096o1, -69, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.PREPENDQ, c.f91089h1, -80, -2, -42, c.f91091j1, 99, 53, -46, c.f91085d1, 89, 109, 77, 119, -25, -114, 97, -49, -97, -50, 39, -11, Byte.MIN_VALUE, -122, -57, -90, -5, -8, -121, -85, 98, 63, -33, 72, 0, 20, -102, -67, 91, 4, -110, 2, c.f91083b1, 101, 76, a.f91201k2, 12, -14, 41, -81, BinaryMemcacheOpcodes.QUITQ, 108, 65, 48, -23, -109, 85, -9, -84, a.f91198h2, 38, -60, 125, -54, 122, 62, c.f91097p1, 55, 3, -63, 54, 105, 102, 8, BinaryMemcacheOpcodes.DECREMENTQ, -89, u.f67656t, -59, -45, 34, -73, BinaryMemcacheOpcodes.REPLACEQ, 70, c.f91090i1, -24, 87, -120, c.f91086e1, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -78, 78, 100, BinaryMemcacheOpcodes.TOUCH, -86, -111, 88, c.f91088g1, -101, 92, 27, 81, c.f91094m1, 66, 35, 1, 110, -13, 13, -66, HttpConstants.EQUALS, 10, c.f91087f1, 31, 103, 51, BinaryMemcacheOpcodes.APPENDQ, 123, 94, -22, -34, -117, -53, -87, -116, -115, -83, 73, -126, -28, -70, -61, BinaryMemcacheOpcodes.INCREMENTQ, -47, -32, -119, -4, -79, -71, -75, 7, 121, -72, -31};

    /* renamed from: r  reason: collision with root package name */
    private static final byte[] f50219r = {-78, -74, 35, 17, -89, -120, -59, -90, 57, -113, -60, -24, c.f91094m1, 34, 67, -61, -126, 39, -51, BinaryMemcacheOpcodes.FLUSHQ, 81, 98, c.f91087f1, -9, 92, BinaryMemcacheOpcodes.APPEND, HttpConstants.SEMICOLON, -3, -54, -101, 13, BinaryMemcacheOpcodes.PREPEND, 121, -116, 16, 76, c.f91095n1, BinaryMemcacheOpcodes.TOUCH, 10, -114, 124, -108, 7, -57, 94, 20, c.f91099r1, BinaryMemcacheOpcodes.SASL_AUTH, 87, 80, 78, -87, Byte.MIN_VALUE, -39, -17, 100, 65, -49, 60, -18, c.f91088g1, BinaryMemcacheOpcodes.REPLACEQ, 41, -70, c.f91091j1, 90, -82, -118, 97, 51, 18, -71, 85, -88, BinaryMemcacheOpcodes.INCREMENTQ, 5, -10, 3, 6, 73, -75, c.f91083b1, 9, BinaryMemcacheOpcodes.DECREMENTQ, 12, c.f91085d1, 56, -4, 32, -12, -27, n.f92537c, a.f91199i2, 49, c.f91086e1, 102, 111, -1, c.f91093l1, -122, -16, -93, c.f91089h1, 120, 0, u.f67656t, -52, -30, -80, -15, 66, -76, 48, 95, 96, 4, -20, -91, -29, -117, -25, BinaryMemcacheOpcodes.GAT, -65, -124, 123, -26, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -8, -34, -40, -46, BinaryMemcacheOpcodes.QUITQ, -50, 75, 71, -42, 105, 108, BinaryMemcacheOpcodes.APPENDQ, -103, -102, 1, -77, -123, -79, -7, 89, -62, 55, -23, -56, c.f91097p1, -19, 79, -119, a.f91198h2, 109, -43, 38, -111, -121, 88, -67, -55, -104, -36, c.f91096o1, -64, 118, -11, 103, 107, 126, -21, 82, -53, -47, 91, -97, 11, -37, h.J, -110, BinaryMemcacheOpcodes.PREPENDQ, -6, -84, -28, -31, c.f91092k1, 31, 101, -115, -105, -98, -107, -112, 93, -73, -63, -81, a.f91202l2, -5, 2, -32, 53, -69, HttpConstants.COLON, 77, -83, HttpConstants.COMMA, HttpConstants.EQUALS, 86, 8, 27, 74, -109, 106, -85, -72, 122, -14, 125, -38, 63, -2, 62, -66, -22, -86, 68, -58, -48, 54, 72, 112, -106, 119, 36, a.f91201k2, -33, -13, -125, 40, c.f91090i1, 69, BinaryMemcacheOpcodes.GATQ, c.f91098q1, -45, c.f91100s1, 70, 110, -100, -35, 99, -44, -99};

    /* renamed from: a  reason: collision with root package name */
    private long[] f50220a;

    /* renamed from: b  reason: collision with root package name */
    private long[] f50221b;

    /* renamed from: c  reason: collision with root package name */
    private long[][] f50222c;

    /* renamed from: d  reason: collision with root package name */
    private int f50223d;

    /* renamed from: e  reason: collision with root package name */
    private int f50224e;

    /* renamed from: f  reason: collision with root package name */
    private int f50225f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f50226g;

    public v(int i10) throws IllegalArgumentException {
        if (i10 == 128 || i10 == 256 || i10 == 512) {
            int i11 = i10 >>> 6;
            this.f50223d = i11;
            this.f50220a = new long[i11];
            return;
        }
        throw new IllegalArgumentException("unsupported block length: only 128/256/512 are allowed");
    }

    private void c(int i10) {
        long[] jArr = this.f50222c[i10];
        for (int i11 = 0; i11 < this.f50223d; i11++) {
            long[] jArr2 = this.f50220a;
            jArr2[i11] = jArr2[i11] + jArr[i11];
        }
    }

    private void e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] bArr3 = bArr2;
        int i12 = i11;
        long v10 = o.v(bArr, i10);
        long v11 = o.v(bArr, i10 + 8);
        long[][] jArr = this.f50222c;
        int i13 = this.f50225f;
        long[] jArr2 = jArr[i13];
        long j10 = v10 - jArr2[0];
        long j11 = v11 - jArr2[1];
        while (true) {
            long j12 = j(j10);
            long j13 = j(j11);
            int i14 = (int) j12;
            int i15 = (int) (j12 >>> 32);
            int i16 = (int) j13;
            int i17 = (int) (j13 >>> 32);
            byte[] bArr4 = f50216o;
            byte b10 = bArr4[i14 & 255];
            byte[] bArr5 = f50217p;
            byte b11 = bArr5[(i14 >>> 8) & 255];
            byte[] bArr6 = f50218q;
            byte b12 = bArr6[(i14 >>> 16) & 255];
            byte[] bArr7 = f50219r;
            byte b13 = (bArr7[i14 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | ((b12 & 255) << 16) | (b10 & 255) | ((b11 & 255) << 8);
            long j14 = (((long) ((bArr7[i17 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (((bArr4[i17 & 255] & 255) | ((bArr5[(i17 >>> 8) & 255] & 255) << 8)) | ((bArr6[(i17 >>> 16) & 255] & 255) << 16)))) << 32) | (((long) b13) & 4294967295L);
            long j15 = (((long) ((bArr7[i16 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr4[i16 & 255] & 255) | ((bArr5[(i16 >>> 8) & 255] & 255) << 8) | ((bArr6[(i16 >>> 16) & 255] & 255) << 16))) & 4294967295L) | (((long) ((bArr7[i15 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (((bArr4[i15 & 255] & 255) | ((bArr5[(i15 >>> 8) & 255] & 255) << 8)) | ((bArr6[(i15 >>> 16) & 255] & 255) << 16)))) << 32);
            i13--;
            if (i13 == 0) {
                long[] jArr3 = this.f50222c[0];
                long j16 = j14 - jArr3[0];
                byte[] bArr8 = bArr2;
                int i18 = i11;
                o.F(j16, bArr8, i18);
                o.F(j15 - jArr3[1], bArr8, i18 + 8);
                return;
            }
            long[] jArr4 = this.f50222c[i13];
            long j17 = j14 ^ jArr4[0];
            byte[] bArr9 = bArr2;
            int i19 = i11;
            j11 = j15 ^ jArr4[1];
            j10 = j17;
        }
    }

    private void f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] bArr3 = bArr2;
        int i12 = i11;
        long v10 = o.v(bArr, i10);
        long v11 = o.v(bArr, i10 + 8);
        long[] jArr = this.f50222c[0];
        long j10 = v10 + jArr[0];
        long j11 = v11 + jArr[1];
        int i13 = 0;
        while (true) {
            int i14 = (int) j10;
            int i15 = (int) (j10 >>> 32);
            int i16 = (int) j11;
            int i17 = (int) (j11 >>> 32);
            byte[] bArr4 = f50212k;
            byte b10 = bArr4[i14 & 255];
            byte[] bArr5 = f50213l;
            byte b11 = bArr5[(i14 >>> 8) & 255];
            byte[] bArr6 = f50214m;
            byte b12 = bArr6[(i14 >>> 16) & 255];
            byte[] bArr7 = f50215n;
            byte b13 = ((b12 & 255) << 16) | (b10 & 255) | ((b11 & 255) << 8) | (bArr7[i14 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ);
            long j12 = (((long) ((bArr7[i17 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (((bArr4[i17 & 255] & 255) | ((bArr5[(i17 >>> 8) & 255] & 255) << 8)) | ((bArr6[(i17 >>> 16) & 255] & 255) << 16)))) << 32) | (((long) b13) & 4294967295L);
            byte b14 = (bArr7[i16 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr4[i16 & 255] & 255) | ((bArr5[(i16 >>> 8) & 255] & 255) << 8) | ((bArr6[(i16 >>> 16) & 255] & 255) << 16);
            byte b15 = bArr4[i15 & 255];
            byte b16 = bArr5[(i15 >>> 8) & 255];
            byte b17 = bArr6[(i15 >>> 16) & 255];
            int i18 = bArr7[i15 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ;
            long i19 = i(j12);
            long i20 = i((((long) b14) & 4294967295L) | (((long) (i18 | (((b15 & 255) | ((b16 & 255) << 8)) | ((b17 & 255) << 16)))) << 32));
            i13++;
            int i21 = this.f50225f;
            if (i13 == i21) {
                long[] jArr2 = this.f50222c[i21];
                byte[] bArr8 = bArr2;
                int i22 = i11;
                o.F(i19 + jArr2[0], bArr8, i22);
                o.F(i20 + jArr2[1], bArr8, i22 + 8);
                return;
            }
            long[] jArr3 = this.f50222c[i13];
            long j13 = i19 ^ jArr3[0];
            byte[] bArr9 = bArr2;
            j11 = i20 ^ jArr3[1];
            int i23 = i11;
            j10 = j13;
        }
    }

    private void g() {
        int i10 = this.f50223d;
        if (i10 == 2) {
            long[] jArr = this.f50220a;
            long j10 = jArr[0];
            long j11 = jArr[1];
            long j12 = -4294967296L & (j10 ^ j11);
            jArr[0] = j10 ^ j12;
            jArr[1] = j12 ^ j11;
        } else if (i10 == 4) {
            long[] jArr2 = this.f50220a;
            long j13 = jArr2[0];
            long j14 = jArr2[1];
            long j15 = jArr2[2];
            long j16 = jArr2[3];
            long j17 = (j13 ^ j14) & -281470681808896L;
            long j18 = j13 ^ j17;
            long j19 = j14 ^ j17;
            long j20 = (j15 ^ j16) & -281470681808896L;
            long j21 = j15 ^ j20;
            long j22 = j16 ^ j20;
            long j23 = (j18 ^ j21) & -4294967296L;
            long j24 = j18 ^ j23;
            long j25 = (j19 ^ j22) & 281474976645120L;
            jArr2[0] = j24;
            jArr2[1] = j19 ^ j25;
            jArr2[2] = j21 ^ j23;
            jArr2[3] = j25 ^ j22;
        } else if (i10 == 8) {
            long[] jArr3 = this.f50220a;
            long j26 = jArr3[0];
            long j27 = jArr3[1];
            long j28 = jArr3[2];
            long j29 = jArr3[3];
            long j30 = jArr3[4];
            long j31 = jArr3[5];
            long j32 = jArr3[6];
            long j33 = jArr3[7];
            long j34 = (j26 ^ j27) & -71777214294589696L;
            long j35 = j26 ^ j34;
            long j36 = j27 ^ j34;
            long j37 = (j28 ^ j29) & -71777214294589696L;
            long j38 = j28 ^ j37;
            long j39 = j29 ^ j37;
            long j40 = (j30 ^ j31) & -71777214294589696L;
            long j41 = j30 ^ j40;
            long j42 = j31 ^ j40;
            long j43 = (j32 ^ j33) & -71777214294589696L;
            long j44 = j32 ^ j43;
            long j45 = j33 ^ j43;
            long j46 = (j35 ^ j38) & -281470681808896L;
            long j47 = j35 ^ j46;
            long j48 = j38 ^ j46;
            long j49 = (j36 ^ j39) & 72056494543077120L;
            long j50 = j36 ^ j49;
            long j51 = j39 ^ j49;
            long j52 = (j41 ^ j44) & -281470681808896L;
            long j53 = j41 ^ j52;
            long j54 = j44 ^ j52;
            long j55 = (j42 ^ j45) & 72056494543077120L;
            long j56 = j42 ^ j55;
            long j57 = j45 ^ j55;
            long j58 = (j47 ^ j53) & -4294967296L;
            long j59 = j47 ^ j58;
            long j60 = j53 ^ j58;
            long j61 = (j50 ^ j56) & 72057594021150720L;
            long j62 = j50 ^ j61;
            long j63 = (j48 ^ j54) & 281474976645120L;
            long j64 = j48 ^ j63;
            long j65 = j63 ^ j54;
            long j66 = (j51 ^ j57) & 1099511627520L;
            jArr3[0] = j59;
            jArr3[1] = j62;
            jArr3[2] = j64;
            jArr3[3] = j51 ^ j66;
            jArr3[4] = j60;
            jArr3[5] = j56 ^ j61;
            jArr3[6] = j65;
            jArr3[7] = j57 ^ j66;
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void h() {
        for (int i10 = 0; i10 < this.f50223d; i10++) {
            long[] jArr = this.f50220a;
            long j10 = jArr[i10];
            int i11 = (int) j10;
            int i12 = (int) (j10 >>> 32);
            byte[] bArr = f50216o;
            byte b10 = bArr[i11 & 255];
            byte[] bArr2 = f50217p;
            byte b11 = bArr2[(i11 >>> 8) & 255];
            byte[] bArr3 = f50218q;
            byte b12 = bArr3[(i11 >>> 16) & 255];
            byte[] bArr4 = f50219r;
            byte b13 = (bArr4[i11 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (b10 & 255) | ((b11 & 255) << 8) | ((b12 & 255) << 16);
            byte b14 = bArr[i12 & 255];
            byte b15 = bArr2[(i12 >>> 8) & 255];
            byte b16 = bArr3[(i12 >>> 16) & 255];
            jArr[i10] = (((long) b13) & 4294967295L) | (((long) ((bArr4[i12 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (((b14 & 255) | ((b15 & 255) << 8)) | ((b16 & 255) << 16)))) << 32);
        }
    }

    private static long i(long j10) {
        long m10 = m(j10);
        long o10 = o(8, j10) ^ j10;
        long o11 = (o10 ^ o(16, o10)) ^ o(48, j10);
        return ((o(32, n((j10 ^ o11) ^ m10)) ^ o11) ^ o(40, m10)) ^ o(48, m10);
    }

    private static long j(long j10) {
        long j11 = j10;
        long o10 = o(8, j11) ^ j11;
        long o11 = (o10 ^ o(32, o10)) ^ o(48, j11);
        long j12 = o11 ^ j11;
        long o12 = o(48, j11);
        long o13 = o(56, j11);
        long o14 = o(16, o11);
        return m(o(40, ((j11 ^ o(32, j12)) ^ o13) ^ m(((o12 ^ (o(24, j11) ^ j12)) ^ o13) ^ m(m(m(o(40, m(m(j12 ^ o13) ^ o(56, j12)) ^ j11) ^ (o(16, j12) ^ j11)) ^ (j12 ^ o12)) ^ o14)))) ^ o11;
    }

    private void k() {
        for (int i10 = 0; i10 < this.f50223d; i10++) {
            long[] jArr = this.f50220a;
            jArr[i10] = i(jArr[i10]);
        }
    }

    private void l() {
        for (int i10 = 0; i10 < this.f50223d; i10++) {
            long[] jArr = this.f50220a;
            jArr[i10] = j(jArr[i10]);
        }
    }

    private static long m(long j10) {
        return (((j10 & -9187201950435737472L) >>> 7) * 29) ^ ((9187201950435737471L & j10) << 1);
    }

    private static long n(long j10) {
        return (((j10 & 4629771061636907072L) >>> 6) * 29) ^ (((4557430888798830399L & j10) << 2) ^ (((-9187201950435737472L & j10) >>> 6) * 29));
    }

    private static long o(int i10, long j10) {
        return (j10 << (-i10)) | (j10 >>> i10);
    }

    private void p(long[] jArr, long[] jArr2) {
        int i10 = this.f50223d;
        if (i10 == 2) {
            long j10 = jArr[0];
            long j11 = jArr[1];
            jArr2[0] = (j10 >>> 56) | (j11 << 8);
            jArr2[1] = (j10 << 8) | (j11 >>> 56);
        } else if (i10 == 4) {
            long j12 = jArr[0];
            long j13 = jArr[1];
            long j14 = jArr[2];
            long j15 = jArr[3];
            jArr2[0] = (j13 >>> 24) | (j14 << 40);
            jArr2[1] = (j14 >>> 24) | (j15 << 40);
            jArr2[2] = (j15 >>> 24) | (j12 << 40);
            jArr2[3] = (j12 >>> 24) | (j13 << 40);
        } else if (i10 == 8) {
            long j16 = jArr[0];
            long j17 = jArr[1];
            long j18 = jArr[2];
            long j19 = jArr[3];
            long j20 = jArr[4];
            long j21 = jArr[5];
            long j22 = jArr[6];
            long j23 = jArr[7];
            jArr2[0] = (j18 >>> 24) | (j19 << 40);
            jArr2[1] = (j19 >>> 24) | (j20 << 40);
            jArr2[2] = (j20 >>> 24) | (j21 << 40);
            jArr2[3] = (j21 >>> 24) | (j22 << 40);
            jArr2[4] = (j22 >>> 24) | (j23 << 40);
            jArr2[5] = (j23 >>> 24) | (j16 << 40);
            jArr2[6] = (j16 >>> 24) | (j17 << 40);
            jArr2[7] = (j17 >>> 24) | (j18 << 40);
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void q() {
        int i10 = this.f50223d;
        if (i10 == 2) {
            long[] jArr = this.f50220a;
            long j10 = jArr[0];
            long j11 = jArr[1];
            long j12 = -4294967296L & (j10 ^ j11);
            jArr[0] = j10 ^ j12;
            jArr[1] = j12 ^ j11;
        } else if (i10 == 4) {
            long[] jArr2 = this.f50220a;
            long j13 = jArr2[0];
            long j14 = jArr2[1];
            long j15 = jArr2[2];
            long j16 = jArr2[3];
            long j17 = (j13 ^ j15) & -4294967296L;
            long j18 = j13 ^ j17;
            long j19 = j15 ^ j17;
            long j20 = (j14 ^ j16) & 281474976645120L;
            long j21 = j14 ^ j20;
            long j22 = j16 ^ j20;
            long j23 = (j18 ^ j21) & -281470681808896L;
            long j24 = (j19 ^ j22) & -281470681808896L;
            jArr2[0] = j18 ^ j23;
            jArr2[1] = j21 ^ j23;
            jArr2[2] = j19 ^ j24;
            jArr2[3] = j22 ^ j24;
        } else if (i10 == 8) {
            long[] jArr3 = this.f50220a;
            long j25 = jArr3[0];
            long j26 = jArr3[1];
            long j27 = jArr3[2];
            long j28 = jArr3[3];
            long j29 = jArr3[4];
            long j30 = jArr3[5];
            long j31 = jArr3[6];
            long j32 = jArr3[7];
            long j33 = (j25 ^ j29) & -4294967296L;
            long j34 = j25 ^ j33;
            long j35 = j29 ^ j33;
            long j36 = (j26 ^ j30) & 72057594021150720L;
            long j37 = j26 ^ j36;
            long j38 = j30 ^ j36;
            long j39 = (j27 ^ j31) & 281474976645120L;
            long j40 = j27 ^ j39;
            long j41 = j31 ^ j39;
            long j42 = (j28 ^ j32) & 1099511627520L;
            long j43 = j28 ^ j42;
            long j44 = j32 ^ j42;
            long j45 = (j34 ^ j40) & -281470681808896L;
            long j46 = j34 ^ j45;
            long j47 = j40 ^ j45;
            long j48 = (j37 ^ j43) & 72056494543077120L;
            long j49 = j37 ^ j48;
            long j50 = j43 ^ j48;
            long j51 = (j35 ^ j41) & -281470681808896L;
            long j52 = j35 ^ j51;
            long j53 = j41 ^ j51;
            long j54 = (j38 ^ j44) & 72056494543077120L;
            long j55 = j38 ^ j54;
            long j56 = j44 ^ j54;
            long j57 = (j46 ^ j49) & -71777214294589696L;
            long j58 = j46 ^ j57;
            long j59 = j49 ^ j57;
            long j60 = (j47 ^ j50) & -71777214294589696L;
            long j61 = j47 ^ j60;
            long j62 = j50 ^ j60;
            long j63 = (j52 ^ j55) & -71777214294589696L;
            long j64 = j52 ^ j63;
            long j65 = j55 ^ j63;
            long j66 = (j53 ^ j56) & -71777214294589696L;
            jArr3[0] = j58;
            jArr3[1] = j59;
            jArr3[2] = j61;
            jArr3[3] = j62;
            jArr3[4] = j64;
            jArr3[5] = j65;
            jArr3[6] = j53 ^ j66;
            jArr3[7] = j56 ^ j66;
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void r() {
        for (int i10 = 0; i10 < this.f50223d; i10++) {
            long[] jArr = this.f50220a;
            long j10 = jArr[i10];
            int i11 = (int) j10;
            int i12 = (int) (j10 >>> 32);
            byte[] bArr = f50212k;
            byte b10 = bArr[i11 & 255];
            byte[] bArr2 = f50213l;
            byte b11 = bArr2[(i11 >>> 8) & 255];
            byte[] bArr3 = f50214m;
            byte b12 = bArr3[(i11 >>> 16) & 255];
            byte[] bArr4 = f50215n;
            byte b13 = (bArr4[i11 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (b10 & 255) | ((b11 & 255) << 8) | ((b12 & 255) << 16);
            byte b14 = bArr[i12 & 255];
            byte b15 = bArr2[(i12 >>> 8) & 255];
            byte b16 = bArr3[(i12 >>> 16) & 255];
            jArr[i10] = (((long) b13) & 4294967295L) | (((long) ((bArr4[i12 >>> 24] << BinaryMemcacheOpcodes.FLUSHQ) | (((b14 & 255) | ((b15 & 255) << 8)) | ((b16 & 255) << 16)))) << 32);
        }
    }

    private void s(int i10) {
        long[] jArr = this.f50222c[i10];
        for (int i11 = 0; i11 < this.f50223d; i11++) {
            long[] jArr2 = this.f50220a;
            jArr2[i11] = jArr2[i11] - jArr[i11];
        }
    }

    private void t(long[] jArr, long[] jArr2) {
        int i10;
        int i11;
        int i12 = this.f50224e;
        long[] jArr3 = new long[i12];
        long[] jArr4 = new long[this.f50223d];
        System.arraycopy(jArr, 0, jArr3, 0, i12);
        long j10 = 281479271743489L;
        int i13 = 0;
        while (true) {
            for (int i14 = 0; i14 < this.f50223d; i14++) {
                jArr4[i14] = jArr2[i14] + j10;
            }
            for (int i15 = 0; i15 < this.f50223d; i15++) {
                this.f50220a[i15] = jArr3[i15] + jArr4[i15];
            }
            r();
            q();
            k();
            for (int i16 = 0; i16 < this.f50223d; i16++) {
                long[] jArr5 = this.f50220a;
                jArr5[i16] = jArr5[i16] ^ jArr4[i16];
            }
            r();
            q();
            k();
            int i17 = 0;
            while (true) {
                i10 = this.f50223d;
                if (i17 >= i10) {
                    break;
                }
                long[] jArr6 = this.f50220a;
                jArr6[i17] = jArr6[i17] + jArr4[i17];
                i17++;
            }
            System.arraycopy(this.f50220a, 0, this.f50222c[i13], 0, i10);
            if (this.f50225f != i13) {
                if (this.f50223d != this.f50224e) {
                    i13 += 2;
                    j10 <<= 1;
                    for (int i18 = 0; i18 < this.f50223d; i18++) {
                        jArr4[i18] = jArr2[i18] + j10;
                    }
                    int i19 = 0;
                    while (true) {
                        int i20 = this.f50223d;
                        if (i19 >= i20) {
                            break;
                        }
                        this.f50220a[i19] = jArr3[i20 + i19] + jArr4[i19];
                        i19++;
                    }
                    r();
                    q();
                    k();
                    for (int i21 = 0; i21 < this.f50223d; i21++) {
                        long[] jArr7 = this.f50220a;
                        jArr7[i21] = jArr7[i21] ^ jArr4[i21];
                    }
                    r();
                    q();
                    k();
                    int i22 = 0;
                    while (true) {
                        i11 = this.f50223d;
                        if (i22 >= i11) {
                            break;
                        }
                        long[] jArr8 = this.f50220a;
                        jArr8[i22] = jArr8[i22] + jArr4[i22];
                        i22++;
                    }
                    System.arraycopy(this.f50220a, 0, this.f50222c[i13], 0, i11);
                    if (this.f50225f == i13) {
                        return;
                    }
                }
                i13 += 2;
                j10 <<= 1;
                long j11 = jArr3[0];
                for (int i23 = 1; i23 < i12; i23++) {
                    jArr3[i23 - 1] = jArr3[i23];
                }
                jArr3[i12 - 1] = j11;
            } else {
                return;
            }
        }
    }

    private void u(long[] jArr, long[] jArr2) {
        int i10 = this.f50223d;
        long[] jArr3 = new long[i10];
        long[] jArr4 = new long[i10];
        long[] jArr5 = new long[i10];
        this.f50220a = jArr5;
        long j10 = jArr5[0];
        int i11 = this.f50224e;
        jArr5[0] = j10 + ((long) (i10 + i11 + 1));
        System.arraycopy(jArr, 0, jArr3, 0, i10);
        if (i10 == i11) {
            System.arraycopy(jArr, 0, jArr4, 0, i10);
        } else {
            int i12 = this.f50223d;
            System.arraycopy(jArr, i12, jArr4, 0, i12);
        }
        int i13 = 0;
        while (true) {
            long[] jArr6 = this.f50220a;
            if (i13 >= jArr6.length) {
                break;
            }
            jArr6[i13] = jArr6[i13] + jArr3[i13];
            i13++;
        }
        r();
        q();
        k();
        int i14 = 0;
        while (true) {
            long[] jArr7 = this.f50220a;
            if (i14 >= jArr7.length) {
                break;
            }
            jArr7[i14] = jArr7[i14] ^ jArr4[i14];
            i14++;
        }
        r();
        q();
        k();
        int i15 = 0;
        while (true) {
            long[] jArr8 = this.f50220a;
            if (i15 < jArr8.length) {
                jArr8[i15] = jArr8[i15] + jArr3[i15];
                i15++;
            } else {
                r();
                q();
                k();
                System.arraycopy(this.f50220a, 0, jArr2, 0, this.f50223d);
                return;
            }
        }
    }

    private void v() {
        for (int i10 = 1; i10 < this.f50225f; i10 += 2) {
            long[][] jArr = this.f50222c;
            p(jArr[i10 - 1], jArr[i10]);
        }
    }

    private void w(int i10) {
        long[] jArr = this.f50222c[i10];
        for (int i11 = 0; i11 < this.f50223d; i11++) {
            long[] jArr2 = this.f50220a;
            jArr2[i11] = jArr2[i11] ^ jArr[i11];
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005b A[LOOP:0: B:21:0x0056->B:23:0x005b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0064 A[EDGE_INSN: B:32:0x0064->B:24:0x0064 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(boolean r5, org.bouncycastle.crypto.k r6) throws java.lang.IllegalArgumentException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof org.bouncycastle.crypto.params.n1
            if (r0 == 0) goto L_0x008c
            r4.f50226g = r5
            org.bouncycastle.crypto.params.n1 r6 = (org.bouncycastle.crypto.params.n1) r6
            byte[] r5 = r6.a()
            int r6 = r5.length
            int r6 = r6 << 3
            int r0 = r4.f50223d
            int r0 = r0 << 6
            r1 = 512(0x200, float:7.175E-43)
            r2 = 256(0x100, float:3.59E-43)
            r3 = 128(0x80, float:1.794E-43)
            if (r6 == r3) goto L_0x0028
            if (r6 == r2) goto L_0x0028
            if (r6 != r1) goto L_0x0020
            goto L_0x0028
        L_0x0020:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "unsupported key length: only 128/256/512 are allowed"
            r5.<init>(r6)
            throw r5
        L_0x0028:
            if (r6 == r0) goto L_0x0037
            int r0 = r0 * 2
            if (r6 != r0) goto L_0x002f
            goto L_0x0037
        L_0x002f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Unsupported key length"
            r5.<init>(r6)
            throw r5
        L_0x0037:
            if (r6 == r3) goto L_0x0044
            if (r6 == r2) goto L_0x0041
            if (r6 == r1) goto L_0x003e
            goto L_0x0048
        L_0x003e:
            r0 = 18
            goto L_0x0046
        L_0x0041:
            r0 = 14
            goto L_0x0046
        L_0x0044:
            r0 = 10
        L_0x0046:
            r4.f50225f = r0
        L_0x0048:
            int r0 = r6 >>> 6
            r4.f50224e = r0
            int r0 = r4.f50225f
            int r0 = r0 + 1
            long[][] r0 = new long[r0][]
            r4.f50222c = r0
            r0 = 0
            r1 = r0
        L_0x0056:
            long[][] r2 = r4.f50222c
            int r3 = r2.length
            if (r1 >= r3) goto L_0x0064
            int r3 = r4.f50223d
            long[] r3 = new long[r3]
            r2[r1] = r3
            int r1 = r1 + 1
            goto L_0x0056
        L_0x0064:
            int r1 = r4.f50224e
            long[] r1 = new long[r1]
            r4.f50221b = r1
            int r2 = r5.length
            int r6 = r6 >>> 3
            if (r2 != r6) goto L_0x0084
            org.bouncycastle.util.o.w(r5, r0, r1)
            int r5 = r4.f50223d
            long[] r5 = new long[r5]
            long[] r6 = r4.f50221b
            r4.u(r6, r5)
            long[] r6 = r4.f50221b
            r4.t(r6, r5)
            r4.v()
            return
        L_0x0084:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Invalid key parameter passed to DSTU7624Engine init"
            r5.<init>(r6)
            throw r5
        L_0x008c:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Invalid parameter passed to DSTU7624Engine init"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.engines.v.a(boolean, org.bouncycastle.crypto.k):void");
    }

    public String b() {
        return "DSTU7624";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12;
        if (this.f50221b == null) {
            throw new IllegalStateException("DSTU7624Engine not initialised");
        } else if (getBlockSize() + i10 > bArr.length) {
            throw new DataLengthException("Input buffer too short");
        } else if (getBlockSize() + i11 <= bArr2.length) {
            int i13 = 0;
            if (this.f50226g) {
                if (this.f50223d != 2) {
                    o.w(bArr, i10, this.f50220a);
                    c(0);
                    while (true) {
                        r();
                        q();
                        k();
                        i13++;
                        i12 = this.f50225f;
                        if (i13 == i12) {
                            break;
                        }
                        w(i13);
                    }
                    c(i12);
                    o.H(this.f50220a, bArr2, i11);
                } else {
                    f(bArr, i10, bArr2, i11);
                }
            } else if (this.f50223d != 2) {
                o.w(bArr, i10, this.f50220a);
                s(this.f50225f);
                int i14 = this.f50225f;
                while (true) {
                    l();
                    g();
                    h();
                    i14--;
                    if (i14 == 0) {
                        break;
                    }
                    w(i14);
                }
                s(0);
                o.H(this.f50220a, bArr2, i11);
            } else {
                e(bArr, i10, bArr2, i11);
            }
            return getBlockSize();
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public int getBlockSize() {
        return this.f50223d << 3;
    }

    public void reset() {
        org.bouncycastle.util.a.k0(this.f50220a, 0);
    }
}

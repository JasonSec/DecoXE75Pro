package org.apache.commons.net.telnet;

public class j {
    public static final int A = 25;
    public static final int B = 26;
    public static final int C = 27;
    public static final int D = 28;
    public static final int E = 29;
    public static final int F = 30;
    public static final int G = 31;
    public static final int H = 32;
    public static final int I = 33;
    public static final int J = 34;
    public static final int K = 35;
    public static final int L = 36;
    public static final int M = 37;
    public static final int N = 38;
    public static final int O = 39;
    public static final int P = 255;
    private static final int Q = 0;
    private static final int R = 255;
    private static final String[] S = {"BINARY", "ECHO", "RCP", "SUPPRESS GO AHEAD", "NAME", "STATUS", "TIMING MARK", "RCTE", "NAOL", "NAOP", "NAOCRD", "NAOHTS", "NAOHTD", "NAOFFD", "NAOVTS", "NAOVTD", "NAOLFD", "EXTEND ASCII", "LOGOUT", "BYTE MACRO", "DATA ENTRY TERMINAL", "SUPDUP", "SUPDUP OUTPUT", "SEND LOCATION", "TERMINAL TYPE", "END OF RECORD", "TACACS UID", "OUTPUT MARKING", "TTYLOC", "3270 REGIME", "X.3 PAD", "NAWS", "TSPEED", "LFLOW", "LINEMODE", "XDISPLOC", "OLD-ENVIRON", "AUTHENTICATION", "ENCRYPT", "NEW-ENVIRON", "TN3270E", "XAUTH", "CHARSET", "RSP", "Com Port Control", "Suppress Local Echo", "Start TLS", "KERMIT", "SEND-URL", "FORWARD_X", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "TELOPT PRAGMA LOGON", "TELOPT SSPI LOGON", "TELOPT PRAGMA HEARTBEAT", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "Extended-Options-List"};

    /* renamed from: a  reason: collision with root package name */
    public static final int f95340a = 255;

    /* renamed from: b  reason: collision with root package name */
    public static final int f95341b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f95342c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95343d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95344e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f95345f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f95346g = 5;

    /* renamed from: h  reason: collision with root package name */
    public static final int f95347h = 6;

    /* renamed from: i  reason: collision with root package name */
    public static final int f95348i = 7;

    /* renamed from: j  reason: collision with root package name */
    public static final int f95349j = 8;

    /* renamed from: k  reason: collision with root package name */
    public static final int f95350k = 9;

    /* renamed from: l  reason: collision with root package name */
    public static final int f95351l = 10;

    /* renamed from: m  reason: collision with root package name */
    public static final int f95352m = 11;

    /* renamed from: n  reason: collision with root package name */
    public static final int f95353n = 12;

    /* renamed from: o  reason: collision with root package name */
    public static final int f95354o = 13;

    /* renamed from: p  reason: collision with root package name */
    public static final int f95355p = 14;

    /* renamed from: q  reason: collision with root package name */
    public static final int f95356q = 15;

    /* renamed from: r  reason: collision with root package name */
    public static final int f95357r = 16;

    /* renamed from: s  reason: collision with root package name */
    public static final int f95358s = 17;

    /* renamed from: t  reason: collision with root package name */
    public static final int f95359t = 18;

    /* renamed from: u  reason: collision with root package name */
    public static final int f95360u = 19;

    /* renamed from: v  reason: collision with root package name */
    public static final int f95361v = 20;

    /* renamed from: w  reason: collision with root package name */
    public static final int f95362w = 21;

    /* renamed from: x  reason: collision with root package name */
    public static final int f95363x = 22;

    /* renamed from: y  reason: collision with root package name */
    public static final int f95364y = 23;

    /* renamed from: z  reason: collision with root package name */
    public static final int f95365z = 24;

    private j() {
    }

    public static final String a(int i10) {
        String[] strArr = S;
        return strArr[i10].length() == 0 ? "UNASSIGNED" : strArr[i10];
    }

    public static final boolean b(int i10) {
        return i10 <= 255;
    }
}

package com.tplink.libtpanalytics.utils;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.alibaba.android.arouter.utils.b;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.util.Collections;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f55317a = "mac_address";

    public static byte[] a(byte[] bArr, int i10, boolean z10) {
        byte[] bArr2 = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr2[i11] = bArr[i11];
        }
        if (!z10) {
            for (int i12 = 0; i12 < i10; i12++) {
                bArr2[(i10 - i12) - 1] = bArr[i12];
            }
        }
        return bArr2;
    }

    public static int b(byte[] bArr) {
        return ((bArr[0] << BinaryMemcacheOpcodes.FLUSHQ) & -16777216) | (bArr[3] & 255) | ((bArr[2] << 8) & 65280) | ((bArr[1] << 16) & 16711680);
    }

    public static int c() {
        try {
            ServerSocket serverSocket = new ServerSocket(0);
            int localPort = serverSocket.getLocalPort();
            serverSocket.close();
            if (localPort > 65535) {
                return -1;
            }
            return localPort;
        } catch (IOException e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    public static String d(Context context) {
        return i(((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress());
    }

    public static String e(Context context) {
        String str;
        String str2 = "";
        try {
            loop0:
            while (true) {
                str = str2;
                for (T t10 : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                    try {
                        if (t10.getName().equalsIgnoreCase("wlan0")) {
                            byte[] hardwareAddress = t10.getHardwareAddress();
                            if (hardwareAddress != null) {
                                StringBuilder sb2 = new StringBuilder();
                                int length = hardwareAddress.length;
                                for (int i10 = 0; i10 < length; i10++) {
                                    sb2.append(String.format("%02X:", new Object[]{Byte.valueOf(hardwareAddress[i10])}));
                                }
                                if (sb2.length() > 0) {
                                    sb2.deleteCharAt(sb2.length() - 1);
                                }
                                str = sb2.toString();
                            }
                        }
                    } catch (Exception unused) {
                        str2 = str;
                        str = str2;
                        return str.toUpperCase().replaceAll(":", "-");
                    }
                }
                break loop0;
            }
        } catch (Exception unused2) {
            str = str2;
            return str.toUpperCase().replaceAll(":", "-");
        }
        return str.toUpperCase().replaceAll(":", "-");
    }

    public static long f(byte[] bArr) {
        return ((long) (((bArr[3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16))) & 4294967295L;
    }

    public static short g(byte[] bArr, int i10) {
        return (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
    }

    public static short h(short s10) {
        byte[] bArr = new byte[2];
        n(bArr, s10, 0);
        return g(a(bArr, 2, false), 0);
    }

    public static String i(int i10) {
        return (i10 & 255) + b.f17338h + ((i10 >> 8) & 255) + b.f17338h + ((i10 >> 16) & 255) + b.f17338h + ((i10 >> 24) & 255);
    }

    public static byte[] j(String str) {
        try {
            return InetAddress.getByName(str).getAddress();
        } catch (Exception unused) {
            throw new IllegalArgumentException(str + " is invalid IP");
        }
    }

    public static int k(String str) {
        try {
            return b(j(str));
        } catch (Exception unused) {
            throw new IllegalArgumentException(str + " is invalid IP");
        }
    }

    private static String l(String str) throws Exception {
        FileReader fileReader = new FileReader(str);
        String m10 = m(fileReader);
        fileReader.close();
        return m10;
    }

    private static String m(Reader reader) throws Exception {
        StringBuilder sb2 = new StringBuilder();
        char[] cArr = new char[4096];
        while (true) {
            int read = reader.read(cArr);
            if (read < 0) {
                return sb2.toString();
            }
            sb2.append(cArr, 0, read);
        }
    }

    public static void n(byte[] bArr, short s10, int i10) {
        bArr[i10 + 1] = (byte) (s10 >> 8);
        bArr[i10] = (byte) s10;
    }
}

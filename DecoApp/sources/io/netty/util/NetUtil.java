package io.netty.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.NetUtilInitializations;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collection;

public final class NetUtil {
    private static final int IPV4_MAX_CHAR_BETWEEN_SEPARATOR = 3;
    private static final boolean IPV4_PREFERRED;
    private static final int IPV4_SEPARATORS = 3;
    private static final boolean IPV6_ADDRESSES_PREFERRED;
    private static final int IPV6_BYTE_COUNT = 16;
    private static final int IPV6_MAX_CHAR_BETWEEN_SEPARATOR = 4;
    private static final int IPV6_MAX_CHAR_COUNT = 39;
    private static final int IPV6_MAX_SEPARATORS = 8;
    private static final int IPV6_MIN_SEPARATORS = 2;
    private static final int IPV6_WORD_COUNT = 8;
    public static final InetAddress LOCALHOST;
    public static final Inet4Address LOCALHOST4;
    public static final Inet6Address LOCALHOST6;
    public static final NetworkInterface LOOPBACK_IF;
    public static final Collection<NetworkInterface> NETWORK_INTERFACES;
    public static final int SOMAXCONN = ((Integer) AccessController.doPrivileged(new SoMaxConnAction())).intValue();
    /* access modifiers changed from: private */
    public static final InternalLogger logger;

    private static final class SoMaxConnAction implements PrivilegedAction<Integer> {
        private SoMaxConnAction() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:36:0x008a A[Catch:{ all -> 0x00aa }] */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00a2 A[SYNTHETIC, Splitter:B:38:0x00a2] */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00ae A[SYNTHETIC, Splitter:B:46:0x00ae] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Integer run() {
            /*
                r9 = this;
                java.lang.String r0 = "Failed to get SOMAXCONN from sysctl and file {}. Default: {}"
                boolean r1 = io.netty.util.internal.PlatformDependent.isWindows()
                if (r1 == 0) goto L_0x000b
                r1 = 200(0xc8, float:2.8E-43)
                goto L_0x000d
            L_0x000b:
                r1 = 128(0x80, float:1.794E-43)
            L_0x000d:
                java.io.File r2 = new java.io.File
                java.lang.String r3 = "/proc/sys/net/core/somaxconn"
                r2.<init>(r3)
                r3 = 0
                r4 = 0
                boolean r5 = r2.exists()     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                if (r5 == 0) goto L_0x0049
                java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                java.io.FileReader r6 = new java.io.FileReader     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                r6.<init>(r2)     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                r5.<init>(r6)     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                java.lang.String r4 = r5.readLine()     // Catch:{ Exception -> 0x0047 }
                int r1 = java.lang.Integer.parseInt(r4)     // Catch:{ Exception -> 0x0047 }
                io.netty.util.internal.logging.InternalLogger r4 = io.netty.util.NetUtil.logger     // Catch:{ Exception -> 0x0047 }
                boolean r4 = r4.isDebugEnabled()     // Catch:{ Exception -> 0x0047 }
                if (r4 == 0) goto L_0x0045
                io.netty.util.internal.logging.InternalLogger r4 = io.netty.util.NetUtil.logger     // Catch:{ Exception -> 0x0047 }
                java.lang.String r6 = "{}: {}"
                java.lang.Integer r7 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0047 }
                r4.debug(r6, r2, r7)     // Catch:{ Exception -> 0x0047 }
            L_0x0045:
                r4 = r5
                goto L_0x0074
            L_0x0047:
                r4 = move-exception
                goto L_0x0080
            L_0x0049:
                java.lang.String r5 = "io.netty.net.somaxconn.trySysctl"
                boolean r5 = io.netty.util.internal.SystemPropertyUtil.getBoolean(r5, r3)     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                if (r5 == 0) goto L_0x0066
                java.lang.String r5 = "kern.ipc.somaxconn"
                java.lang.Integer r5 = io.netty.util.NetUtil.sysctlGetInt(r5)     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                if (r5 != 0) goto L_0x0061
                java.lang.String r5 = "kern.ipc.soacceptqueue"
                java.lang.Integer r5 = io.netty.util.NetUtil.sysctlGetInt(r5)     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                if (r5 == 0) goto L_0x0067
            L_0x0061:
                int r1 = r5.intValue()     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                goto L_0x0067
            L_0x0066:
                r5 = r4
            L_0x0067:
                if (r5 != 0) goto L_0x0074
                io.netty.util.internal.logging.InternalLogger r5 = io.netty.util.NetUtil.logger     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                java.lang.Integer r6 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x007c, all -> 0x007a }
                r5.debug(r0, r2, r6)     // Catch:{ Exception -> 0x007c, all -> 0x007a }
            L_0x0074:
                if (r4 == 0) goto L_0x00a5
                r4.close()     // Catch:{ Exception -> 0x00a5 }
                goto L_0x00a5
            L_0x007a:
                r0 = move-exception
                goto L_0x00ac
            L_0x007c:
                r5 = move-exception
                r8 = r5
                r5 = r4
                r4 = r8
            L_0x0080:
                io.netty.util.internal.logging.InternalLogger r6 = io.netty.util.NetUtil.logger     // Catch:{ all -> 0x00aa }
                boolean r6 = r6.isDebugEnabled()     // Catch:{ all -> 0x00aa }
                if (r6 == 0) goto L_0x00a0
                io.netty.util.internal.logging.InternalLogger r6 = io.netty.util.NetUtil.logger     // Catch:{ all -> 0x00aa }
                r7 = 3
                java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch:{ all -> 0x00aa }
                r7[r3] = r2     // Catch:{ all -> 0x00aa }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00aa }
                r3 = 1
                r7[r3] = r2     // Catch:{ all -> 0x00aa }
                r2 = 2
                r7[r2] = r4     // Catch:{ all -> 0x00aa }
                r6.debug((java.lang.String) r0, (java.lang.Object[]) r7)     // Catch:{ all -> 0x00aa }
            L_0x00a0:
                if (r5 == 0) goto L_0x00a5
                r5.close()     // Catch:{ Exception -> 0x00a5 }
            L_0x00a5:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                return r0
            L_0x00aa:
                r0 = move-exception
                r4 = r5
            L_0x00ac:
                if (r4 == 0) goto L_0x00b1
                r4.close()     // Catch:{ Exception -> 0x00b1 }
            L_0x00b1:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.SoMaxConnAction.run():java.lang.Integer");
        }
    }

    static {
        boolean z10 = false;
        boolean z11 = SystemPropertyUtil.getBoolean("java.net.preferIPv4Stack", false);
        IPV4_PREFERRED = z11;
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) NetUtil.class);
        logger = instance;
        String str = SystemPropertyUtil.get("java.net.preferIPv6Addresses", ok.a.f87261f);
        if (ok.a.f87262g.equalsIgnoreCase(str.trim())) {
            z10 = true;
        }
        IPV6_ADDRESSES_PREFERRED = z10;
        instance.debug("-Djava.net.preferIPv4Stack: {}", (Object) Boolean.valueOf(z11));
        instance.debug("-Djava.net.preferIPv6Addresses: {}", (Object) str);
        Collection<NetworkInterface> networkInterfaces = NetUtilInitializations.networkInterfaces();
        NETWORK_INTERFACES = networkInterfaces;
        Inet4Address createLocalhost4 = NetUtilInitializations.createLocalhost4();
        LOCALHOST4 = createLocalhost4;
        Inet6Address createLocalhost6 = NetUtilInitializations.createLocalhost6();
        LOCALHOST6 = createLocalhost6;
        NetUtilInitializations.NetworkIfaceAndInetAddress determineLoopback = NetUtilInitializations.determineLoopback(networkInterfaces, createLocalhost4, createLocalhost6);
        LOOPBACK_IF = determineLoopback.iface();
        LOCALHOST = determineLoopback.address();
    }

    private NetUtil() {
    }

    public static String bytesToIpAddress(byte[] bArr) {
        return bytesToIpAddress(bArr, 0, bArr.length);
    }

    public static String bytesToIpAddress(byte[] bArr, int i10, int i11) {
        if (i11 == 4) {
            StringBuilder sb2 = new StringBuilder(15);
            sb2.append(bArr[i10] & 255);
            sb2.append('.');
            sb2.append(bArr[i10 + 1] & 255);
            sb2.append('.');
            sb2.append(bArr[i10 + 2] & 255);
            sb2.append('.');
            sb2.append(bArr[i10 + 3] & 255);
            return sb2.toString();
        } else if (i11 == 16) {
            return toAddressString(bArr, i10, false);
        } else {
            throw new IllegalArgumentException("length: " + i11 + " (expected: 4 or 16)");
        }
    }

    public static byte[] createByteArrayFromIpAddressString(String str) {
        if (isValidIpV4Address(str)) {
            return validIpV4ToBytes(str);
        }
        if (!isValidIpV6Address(str)) {
            return null;
        }
        if (str.charAt(0) == '[') {
            str = str.substring(1, str.length() - 1);
        }
        int indexOf = str.indexOf(37);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return getIPv6ByName(str, true);
    }

    public static InetAddress createInetAddressFromIpAddressString(String str) {
        if (isValidIpV4Address(str)) {
            try {
                return InetAddress.getByAddress(validIpV4ToBytes(str));
            } catch (UnknownHostException e10) {
                throw new IllegalStateException(e10);
            }
        } else if (!isValidIpV6Address(str)) {
            return null;
        } else {
            if (str.charAt(0) == '[') {
                str = str.substring(1, str.length() - 1);
            }
            int indexOf = str.indexOf(37);
            if (indexOf >= 0) {
                try {
                    int parseInt = Integer.parseInt(str.substring(indexOf + 1));
                    byte[] iPv6ByName = getIPv6ByName(str.substring(0, indexOf), true);
                    if (iPv6ByName == null) {
                        return null;
                    }
                    return Inet6Address.getByAddress((String) null, iPv6ByName, parseInt);
                } catch (UnknownHostException e11) {
                    throw new IllegalStateException(e11);
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else {
                byte[] iPv6ByName2 = getIPv6ByName(str, true);
                if (iPv6ByName2 == null) {
                    return null;
                }
                try {
                    return InetAddress.getByAddress(iPv6ByName2);
                } catch (UnknownHostException e12) {
                    throw new IllegalStateException(e12);
                }
            }
        }
    }

    private static int decimalDigit(String str, int i10) {
        return str.charAt(i10) - '0';
    }

    public static Inet6Address getByName(CharSequence charSequence) {
        return getByName(charSequence, true);
    }

    public static Inet6Address getByName(CharSequence charSequence, boolean z10) {
        byte[] iPv6ByName = getIPv6ByName(charSequence, z10);
        if (iPv6ByName == null) {
            return null;
        }
        try {
            return Inet6Address.getByAddress((String) null, iPv6ByName, -1);
        } catch (UnknownHostException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static String getHostname(InetSocketAddress inetSocketAddress) {
        return PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0181, code lost:
        if (r7 <= 2) goto L_0x0184;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x01c8, code lost:
        if (r0.charAt(r3) != ':') goto L_0x01cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0158, code lost:
        if ((r6 - r9) <= 3) goto L_0x015c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0171, code lost:
        if (r0.charAt(0) == ':') goto L_0x0175;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static byte[] getIPv6ByName(java.lang.CharSequence r17, boolean r18) {
        /*
            r0 = r17
            r1 = 16
            byte[] r2 = new byte[r1]
            int r3 = r17.length()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = -1
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
        L_0x0012:
            r16 = 0
            r15 = 58
            r4 = 2
            r5 = 4
            if (r6 >= r3) goto L_0x014c
            char r1 = r0.charAt(r6)
            r14 = 46
            if (r1 == r14) goto L_0x00a9
            if (r1 == r15) goto L_0x004a
            boolean r14 = isValidHexChar(r1)
            if (r14 == 0) goto L_0x0049
            if (r8 <= 0) goto L_0x0033
            boolean r14 = isValidNumericChar(r1)
            if (r14 != 0) goto L_0x0033
            goto L_0x0049
        L_0x0033:
            if (r9 >= 0) goto L_0x0037
            r9 = r6
            goto L_0x003c
        L_0x0037:
            int r14 = r6 - r9
            if (r14 <= r5) goto L_0x003c
            return r16
        L_0x003c:
            int r1 = io.netty.util.internal.StringUtil.decodeHexNibble((char) r1)
            int r5 = r6 - r9
            int r4 = r5 << 2
            int r1 = r1 << r4
            int r13 = r13 + r1
            r1 = 1
            goto L_0x0146
        L_0x0049:
            return r16
        L_0x004a:
            int r10 = r10 + 1
            int r1 = r6 - r9
            if (r1 > r5) goto L_0x00a8
            if (r8 > 0) goto L_0x00a8
            r9 = 8
            if (r10 > r9) goto L_0x00a8
            int r9 = r11 + 1
            r14 = 16
            if (r9 < r14) goto L_0x005d
            goto L_0x00a8
        L_0x005d:
            int r1 = 4 - r1
            int r1 = r1 << r4
            int r1 = r13 << r1
            if (r12 <= 0) goto L_0x0066
            int r12 = r12 + -2
        L_0x0066:
            r13 = r1 & 15
            int r13 = r13 << r5
            int r14 = r1 >> 4
            r14 = r14 & 15
            r13 = r13 | r14
            byte r13 = (byte) r13
            r2[r11] = r13
            int r11 = r9 + 1
            int r13 = r1 >> 8
            r13 = r13 & 15
            int r5 = r13 << 4
            r13 = 12
            int r1 = r1 >> r13
            r1 = r1 & 15
            r1 = r1 | r5
            byte r1 = (byte) r1
            r2[r9] = r1
            int r1 = r6 + 1
            if (r1 >= r3) goto L_0x00a3
            char r5 = r0.charAt(r1)
            if (r5 != r15) goto L_0x00a3
            int r5 = r1 + 1
            if (r7 != 0) goto L_0x00a2
            if (r5 >= r3) goto L_0x0099
            char r5 = r0.charAt(r5)
            if (r5 != r15) goto L_0x0099
            goto L_0x00a2
        L_0x0099:
            int r10 = r10 + 1
            int r5 = 16 - r11
            int r5 = r5 - r4
            r6 = r1
            r12 = r5
            r7 = r11
            goto L_0x00a3
        L_0x00a2:
            return r16
        L_0x00a3:
            r1 = 1
            r9 = -1
            r13 = 0
            goto L_0x0146
        L_0x00a8:
            return r16
        L_0x00a9:
            int r8 = r8 + 1
            int r1 = r6 - r9
            r5 = 3
            if (r1 > r5) goto L_0x014b
            if (r9 < 0) goto L_0x014b
            if (r8 > r5) goto L_0x014b
            if (r10 <= 0) goto L_0x00bc
            int r5 = r11 + r12
            r9 = 12
            if (r5 < r9) goto L_0x014b
        L_0x00bc:
            int r5 = r6 + 1
            if (r5 >= r3) goto L_0x014b
            r5 = 16
            if (r11 >= r5) goto L_0x014b
            r5 = 1
            if (r8 != r5) goto L_0x0122
            if (r18 == 0) goto L_0x014b
            if (r11 == 0) goto L_0x00d1
            boolean r5 = isValidIPv4Mapped(r2, r11, r7, r12)
            if (r5 == 0) goto L_0x014b
        L_0x00d1:
            r5 = 3
            if (r1 != r5) goto L_0x00f8
            int r5 = r6 + -1
            char r5 = r0.charAt(r5)
            boolean r5 = isValidNumericChar(r5)
            if (r5 == 0) goto L_0x014b
            int r5 = r6 + -2
            char r5 = r0.charAt(r5)
            boolean r5 = isValidNumericChar(r5)
            if (r5 == 0) goto L_0x014b
            int r5 = r6 + -3
            char r5 = r0.charAt(r5)
            boolean r5 = isValidNumericChar(r5)
            if (r5 == 0) goto L_0x014b
        L_0x00f8:
            if (r1 != r4) goto L_0x0112
            int r5 = r6 + -1
            char r5 = r0.charAt(r5)
            boolean r5 = isValidNumericChar(r5)
            if (r5 == 0) goto L_0x014b
            int r5 = r6 + -2
            char r5 = r0.charAt(r5)
            boolean r5 = isValidNumericChar(r5)
            if (r5 == 0) goto L_0x014b
        L_0x0112:
            r5 = 1
            if (r1 != r5) goto L_0x0122
            int r5 = r6 + -1
            char r5 = r0.charAt(r5)
            boolean r5 = isValidNumericChar(r5)
            if (r5 != 0) goto L_0x0122
            goto L_0x014b
        L_0x0122:
            int r1 = 3 - r1
            int r1 = r1 << r4
            int r1 = r13 << r1
            r4 = r1 & 15
            int r4 = r4 * 100
            int r5 = r1 >> 4
            r5 = r5 & 15
            r9 = 10
            int r5 = r5 * r9
            int r4 = r4 + r5
            r5 = 8
            int r1 = r1 >> r5
            r1 = r1 & 15
            int r4 = r4 + r1
            r1 = 255(0xff, float:3.57E-43)
            if (r4 <= r1) goto L_0x013e
            return r16
        L_0x013e:
            int r1 = r11 + 1
            byte r4 = (byte) r4
            r2[r11] = r4
            r11 = r1
            goto L_0x00a3
        L_0x0146:
            int r6 = r6 + r1
            r1 = 16
            goto L_0x0012
        L_0x014b:
            return r16
        L_0x014c:
            if (r7 <= 0) goto L_0x0150
            r1 = 1
            goto L_0x0151
        L_0x0150:
            r1 = 0
        L_0x0151:
            if (r8 <= 0) goto L_0x01ab
            if (r9 <= 0) goto L_0x015b
            int r3 = r6 - r9
            r5 = 3
            if (r3 > r5) goto L_0x01aa
            goto L_0x015c
        L_0x015b:
            r5 = 3
        L_0x015c:
            if (r8 != r5) goto L_0x01aa
            r3 = 16
            if (r11 < r3) goto L_0x0163
            goto L_0x01aa
        L_0x0163:
            if (r10 == 0) goto L_0x0184
            if (r10 < r4) goto L_0x0183
            if (r1 != 0) goto L_0x0174
            r3 = 6
            if (r10 != r3) goto L_0x0174
            r3 = 0
            char r5 = r0.charAt(r3)
            if (r5 != r15) goto L_0x0184
            goto L_0x0175
        L_0x0174:
            r3 = 0
        L_0x0175:
            if (r1 == 0) goto L_0x0183
            r1 = 8
            if (r10 >= r1) goto L_0x0183
            char r0 = r0.charAt(r3)
            if (r0 != r15) goto L_0x0184
            if (r7 <= r4) goto L_0x0184
        L_0x0183:
            return r16
        L_0x0184:
            int r6 = r6 - r9
            r0 = 3
            int r0 = r0 - r6
            int r0 = r0 << r4
            int r0 = r13 << r0
            r1 = r0 & 15
            int r1 = r1 * 100
            int r3 = r0 >> 4
            r3 = r3 & 15
            r4 = 10
            int r3 = r3 * r4
            int r1 = r1 + r3
            r3 = 8
            int r0 = r0 >> r3
            r0 = r0 & 15
            int r1 = r1 + r0
            r0 = 255(0xff, float:3.57E-43)
            if (r1 <= r0) goto L_0x01a1
            return r16
        L_0x01a1:
            int r0 = r11 + 1
            byte r1 = (byte) r1
            r2[r11] = r1
        L_0x01a6:
            r1 = 16
            goto L_0x022c
        L_0x01aa:
            return r16
        L_0x01ab:
            r12 = 1
            int r3 = r3 - r12
            if (r9 <= 0) goto L_0x01b3
            int r12 = r6 - r9
            if (r12 > r5) goto L_0x0244
        L_0x01b3:
            if (r10 < r4) goto L_0x0244
            if (r1 != 0) goto L_0x01cb
            int r12 = r10 + 1
            r14 = 8
            if (r12 != r14) goto L_0x0244
            r12 = 0
            char r5 = r0.charAt(r12)
            if (r5 == r15) goto L_0x0244
            char r5 = r0.charAt(r3)
            if (r5 == r15) goto L_0x0244
            goto L_0x01cd
        L_0x01cb:
            r14 = 8
        L_0x01cd:
            if (r1 == 0) goto L_0x01e6
            if (r10 > r14) goto L_0x0244
            if (r10 != r14) goto L_0x01e6
            if (r7 > r4) goto L_0x01dc
            r1 = 0
            char r5 = r0.charAt(r1)
            if (r5 != r15) goto L_0x0244
        L_0x01dc:
            r1 = 14
            if (r7 < r1) goto L_0x01e6
            char r1 = r0.charAt(r3)
            if (r1 != r15) goto L_0x0244
        L_0x01e6:
            int r1 = r11 + 1
            r5 = 16
            if (r1 >= r5) goto L_0x0244
            if (r9 >= 0) goto L_0x01f6
            r5 = 1
            int r3 = r3 - r5
            char r3 = r0.charAt(r3)
            if (r3 != r15) goto L_0x0244
        L_0x01f6:
            if (r7 <= r4) goto L_0x0200
            r3 = 0
            char r0 = r0.charAt(r3)
            if (r0 != r15) goto L_0x0200
            goto L_0x0244
        L_0x0200:
            if (r9 < 0) goto L_0x020c
            int r6 = r6 - r9
            r0 = 4
            if (r6 > r0) goto L_0x020d
            int r5 = 4 - r6
            int r3 = r5 << 2
            int r13 = r13 << r3
            goto L_0x020d
        L_0x020c:
            r0 = 4
        L_0x020d:
            r3 = r13 & 15
            int r3 = r3 << r0
            int r0 = r13 >> 4
            r0 = r0 & 15
            r0 = r0 | r3
            byte r0 = (byte) r0
            r2[r11] = r0
            int r0 = r1 + 1
            int r3 = r13 >> 8
            r3 = r3 & 15
            r4 = 4
            int r3 = r3 << r4
            r4 = 12
            int r4 = r13 >> 12
            r4 = r4 & 15
            r3 = r3 | r4
            byte r3 = (byte) r3
            r2[r1] = r3
            goto L_0x01a6
        L_0x022c:
            if (r0 >= r1) goto L_0x0238
            int r0 = r0 - r7
            int r1 = 16 - r0
            java.lang.System.arraycopy(r2, r7, r2, r1, r0)
            r0 = 0
            java.util.Arrays.fill(r2, r7, r1, r0)
        L_0x0238:
            if (r8 <= 0) goto L_0x0243
            r0 = 11
            r1 = -1
            r2[r0] = r1
            r0 = 10
            r2[r0] = r1
        L_0x0243:
            return r2
        L_0x0244:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.getIPv6ByName(java.lang.CharSequence, boolean):byte[]");
    }

    private static boolean inRangeEndExclusive(int i10, int i11, int i12) {
        return i10 >= i11 && i10 < i12;
    }

    public static String intToIpAddress(int i10) {
        StringBuilder sb2 = new StringBuilder(15);
        sb2.append((i10 >> 24) & 255);
        sb2.append('.');
        sb2.append((i10 >> 16) & 255);
        sb2.append('.');
        sb2.append((i10 >> 8) & 255);
        sb2.append('.');
        sb2.append(i10 & 255);
        return sb2.toString();
    }

    public static int ipv4AddressToInt(Inet4Address inet4Address) {
        byte[] address = inet4Address.getAddress();
        return (address[3] & 255) | ((address[0] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((address[1] & 255) << 16) | ((address[2] & 255) << 8);
    }

    private static byte ipv4WordToByte(String str, int i10, int i11) {
        int decimalDigit = decimalDigit(str, i10);
        int i12 = i10 + 1;
        if (i12 == i11) {
            return (byte) decimalDigit;
        }
        int decimalDigit2 = (decimalDigit * 10) + decimalDigit(str, i12);
        int i13 = i12 + 1;
        return i13 == i11 ? (byte) decimalDigit2 : (byte) ((decimalDigit2 * 10) + decimalDigit(str, i13));
    }

    public static boolean isIpV4StackPreferred() {
        return IPV4_PREFERRED;
    }

    public static boolean isIpV6AddressesPreferred() {
        return IPV6_ADDRESSES_PREFERRED;
    }

    private static boolean isValidHexChar(char c10) {
        return (c10 >= '0' && c10 <= '9') || (c10 >= 'A' && c10 <= 'F') || (c10 >= 'a' && c10 <= 'f');
    }

    private static boolean isValidIPv4Mapped(byte[] bArr, int i10, int i11, int i12) {
        boolean z10 = i12 + i11 >= 14;
        return i10 <= 12 && i10 >= 2 && (!z10 || i11 < 12) && isValidIPv4MappedSeparators(bArr[i10 + -1], bArr[i10 + -2], z10) && PlatformDependent.isZero(bArr, 0, i10 + -3);
    }

    private static boolean isValidIPv4MappedChar(char c10) {
        return c10 == 'f' || c10 == 'F';
    }

    private static boolean isValidIPv4MappedSeparators(byte b10, byte b11, boolean z10) {
        return b10 == b11 && (b10 == 0 || (!z10 && b11 == -1));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0029, code lost:
        r4 = (r4 = r3.indexOf('.', r0)) + 2;
        r0 = r3.indexOf('.', r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isValidIpV4Address(io.netty.util.AsciiString r3, int r4, int r5) {
        /*
            int r0 = r5 - r4
            r1 = 15
            if (r0 > r1) goto L_0x0040
            r1 = 7
            if (r0 < r1) goto L_0x0040
            int r0 = r4 + 1
            r1 = 46
            int r0 = r3.indexOf((char) r1, (int) r0)
            if (r0 <= 0) goto L_0x0040
            boolean r4 = isValidIpV4Word(r3, r4, r0)
            if (r4 == 0) goto L_0x0040
            int r0 = r0 + 2
            int r4 = r3.indexOf((char) r1, (int) r0)
            if (r4 <= 0) goto L_0x0040
            r2 = 1
            int r0 = r0 - r2
            boolean r0 = isValidIpV4Word(r3, r0, r4)
            if (r0 == 0) goto L_0x0040
            int r4 = r4 + 2
            int r0 = r3.indexOf((char) r1, (int) r4)
            if (r0 <= 0) goto L_0x0040
            int r4 = r4 - r2
            boolean r4 = isValidIpV4Word(r3, r4, r0)
            if (r4 == 0) goto L_0x0040
            int r0 = r0 + r2
            boolean r3 = isValidIpV4Word(r3, r0, r5)
            if (r3 == 0) goto L_0x0040
            goto L_0x0041
        L_0x0040:
            r2 = 0
        L_0x0041:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.isValidIpV4Address(io.netty.util.AsciiString, int, int):boolean");
    }

    public static boolean isValidIpV4Address(CharSequence charSequence) {
        return isValidIpV4Address(charSequence, 0, charSequence.length());
    }

    private static boolean isValidIpV4Address(CharSequence charSequence, int i10, int i11) {
        return charSequence instanceof String ? isValidIpV4Address((String) charSequence, i10, i11) : charSequence instanceof AsciiString ? isValidIpV4Address((AsciiString) charSequence, i10, i11) : isValidIpV4Address0(charSequence, i10, i11);
    }

    public static boolean isValidIpV4Address(String str) {
        return isValidIpV4Address(str, 0, str.length());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0029, code lost:
        r4 = (r4 = r3.indexOf(46, r0)) + 2;
        r0 = r3.indexOf(46, r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isValidIpV4Address(java.lang.String r3, int r4, int r5) {
        /*
            int r0 = r5 - r4
            r1 = 15
            if (r0 > r1) goto L_0x0040
            r1 = 7
            if (r0 < r1) goto L_0x0040
            int r0 = r4 + 1
            r1 = 46
            int r0 = r3.indexOf(r1, r0)
            if (r0 <= 0) goto L_0x0040
            boolean r4 = isValidIpV4Word(r3, r4, r0)
            if (r4 == 0) goto L_0x0040
            int r0 = r0 + 2
            int r4 = r3.indexOf(r1, r0)
            if (r4 <= 0) goto L_0x0040
            r2 = 1
            int r0 = r0 - r2
            boolean r0 = isValidIpV4Word(r3, r0, r4)
            if (r0 == 0) goto L_0x0040
            int r4 = r4 + 2
            int r0 = r3.indexOf(r1, r4)
            if (r0 <= 0) goto L_0x0040
            int r4 = r4 - r2
            boolean r4 = isValidIpV4Word(r3, r4, r0)
            if (r4 == 0) goto L_0x0040
            int r0 = r0 + r2
            boolean r3 = isValidIpV4Word(r3, r0, r5)
            if (r3 == 0) goto L_0x0040
            goto L_0x0041
        L_0x0040:
            r2 = 0
        L_0x0041:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.isValidIpV4Address(java.lang.String, int, int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0029, code lost:
        r4 = (r4 = io.netty.util.AsciiString.indexOf(r3, '.', r0)) + 2;
        r0 = io.netty.util.AsciiString.indexOf(r3, '.', r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isValidIpV4Address0(java.lang.CharSequence r3, int r4, int r5) {
        /*
            int r0 = r5 - r4
            r1 = 15
            if (r0 > r1) goto L_0x0040
            r1 = 7
            if (r0 < r1) goto L_0x0040
            int r0 = r4 + 1
            r1 = 46
            int r0 = io.netty.util.AsciiString.indexOf(r3, r1, r0)
            if (r0 <= 0) goto L_0x0040
            boolean r4 = isValidIpV4Word(r3, r4, r0)
            if (r4 == 0) goto L_0x0040
            int r0 = r0 + 2
            int r4 = io.netty.util.AsciiString.indexOf(r3, r1, r0)
            if (r4 <= 0) goto L_0x0040
            r2 = 1
            int r0 = r0 - r2
            boolean r0 = isValidIpV4Word(r3, r0, r4)
            if (r0 == 0) goto L_0x0040
            int r4 = r4 + 2
            int r0 = io.netty.util.AsciiString.indexOf(r3, r1, r4)
            if (r0 <= 0) goto L_0x0040
            int r4 = r4 - r2
            boolean r4 = isValidIpV4Word(r3, r4, r0)
            if (r4 == 0) goto L_0x0040
            int r0 = r0 + r2
            boolean r3 = isValidIpV4Word(r3, r0, r5)
            if (r3 == 0) goto L_0x0040
            goto L_0x0041
        L_0x0040:
            r2 = 0
        L_0x0041:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.isValidIpV4Address0(java.lang.CharSequence, int, int):boolean");
    }

    private static boolean isValidIpV4Word(CharSequence charSequence, int i10, int i11) {
        char charAt;
        char charAt2;
        int i12 = i11 - i10;
        if (i12 < 1 || i12 > 3 || (charAt = charSequence.charAt(i10)) < '0') {
            return false;
        }
        if (i12 == 3) {
            char charAt3 = charSequence.charAt(i10 + 1);
            if (charAt3 < '0' || (charAt2 = charSequence.charAt(i10 + 2)) < '0') {
                return false;
            }
            if (charAt > '1' || charAt3 > '9' || charAt2 > '9') {
                if (charAt != '2' || charAt3 > '5') {
                    return false;
                }
                if (charAt2 > '5' && (charAt3 >= '5' || charAt2 > '9')) {
                    return false;
                }
            }
            return true;
        } else if (charAt <= '9') {
            return i12 == 1 || isValidNumericChar(charSequence.charAt(i10 + 1));
        } else {
            return false;
        }
    }

    public static boolean isValidIpV6Address(CharSequence charSequence) {
        int i10;
        int i11;
        int length = charSequence.length();
        int i12 = 2;
        if (length < 2) {
            return false;
        }
        char charAt = charSequence.charAt(0);
        if (charAt == '[') {
            length--;
            if (charSequence.charAt(length) != ']') {
                return false;
            }
            charAt = charSequence.charAt(1);
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (charAt != ':') {
            i11 = -1;
            i12 = 0;
        } else if (charSequence.charAt(i10 + 1) != ':') {
            return false;
        } else {
            int i13 = i10;
            i10 += 2;
            i11 = i13;
        }
        int i14 = 0;
        int i15 = i10;
        while (true) {
            if (i15 >= length) {
                break;
            }
            char charAt2 = charSequence.charAt(i15);
            if (!isValidHexChar(charAt2)) {
                if (charAt2 == '%') {
                    length = i15;
                    break;
                } else if (charAt2 != '.') {
                    if (charAt2 != ':' || i12 > 7) {
                        return false;
                    }
                    int i16 = i15 - 1;
                    if (charSequence.charAt(i16) != ':') {
                        i14 = 0;
                    } else if (i11 >= 0) {
                        return false;
                    } else {
                        i11 = i16;
                    }
                    i12++;
                } else if ((i11 < 0 && i12 != 6) || ((i12 == 7 && i11 >= i10) || i12 > 7)) {
                    return false;
                } else {
                    int i17 = i15 - i14;
                    int i18 = i17 - 2;
                    if (isValidIPv4MappedChar(charSequence.charAt(i18))) {
                        if (!isValidIPv4MappedChar(charSequence.charAt(i18 - 1)) || !isValidIPv4MappedChar(charSequence.charAt(i18 - 2)) || !isValidIPv4MappedChar(charSequence.charAt(i18 - 3))) {
                            return false;
                        }
                        i18 -= 5;
                    }
                    while (i18 >= i10) {
                        char charAt3 = charSequence.charAt(i18);
                        if (charAt3 != '0' && charAt3 != ':') {
                            return false;
                        }
                        i18--;
                    }
                    int indexOf = AsciiString.indexOf(charSequence, '%', i17 + 7);
                    if (indexOf >= 0) {
                        length = indexOf;
                    }
                    return isValidIpV4Address(charSequence, i17, length);
                }
            } else if (i14 >= 4) {
                return false;
            } else {
                i14++;
            }
            i15++;
        }
        if (i11 < 0) {
            return i12 == 7 && i14 > 0;
        }
        if (i11 + 2 != length) {
            if (i14 <= 0) {
                return false;
            }
            if (i12 >= 8 && i11 > i10) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidIpV6Address(String str) {
        return isValidIpV6Address((CharSequence) str);
    }

    private static boolean isValidNumericChar(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    private static StringBuilder newSocketAddressStringBuilder(String str, String str2, boolean z10) {
        int length = str.length();
        if (z10) {
            StringBuilder sb2 = new StringBuilder(length + 1 + str2.length());
            sb2.append(str);
            return sb2;
        }
        StringBuilder sb3 = new StringBuilder(length + 3 + str2.length());
        if (length > 1 && str.charAt(0) == '[' && str.charAt(length - 1) == ']') {
            sb3.append(str);
            return sb3;
        }
        sb3.append('[');
        sb3.append(str);
        sb3.append(']');
        return sb3;
    }

    /* access modifiers changed from: private */
    public static Integer sysctlGetInt(String str) throws IOException {
        BufferedReader bufferedReader;
        Process start = new ProcessBuilder(new String[]{"sysctl", str}).start();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(start.getInputStream()));
            String readLine = bufferedReader.readLine();
            if (readLine != null && readLine.startsWith(str)) {
                for (int length = readLine.length() - 1; length > str.length(); length--) {
                    if (!Character.isDigit(readLine.charAt(length))) {
                        Integer valueOf = Integer.valueOf(readLine.substring(length + 1));
                        bufferedReader.close();
                        start.destroy();
                        return valueOf;
                    }
                }
            }
            bufferedReader.close();
            start.destroy();
            return null;
        } catch (Throwable th2) {
            start.destroy();
            throw th2;
        }
    }

    public static String toAddressString(InetAddress inetAddress) {
        return toAddressString(inetAddress, false);
    }

    public static String toAddressString(InetAddress inetAddress, boolean z10) {
        if (inetAddress instanceof Inet4Address) {
            return inetAddress.getHostAddress();
        }
        if (inetAddress instanceof Inet6Address) {
            return toAddressString(inetAddress.getAddress(), 0, z10);
        }
        throw new IllegalArgumentException("Unhandled type: " + inetAddress);
    }

    private static String toAddressString(byte[] bArr, int i10, boolean z10) {
        int i11;
        int i12;
        int[] iArr = new int[8];
        boolean z11 = false;
        int i13 = 0;
        while (true) {
            i11 = 1;
            if (i13 >= 8) {
                break;
            }
            int i14 = (i13 << 1) + i10;
            iArr[i13] = (bArr[i14 + 1] & 255) | ((bArr[i14] & 255) << 8);
            i13++;
        }
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        int i18 = 0;
        for (int i19 = 0; i19 < 8; i19++) {
            if (iArr[i19] == 0) {
                if (i16 < 0) {
                    i16 = i19;
                }
            } else if (i16 >= 0) {
                int i20 = i19 - i16;
                if (i20 > i18) {
                    i18 = i20;
                } else {
                    i16 = i17;
                }
                i17 = i16;
                i16 = -1;
            }
        }
        if (i16 < 0 || (i12 = 8 - i16) <= i18) {
            i16 = i17;
        } else {
            i18 = i12;
        }
        if (i18 == 1) {
            i18 = 0;
        } else {
            i15 = i16;
        }
        int i21 = i18 + i15;
        StringBuilder sb2 = new StringBuilder(39);
        if (i21 < 0) {
            sb2.append(Integer.toHexString(iArr[0]));
            while (i11 < 8) {
                sb2.append(':');
                sb2.append(Integer.toHexString(iArr[i11]));
                i11++;
            }
        } else {
            if (inRangeEndExclusive(0, i15, i21)) {
                sb2.append("::");
                if (z10 && i21 == 5 && iArr[5] == 65535) {
                    z11 = true;
                }
            } else {
                sb2.append(Integer.toHexString(iArr[0]));
            }
            while (i11 < 8) {
                if (!inRangeEndExclusive(i11, i15, i21)) {
                    if (!inRangeEndExclusive(i11 - 1, i15, i21)) {
                        if (!z11 || i11 == 6) {
                            sb2.append(':');
                        } else {
                            sb2.append('.');
                        }
                    }
                    if (!z11 || i11 <= 5) {
                        sb2.append(Integer.toHexString(iArr[i11]));
                    } else {
                        sb2.append(iArr[i11] >> 8);
                        sb2.append('.');
                        sb2.append(iArr[i11] & 255);
                    }
                } else if (!inRangeEndExclusive(i11 - 1, i15, i21)) {
                    sb2.append("::");
                }
                i11++;
            }
        }
        return sb2.toString();
    }

    public static String toSocketAddressString(String str, int i10) {
        String valueOf = String.valueOf(i10);
        StringBuilder newSocketAddressStringBuilder = newSocketAddressStringBuilder(str, valueOf, !isValidIpV6Address(str));
        newSocketAddressStringBuilder.append(':');
        newSocketAddressStringBuilder.append(valueOf);
        return newSocketAddressStringBuilder.toString();
    }

    public static String toSocketAddressString(InetSocketAddress inetSocketAddress) {
        StringBuilder sb2;
        String valueOf = String.valueOf(inetSocketAddress.getPort());
        if (inetSocketAddress.isUnresolved()) {
            String hostname = getHostname(inetSocketAddress);
            sb2 = newSocketAddressStringBuilder(hostname, valueOf, !isValidIpV6Address(hostname));
        } else {
            InetAddress address = inetSocketAddress.getAddress();
            sb2 = newSocketAddressStringBuilder(toAddressString(address), valueOf, address instanceof Inet4Address);
        }
        sb2.append(':');
        sb2.append(valueOf);
        return sb2.toString();
    }

    static byte[] validIpV4ToBytes(String str) {
        int indexOf = str.indexOf(46, 1);
        int i10 = indexOf + 1;
        int indexOf2 = str.indexOf(46, indexOf + 2);
        int indexOf3 = str.indexOf(46, indexOf2 + 2);
        return new byte[]{ipv4WordToByte(str, 0, indexOf), ipv4WordToByte(str, i10, indexOf2), ipv4WordToByte(str, indexOf2 + 1, indexOf3), ipv4WordToByte(str, indexOf3 + 1, str.length())};
    }
}

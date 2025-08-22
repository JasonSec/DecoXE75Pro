package io.netty.handler.codec.haproxy;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.haproxy.HAProxyProxiedProtocol;
import io.netty.handler.codec.haproxy.HAProxyTLV;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class HAProxyMessage extends AbstractReferenceCounted {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_NESTING_LEVEL = 128;
    private static final ResourceLeakDetector<HAProxyMessage> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(HAProxyMessage.class);
    private final HAProxyCommand command;
    private final String destinationAddress;
    private final int destinationPort;
    private final ResourceLeakTracker<HAProxyMessage> leak;
    private final HAProxyProtocolVersion protocolVersion;
    private final HAProxyProxiedProtocol proxiedProtocol;
    private final String sourceAddress;
    private final int sourcePort;
    private final List<HAProxyTLV> tlvs;

    /* renamed from: io.netty.handler.codec.haproxy.HAProxyMessage$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type;

        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|(3:29|30|32)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0078 */
        static {
            /*
                io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily[] r0 = io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.AddressFamily.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily = r0
                r1 = 1
                io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily r2 = io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.AddressFamily.AF_UNSPEC     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily r3 = io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.AddressFamily.AF_UNIX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily r4 = io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.AddressFamily.AF_IPv4     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily r5 = io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.AddressFamily.AF_IPv6     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                io.netty.handler.codec.haproxy.HAProxyTLV$Type[] r4 = io.netty.handler.codec.haproxy.HAProxyTLV.Type.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type = r4
                io.netty.handler.codec.haproxy.HAProxyTLV$Type r5 = io.netty.handler.codec.haproxy.HAProxyTLV.Type.PP2_TYPE_SSL     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type     // Catch:{ NoSuchFieldError -> 0x004e }
                io.netty.handler.codec.haproxy.HAProxyTLV$Type r4 = io.netty.handler.codec.haproxy.HAProxyTLV.Type.PP2_TYPE_ALPN     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type     // Catch:{ NoSuchFieldError -> 0x0058 }
                io.netty.handler.codec.haproxy.HAProxyTLV$Type r1 = io.netty.handler.codec.haproxy.HAProxyTLV.Type.PP2_TYPE_AUTHORITY     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type     // Catch:{ NoSuchFieldError -> 0x0062 }
                io.netty.handler.codec.haproxy.HAProxyTLV$Type r1 = io.netty.handler.codec.haproxy.HAProxyTLV.Type.PP2_TYPE_SSL_VERSION     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type     // Catch:{ NoSuchFieldError -> 0x006d }
                io.netty.handler.codec.haproxy.HAProxyTLV$Type r1 = io.netty.handler.codec.haproxy.HAProxyTLV.Type.PP2_TYPE_SSL_CN     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type     // Catch:{ NoSuchFieldError -> 0x0078 }
                io.netty.handler.codec.haproxy.HAProxyTLV$Type r1 = io.netty.handler.codec.haproxy.HAProxyTLV.Type.PP2_TYPE_NETNS     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type     // Catch:{ NoSuchFieldError -> 0x0083 }
                io.netty.handler.codec.haproxy.HAProxyTLV$Type r1 = io.netty.handler.codec.haproxy.HAProxyTLV.Type.OTHER     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.haproxy.HAProxyMessage.AnonymousClass1.<clinit>():void");
        }
    }

    public HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, int i10, int i11) {
        this(hAProxyProtocolVersion, hAProxyCommand, hAProxyProxiedProtocol, str, str2, i10, i11, Collections.emptyList());
    }

    public HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, int i10, int i11, List<? extends HAProxyTLV> list) {
        ObjectUtil.checkNotNull(hAProxyProtocolVersion, "protocolVersion");
        ObjectUtil.checkNotNull(hAProxyProxiedProtocol, "proxiedProtocol");
        ObjectUtil.checkNotNull(list, "tlvs");
        HAProxyProxiedProtocol.AddressFamily addressFamily = hAProxyProxiedProtocol.addressFamily();
        checkAddress(str, addressFamily);
        checkAddress(str2, addressFamily);
        checkPort(i10, addressFamily);
        checkPort(i11, addressFamily);
        this.protocolVersion = hAProxyProtocolVersion;
        this.command = hAProxyCommand;
        this.proxiedProtocol = hAProxyProxiedProtocol;
        this.sourceAddress = str;
        this.destinationAddress = str2;
        this.sourcePort = i10;
        this.destinationPort = i11;
        this.tlvs = Collections.unmodifiableList(list);
        this.leak = leakDetector.track(this);
    }

    private HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, String str3, String str4) {
        this(hAProxyProtocolVersion, hAProxyCommand, hAProxyProxiedProtocol, str, str2, portStringToInt(str3), portStringToInt(str4));
    }

    private static void checkAddress(String str, HAProxyProxiedProtocol.AddressFamily addressFamily) {
        ObjectUtil.checkNotNull(addressFamily, "addrFamily");
        int[] iArr = AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily;
        int i10 = iArr[addressFamily.ordinal()];
        if (i10 != 1) {
            ObjectUtil.checkNotNull(str, "address");
            if (i10 != 2) {
                int i11 = iArr[addressFamily.ordinal()];
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalArgumentException("unexpected addrFamily: " + addressFamily);
                    } else if (!NetUtil.isValidIpV6Address(str)) {
                        throw new IllegalArgumentException("invalid IPv6 address: " + str);
                    }
                } else if (!NetUtil.isValidIpV4Address(str)) {
                    throw new IllegalArgumentException("invalid IPv4 address: " + str);
                }
            } else if (str.getBytes(CharsetUtil.US_ASCII).length > 108) {
                throw new IllegalArgumentException("invalid AF_UNIX address: " + str);
            }
        } else if (str != null) {
            throw new IllegalArgumentException("unable to validate an AF_UNSPEC address: " + str);
        }
    }

    private static void checkPort(int i10, HAProxyProxiedProtocol.AddressFamily addressFamily) {
        int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[addressFamily.ordinal()];
        if (i11 == 1 || i11 == 2) {
            if (i10 != 0) {
                throw new IllegalArgumentException("port cannot be specified with addrFamily: " + addressFamily);
            }
        } else if (i11 != 3 && i11 != 4) {
            throw new IllegalArgumentException("unexpected addrFamily: " + addressFamily);
        } else if (i10 < 0 || i10 > 65535) {
            throw new IllegalArgumentException("invalid port: " + i10 + " (expected: 0 ~ 65535)");
        }
    }

    static HAProxyMessage decodeHeader(ByteBuf byteBuf) {
        int i10;
        int i11;
        String str;
        String str2;
        ObjectUtil.checkNotNull(byteBuf, "header");
        int i12 = 16;
        if (byteBuf.readableBytes() >= 16) {
            byteBuf.skipBytes(12);
            byte readByte = byteBuf.readByte();
            try {
                HAProxyProtocolVersion valueOf = HAProxyProtocolVersion.valueOf(readByte);
                HAProxyProtocolVersion hAProxyProtocolVersion = HAProxyProtocolVersion.V2;
                if (valueOf == hAProxyProtocolVersion) {
                    try {
                        HAProxyCommand valueOf2 = HAProxyCommand.valueOf(readByte);
                        HAProxyCommand hAProxyCommand = HAProxyCommand.LOCAL;
                        if (valueOf2 == hAProxyCommand) {
                            return unknownMsg(hAProxyProtocolVersion, hAProxyCommand);
                        }
                        try {
                            HAProxyProxiedProtocol valueOf3 = HAProxyProxiedProtocol.valueOf(byteBuf.readByte());
                            if (valueOf3 == HAProxyProxiedProtocol.UNKNOWN) {
                                return unknownMsg(hAProxyProtocolVersion, HAProxyCommand.PROXY);
                            }
                            int readUnsignedShort = byteBuf.readUnsignedShort();
                            HAProxyProxiedProtocol.AddressFamily addressFamily = valueOf3.addressFamily();
                            if (addressFamily != HAProxyProxiedProtocol.AddressFamily.AF_UNIX) {
                                if (addressFamily == HAProxyProxiedProtocol.AddressFamily.AF_IPv4) {
                                    if (readUnsignedShort < 12 || byteBuf.readableBytes() < 12) {
                                        throw new HAProxyProtocolException("incomplete IPv4 address information: " + Math.min(readUnsignedShort, byteBuf.readableBytes()) + " bytes (expected: 12+ bytes)");
                                    }
                                    i12 = 4;
                                } else if (addressFamily != HAProxyProxiedProtocol.AddressFamily.AF_IPv6) {
                                    throw new HAProxyProtocolException("unable to parse address information (unknown address family: " + addressFamily + ')');
                                } else if (readUnsignedShort < 36 || byteBuf.readableBytes() < 36) {
                                    throw new HAProxyProtocolException("incomplete IPv6 address information: " + Math.min(readUnsignedShort, byteBuf.readableBytes()) + " bytes (expected: 36+ bytes)");
                                }
                                str2 = ipBytesToString(byteBuf, i12);
                                str = ipBytesToString(byteBuf, i12);
                                i11 = byteBuf.readUnsignedShort();
                                i10 = byteBuf.readUnsignedShort();
                            } else if (readUnsignedShort < 216 || byteBuf.readableBytes() < 216) {
                                throw new HAProxyProtocolException("incomplete UNIX socket address information: " + Math.min(readUnsignedShort, byteBuf.readableBytes()) + " bytes (expected: 216+ bytes)");
                            } else {
                                int readerIndex = byteBuf.readerIndex();
                                int i13 = readerIndex + 108;
                                int indexOf = byteBuf.indexOf(readerIndex, i13, (byte) 0);
                                int i14 = 108;
                                int i15 = indexOf == -1 ? 108 : indexOf - readerIndex;
                                Charset charset = CharsetUtil.US_ASCII;
                                String byteBuf2 = byteBuf.toString(readerIndex, i15, charset);
                                int i16 = i13 + 108;
                                int indexOf2 = byteBuf.indexOf(i13, i16, (byte) 0);
                                if (indexOf2 != -1) {
                                    i14 = indexOf2 - i13;
                                }
                                String byteBuf3 = byteBuf.toString(i13, i14, charset);
                                byteBuf.readerIndex(i16);
                                str2 = byteBuf2;
                                str = byteBuf3;
                                i11 = 0;
                                i10 = 0;
                            }
                            return new HAProxyMessage(valueOf, valueOf2, valueOf3, str2, str, i11, i10, readTlvs(byteBuf));
                        } catch (IllegalArgumentException e10) {
                            throw new HAProxyProtocolException((Throwable) e10);
                        }
                    } catch (IllegalArgumentException e11) {
                        throw new HAProxyProtocolException((Throwable) e11);
                    }
                } else {
                    throw new HAProxyProtocolException("version 1 unsupported: 0x" + Integer.toHexString(readByte));
                }
            } catch (IllegalArgumentException e12) {
                throw new HAProxyProtocolException((Throwable) e12);
            }
        } else {
            throw new HAProxyProtocolException("incomplete header: " + byteBuf.readableBytes() + " bytes (expected: 16+ bytes)");
        }
    }

    static HAProxyMessage decodeHeader(String str) {
        if (str != null) {
            String[] split = str.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int length = split.length;
            if (length < 2) {
                throw new HAProxyProtocolException("invalid header: " + str + " (expected: 'PROXY' and proxied protocol values)");
            } else if ("PROXY".equals(split[0])) {
                try {
                    HAProxyProxiedProtocol valueOf = HAProxyProxiedProtocol.valueOf(split[1]);
                    if (valueOf != HAProxyProxiedProtocol.TCP4 && valueOf != HAProxyProxiedProtocol.TCP6 && valueOf != HAProxyProxiedProtocol.UNKNOWN) {
                        throw new HAProxyProtocolException("unsupported v1 proxied protocol: " + split[1]);
                    } else if (valueOf == HAProxyProxiedProtocol.UNKNOWN) {
                        return unknownMsg(HAProxyProtocolVersion.V1, HAProxyCommand.PROXY);
                    } else {
                        if (length == 6) {
                            try {
                                return new HAProxyMessage(HAProxyProtocolVersion.V1, HAProxyCommand.PROXY, valueOf, split[2], split[3], split[4], split[5]);
                            } catch (RuntimeException e10) {
                                throw new HAProxyProtocolException("invalid HAProxy message", e10);
                            }
                        } else {
                            throw new HAProxyProtocolException("invalid TCP4/6 header: " + str + " (expected: 6 parts)");
                        }
                    }
                } catch (IllegalArgumentException e11) {
                    throw new HAProxyProtocolException((Throwable) e11);
                }
            } else {
                throw new HAProxyProtocolException("unknown identifier: " + split[0]);
            }
        } else {
            throw new HAProxyProtocolException("header");
        }
    }

    private static String ipBytesToString(ByteBuf byteBuf, int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (i10 == 4) {
            while (i11 < 4) {
                sb2.append(byteBuf.readByte() & 255);
                sb2.append('.');
                i11++;
            }
        } else {
            while (i11 < 8) {
                sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
                sb2.append(':');
                i11++;
            }
        }
        sb2.setLength(sb2.length() - 1);
        return sb2.toString();
    }

    private static int portStringToInt(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            if (parseInt > 0 && parseInt <= 65535) {
                return parseInt;
            }
            throw new IllegalArgumentException("invalid port: " + str + " (expected: 1 ~ 65535)");
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("invalid port: " + str, e10);
        }
    }

    private static HAProxyTLV readNextTLV(ByteBuf byteBuf, int i10) {
        if (i10 > 128) {
            throw new HAProxyProtocolException("Maximum TLV nesting level reached: " + i10 + " (expected: < " + 128 + ')');
        } else if (byteBuf.readableBytes() < 4) {
            return null;
        } else {
            byte readByte = byteBuf.readByte();
            HAProxyTLV.Type typeForByteValue = HAProxyTLV.Type.typeForByteValue(readByte);
            int readUnsignedShort = byteBuf.readUnsignedShort();
            switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[typeForByteValue.ordinal()]) {
                case 1:
                    ByteBuf retainedSlice = byteBuf.retainedSlice(byteBuf.readerIndex(), readUnsignedShort);
                    ByteBuf readSlice = byteBuf.readSlice(readUnsignedShort);
                    byte readByte2 = readSlice.readByte();
                    int readInt = readSlice.readInt();
                    if (readSlice.readableBytes() < 4) {
                        return new HAProxySSLTLV(readInt, readByte2, Collections.emptyList(), retainedSlice);
                    }
                    ArrayList arrayList = new ArrayList(4);
                    do {
                        HAProxyTLV readNextTLV = readNextTLV(readSlice, i10 + 1);
                        if (readNextTLV != null) {
                            arrayList.add(readNextTLV);
                        }
                        return new HAProxySSLTLV(readInt, readByte2, arrayList, retainedSlice);
                    } while (readSlice.readableBytes() >= 4);
                    return new HAProxySSLTLV(readInt, readByte2, arrayList, retainedSlice);
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    return new HAProxyTLV(typeForByteValue, readByte, byteBuf.readRetainedSlice(readUnsignedShort));
                default:
                    return null;
            }
        }
    }

    private static List<HAProxyTLV> readTlvs(ByteBuf byteBuf) {
        HAProxyTLV readNextTLV = readNextTLV(byteBuf, 0);
        if (readNextTLV == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(4);
        do {
            arrayList.add(readNextTLV);
            if (readNextTLV instanceof HAProxySSLTLV) {
                arrayList.addAll(((HAProxySSLTLV) readNextTLV).encapsulatedTLVs());
            }
            readNextTLV = readNextTLV(byteBuf, 0);
        } while (readNextTLV != null);
        return arrayList;
    }

    private void tryRecord() {
        ResourceLeakTracker<HAProxyMessage> resourceLeakTracker = this.leak;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.record();
        }
    }

    private static HAProxyMessage unknownMsg(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand) {
        return new HAProxyMessage(hAProxyProtocolVersion, hAProxyCommand, HAProxyProxiedProtocol.UNKNOWN, (String) null, (String) null, 0, 0);
    }

    public HAProxyCommand command() {
        return this.command;
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        try {
            for (HAProxyTLV release : this.tlvs) {
                release.release();
            }
        } finally {
            ResourceLeakTracker<HAProxyMessage> resourceLeakTracker = this.leak;
            if (resourceLeakTracker != null) {
                resourceLeakTracker.close(this);
            }
        }
    }

    public String destinationAddress() {
        return this.destinationAddress;
    }

    public int destinationPort() {
        return this.destinationPort;
    }

    public HAProxyProtocolVersion protocolVersion() {
        return this.protocolVersion;
    }

    public HAProxyProxiedProtocol proxiedProtocol() {
        return this.proxiedProtocol;
    }

    public boolean release() {
        tryRecord();
        return super.release();
    }

    public boolean release(int i10) {
        tryRecord();
        return super.release(i10);
    }

    public HAProxyMessage retain() {
        tryRecord();
        return (HAProxyMessage) super.retain();
    }

    public HAProxyMessage retain(int i10) {
        tryRecord();
        return (HAProxyMessage) super.retain(i10);
    }

    public String sourceAddress() {
        return this.sourceAddress;
    }

    public int sourcePort() {
        return this.sourcePort;
    }

    /* access modifiers changed from: package-private */
    public int tlvNumBytes() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.tlvs.size(); i11++) {
            i10 += this.tlvs.get(i11).totalNumBytes();
        }
        return i10;
    }

    public List<HAProxyTLV> tlvs() {
        return this.tlvs;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append(StringUtil.simpleClassName((Object) this));
        sb2.append("(protocolVersion: ");
        sb2.append(this.protocolVersion);
        sb2.append(", command: ");
        sb2.append(this.command);
        sb2.append(", proxiedProtocol: ");
        sb2.append(this.proxiedProtocol);
        sb2.append(", sourceAddress: ");
        sb2.append(this.sourceAddress);
        sb2.append(", destinationAddress: ");
        sb2.append(this.destinationAddress);
        sb2.append(", sourcePort: ");
        sb2.append(this.sourcePort);
        sb2.append(", destinationPort: ");
        sb2.append(this.destinationPort);
        sb2.append(", tlvs: [");
        if (!this.tlvs.isEmpty()) {
            for (HAProxyTLV append : this.tlvs) {
                sb2.append(append);
                sb2.append(", ");
            }
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append("])");
        return sb2.toString();
    }

    public HAProxyMessage touch() {
        tryRecord();
        return (HAProxyMessage) super.touch();
    }

    public HAProxyMessage touch(Object obj) {
        ResourceLeakTracker<HAProxyMessage> resourceLeakTracker = this.leak;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.record(obj);
        }
        return this;
    }
}

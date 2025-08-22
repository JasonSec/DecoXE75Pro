package io.netty.resolver.dns;

import io.netty.resolver.dns.UnixResolverOptions;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public final class UnixResolverDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
    private static final String DOMAIN_ROW_LABEL = "domain";
    private static final String ETC_RESOLVER_DIR = "/etc/resolver";
    private static final String ETC_RESOLV_CONF_FILE = "/etc/resolv.conf";
    private static final String NAMESERVER_ROW_LABEL = "nameserver";
    private static final String OPTIONS_ROTATE_FLAG = "rotate";
    private static final String OPTIONS_ROW_LABEL = "options ";
    private static final String PORT_ROW_LABEL = "port";
    private static final String RES_OPTIONS = System.getenv("RES_OPTIONS");
    private static final String SEARCH_ROW_LABEL = "search";
    private static final String SORTLIST_ROW_LABEL = "sortlist";
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) UnixResolverDnsServerAddressStreamProvider.class);
    private final DnsServerAddresses defaultNameServerAddresses;
    private final Map<String, DnsServerAddresses> domainToNameServerStreamMap;

    public UnixResolverDnsServerAddressStreamProvider(File file, File... fileArr) throws IOException {
        boolean z10 = true;
        Map<String, DnsServerAddresses> parse = parse((File) ObjectUtil.checkNotNull(file, "etcResolvConf"));
        z10 = (fileArr == null || fileArr.length == 0) ? false : z10;
        Map<String, DnsServerAddresses> parse2 = z10 ? parse(fileArr) : parse;
        this.domainToNameServerStreamMap = parse2;
        DnsServerAddresses dnsServerAddresses = parse.get(file.getName());
        if (dnsServerAddresses == null) {
            Collection<DnsServerAddresses> values = parse.values();
            if (!values.isEmpty()) {
                this.defaultNameServerAddresses = values.iterator().next();
            } else {
                throw new IllegalArgumentException(file + " didn't provide any name servers");
            }
        } else {
            this.defaultNameServerAddresses = dnsServerAddresses;
        }
        if (z10) {
            parse2.putAll(parse);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UnixResolverDnsServerAddressStreamProvider(String str, String str2) throws IOException {
        this(str == null ? null : new File(str), str2 != null ? new File(str2).listFiles() : null);
    }

    private boolean mayOverrideNameServers() {
        return !this.domainToNameServerStreamMap.isEmpty() || this.defaultNameServerAddresses.stream().next() != null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:163:0x0283  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0287  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.Map<java.lang.String, io.netty.resolver.dns.DnsServerAddresses> parse(java.io.File... r20) throws java.io.IOException {
        /*
            r1 = r20
            java.lang.String r2 = "sortlist"
            java.util.HashMap r3 = new java.util.HashMap
            int r0 = r1.length
            r4 = 1
            int r0 = r0 << r4
            r3.<init>(r0)
            java.lang.String r0 = RES_OPTIONS
            java.lang.String r5 = "rotate"
            if (r0 == 0) goto L_0x0019
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r4 = 0
        L_0x001a:
            int r7 = r1.length
            r8 = 0
        L_0x001c:
            if (r8 >= r7) goto L_0x028b
            r9 = r1[r8]
            boolean r0 = r9.isFile()
            if (r0 != 0) goto L_0x002f
            r16 = r4
            r17 = r5
            r18 = r7
            r5 = 0
            goto L_0x0271
        L_0x002f:
            java.io.FileReader r10 = new java.io.FileReader
            r10.<init>(r9)
            r11 = 0
            java.io.BufferedReader r12 = new java.io.BufferedReader     // Catch:{ all -> 0x0280 }
            r12.<init>(r10)     // Catch:{ all -> 0x0280 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x027d }
            r11 = 2
            r0.<init>(r11)     // Catch:{ all -> 0x027d }
            java.lang.String r13 = r9.getName()     // Catch:{ all -> 0x027d }
            r14 = 53
            r11 = r4
            r15 = r14
            r14 = r13
            r13 = r0
        L_0x004a:
            java.lang.String r0 = r12.readLine()     // Catch:{ all -> 0x027d }
            if (r0 == 0) goto L_0x025e
            java.lang.String r6 = r0.trim()     // Catch:{ all -> 0x027d }
            boolean r0 = r6.isEmpty()     // Catch:{ IllegalArgumentException -> 0x0242 }
            if (r0 != 0) goto L_0x022c
            r1 = 0
            char r0 = r6.charAt(r1)     // Catch:{ IllegalArgumentException -> 0x0220 }
            r1 = 35
            if (r0 == r1) goto L_0x022c
            r1 = 59
            if (r0 != r1) goto L_0x0069
            goto L_0x022c
        L_0x0069:
            if (r11 != 0) goto L_0x008b
            java.lang.String r0 = "options "
            boolean r0 = r6.startsWith(r0)     // Catch:{ IllegalArgumentException -> 0x0082 }
            if (r0 == 0) goto L_0x008b
            boolean r0 = r6.contains(r5)     // Catch:{ IllegalArgumentException -> 0x0082 }
            r11 = r0
            r16 = r4
            r17 = r5
            r18 = r7
            r4 = 2
            r5 = 0
            goto L_0x0254
        L_0x0082:
            r0 = move-exception
            r16 = r4
            r17 = r5
            r18 = r7
            goto L_0x024b
        L_0x008b:
            java.lang.String r0 = "nameserver"
            boolean r0 = r6.startsWith(r0)     // Catch:{ IllegalArgumentException -> 0x0242 }
            if (r0 == 0) goto L_0x0179
            r0 = 10
            int r0 = io.netty.util.internal.StringUtil.indexOfNonWhiteSpace(r6, r0)     // Catch:{ IllegalArgumentException -> 0x016c }
            java.lang.String r1 = ". value: "
            r16 = r4
            java.lang.String r4 = "error parsing label nameserver in file "
            if (r0 < 0) goto L_0x0146
            r17 = r5
            int r5 = io.netty.util.internal.StringUtil.indexOfWhiteSpace(r6, r0)     // Catch:{ IllegalArgumentException -> 0x0144 }
            r18 = r7
            r7 = -1
            if (r5 != r7) goto L_0x00b6
            java.lang.String r0 = r6.substring(r0)     // Catch:{ IllegalArgumentException -> 0x00b3 }
            r19 = r15
            goto L_0x00ca
        L_0x00b3:
            r0 = move-exception
            goto L_0x024b
        L_0x00b6:
            r19 = r15
            int r15 = io.netty.util.internal.StringUtil.indexOfNonWhiteSpace(r6, r5)     // Catch:{ IllegalArgumentException -> 0x0141 }
            if (r15 == r7) goto L_0x0125
            char r7 = r6.charAt(r15)     // Catch:{ IllegalArgumentException -> 0x0141 }
            r15 = 35
            if (r7 != r15) goto L_0x0125
            java.lang.String r0 = r6.substring(r0, r5)     // Catch:{ IllegalArgumentException -> 0x0141 }
        L_0x00ca:
            boolean r1 = io.netty.util.NetUtil.isValidIpV4Address((java.lang.String) r0)     // Catch:{ IllegalArgumentException -> 0x0141 }
            if (r1 != 0) goto L_0x0110
            boolean r1 = io.netty.util.NetUtil.isValidIpV6Address((java.lang.String) r0)     // Catch:{ IllegalArgumentException -> 0x0141 }
            if (r1 != 0) goto L_0x0110
            r1 = 46
            int r1 = r0.lastIndexOf(r1)     // Catch:{ IllegalArgumentException -> 0x0141 }
            int r5 = r1 + 1
            int r7 = r0.length()     // Catch:{ IllegalArgumentException -> 0x0141 }
            if (r5 >= r7) goto L_0x00f2
            java.lang.String r4 = r0.substring(r5)     // Catch:{ IllegalArgumentException -> 0x0141 }
            int r15 = java.lang.Integer.parseInt(r4)     // Catch:{ IllegalArgumentException -> 0x0141 }
            r5 = 0
            java.lang.String r0 = r0.substring(r5, r1)     // Catch:{ IllegalArgumentException -> 0x0123 }
            goto L_0x0113
        L_0x00f2:
            r5 = 0
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0168 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0168 }
            r1.<init>()     // Catch:{ IllegalArgumentException -> 0x0168 }
            r1.append(r4)     // Catch:{ IllegalArgumentException -> 0x0168 }
            r1.append(r9)     // Catch:{ IllegalArgumentException -> 0x0168 }
            java.lang.String r4 = ". invalid IP value: "
            r1.append(r4)     // Catch:{ IllegalArgumentException -> 0x0168 }
            r1.append(r6)     // Catch:{ IllegalArgumentException -> 0x0168 }
            java.lang.String r1 = r1.toString()     // Catch:{ IllegalArgumentException -> 0x0168 }
            r0.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x0168 }
            throw r0     // Catch:{ IllegalArgumentException -> 0x0168 }
        L_0x0110:
            r5 = 0
            r15 = r19
        L_0x0113:
            java.net.InetSocketAddress r0 = io.netty.util.internal.SocketUtils.socketAddress(r0, r15)     // Catch:{ IllegalArgumentException -> 0x0123 }
            boolean r1 = r0.isUnresolved()     // Catch:{ IllegalArgumentException -> 0x0123 }
            if (r1 != 0) goto L_0x0120
            r13.add(r0)     // Catch:{ IllegalArgumentException -> 0x0123 }
        L_0x0120:
            r4 = 2
            goto L_0x0254
        L_0x0123:
            r0 = move-exception
            goto L_0x0176
        L_0x0125:
            r5 = 0
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0168 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.append(r4)     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.append(r9)     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.append(r6)     // Catch:{ IllegalArgumentException -> 0x0168 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x0168 }
            r0.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x0168 }
            throw r0     // Catch:{ IllegalArgumentException -> 0x0168 }
        L_0x0141:
            r0 = move-exception
            r5 = 0
            goto L_0x0169
        L_0x0144:
            r0 = move-exception
            goto L_0x0171
        L_0x0146:
            r17 = r5
            r18 = r7
            r19 = r15
            r5 = 0
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0168 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.append(r4)     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.append(r9)     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x0168 }
            r7.append(r6)     // Catch:{ IllegalArgumentException -> 0x0168 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x0168 }
            r0.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x0168 }
            throw r0     // Catch:{ IllegalArgumentException -> 0x0168 }
        L_0x0168:
            r0 = move-exception
        L_0x0169:
            r15 = r19
            goto L_0x0176
        L_0x016c:
            r0 = move-exception
            r16 = r4
            r17 = r5
        L_0x0171:
            r18 = r7
            r19 = r15
            r5 = 0
        L_0x0176:
            r4 = 2
            goto L_0x024d
        L_0x0179:
            r16 = r4
            r17 = r5
            r18 = r7
            r19 = r15
            r5 = 0
            java.lang.String r0 = "domain"
            boolean r0 = r6.startsWith(r0)     // Catch:{ IllegalArgumentException -> 0x021b }
            java.lang.String r1 = " value: "
            if (r0 == 0) goto L_0x01d1
            r0 = 6
            int r0 = io.netty.util.internal.StringUtil.indexOfNonWhiteSpace(r6, r0)     // Catch:{ IllegalArgumentException -> 0x021b }
            if (r0 < 0) goto L_0x01b3
            java.lang.String r1 = r6.substring(r0)     // Catch:{ IllegalArgumentException -> 0x021b }
            boolean r0 = r13.isEmpty()     // Catch:{ IllegalArgumentException -> 0x01af }
            if (r0 != 0) goto L_0x01a4
            putIfAbsent(r3, r1, r13, r11)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            goto L_0x01a4
        L_0x01a1:
            r0 = move-exception
            r14 = r1
            goto L_0x0169
        L_0x01a4:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ IllegalArgumentException -> 0x01af }
            r4 = 2
            r0.<init>(r4)     // Catch:{ IllegalArgumentException -> 0x01ad }
            r13 = r0
            r14 = r1
            goto L_0x0216
        L_0x01ad:
            r0 = move-exception
            goto L_0x01b1
        L_0x01af:
            r0 = move-exception
            r4 = 2
        L_0x01b1:
            r14 = r1
            goto L_0x021d
        L_0x01b3:
            r4 = 2
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0219 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0219 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x0219 }
            java.lang.String r15 = "error parsing label domain in file "
            r7.append(r15)     // Catch:{ IllegalArgumentException -> 0x0219 }
            r7.append(r9)     // Catch:{ IllegalArgumentException -> 0x0219 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x0219 }
            r7.append(r6)     // Catch:{ IllegalArgumentException -> 0x0219 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x0219 }
            r0.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x0219 }
            throw r0     // Catch:{ IllegalArgumentException -> 0x0219 }
        L_0x01d1:
            r4 = 2
            java.lang.String r0 = "port"
            boolean r0 = r6.startsWith(r0)     // Catch:{ IllegalArgumentException -> 0x0219 }
            if (r0 == 0) goto L_0x0209
            r0 = 4
            int r0 = io.netty.util.internal.StringUtil.indexOfNonWhiteSpace(r6, r0)     // Catch:{ IllegalArgumentException -> 0x0219 }
            if (r0 < 0) goto L_0x01ec
            java.lang.String r0 = r6.substring(r0)     // Catch:{ IllegalArgumentException -> 0x0219 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ IllegalArgumentException -> 0x0219 }
            r15 = r0
            goto L_0x0254
        L_0x01ec:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IllegalArgumentException -> 0x0219 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0219 }
            r7.<init>()     // Catch:{ IllegalArgumentException -> 0x0219 }
            java.lang.String r15 = "error parsing label port in file "
            r7.append(r15)     // Catch:{ IllegalArgumentException -> 0x0219 }
            r7.append(r9)     // Catch:{ IllegalArgumentException -> 0x0219 }
            r7.append(r1)     // Catch:{ IllegalArgumentException -> 0x0219 }
            r7.append(r6)     // Catch:{ IllegalArgumentException -> 0x0219 }
            java.lang.String r1 = r7.toString()     // Catch:{ IllegalArgumentException -> 0x0219 }
            r0.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x0219 }
            throw r0     // Catch:{ IllegalArgumentException -> 0x0219 }
        L_0x0209:
            boolean r0 = r6.startsWith(r2)     // Catch:{ IllegalArgumentException -> 0x0219 }
            if (r0 == 0) goto L_0x0216
            io.netty.util.internal.logging.InternalLogger r0 = logger     // Catch:{ IllegalArgumentException -> 0x0219 }
            java.lang.String r1 = "row type {} not supported. Ignoring line: {}"
            r0.info(r1, r2, r6)     // Catch:{ IllegalArgumentException -> 0x0219 }
        L_0x0216:
            r15 = r19
            goto L_0x0254
        L_0x0219:
            r0 = move-exception
            goto L_0x021d
        L_0x021b:
            r0 = move-exception
            r4 = 2
        L_0x021d:
            r15 = r19
            goto L_0x024d
        L_0x0220:
            r0 = move-exception
            r16 = r4
            r17 = r5
            r18 = r7
            r19 = r15
            r4 = 2
            r5 = r1
            goto L_0x024d
        L_0x022c:
            r16 = r4
            r17 = r5
            r18 = r7
            r19 = r15
            r4 = 2
            r5 = 0
            r1 = r20
            r4 = r16
            r5 = r17
            r7 = r18
            r15 = r19
            goto L_0x004a
        L_0x0242:
            r0 = move-exception
            r16 = r4
            r17 = r5
            r18 = r7
            r19 = r15
        L_0x024b:
            r4 = 2
            r5 = 0
        L_0x024d:
            io.netty.util.internal.logging.InternalLogger r1 = logger     // Catch:{ all -> 0x027d }
            java.lang.String r7 = "Could not parse entry. Ignoring line: {}"
            r1.warn(r7, r6, r0)     // Catch:{ all -> 0x027d }
        L_0x0254:
            r1 = r20
            r4 = r16
            r5 = r17
            r7 = r18
            goto L_0x004a
        L_0x025e:
            r16 = r4
            r17 = r5
            r18 = r7
            r5 = 0
            boolean r0 = r13.isEmpty()     // Catch:{ all -> 0x027d }
            if (r0 != 0) goto L_0x026e
            putIfAbsent(r3, r14, r13, r11)     // Catch:{ all -> 0x027d }
        L_0x026e:
            r12.close()
        L_0x0271:
            int r8 = r8 + 1
            r1 = r20
            r4 = r16
            r5 = r17
            r7 = r18
            goto L_0x001c
        L_0x027d:
            r0 = move-exception
            r11 = r12
            goto L_0x0281
        L_0x0280:
            r0 = move-exception
        L_0x0281:
            if (r11 != 0) goto L_0x0287
            r10.close()
            goto L_0x028a
        L_0x0287:
            r11.close()
        L_0x028a:
            throw r0
        L_0x028b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parse(java.io.File[]):java.util.Map");
    }

    static UnixResolverOptions parseEtcResolverOptions() throws IOException {
        return parseEtcResolverOptions(new File(ETC_RESOLV_CONF_FILE));
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static io.netty.resolver.dns.UnixResolverOptions parseEtcResolverOptions(java.io.File r4) throws java.io.IOException {
        /*
            io.netty.resolver.dns.UnixResolverOptions$Builder r0 = io.netty.resolver.dns.UnixResolverOptions.newBuilder()
            java.io.FileReader r1 = new java.io.FileReader
            r1.<init>(r4)
            r4 = 0
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x0037 }
            r2.<init>(r1)     // Catch:{ all -> 0x0037 }
        L_0x000f:
            java.lang.String r4 = r2.readLine()     // Catch:{ all -> 0x0035 }
            if (r4 == 0) goto L_0x0026
            java.lang.String r3 = "options "
            boolean r3 = r4.startsWith(r3)     // Catch:{ all -> 0x0035 }
            if (r3 == 0) goto L_0x000f
            r3 = 8
            java.lang.String r4 = r4.substring(r3)     // Catch:{ all -> 0x0035 }
            parseResOptions(r4, r0)     // Catch:{ all -> 0x0035 }
        L_0x0026:
            r2.close()
            java.lang.String r4 = RES_OPTIONS
            if (r4 == 0) goto L_0x0030
            parseResOptions(r4, r0)
        L_0x0030:
            io.netty.resolver.dns.UnixResolverOptions r4 = r0.build()
            return r4
        L_0x0035:
            r4 = move-exception
            goto L_0x003a
        L_0x0037:
            r0 = move-exception
            r2 = r4
            r4 = r0
        L_0x003a:
            if (r2 != 0) goto L_0x0040
            r1.close()
            goto L_0x0043
        L_0x0040:
            r2.close()
        L_0x0043:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parseEtcResolverOptions(java.io.File):io.netty.resolver.dns.UnixResolverOptions");
    }

    static List<String> parseEtcResolverSearchDomains() throws IOException {
        return parseEtcResolverSearchDomains(new File(ETC_RESOLV_CONF_FILE));
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0063  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static java.util.List<java.lang.String> parseEtcResolverSearchDomains(java.io.File r6) throws java.io.IOException {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.io.FileReader r1 = new java.io.FileReader
            r1.<init>(r6)
            r6 = 0
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x005a }
            r2.<init>(r1)     // Catch:{ all -> 0x005a }
        L_0x0010:
            java.lang.String r3 = r2.readLine()     // Catch:{ all -> 0x0058 }
            if (r3 == 0) goto L_0x0048
            r4 = 6
            if (r6 != 0) goto L_0x002c
            java.lang.String r5 = "domain"
            boolean r5 = r3.startsWith(r5)     // Catch:{ all -> 0x0058 }
            if (r5 == 0) goto L_0x002c
            int r4 = io.netty.util.internal.StringUtil.indexOfNonWhiteSpace(r3, r4)     // Catch:{ all -> 0x0058 }
            if (r4 < 0) goto L_0x0010
            java.lang.String r6 = r3.substring(r4)     // Catch:{ all -> 0x0058 }
            goto L_0x0010
        L_0x002c:
            java.lang.String r5 = "search"
            boolean r5 = r3.startsWith(r5)     // Catch:{ all -> 0x0058 }
            if (r5 == 0) goto L_0x0010
            int r4 = io.netty.util.internal.StringUtil.indexOfNonWhiteSpace(r3, r4)     // Catch:{ all -> 0x0058 }
            if (r4 < 0) goto L_0x0010
            java.util.regex.Pattern r5 = WHITESPACE_PATTERN     // Catch:{ all -> 0x0058 }
            java.lang.String r3 = r3.substring(r4)     // Catch:{ all -> 0x0058 }
            java.lang.String[] r3 = r5.split(r3)     // Catch:{ all -> 0x0058 }
            java.util.Collections.addAll(r0, r3)     // Catch:{ all -> 0x0058 }
            goto L_0x0010
        L_0x0048:
            r2.close()
            if (r6 == 0) goto L_0x0057
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0057
            java.util.List r0 = java.util.Collections.singletonList(r6)
        L_0x0057:
            return r0
        L_0x0058:
            r6 = move-exception
            goto L_0x005d
        L_0x005a:
            r0 = move-exception
            r2 = r6
            r6 = r0
        L_0x005d:
            if (r2 != 0) goto L_0x0063
            r1.close()
            goto L_0x0066
        L_0x0063:
            r2.close()
        L_0x0066:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parseEtcResolverSearchDomains(java.io.File):java.util.List");
    }

    private static int parseResIntOption(String str, String str2) {
        return Integer.parseInt(str.substring(str2.length()));
    }

    private static void parseResOptions(String str, UnixResolverOptions.Builder builder) {
        for (String str2 : WHITESPACE_PATTERN.split(str)) {
            try {
                if (str2.startsWith("ndots:")) {
                    builder.setNdots(parseResIntOption(str2, "ndots:"));
                } else if (str2.startsWith("attempts:")) {
                    builder.setAttempts(parseResIntOption(str2, "attempts:"));
                } else if (str2.startsWith("timeout:")) {
                    builder.setTimeout(parseResIntOption(str2, "timeout:"));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    static DnsServerAddressStreamProvider parseSilently() {
        try {
            UnixResolverDnsServerAddressStreamProvider unixResolverDnsServerAddressStreamProvider = new UnixResolverDnsServerAddressStreamProvider(ETC_RESOLV_CONF_FILE, ETC_RESOLVER_DIR);
            return unixResolverDnsServerAddressStreamProvider.mayOverrideNameServers() ? unixResolverDnsServerAddressStreamProvider : DefaultDnsServerAddressStreamProvider.INSTANCE;
        } catch (Exception e10) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("failed to parse {} and/or {}", ETC_RESOLV_CONF_FILE, ETC_RESOLVER_DIR, e10);
            }
            return DefaultDnsServerAddressStreamProvider.INSTANCE;
        }
    }

    private static void putIfAbsent(Map<String, DnsServerAddresses> map, String str, DnsServerAddresses dnsServerAddresses) {
        DnsServerAddresses put = map.put(str, dnsServerAddresses);
        if (put != null) {
            map.put(str, put);
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Domain name {} already maps to addresses {} so new addresses {} will be discarded", str, put, dnsServerAddresses);
            }
        }
    }

    private static void putIfAbsent(Map<String, DnsServerAddresses> map, String str, List<InetSocketAddress> list, boolean z10) {
        putIfAbsent(map, str, z10 ? DnsServerAddresses.rotational((Iterable<? extends InetSocketAddress>) list) : DnsServerAddresses.sequential((Iterable<? extends InetSocketAddress>) list));
    }

    public DnsServerAddressStream nameServerAddressStream(String str) {
        while (true) {
            int indexOf = str.indexOf(46, 1);
            if (indexOf >= 0 && indexOf != str.length() - 1) {
                DnsServerAddresses dnsServerAddresses = this.domainToNameServerStreamMap.get(str);
                if (dnsServerAddresses != null) {
                    return dnsServerAddresses.stream();
                }
                str = str.substring(indexOf + 1);
            }
        }
        return this.defaultNameServerAddresses.stream();
    }
}

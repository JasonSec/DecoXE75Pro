package io.netty.resolver.dns;

import com.alibaba.android.arouter.utils.b;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFactory;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerAdapter;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoop;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.dns.DatagramDnsQueryEncoder;
import io.netty.handler.codec.dns.DatagramDnsResponse;
import io.netty.handler.codec.dns.DatagramDnsResponseDecoder;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.resolver.DefaultHostsFileEntriesResolver;
import io.netty.resolver.HostsFileEntriesResolver;
import io.netty.resolver.InetNameResolver;
import io.netty.resolver.ResolvedAddressTypes;
import io.netty.util.AttributeKey;
import io.netty.util.NetUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.a;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import java.net.IDN;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.xbill.DNS.TTL;

public class DnsNameResolver extends InetNameResolver {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    /* access modifiers changed from: private */
    public static final DatagramDnsResponseDecoder DATAGRAM_DECODER = new DatagramDnsResponseDecoder() {
        /* access modifiers changed from: protected */
        public DnsResponse decodeResponse(ChannelHandlerContext channelHandlerContext, DatagramPacket datagramPacket) throws Exception {
            DnsResponse decodeResponse = super.decodeResponse(channelHandlerContext, datagramPacket);
            if (((ByteBuf) datagramPacket.content()).isReadable()) {
                decodeResponse.setTruncated(true);
                if (DnsNameResolver.logger.isDebugEnabled()) {
                    DnsNameResolver.logger.debug("{} RECEIVED: UDP [{}: {}] truncated packet received, consider adjusting maxPayloadSize for the {}.", channelHandlerContext.channel(), Integer.valueOf(decodeResponse.id()), datagramPacket.sender(), StringUtil.simpleClassName((Class<?>) DnsNameResolver.class));
                }
            }
            return decodeResponse;
        }
    };
    /* access modifiers changed from: private */
    public static final DatagramDnsQueryEncoder DATAGRAM_ENCODER = new DatagramDnsQueryEncoder();
    private static final UnixResolverOptions DEFAULT_OPTIONS;
    static final ResolvedAddressTypes DEFAULT_RESOLVE_ADDRESS_TYPES;
    static final String[] DEFAULT_SEARCH_DOMAINS;
    public static final AttributeKey<Boolean> DNS_PIPELINE_ATTRIBUTE = AttributeKey.newInstance("io.netty.resolver.dns.pipeline");
    private static final DnsRecord[] EMPTY_ADDITIONALS = new DnsRecord[0];
    private static final InternetProtocolFamily[] IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
    private static final DnsRecordType[] IPV4_ONLY_RESOLVED_RECORD_TYPES;
    private static final InternetProtocolFamily[] IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
    private static final DnsRecordType[] IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
    private static final InternetProtocolFamily[] IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
    private static final DnsRecordType[] IPV6_ONLY_RESOLVED_RECORD_TYPES;
    private static final InternetProtocolFamily[] IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
    private static final DnsRecordType[] IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
    private static final String LOCALHOST = "localhost";
    private static final InetAddress LOCALHOST_ADDRESS;
    private static final ChannelHandler NOOP_HANDLER = new ChannelHandlerAdapter() {
        public boolean isSharable() {
            return true;
        }
    };
    private static final String WINDOWS_HOST_NAME;
    /* access modifiers changed from: private */
    public static final InternalLogger logger;
    private final AuthoritativeDnsServerCache authoritativeDnsServerCache;

    /* renamed from: ch  reason: collision with root package name */
    private final Channel f87915ch;
    /* access modifiers changed from: private */
    public final Promise<Channel> channelReadyPromise;
    private final DnsCnameCache cnameCache;
    private final boolean completeOncePreferredResolved;
    private final boolean decodeIdn;
    private final DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory;
    private final DnsServerAddressStreamProvider dnsServerAddressStreamProvider;
    private final HostsFileEntriesResolver hostsFileEntriesResolver;
    /* access modifiers changed from: private */
    public final Map<String, Future<List<InetAddress>>> inflightLookups;
    private final int maxNumConsolidation;
    private final int maxPayloadSize;
    private final int maxQueriesPerResolve;
    private final Comparator<InetSocketAddress> nameServerComparator;
    private final int ndots;
    private final boolean optResourceEnabled;
    private final InternetProtocolFamily preferredAddressType;
    /* access modifiers changed from: private */
    public final DnsQueryContextManager queryContextManager;
    private final DnsServerAddressStream queryDnsServerAddressStream;
    private final long queryTimeoutMillis;
    private final boolean recursionDesired;
    private final DnsCache resolveCache;
    private final DnsRecordType[] resolveRecordTypes;
    private final ResolvedAddressTypes resolvedAddressTypes;
    private final InternetProtocolFamily[] resolvedInternetProtocolFamilies;
    private final boolean retryWithTcpOnTimeout;
    private final String[] searchDomains;
    private final Bootstrap socketBootstrap;
    private final boolean supportsAAAARecords;
    private final boolean supportsARecords;

    /* renamed from: io.netty.resolver.dns.DnsNameResolver$10  reason: invalid class name */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$resolver$ResolvedAddressTypes;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                io.netty.resolver.ResolvedAddressTypes[] r0 = io.netty.resolver.ResolvedAddressTypes.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$resolver$ResolvedAddressTypes = r0
                io.netty.resolver.ResolvedAddressTypes r1 = io.netty.resolver.ResolvedAddressTypes.IPV4_ONLY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$resolver$ResolvedAddressTypes     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.resolver.ResolvedAddressTypes r1 = io.netty.resolver.ResolvedAddressTypes.IPV4_PREFERRED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$resolver$ResolvedAddressTypes     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.resolver.ResolvedAddressTypes r1 = io.netty.resolver.ResolvedAddressTypes.IPV6_ONLY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$io$netty$resolver$ResolvedAddressTypes     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.resolver.ResolvedAddressTypes r1 = io.netty.resolver.ResolvedAddressTypes.IPV6_PREFERRED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsNameResolver.AnonymousClass10.<clinit>():void");
        }
    }

    private final class DnsResponseHandler extends ChannelInboundHandlerAdapter {
        private final Promise<Channel> channelActivePromise;

        DnsResponseHandler(Promise<Channel> promise) {
            this.channelActivePromise = promise;
        }

        public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
            super.channelActive(channelHandlerContext);
            this.channelActivePromise.trySuccess(channelHandlerContext.channel());
        }

        public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
            Channel channel = channelHandlerContext.channel();
            DatagramDnsResponse datagramDnsResponse = (DatagramDnsResponse) obj;
            int id2 = datagramDnsResponse.id();
            DnsNameResolver.logger.debug("{} RECEIVED: UDP [{}: {}], {}", channel, Integer.valueOf(id2), datagramDnsResponse.sender(), datagramDnsResponse);
            DnsQueryContext dnsQueryContext = DnsNameResolver.this.queryContextManager.get(datagramDnsResponse.sender(), id2);
            if (dnsQueryContext == null) {
                DnsNameResolver.logger.debug("{} Received a DNS response with an unknown ID: UDP [{}: {}]", channel, Integer.valueOf(id2), datagramDnsResponse.sender());
                datagramDnsResponse.release();
            } else if (dnsQueryContext.isDone()) {
                DnsNameResolver.logger.debug("{} Received a DNS response for a query that was timed out or cancelled: UDP [{}: {}]", channel, Integer.valueOf(id2), datagramDnsResponse.sender());
                datagramDnsResponse.release();
            } else {
                dnsQueryContext.finishSuccess(datagramDnsResponse, datagramDnsResponse.isTruncated());
            }
        }

        public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) {
            if (th2 instanceof CorruptedFrameException) {
                DnsNameResolver.logger.debug("{} Unable to decode DNS response: UDP", channelHandlerContext.channel(), th2);
            } else {
                DnsNameResolver.logger.warn("{} Unexpected exception: UDP", channelHandlerContext.channel(), th2);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0098 A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00af A[Catch:{ Exception -> 0x00c1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b4 A[Catch:{ Exception -> 0x00c1 }] */
    static {
        /*
            java.lang.String r0 = "io.netty.resolver.dns.pipeline"
            io.netty.util.AttributeKey r0 = io.netty.util.AttributeKey.newInstance(r0)
            DNS_PIPELINE_ATTRIBUTE = r0
            java.lang.Class<io.netty.resolver.dns.DnsNameResolver> r0 = io.netty.resolver.dns.DnsNameResolver.class
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.util.internal.logging.InternalLoggerFactory.getInstance((java.lang.Class<?>) r0)
            logger = r0
            r1 = 0
            io.netty.handler.codec.dns.DnsRecord[] r2 = new io.netty.handler.codec.dns.DnsRecord[r1]
            EMPTY_ADDITIONALS = r2
            r2 = 1
            io.netty.handler.codec.dns.DnsRecordType[] r3 = new io.netty.handler.codec.dns.DnsRecordType[r2]
            io.netty.handler.codec.dns.DnsRecordType r4 = io.netty.handler.codec.dns.DnsRecordType.A
            r3[r1] = r4
            IPV4_ONLY_RESOLVED_RECORD_TYPES = r3
            io.netty.channel.socket.InternetProtocolFamily[] r3 = new io.netty.channel.socket.InternetProtocolFamily[r2]
            io.netty.channel.socket.InternetProtocolFamily r5 = io.netty.channel.socket.InternetProtocolFamily.IPv4
            r3[r1] = r5
            IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES = r3
            r3 = 2
            io.netty.handler.codec.dns.DnsRecordType[] r6 = new io.netty.handler.codec.dns.DnsRecordType[r3]
            r6[r1] = r4
            io.netty.handler.codec.dns.DnsRecordType r7 = io.netty.handler.codec.dns.DnsRecordType.AAAA
            r6[r2] = r7
            IPV4_PREFERRED_RESOLVED_RECORD_TYPES = r6
            io.netty.channel.socket.InternetProtocolFamily[] r6 = new io.netty.channel.socket.InternetProtocolFamily[r3]
            r6[r1] = r5
            io.netty.channel.socket.InternetProtocolFamily r8 = io.netty.channel.socket.InternetProtocolFamily.IPv6
            r6[r2] = r8
            IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES = r6
            io.netty.handler.codec.dns.DnsRecordType[] r6 = new io.netty.handler.codec.dns.DnsRecordType[r2]
            r6[r1] = r7
            IPV6_ONLY_RESOLVED_RECORD_TYPES = r6
            io.netty.channel.socket.InternetProtocolFamily[] r6 = new io.netty.channel.socket.InternetProtocolFamily[r2]
            r6[r1] = r8
            IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES = r6
            io.netty.handler.codec.dns.DnsRecordType[] r6 = new io.netty.handler.codec.dns.DnsRecordType[r3]
            r6[r1] = r7
            r6[r2] = r4
            IPV6_PREFERRED_RESOLVED_RECORD_TYPES = r6
            io.netty.channel.socket.InternetProtocolFamily[] r3 = new io.netty.channel.socket.InternetProtocolFamily[r3]
            r3[r1] = r8
            r3[r2] = r5
            IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES = r3
            io.netty.resolver.dns.DnsNameResolver$1 r1 = new io.netty.resolver.dns.DnsNameResolver$1
            r1.<init>()
            NOOP_HANDLER = r1
            boolean r1 = io.netty.util.NetUtil.isIpV4StackPreferred()
            if (r1 != 0) goto L_0x007b
            boolean r1 = anyInterfaceSupportsIpV6()
            if (r1 != 0) goto L_0x006b
            goto L_0x007b
        L_0x006b:
            boolean r1 = io.netty.util.NetUtil.isIpV6AddressesPreferred()
            if (r1 == 0) goto L_0x0078
            io.netty.resolver.ResolvedAddressTypes r1 = io.netty.resolver.ResolvedAddressTypes.IPV6_PREFERRED
            DEFAULT_RESOLVE_ADDRESS_TYPES = r1
            java.net.Inet6Address r1 = io.netty.util.NetUtil.LOCALHOST6
            goto L_0x0081
        L_0x0078:
            io.netty.resolver.ResolvedAddressTypes r1 = io.netty.resolver.ResolvedAddressTypes.IPV4_PREFERRED
            goto L_0x007d
        L_0x007b:
            io.netty.resolver.ResolvedAddressTypes r1 = io.netty.resolver.ResolvedAddressTypes.IPV4_ONLY
        L_0x007d:
            DEFAULT_RESOLVE_ADDRESS_TYPES = r1
            java.net.Inet4Address r1 = io.netty.util.NetUtil.LOCALHOST4
        L_0x0081:
            LOCALHOST_ADDRESS = r1
            java.lang.String r1 = "Default ResolvedAddressTypes: {}"
            io.netty.resolver.ResolvedAddressTypes r2 = DEFAULT_RESOLVE_ADDRESS_TYPES
            r0.debug((java.lang.String) r1, (java.lang.Object) r2)
            java.lang.String r1 = "Localhost address: {}"
            java.net.InetAddress r2 = LOCALHOST_ADDRESS
            r0.debug((java.lang.String) r1, (java.lang.Object) r2)
            r0 = 0
            boolean r1 = io.netty.util.internal.PlatformDependent.isWindows()     // Catch:{ Exception -> 0x00a0 }
            if (r1 == 0) goto L_0x00a0
            java.net.InetAddress r1 = java.net.InetAddress.getLocalHost()     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r0 = r1.getHostName()     // Catch:{ Exception -> 0x00a0 }
        L_0x00a0:
            WINDOWS_HOST_NAME = r0
            io.netty.util.internal.logging.InternalLogger r1 = logger
            java.lang.String r2 = "Windows hostname: {}"
            r1.debug((java.lang.String) r2, (java.lang.Object) r0)
            boolean r0 = io.netty.util.internal.PlatformDependent.isWindows()     // Catch:{ Exception -> 0x00c1 }
            if (r0 == 0) goto L_0x00b4
            java.util.List r0 = getSearchDomainsHack()     // Catch:{ Exception -> 0x00c1 }
            goto L_0x00b8
        L_0x00b4:
            java.util.List r0 = io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parseEtcResolverSearchDomains()     // Catch:{ Exception -> 0x00c1 }
        L_0x00b8:
            java.lang.String[] r1 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS     // Catch:{ Exception -> 0x00c1 }
            java.lang.Object[] r0 = r0.toArray(r1)     // Catch:{ Exception -> 0x00c1 }
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch:{ Exception -> 0x00c1 }
            goto L_0x00c3
        L_0x00c1:
            java.lang.String[] r0 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS
        L_0x00c3:
            DEFAULT_SEARCH_DOMAINS = r0
            io.netty.util.internal.logging.InternalLogger r1 = logger
            java.lang.String r2 = "Default search domains: {}"
            java.lang.String r0 = java.util.Arrays.toString(r0)
            r1.debug((java.lang.String) r2, (java.lang.Object) r0)
            io.netty.resolver.dns.UnixResolverOptions r0 = io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider.parseEtcResolverOptions()     // Catch:{ Exception -> 0x00d5 }
            goto L_0x00dd
        L_0x00d5:
            io.netty.resolver.dns.UnixResolverOptions$Builder r0 = io.netty.resolver.dns.UnixResolverOptions.newBuilder()
            io.netty.resolver.dns.UnixResolverOptions r0 = r0.build()
        L_0x00dd:
            DEFAULT_OPTIONS = r0
            io.netty.util.internal.logging.InternalLogger r1 = logger
            java.lang.String r2 = "Default {}"
            r1.debug((java.lang.String) r2, (java.lang.Object) r0)
            io.netty.resolver.dns.DnsNameResolver$2 r0 = new io.netty.resolver.dns.DnsNameResolver$2
            r0.<init>()
            DATAGRAM_DECODER = r0
            io.netty.handler.codec.dns.DatagramDnsQueryEncoder r0 = new io.netty.handler.codec.dns.DatagramDnsQueryEncoder
            r0.<init>()
            DATAGRAM_ENCODER = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsNameResolver.<clinit>():void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DnsNameResolver(EventLoop eventLoop, ChannelFactory<? extends DatagramChannel> channelFactory, ChannelFactory<? extends SocketChannel> channelFactory2, boolean z10, DnsCache dnsCache, DnsCnameCache dnsCnameCache, AuthoritativeDnsServerCache authoritativeDnsServerCache2, SocketAddress socketAddress, DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory2, long j10, ResolvedAddressTypes resolvedAddressTypes2, boolean z11, int i10, boolean z12, int i11, boolean z13, HostsFileEntriesResolver hostsFileEntriesResolver2, DnsServerAddressStreamProvider dnsServerAddressStreamProvider2, DnsServerAddressStream dnsServerAddressStream, String[] strArr, int i12, boolean z14, boolean z15, int i13) {
        super(eventLoop);
        ChannelFactory<? extends SocketChannel> channelFactory3 = channelFactory2;
        final DnsCache dnsCache2 = dnsCache;
        final DnsCnameCache dnsCnameCache2 = dnsCnameCache;
        final AuthoritativeDnsServerCache authoritativeDnsServerCache3 = authoritativeDnsServerCache2;
        DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory3 = dnsQueryLifecycleObserverFactory2;
        long j11 = j10;
        ResolvedAddressTypes resolvedAddressTypes3 = resolvedAddressTypes2;
        int i14 = i11;
        int i15 = i13;
        this.queryContextManager = new DnsQueryContextManager();
        int i16 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
        this.queryTimeoutMillis = i16 >= 0 ? j11 : TimeUnit.SECONDS.toMillis((long) DEFAULT_OPTIONS.timeout());
        ResolvedAddressTypes resolvedAddressTypes4 = resolvedAddressTypes3 != null ? resolvedAddressTypes3 : DEFAULT_RESOLVE_ADDRESS_TYPES;
        this.resolvedAddressTypes = resolvedAddressTypes4;
        this.recursionDesired = z11;
        this.maxQueriesPerResolve = i10 > 0 ? i10 : DEFAULT_OPTIONS.attempts();
        this.maxPayloadSize = ObjectUtil.checkPositive(i14, "maxPayloadSize");
        this.optResourceEnabled = z13;
        this.hostsFileEntriesResolver = (HostsFileEntriesResolver) ObjectUtil.checkNotNull(hostsFileEntriesResolver2, "hostsFileEntriesResolver");
        this.dnsServerAddressStreamProvider = (DnsServerAddressStreamProvider) ObjectUtil.checkNotNull(dnsServerAddressStreamProvider2, "dnsServerAddressStreamProvider");
        this.queryDnsServerAddressStream = (DnsServerAddressStream) ObjectUtil.checkNotNull(dnsServerAddressStream, "queryDnsServerAddressStream");
        this.resolveCache = (DnsCache) ObjectUtil.checkNotNull(dnsCache2, "resolveCache");
        this.cnameCache = (DnsCnameCache) ObjectUtil.checkNotNull(dnsCnameCache2, "cnameCache");
        this.dnsQueryLifecycleObserverFactory = z12 ? dnsQueryLifecycleObserverFactory3 instanceof NoopDnsQueryLifecycleObserverFactory ? new LoggingDnsQueryLifeCycleObserverFactory() : new BiDnsQueryLifecycleObserverFactory(new LoggingDnsQueryLifeCycleObserverFactory(), dnsQueryLifecycleObserverFactory3) : (DnsQueryLifecycleObserverFactory) ObjectUtil.checkNotNull(dnsQueryLifecycleObserverFactory3, "dnsQueryLifecycleObserverFactory");
        this.searchDomains = strArr != null ? (String[]) strArr.clone() : DEFAULT_SEARCH_DOMAINS;
        this.ndots = i12 >= 0 ? i12 : DEFAULT_OPTIONS.ndots();
        this.decodeIdn = z14;
        this.completeOncePreferredResolved = z15;
        this.retryWithTcpOnTimeout = z10;
        if (channelFactory3 == null) {
            this.socketBootstrap = null;
        } else {
            Bootstrap bootstrap = new Bootstrap();
            this.socketBootstrap = bootstrap;
            ChannelOption<Boolean> channelOption = ChannelOption.SO_REUSEADDR;
            Boolean bool = Boolean.TRUE;
            ((Bootstrap) ((Bootstrap) ((Bootstrap) ((Bootstrap) bootstrap.option(channelOption, bool)).group(executor())).channelFactory(channelFactory3)).attr(DNS_PIPELINE_ATTRIBUTE, bool)).handler(NOOP_HANDLER);
            if (i16 > 0 && j11 <= TTL.MAX_VALUE) {
                bootstrap.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, Integer.valueOf((int) j11));
            }
        }
        int i17 = AnonymousClass10.$SwitchMap$io$netty$resolver$ResolvedAddressTypes[resolvedAddressTypes4.ordinal()];
        if (i17 == 1) {
            this.supportsAAAARecords = false;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV4_ONLY_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
        } else if (i17 == 2) {
            this.supportsAAAARecords = true;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
        } else if (i17 == 3) {
            this.supportsAAAARecords = true;
            this.supportsARecords = false;
            this.resolveRecordTypes = IPV6_ONLY_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
        } else if (i17 == 4) {
            this.supportsAAAARecords = true;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
        } else {
            throw new IllegalArgumentException("Unknown ResolvedAddressTypes " + resolvedAddressTypes3);
        }
        InternetProtocolFamily preferredAddressType2 = preferredAddressType(resolvedAddressTypes4);
        this.preferredAddressType = preferredAddressType2;
        this.authoritativeDnsServerCache = (AuthoritativeDnsServerCache) ObjectUtil.checkNotNull(authoritativeDnsServerCache3, "authoritativeDnsServerCache");
        this.nameServerComparator = new NameServerComparator(preferredAddressType2.addressType());
        this.maxNumConsolidation = i15;
        this.inflightLookups = i15 > 0 ? new HashMap() : null;
        Bootstrap bootstrap2 = (Bootstrap) ((Bootstrap) ((Bootstrap) new Bootstrap().group(executor())).channelFactory(channelFactory)).attr(DNS_PIPELINE_ATTRIBUTE, Boolean.TRUE);
        Promise<Channel> newPromise = executor().newPromise();
        this.channelReadyPromise = newPromise;
        final DnsResponseHandler dnsResponseHandler = new DnsResponseHandler(newPromise);
        bootstrap2.handler(new ChannelInitializer<DatagramChannel>() {
            /* access modifiers changed from: protected */
            public void initChannel(DatagramChannel datagramChannel) {
                datagramChannel.pipeline().addLast(DnsNameResolver.DATAGRAM_ENCODER, DnsNameResolver.DATAGRAM_DECODER, dnsResponseHandler);
            }
        });
        ChannelFuture bind = bootstrap2.bind(socketAddress == null ? new InetSocketAddress(0) : socketAddress);
        if (bind.isDone()) {
            Throwable cause = bind.cause();
            if (cause != null) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                } else if (cause instanceof Error) {
                    throw ((Error) cause);
                } else {
                    throw new IllegalStateException("Unable to create / register Channel", cause);
                }
            }
        } else {
            bind.addListener(new ChannelFutureListener() {
                public void operationComplete(ChannelFuture channelFuture) {
                    Throwable cause = channelFuture.cause();
                    if (cause != null) {
                        DnsNameResolver.this.channelReadyPromise.tryFailure(cause);
                    }
                }
            });
        }
        Channel channel = bind.channel();
        this.f87915ch = channel;
        channel.config().setRecvByteBufAllocator(new FixedRecvByteBufAllocator(i14));
        channel.closeFuture().addListener(new ChannelFutureListener() {
            public void operationComplete(ChannelFuture channelFuture) {
                dnsCache2.clear();
                dnsCnameCache2.clear();
                authoritativeDnsServerCache3.clear();
            }
        });
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DnsNameResolver(io.netty.channel.EventLoop r27, io.netty.channel.ChannelFactory<? extends io.netty.channel.socket.DatagramChannel> r28, io.netty.resolver.dns.DnsCache r29, io.netty.resolver.dns.AuthoritativeDnsServerCache r30, io.netty.resolver.dns.DnsQueryLifecycleObserverFactory r31, long r32, io.netty.resolver.ResolvedAddressTypes r34, boolean r35, int r36, boolean r37, int r38, boolean r39, io.netty.resolver.HostsFileEntriesResolver r40, io.netty.resolver.dns.DnsServerAddressStreamProvider r41, java.lang.String[] r42, int r43, boolean r44) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            r5 = r29
            r7 = r30
            r9 = r31
            r10 = r32
            r12 = r34
            r13 = r35
            r14 = r36
            r15 = r37
            r16 = r38
            r17 = r39
            r18 = r40
            r19 = r41
            r21 = r42
            r22 = r43
            r23 = r44
            r3 = 0
            r4 = 0
            io.netty.resolver.dns.NoopDnsCnameCache r6 = io.netty.resolver.dns.NoopDnsCnameCache.INSTANCE
            r8 = 0
            io.netty.resolver.dns.ThreadLocalNameServerAddressStream r3 = new io.netty.resolver.dns.ThreadLocalNameServerAddressStream
            r20 = r3
            r4 = r41
            r3.<init>(r4)
            r24 = 0
            r25 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsNameResolver.<init>(io.netty.channel.EventLoop, io.netty.channel.ChannelFactory, io.netty.resolver.dns.DnsCache, io.netty.resolver.dns.AuthoritativeDnsServerCache, io.netty.resolver.dns.DnsQueryLifecycleObserverFactory, long, io.netty.resolver.ResolvedAddressTypes, boolean, int, boolean, int, boolean, io.netty.resolver.HostsFileEntriesResolver, io.netty.resolver.dns.DnsServerAddressStreamProvider, java.lang.String[], int, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DnsNameResolver(io.netty.channel.EventLoop r22, io.netty.channel.ChannelFactory<? extends io.netty.channel.socket.DatagramChannel> r23, io.netty.resolver.dns.DnsCache r24, io.netty.resolver.dns.DnsCache r25, io.netty.resolver.dns.DnsQueryLifecycleObserverFactory r26, long r27, io.netty.resolver.ResolvedAddressTypes r29, boolean r30, int r31, boolean r32, int r33, boolean r34, io.netty.resolver.HostsFileEntriesResolver r35, io.netty.resolver.dns.DnsServerAddressStreamProvider r36, java.lang.String[] r37, int r38, boolean r39) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            r5 = r26
            r6 = r27
            r8 = r29
            r9 = r30
            r10 = r31
            r11 = r32
            r12 = r33
            r13 = r34
            r14 = r35
            r15 = r36
            r16 = r37
            r17 = r38
            r18 = r39
            io.netty.resolver.dns.AuthoritativeDnsServerCacheAdapter r4 = new io.netty.resolver.dns.AuthoritativeDnsServerCacheAdapter
            r22 = r4
            r19 = r0
            r0 = r25
            r20 = r1
            r1 = r22
            r22 = r20
            r1.<init>(r0)
            r1 = r22
            r0 = r19
            r0.<init>((io.netty.channel.EventLoop) r1, (io.netty.channel.ChannelFactory<? extends io.netty.channel.socket.DatagramChannel>) r2, (io.netty.resolver.dns.DnsCache) r3, (io.netty.resolver.dns.AuthoritativeDnsServerCache) r4, (io.netty.resolver.dns.DnsQueryLifecycleObserverFactory) r5, (long) r6, (io.netty.resolver.ResolvedAddressTypes) r8, (boolean) r9, (int) r10, (boolean) r11, (int) r12, (boolean) r13, (io.netty.resolver.HostsFileEntriesResolver) r14, (io.netty.resolver.dns.DnsServerAddressStreamProvider) r15, (java.lang.String[]) r16, (int) r17, (boolean) r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsNameResolver.<init>(io.netty.channel.EventLoop, io.netty.channel.ChannelFactory, io.netty.resolver.dns.DnsCache, io.netty.resolver.dns.DnsCache, io.netty.resolver.dns.DnsQueryLifecycleObserverFactory, long, io.netty.resolver.ResolvedAddressTypes, boolean, int, boolean, int, boolean, io.netty.resolver.HostsFileEntriesResolver, io.netty.resolver.dns.DnsServerAddressStreamProvider, java.lang.String[], int, boolean):void");
    }

    private static boolean anyInterfaceSupportsIpV6() {
        for (NetworkInterface inetAddresses : NetUtil.NETWORK_INTERFACES) {
            Enumeration<InetAddress> inetAddresses2 = inetAddresses.getInetAddresses();
            while (true) {
                if (inetAddresses2.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses2.nextElement();
                    if ((nextElement instanceof Inet6Address) && !nextElement.isAnyLocalAddress() && !nextElement.isLoopbackAddress() && !nextElement.isLinkLocalAddress()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> cast(Promise<?> promise) {
        return promise;
    }

    static boolean doResolveAllCached(String str, DnsRecord[] dnsRecordArr, Promise<List<InetAddress>> promise, DnsCache dnsCache, InternetProtocolFamily[] internetProtocolFamilyArr) {
        List<? extends DnsCacheEntry> list = dnsCache.get(str, dnsRecordArr);
        if (list == null || list.isEmpty()) {
            return false;
        }
        Throwable cause = ((DnsCacheEntry) list.get(0)).cause();
        if (cause == null) {
            int size = list.size();
            ArrayList arrayList = null;
            for (InternetProtocolFamily internetProtocolFamily : internetProtocolFamilyArr) {
                for (int i10 = 0; i10 < size; i10++) {
                    DnsCacheEntry dnsCacheEntry = (DnsCacheEntry) list.get(i10);
                    if (internetProtocolFamily.addressType().isInstance(dnsCacheEntry.address())) {
                        if (arrayList == null) {
                            arrayList = new ArrayList(size);
                        }
                        arrayList.add(dnsCacheEntry.address());
                    }
                }
            }
            if (arrayList == null) {
                return false;
            }
            trySuccess(promise, arrayList);
            return true;
        }
        tryFailure(promise, cause);
        return true;
    }

    private void doResolveAllUncached(String str, DnsRecord[] dnsRecordArr, Promise<?> promise, Promise<List<InetAddress>> promise2, DnsCache dnsCache, boolean z10) {
        EventLoop executor = executor();
        if (executor.inEventLoop()) {
            doResolveAllUncached0(str, dnsRecordArr, promise, promise2, dnsCache, z10);
            return;
        }
        final String str2 = str;
        final DnsRecord[] dnsRecordArr2 = dnsRecordArr;
        final Promise<?> promise3 = promise;
        final Promise<List<InetAddress>> promise4 = promise2;
        final DnsCache dnsCache2 = dnsCache;
        final boolean z11 = z10;
        executor.execute(new Runnable() {
            public void run() {
                DnsNameResolver.this.doResolveAllUncached0(str2, dnsRecordArr2, promise3, promise4, dnsCache2, z11);
            }
        });
    }

    /* access modifiers changed from: private */
    public void doResolveAllUncached0(final String str, DnsRecord[] dnsRecordArr, Promise<?> promise, Promise<List<InetAddress>> promise2, DnsCache dnsCache, boolean z10) {
        String str2 = str;
        DnsRecord[] dnsRecordArr2 = dnsRecordArr;
        Promise<List<InetAddress>> promise3 = promise2;
        Map<String, Future<List<InetAddress>>> map = this.inflightLookups;
        if (map != null && (dnsRecordArr2 == null || dnsRecordArr2.length == 0)) {
            Future future = map.get(str);
            if (future != null) {
                final Promise<List<InetAddress>> promise4 = promise2;
                final String str3 = str;
                final DnsRecord[] dnsRecordArr3 = dnsRecordArr;
                final Promise<?> promise5 = promise;
                final DnsCache dnsCache2 = dnsCache;
                final boolean z11 = z10;
                future.addListener(new GenericFutureListener<Future<? super List<InetAddress>>>() {
                    public void operationComplete(Future<? super List<InetAddress>> future) {
                        if (future.isSuccess()) {
                            promise4.setSuccess((List) future.getNow());
                            return;
                        }
                        Throwable cause = future.cause();
                        if (DnsNameResolver.isTimeoutError(cause)) {
                            DnsNameResolver.this.resolveNow(str3, dnsRecordArr3, promise5, promise4, dnsCache2, z11);
                        } else {
                            promise4.setFailure(cause);
                        }
                    }
                });
                return;
            } else if (this.inflightLookups.size() < this.maxNumConsolidation) {
                this.inflightLookups.put(str, promise2);
                promise2.addListener(new GenericFutureListener<Future<? super List<InetAddress>>>() {
                    public void operationComplete(Future<? super List<InetAddress>> future) {
                        DnsNameResolver.this.inflightLookups.remove(str);
                    }
                });
            }
        }
        resolveNow(str, dnsRecordArr, promise, promise2, dnsCache, z10);
    }

    private boolean doResolveCached(String str, DnsRecord[] dnsRecordArr, Promise<InetAddress> promise, DnsCache dnsCache) {
        List<? extends DnsCacheEntry> list = dnsCache.get(str, dnsRecordArr);
        if (list == null || list.isEmpty()) {
            return false;
        }
        Throwable cause = ((DnsCacheEntry) list.get(0)).cause();
        if (cause == null) {
            int size = list.size();
            for (InternetProtocolFamily internetProtocolFamily : this.resolvedInternetProtocolFamilies) {
                for (int i10 = 0; i10 < size; i10++) {
                    DnsCacheEntry dnsCacheEntry = (DnsCacheEntry) list.get(i10);
                    if (internetProtocolFamily.addressType().isInstance(dnsCacheEntry.address())) {
                        trySuccess(promise, dnsCacheEntry.address());
                        return true;
                    }
                }
            }
            return false;
        }
        tryFailure(promise, cause);
        return true;
    }

    private void doResolveUncached(String str, DnsRecord[] dnsRecordArr, final Promise<InetAddress> promise, DnsCache dnsCache, boolean z10) {
        Promise newPromise = executor().newPromise();
        doResolveAllUncached(str, dnsRecordArr, promise, newPromise, dnsCache, z10);
        newPromise.addListener(new a<List<InetAddress>>() {
            public void operationComplete(Future<List<InetAddress>> future) {
                if (future.isSuccess()) {
                    DnsNameResolver.trySuccess(promise, future.getNow().get(0));
                } else {
                    DnsNameResolver.tryFailure(promise, future.cause());
                }
            }
        });
    }

    private static List<String> getSearchDomainsHack() throws Exception {
        if (PlatformDependent.javaVersion() >= 9) {
            return Collections.emptyList();
        }
        Class<?> cls = Class.forName("sun.net.dns.ResolverConfiguration");
        return (List) cls.getMethod("searchlist", new Class[0]).invoke(cls.getMethod("open", new Class[0]).invoke((Object) null, new Object[0]), new Object[0]);
    }

    private static String hostname(String str) {
        String ascii = IDN.toASCII(str);
        if (!StringUtil.endsWith(str, '.') || StringUtil.endsWith(ascii, '.')) {
            return ascii;
        }
        return ascii + b.f17338h;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r0 = WINDOWS_HOST_NAME;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isLocalWindowsHost(java.lang.String r1) {
        /*
            boolean r0 = io.netty.util.internal.PlatformDependent.isWindows()
            if (r0 == 0) goto L_0x001a
            java.lang.String r0 = "localhost"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L_0x0018
            java.lang.String r0 = WINDOWS_HOST_NAME
            if (r0 == 0) goto L_0x001a
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 == 0) goto L_0x001a
        L_0x0018:
            r1 = 1
            goto L_0x001b
        L_0x001a:
            r1 = 0
        L_0x001b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsNameResolver.isLocalWindowsHost(java.lang.String):boolean");
    }

    public static boolean isTimeoutError(Throwable th2) {
        return th2 != null && (th2.getCause() instanceof DnsNameResolverTimeoutException);
    }

    public static boolean isTransportOrTimeoutError(Throwable th2) {
        return th2 != null && (th2.getCause() instanceof DnsNameResolverException);
    }

    private InetAddress loopbackAddress() {
        return preferredAddressType().localhost();
    }

    private InetSocketAddress nextNameServerAddress() {
        return this.queryDnsServerAddressStream.next();
    }

    static InternetProtocolFamily preferredAddressType(ResolvedAddressTypes resolvedAddressTypes2) {
        int i10 = AnonymousClass10.$SwitchMap$io$netty$resolver$ResolvedAddressTypes[resolvedAddressTypes2.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return InternetProtocolFamily.IPv4;
        }
        if (i10 == 3 || i10 == 4) {
            return InternetProtocolFamily.IPv6;
        }
        throw new IllegalArgumentException("Unknown ResolvedAddressTypes " + resolvedAddressTypes2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x002f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private io.netty.util.concurrent.Future<java.util.List<io.netty.handler.codec.dns.DnsRecord>> resolveAll(io.netty.handler.codec.dns.DnsQuestion r18, io.netty.handler.codec.dns.DnsRecord[] r19, io.netty.util.concurrent.Promise<java.util.List<io.netty.handler.codec.dns.DnsRecord>> r20) {
        /*
            r17 = this;
            r9 = r17
            r10 = r20
            java.lang.String r0 = "question"
            r5 = r18
            io.netty.util.internal.ObjectUtil.checkNotNull(r5, r0)
            java.lang.String r0 = "promise"
            io.netty.util.internal.ObjectUtil.checkNotNull(r10, r0)
            io.netty.handler.codec.dns.DnsRecordType r0 = r18.type()
            java.lang.String r1 = r18.name()
            io.netty.handler.codec.dns.DnsRecordType r2 = io.netty.handler.codec.dns.DnsRecordType.A
            if (r0 == r2) goto L_0x0020
            io.netty.handler.codec.dns.DnsRecordType r2 = io.netty.handler.codec.dns.DnsRecordType.AAAA
            if (r0 != r2) goto L_0x0092
        L_0x0020:
            java.util.List r2 = r9.resolveHostsFileEntries(r1)
            if (r2 == 0) goto L_0x0092
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x002f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0071
            java.lang.Object r4 = r2.next()
            java.net.InetAddress r4 = (java.net.InetAddress) r4
            boolean r6 = r4 instanceof java.net.Inet4Address
            if (r6 == 0) goto L_0x004c
            io.netty.handler.codec.dns.DnsRecordType r6 = io.netty.handler.codec.dns.DnsRecordType.A
            if (r0 != r6) goto L_0x005d
            byte[] r4 = r4.getAddress()
            io.netty.buffer.ByteBuf r4 = io.netty.buffer.Unpooled.wrappedBuffer((byte[]) r4)
            goto L_0x005e
        L_0x004c:
            boolean r6 = r4 instanceof java.net.Inet6Address
            if (r6 == 0) goto L_0x005d
            io.netty.handler.codec.dns.DnsRecordType r6 = io.netty.handler.codec.dns.DnsRecordType.AAAA
            if (r0 != r6) goto L_0x005d
            byte[] r4 = r4.getAddress()
            io.netty.buffer.ByteBuf r4 = io.netty.buffer.Unpooled.wrappedBuffer((byte[]) r4)
            goto L_0x005e
        L_0x005d:
            r4 = 0
        L_0x005e:
            r16 = r4
            if (r16 == 0) goto L_0x002f
            io.netty.handler.codec.dns.DefaultDnsRawRecord r4 = new io.netty.handler.codec.dns.DefaultDnsRawRecord
            r14 = 86400(0x15180, double:4.26873E-319)
            r11 = r4
            r12 = r1
            r13 = r0
            r11.<init>(r12, r13, r14, r16)
            r3.add(r4)
            goto L_0x002f
        L_0x0071:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L_0x0092
            boolean r0 = trySuccess(r10, r3)
            if (r0 != 0) goto L_0x0091
            java.util.Iterator r0 = r3.iterator()
        L_0x0081:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0091
            java.lang.Object r1 = r0.next()
            io.netty.handler.codec.dns.DnsRecord r1 = (io.netty.handler.codec.dns.DnsRecord) r1
            io.netty.util.ReferenceCountUtil.safeRelease(r1)
            goto L_0x0081
        L_0x0091:
            return r10
        L_0x0092:
            io.netty.resolver.dns.DnsServerAddressStreamProvider r0 = r9.dnsServerAddressStreamProvider
            io.netty.resolver.dns.DnsServerAddressStream r7 = r0.nameServerAddressStream(r1)
            io.netty.resolver.dns.DnsRecordResolveContext r11 = new io.netty.resolver.dns.DnsRecordResolveContext
            io.netty.channel.Channel r2 = r9.f87915ch
            io.netty.util.concurrent.Promise<io.netty.channel.Channel> r3 = r9.channelReadyPromise
            int r8 = r9.maxQueriesPerResolve
            r0 = r11
            r1 = r17
            r4 = r20
            r5 = r18
            r6 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r11.resolve(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsNameResolver.resolveAll(io.netty.handler.codec.dns.DnsQuestion, io.netty.handler.codec.dns.DnsRecord[], io.netty.util.concurrent.Promise):io.netty.util.concurrent.Future");
    }

    private List<InetAddress> resolveHostsFileEntries(String str) {
        List<InetAddress> list;
        HostsFileEntriesResolver hostsFileEntriesResolver2 = this.hostsFileEntriesResolver;
        List<InetAddress> list2 = null;
        if (hostsFileEntriesResolver2 == null) {
            return null;
        }
        if (hostsFileEntriesResolver2 instanceof DefaultHostsFileEntriesResolver) {
            list = ((DefaultHostsFileEntriesResolver) hostsFileEntriesResolver2).addresses(str, this.resolvedAddressTypes);
        } else {
            InetAddress address = hostsFileEntriesResolver2.address(str, this.resolvedAddressTypes);
            if (address != null) {
                list2 = Collections.singletonList(address);
            }
            list = list2;
        }
        return (list != null || !isLocalWindowsHost(str)) ? list : Collections.singletonList(LOCALHOST_ADDRESS);
    }

    private InetAddress resolveHostsFileEntry(String str) {
        HostsFileEntriesResolver hostsFileEntriesResolver2 = this.hostsFileEntriesResolver;
        if (hostsFileEntriesResolver2 == null) {
            return null;
        }
        InetAddress address = hostsFileEntriesResolver2.address(str, this.resolvedAddressTypes);
        return (address != null || !isLocalWindowsHost(str)) ? address : LOCALHOST_ADDRESS;
    }

    /* access modifiers changed from: private */
    public void resolveNow(String str, DnsRecord[] dnsRecordArr, Promise<?> promise, Promise<List<InetAddress>> promise2, DnsCache dnsCache, boolean z10) {
        DnsServerAddressStream nameServerAddressStream = this.dnsServerAddressStreamProvider.nameServerAddressStream(str);
        new DnsAddressResolveContext(this, this.f87915ch, this.channelReadyPromise, promise, str, dnsRecordArr, nameServerAddressStream, this.maxQueriesPerResolve, dnsCache, this.authoritativeDnsServerCache, z10).resolve(promise2);
    }

    private static DnsRecord[] toArray(Iterable<DnsRecord> iterable, boolean z10) {
        Object[] array;
        ObjectUtil.checkNotNull(iterable, "additionals");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            for (DnsRecord validateAdditional : iterable) {
                validateAdditional(validateAdditional, z10);
            }
            array = collection.toArray(new DnsRecord[collection.size()]);
        } else {
            Iterator<DnsRecord> it2 = iterable.iterator();
            if (!it2.hasNext()) {
                return EMPTY_ADDITIONALS;
            }
            ArrayList arrayList = new ArrayList();
            do {
                DnsRecord next = it2.next();
                validateAdditional(next, z10);
                arrayList.add(next);
            } while (it2.hasNext());
            array = arrayList.toArray(new DnsRecord[arrayList.size()]);
        }
        return (DnsRecord[]) array;
    }

    /* access modifiers changed from: private */
    public static void tryFailure(Promise<?> promise, Throwable th2) {
        if (!promise.tryFailure(th2)) {
            logger.trace("Failed to notify failure to a promise: {}", promise, th2);
        }
    }

    static <T> boolean trySuccess(Promise<T> promise, T t10) {
        boolean trySuccess = promise.trySuccess(t10);
        if (!trySuccess) {
            logger.trace("Failed to notify success ({}) to a promise: {}", t10, promise);
        }
        return trySuccess;
    }

    private static void validateAdditional(DnsRecord dnsRecord, boolean z10) {
        ObjectUtil.checkNotNull(dnsRecord, "record");
        if (z10 && (dnsRecord instanceof DnsRawRecord)) {
            throw new IllegalArgumentException("DnsRawRecord implementations not allowed: " + dnsRecord);
        }
    }

    public AuthoritativeDnsServerCache authoritativeDnsServerCache() {
        return this.authoritativeDnsServerCache;
    }

    public void close() {
        if (this.f87915ch.isOpen()) {
            this.f87915ch.close();
        }
    }

    public DnsCnameCache cnameCache() {
        return this.cnameCache;
    }

    /* access modifiers changed from: package-private */
    public final DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory() {
        return this.dnsQueryLifecycleObserverFactory;
    }

    /* access modifiers changed from: package-private */
    public final Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> doQuery(Channel channel, Future<? extends Channel> future, InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, DnsRecord[] dnsRecordArr, boolean z10, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promise) {
        Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promise2;
        Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> cast = cast((Promise) ObjectUtil.checkNotNull(promise, "promise"));
        int maxPayloadSize2 = isOptResourceEnabled() ? maxPayloadSize() : 0;
        try {
            DnsQueryContextManager dnsQueryContextManager = this.queryContextManager;
            boolean isRecursionDesired = isRecursionDesired();
            long queryTimeoutMillis2 = queryTimeoutMillis();
            Bootstrap bootstrap = this.socketBootstrap;
            Channel channel2 = channel;
            Future<? extends Channel> future2 = future;
            InetSocketAddress inetSocketAddress2 = inetSocketAddress;
            DnsQuestion dnsQuestion2 = dnsQuestion;
            DnsRecord[] dnsRecordArr2 = dnsRecordArr;
            boolean z11 = this.retryWithTcpOnTimeout;
            promise2 = cast;
            try {
                DatagramDnsQueryContext datagramDnsQueryContext = new DatagramDnsQueryContext(channel2, future2, inetSocketAddress2, dnsQueryContextManager, maxPayloadSize2, isRecursionDesired, queryTimeoutMillis2, dnsQuestion2, dnsRecordArr2, cast, bootstrap, z11);
                dnsQueryLifecycleObserver.queryWritten(inetSocketAddress, datagramDnsQueryContext.writeQuery(z10));
                return promise2;
            } catch (Exception e10) {
                e = e10;
                return promise2.setFailure(e);
            }
        } catch (Exception e11) {
            e = e11;
            promise2 = cast;
            return promise2.setFailure(e);
        }
    }

    /* access modifiers changed from: protected */
    public void doResolve(String str, Promise<InetAddress> promise) throws Exception {
        doResolve(str, EMPTY_ADDITIONALS, promise, this.resolveCache);
    }

    /* access modifiers changed from: protected */
    public void doResolve(String str, DnsRecord[] dnsRecordArr, Promise<InetAddress> promise, DnsCache dnsCache) throws Exception {
        if (str == null || str.isEmpty()) {
            promise.setSuccess(loopbackAddress());
            return;
        }
        InetAddress createInetAddressFromIpAddressString = NetUtil.createInetAddressFromIpAddressString(str);
        if (createInetAddressFromIpAddressString != null) {
            promise.setSuccess(createInetAddressFromIpAddressString);
            return;
        }
        String hostname = hostname(str);
        InetAddress resolveHostsFileEntry = resolveHostsFileEntry(hostname);
        if (resolveHostsFileEntry != null) {
            promise.setSuccess(resolveHostsFileEntry);
        } else if (!doResolveCached(hostname, dnsRecordArr, promise, dnsCache)) {
            doResolveUncached(hostname, dnsRecordArr, promise, dnsCache, this.completeOncePreferredResolved);
        }
    }

    /* access modifiers changed from: protected */
    public void doResolveAll(String str, Promise<List<InetAddress>> promise) throws Exception {
        doResolveAll(str, EMPTY_ADDITIONALS, promise, this.resolveCache);
    }

    /* access modifiers changed from: protected */
    public void doResolveAll(String str, DnsRecord[] dnsRecordArr, Promise<List<InetAddress>> promise, DnsCache dnsCache) throws Exception {
        List singletonList;
        if (str == null || str.isEmpty()) {
            singletonList = Collections.singletonList(loopbackAddress());
        } else {
            InetAddress createInetAddressFromIpAddressString = NetUtil.createInetAddressFromIpAddressString(str);
            if (createInetAddressFromIpAddressString != null) {
                singletonList = Collections.singletonList(createInetAddressFromIpAddressString);
            } else {
                String hostname = hostname(str);
                List<InetAddress> resolveHostsFileEntries = resolveHostsFileEntries(hostname);
                if (resolveHostsFileEntries != null) {
                    promise.setSuccess(resolveHostsFileEntries);
                    return;
                } else if (!doResolveAllCached(hostname, dnsRecordArr, promise, dnsCache, this.resolvedInternetProtocolFamilies)) {
                    doResolveAllUncached(hostname, dnsRecordArr, promise, promise, dnsCache, this.completeOncePreferredResolved);
                    return;
                } else {
                    return;
                }
            }
        }
        promise.setSuccess(singletonList);
    }

    /* access modifiers changed from: protected */
    public EventLoop executor() {
        return (EventLoop) super.executor();
    }

    public HostsFileEntriesResolver hostsFileEntriesResolver() {
        return this.hostsFileEntriesResolver;
    }

    /* access modifiers changed from: package-private */
    public final boolean isDecodeIdn() {
        return this.decodeIdn;
    }

    public boolean isOptResourceEnabled() {
        return this.optResourceEnabled;
    }

    public boolean isRecursionDesired() {
        return this.recursionDesired;
    }

    public int maxPayloadSize() {
        return this.maxPayloadSize;
    }

    public int maxQueriesPerResolve() {
        return this.maxQueriesPerResolve;
    }

    /* access modifiers changed from: package-private */
    public final int ndots() {
        return this.ndots;
    }

    /* access modifiers changed from: package-private */
    public final DnsServerAddressStream newNameServerAddressStream(String str) {
        return this.dnsServerAddressStreamProvider.nameServerAddressStream(str);
    }

    /* access modifiers changed from: protected */
    public DnsServerAddressStream newRedirectDnsServerStream(String str, List<InetSocketAddress> list) {
        DnsServerAddressStream dnsServerAddressStream = authoritativeDnsServerCache().get(str);
        if (dnsServerAddressStream != null && dnsServerAddressStream.size() != 0) {
            return dnsServerAddressStream;
        }
        Collections.sort(list, this.nameServerComparator);
        return new SequentialDnsServerAddressStream(list, 0);
    }

    /* access modifiers changed from: package-private */
    public InetSocketAddress newRedirectServerAddress(InetAddress inetAddress) {
        return new InetSocketAddress(inetAddress, 53);
    }

    /* access modifiers changed from: package-private */
    public final InternetProtocolFamily preferredAddressType() {
        return this.preferredAddressType;
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion dnsQuestion) {
        return query(nextNameServerAddress(), dnsQuestion);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion dnsQuestion, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promise) {
        return query(nextNameServerAddress(), dnsQuestion, Collections.emptyList(), promise);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable) {
        return query(nextNameServerAddress(), dnsQuestion, iterable);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion) {
        Channel channel = this.f87915ch;
        return doQuery(channel, this.channelReadyPromise, inetSocketAddress, dnsQuestion, NoopDnsQueryLifecycleObserver.INSTANCE, EMPTY_ADDITIONALS, true, channel.eventLoop().newPromise());
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promise) {
        return doQuery(this.f87915ch, this.channelReadyPromise, inetSocketAddress, dnsQuestion, NoopDnsQueryLifecycleObserver.INSTANCE, EMPTY_ADDITIONALS, true, promise);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable) {
        return doQuery(this.f87915ch, this.channelReadyPromise, inetSocketAddress, dnsQuestion, NoopDnsQueryLifecycleObserver.INSTANCE, toArray(iterable, false), true, this.f87915ch.eventLoop().newPromise());
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promise) {
        return doQuery(this.f87915ch, this.channelReadyPromise, inetSocketAddress, dnsQuestion, NoopDnsQueryLifecycleObserver.INSTANCE, toArray(iterable, false), true, promise);
    }

    public DnsServerAddressStream queryDnsServerAddressStream() {
        return this.queryDnsServerAddressStream;
    }

    public long queryTimeoutMillis() {
        return this.queryTimeoutMillis;
    }

    public final Future<InetAddress> resolve(String str, Iterable<DnsRecord> iterable) {
        return resolve(str, iterable, executor().newPromise());
    }

    public final Future<InetAddress> resolve(String str, Iterable<DnsRecord> iterable, Promise<InetAddress> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        try {
            doResolve(str, toArray(iterable, true), promise, this.resolveCache);
            return promise;
        } catch (Exception e10) {
            return promise.setFailure(e10);
        }
    }

    public final Future<List<DnsRecord>> resolveAll(DnsQuestion dnsQuestion) {
        return resolveAll(dnsQuestion, EMPTY_ADDITIONALS, (Promise<List<DnsRecord>>) executor().newPromise());
    }

    public final Future<List<DnsRecord>> resolveAll(DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable) {
        return resolveAll(dnsQuestion, iterable, (Promise<List<DnsRecord>>) executor().newPromise());
    }

    public final Future<List<DnsRecord>> resolveAll(DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable, Promise<List<DnsRecord>> promise) {
        return resolveAll(dnsQuestion, toArray(iterable, true), promise);
    }

    public final Future<List<InetAddress>> resolveAll(String str, Iterable<DnsRecord> iterable) {
        return resolveAll(str, iterable, (Promise<List<InetAddress>>) executor().newPromise());
    }

    public final Future<List<InetAddress>> resolveAll(String str, Iterable<DnsRecord> iterable, Promise<List<InetAddress>> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        try {
            doResolveAll(str, toArray(iterable, true), promise, this.resolveCache);
            return promise;
        } catch (Exception e10) {
            return promise.setFailure(e10);
        }
    }

    public DnsCache resolveCache() {
        return this.resolveCache;
    }

    /* access modifiers changed from: package-private */
    public final DnsRecordType[] resolveRecordTypes() {
        return this.resolveRecordTypes;
    }

    public ResolvedAddressTypes resolvedAddressTypes() {
        return this.resolvedAddressTypes;
    }

    /* access modifiers changed from: package-private */
    public InternetProtocolFamily[] resolvedInternetProtocolFamiliesUnsafe() {
        return this.resolvedInternetProtocolFamilies;
    }

    /* access modifiers changed from: package-private */
    public final String[] searchDomains() {
        return this.searchDomains;
    }

    /* access modifiers changed from: package-private */
    public final boolean supportsAAAARecords() {
        return this.supportsAAAARecords;
    }

    /* access modifiers changed from: package-private */
    public final boolean supportsARecords() {
        return this.supportsARecords;
    }
}

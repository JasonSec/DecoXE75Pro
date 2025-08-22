package io.netty.resolver.dns;

import io.netty.channel.ChannelFactory;
import io.netty.channel.EventLoop;
import io.netty.channel.ReflectiveChannelFactory;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.socket.SocketChannel;
import io.netty.resolver.HostsFileEntriesResolver;
import io.netty.resolver.ResolvedAddressTypes;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public final class DnsNameResolverBuilder {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DnsNameResolverBuilder.class);
    private AuthoritativeDnsServerCache authoritativeDnsServerCache;
    private ChannelFactory<? extends DatagramChannel> channelFactory;
    private DnsCnameCache cnameCache;
    private boolean completeOncePreferredResolved;
    private boolean decodeIdn = true;
    private DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory = NoopDnsQueryLifecycleObserverFactory.INSTANCE;
    private DnsServerAddressStreamProvider dnsServerAddressStreamProvider = DnsServerAddressStreamProviders.platformDefault();
    volatile EventLoop eventLoop;
    private HostsFileEntriesResolver hostsFileEntriesResolver = HostsFileEntriesResolver.DEFAULT;
    private SocketAddress localAddress;
    private int maxNumConsolidation;
    private int maxPayloadSize = 4096;
    private int maxQueriesPerResolve = -1;
    private Integer maxTtl;
    private Integer minTtl;
    private int ndots = -1;
    private Integer negativeTtl;
    private boolean optResourceEnabled = true;
    private DnsServerAddressStream queryDnsServerAddressStream;
    private long queryTimeoutMillis = -1;
    private boolean recursionDesired = true;
    private DnsCache resolveCache;
    private ResolvedAddressTypes resolvedAddressTypes = DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES;
    private boolean retryOnTimeout;
    private String[] searchDomains;
    private ChannelFactory<? extends SocketChannel> socketChannelFactory;
    private boolean traceEnabled;

    /* renamed from: io.netty.resolver.dns.DnsNameResolverBuilder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$channel$socket$InternetProtocolFamily;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.netty.channel.socket.InternetProtocolFamily[] r0 = io.netty.channel.socket.InternetProtocolFamily.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$channel$socket$InternetProtocolFamily = r0
                io.netty.channel.socket.InternetProtocolFamily r1 = io.netty.channel.socket.InternetProtocolFamily.IPv4     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$channel$socket$InternetProtocolFamily     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.channel.socket.InternetProtocolFamily r1 = io.netty.channel.socket.InternetProtocolFamily.IPv6     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsNameResolverBuilder.AnonymousClass1.<clinit>():void");
        }
    }

    public DnsNameResolverBuilder() {
    }

    public DnsNameResolverBuilder(EventLoop eventLoop2) {
        eventLoop(eventLoop2);
    }

    public static ResolvedAddressTypes computeResolvedAddressTypes(InternetProtocolFamily... internetProtocolFamilyArr) {
        if (internetProtocolFamilyArr == null || internetProtocolFamilyArr.length == 0) {
            return DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES;
        }
        if (internetProtocolFamilyArr.length <= 2) {
            int i10 = AnonymousClass1.$SwitchMap$io$netty$channel$socket$InternetProtocolFamily[internetProtocolFamilyArr[0].ordinal()];
            if (i10 == 1) {
                return (internetProtocolFamilyArr.length < 2 || internetProtocolFamilyArr[1] != InternetProtocolFamily.IPv6) ? ResolvedAddressTypes.IPV4_ONLY : ResolvedAddressTypes.IPV4_PREFERRED;
            }
            if (i10 == 2) {
                return (internetProtocolFamilyArr.length < 2 || internetProtocolFamilyArr[1] != InternetProtocolFamily.IPv4) ? ResolvedAddressTypes.IPV6_ONLY : ResolvedAddressTypes.IPV6_PREFERRED;
            }
            throw new IllegalArgumentException("Couldn't resolve ResolvedAddressTypes from InternetProtocolFamily array");
        }
        throw new IllegalArgumentException("No more than 2 InternetProtocolFamilies");
    }

    private AuthoritativeDnsServerCache newAuthoritativeDnsServerCache() {
        return new DefaultAuthoritativeDnsServerCache(ObjectUtil.intValue(this.minTtl, 0), ObjectUtil.intValue(this.maxTtl, Integer.MAX_VALUE), new NameServerComparator(DnsNameResolver.preferredAddressType(this.resolvedAddressTypes).addressType()));
    }

    private DnsCache newCache() {
        return new DefaultDnsCache(ObjectUtil.intValue(this.minTtl, 0), ObjectUtil.intValue(this.maxTtl, Integer.MAX_VALUE), ObjectUtil.intValue(this.negativeTtl, 0));
    }

    private DnsCnameCache newCnameCache() {
        return new DefaultDnsCnameCache(ObjectUtil.intValue(this.minTtl, 0), ObjectUtil.intValue(this.maxTtl, Integer.MAX_VALUE));
    }

    private DnsServerAddressStream newQueryServerAddressStream(DnsServerAddressStreamProvider dnsServerAddressStreamProvider2) {
        return new ThreadLocalNameServerAddressStream(dnsServerAddressStreamProvider2);
    }

    public DnsNameResolverBuilder authoritativeDnsServerCache(AuthoritativeDnsServerCache authoritativeDnsServerCache2) {
        this.authoritativeDnsServerCache = authoritativeDnsServerCache2;
        return this;
    }

    @Deprecated
    public DnsNameResolverBuilder authoritativeDnsServerCache(DnsCache dnsCache) {
        this.authoritativeDnsServerCache = new AuthoritativeDnsServerCacheAdapter(dnsCache);
        return this;
    }

    public DnsNameResolver build() {
        if (this.eventLoop != null) {
            if (!(this.resolveCache == null || (this.minTtl == null && this.maxTtl == null && this.negativeTtl == null))) {
                logger.debug("resolveCache and TTLs are mutually exclusive. TTLs are ignored.");
            }
            if (!(this.cnameCache == null || (this.minTtl == null && this.maxTtl == null && this.negativeTtl == null))) {
                logger.debug("cnameCache and TTLs are mutually exclusive. TTLs are ignored.");
            }
            if (!(this.authoritativeDnsServerCache == null || (this.minTtl == null && this.maxTtl == null && this.negativeTtl == null))) {
                logger.debug("authoritativeDnsServerCache and TTLs are mutually exclusive. TTLs are ignored.");
            }
            DnsCache dnsCache = this.resolveCache;
            if (dnsCache == null) {
                dnsCache = newCache();
            }
            DnsCache dnsCache2 = dnsCache;
            DnsCnameCache dnsCnameCache = this.cnameCache;
            if (dnsCnameCache == null) {
                dnsCnameCache = newCnameCache();
            }
            DnsCnameCache dnsCnameCache2 = dnsCnameCache;
            AuthoritativeDnsServerCache authoritativeDnsServerCache2 = this.authoritativeDnsServerCache;
            if (authoritativeDnsServerCache2 == null) {
                authoritativeDnsServerCache2 = newAuthoritativeDnsServerCache();
            }
            AuthoritativeDnsServerCache authoritativeDnsServerCache3 = authoritativeDnsServerCache2;
            DnsServerAddressStream dnsServerAddressStream = this.queryDnsServerAddressStream;
            if (dnsServerAddressStream == null) {
                dnsServerAddressStream = newQueryServerAddressStream(this.dnsServerAddressStreamProvider);
            }
            DnsNameResolver dnsNameResolver = r2;
            DnsNameResolver dnsNameResolver2 = new DnsNameResolver(this.eventLoop, this.channelFactory, this.socketChannelFactory, this.retryOnTimeout, dnsCache2, dnsCnameCache2, authoritativeDnsServerCache3, this.localAddress, this.dnsQueryLifecycleObserverFactory, this.queryTimeoutMillis, this.resolvedAddressTypes, this.recursionDesired, this.maxQueriesPerResolve, this.traceEnabled, this.maxPayloadSize, this.optResourceEnabled, this.hostsFileEntriesResolver, this.dnsServerAddressStreamProvider, dnsServerAddressStream, this.searchDomains, this.ndots, this.decodeIdn, this.completeOncePreferredResolved, this.maxNumConsolidation);
            return dnsNameResolver;
        }
        throw new IllegalStateException("eventLoop should be specified to build a DnsNameResolver.");
    }

    /* access modifiers changed from: protected */
    public ChannelFactory<? extends DatagramChannel> channelFactory() {
        return this.channelFactory;
    }

    public DnsNameResolverBuilder channelFactory(ChannelFactory<? extends DatagramChannel> channelFactory2) {
        this.channelFactory = channelFactory2;
        return this;
    }

    public DnsNameResolverBuilder channelType(Class<? extends DatagramChannel> cls) {
        return channelFactory(new ReflectiveChannelFactory(cls));
    }

    public DnsNameResolverBuilder cnameCache(DnsCnameCache dnsCnameCache) {
        this.cnameCache = dnsCnameCache;
        return this;
    }

    public DnsNameResolverBuilder completeOncePreferredResolved(boolean z10) {
        this.completeOncePreferredResolved = z10;
        return this;
    }

    public DnsNameResolverBuilder consolidateCacheSize(int i10) {
        this.maxNumConsolidation = ObjectUtil.checkPositiveOrZero(i10, "maxNumConsolidation");
        return this;
    }

    public DnsNameResolverBuilder copy() {
        Integer num;
        DnsNameResolverBuilder dnsNameResolverBuilder = new DnsNameResolverBuilder();
        if (this.eventLoop != null) {
            dnsNameResolverBuilder.eventLoop(this.eventLoop);
        }
        ChannelFactory<? extends DatagramChannel> channelFactory2 = this.channelFactory;
        if (channelFactory2 != null) {
            dnsNameResolverBuilder.channelFactory(channelFactory2);
        }
        dnsNameResolverBuilder.socketChannelFactory(this.socketChannelFactory, this.retryOnTimeout);
        DnsCache dnsCache = this.resolveCache;
        if (dnsCache != null) {
            dnsNameResolverBuilder.resolveCache(dnsCache);
        }
        DnsCnameCache dnsCnameCache = this.cnameCache;
        if (dnsCnameCache != null) {
            dnsNameResolverBuilder.cnameCache(dnsCnameCache);
        }
        if (!(this.maxTtl == null || (num = this.minTtl) == null)) {
            dnsNameResolverBuilder.ttl(num.intValue(), this.maxTtl.intValue());
        }
        Integer num2 = this.negativeTtl;
        if (num2 != null) {
            dnsNameResolverBuilder.negativeTtl(num2.intValue());
        }
        AuthoritativeDnsServerCache authoritativeDnsServerCache2 = this.authoritativeDnsServerCache;
        if (authoritativeDnsServerCache2 != null) {
            dnsNameResolverBuilder.authoritativeDnsServerCache(authoritativeDnsServerCache2);
        }
        DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory2 = this.dnsQueryLifecycleObserverFactory;
        if (dnsQueryLifecycleObserverFactory2 != null) {
            dnsNameResolverBuilder.dnsQueryLifecycleObserverFactory(dnsQueryLifecycleObserverFactory2);
        }
        dnsNameResolverBuilder.queryTimeoutMillis(this.queryTimeoutMillis);
        dnsNameResolverBuilder.resolvedAddressTypes(this.resolvedAddressTypes);
        dnsNameResolverBuilder.recursionDesired(this.recursionDesired);
        dnsNameResolverBuilder.maxQueriesPerResolve(this.maxQueriesPerResolve);
        dnsNameResolverBuilder.traceEnabled(this.traceEnabled);
        dnsNameResolverBuilder.maxPayloadSize(this.maxPayloadSize);
        dnsNameResolverBuilder.optResourceEnabled(this.optResourceEnabled);
        dnsNameResolverBuilder.hostsFileEntriesResolver(this.hostsFileEntriesResolver);
        DnsServerAddressStreamProvider dnsServerAddressStreamProvider2 = this.dnsServerAddressStreamProvider;
        if (dnsServerAddressStreamProvider2 != null) {
            dnsNameResolverBuilder.nameServerProvider(dnsServerAddressStreamProvider2);
        }
        DnsServerAddressStream dnsServerAddressStream = this.queryDnsServerAddressStream;
        if (dnsServerAddressStream != null) {
            dnsNameResolverBuilder.queryServerAddressStream(dnsServerAddressStream);
        }
        String[] strArr = this.searchDomains;
        if (strArr != null) {
            dnsNameResolverBuilder.searchDomains(Arrays.asList(strArr));
        }
        dnsNameResolverBuilder.ndots(this.ndots);
        dnsNameResolverBuilder.decodeIdn(this.decodeIdn);
        dnsNameResolverBuilder.completeOncePreferredResolved(this.completeOncePreferredResolved);
        dnsNameResolverBuilder.localAddress(this.localAddress);
        dnsNameResolverBuilder.consolidateCacheSize(this.maxNumConsolidation);
        return dnsNameResolverBuilder;
    }

    public DnsNameResolverBuilder decodeIdn(boolean z10) {
        this.decodeIdn = z10;
        return this;
    }

    public DnsNameResolverBuilder dnsQueryLifecycleObserverFactory(DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory2) {
        this.dnsQueryLifecycleObserverFactory = (DnsQueryLifecycleObserverFactory) ObjectUtil.checkNotNull(dnsQueryLifecycleObserverFactory2, "lifecycleObserverFactory");
        return this;
    }

    public DnsNameResolverBuilder eventLoop(EventLoop eventLoop2) {
        this.eventLoop = eventLoop2;
        return this;
    }

    public DnsNameResolverBuilder hostsFileEntriesResolver(HostsFileEntriesResolver hostsFileEntriesResolver2) {
        this.hostsFileEntriesResolver = hostsFileEntriesResolver2;
        return this;
    }

    public DnsNameResolverBuilder localAddress(SocketAddress socketAddress) {
        this.localAddress = socketAddress;
        return this;
    }

    public DnsNameResolverBuilder maxPayloadSize(int i10) {
        this.maxPayloadSize = i10;
        return this;
    }

    public DnsNameResolverBuilder maxQueriesPerResolve(int i10) {
        this.maxQueriesPerResolve = i10;
        return this;
    }

    public DnsNameResolverBuilder nameServerProvider(DnsServerAddressStreamProvider dnsServerAddressStreamProvider2) {
        this.dnsServerAddressStreamProvider = (DnsServerAddressStreamProvider) ObjectUtil.checkNotNull(dnsServerAddressStreamProvider2, "dnsServerAddressStreamProvider");
        return this;
    }

    /* access modifiers changed from: protected */
    public DnsServerAddressStreamProvider nameServerProvider() {
        return this.dnsServerAddressStreamProvider;
    }

    public DnsNameResolverBuilder ndots(int i10) {
        this.ndots = i10;
        return this;
    }

    public DnsNameResolverBuilder negativeTtl(int i10) {
        this.negativeTtl = Integer.valueOf(i10);
        return this;
    }

    public DnsNameResolverBuilder optResourceEnabled(boolean z10) {
        this.optResourceEnabled = z10;
        return this;
    }

    public DnsNameResolverBuilder queryServerAddressStream(DnsServerAddressStream dnsServerAddressStream) {
        this.queryDnsServerAddressStream = (DnsServerAddressStream) ObjectUtil.checkNotNull(dnsServerAddressStream, "queryServerAddressStream");
        return this;
    }

    /* access modifiers changed from: protected */
    public DnsServerAddressStream queryServerAddressStream() {
        return this.queryDnsServerAddressStream;
    }

    public DnsNameResolverBuilder queryTimeoutMillis(long j10) {
        this.queryTimeoutMillis = j10;
        return this;
    }

    public DnsNameResolverBuilder recursionDesired(boolean z10) {
        this.recursionDesired = z10;
        return this;
    }

    public DnsNameResolverBuilder resolveCache(DnsCache dnsCache) {
        this.resolveCache = dnsCache;
        return this;
    }

    public DnsNameResolverBuilder resolvedAddressTypes(ResolvedAddressTypes resolvedAddressTypes2) {
        this.resolvedAddressTypes = resolvedAddressTypes2;
        return this;
    }

    public DnsNameResolverBuilder searchDomains(Iterable<String> iterable) {
        String next;
        ObjectUtil.checkNotNull(iterable, "searchDomains");
        ArrayList arrayList = new ArrayList(4);
        Iterator<String> it2 = iterable.iterator();
        while (it2.hasNext() && (next = it2.next()) != null) {
            if (!arrayList.contains(next)) {
                arrayList.add(next);
            }
        }
        this.searchDomains = (String[]) arrayList.toArray(EmptyArrays.EMPTY_STRINGS);
        return this;
    }

    public DnsNameResolverBuilder socketChannelFactory(ChannelFactory<? extends SocketChannel> channelFactory2) {
        return socketChannelFactory(channelFactory2, false);
    }

    public DnsNameResolverBuilder socketChannelFactory(ChannelFactory<? extends SocketChannel> channelFactory2, boolean z10) {
        this.socketChannelFactory = channelFactory2;
        this.retryOnTimeout = z10;
        return this;
    }

    public DnsNameResolverBuilder socketChannelType(Class<? extends SocketChannel> cls) {
        return socketChannelType(cls, false);
    }

    public DnsNameResolverBuilder socketChannelType(Class<? extends SocketChannel> cls, boolean z10) {
        return cls == null ? socketChannelFactory((ChannelFactory<? extends SocketChannel>) null, z10) : socketChannelFactory(new ReflectiveChannelFactory(cls), z10);
    }

    @Deprecated
    public DnsNameResolverBuilder traceEnabled(boolean z10) {
        this.traceEnabled = z10;
        return this;
    }

    public DnsNameResolverBuilder ttl(int i10, int i11) {
        this.maxTtl = Integer.valueOf(i11);
        this.minTtl = Integer.valueOf(i10);
        return this;
    }
}

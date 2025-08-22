package io.netty.resolver.dns;

import com.alibaba.android.arouter.utils.b;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.dns.DefaultDnsQuestion;
import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.DnsResponseCode;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.a;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

abstract class DnsResolveContext<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final RuntimeException CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION;
    private static final RuntimeException NAME_SERVERS_EXHAUSTED_EXCEPTION;
    private static final RuntimeException NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION;
    private static final RuntimeException NXDOMAIN_CAUSE_QUERY_FAILED_EXCEPTION;
    private static final RuntimeException NXDOMAIN_QUERY_FAILED_EXCEPTION;
    private static final String PROP_TRY_FINAL_CNAME_ON_ADDRESS_LOOKUPS = "io.netty.resolver.dns.tryCnameOnAddressLookups";
    private static final RuntimeException SERVFAIL_QUERY_FAILED_EXCEPTION;
    static boolean TRY_FINAL_CNAME_ON_ADDRESS_LOOKUPS = SystemPropertyUtil.getBoolean(PROP_TRY_FINAL_CNAME_ON_ADDRESS_LOOKUPS, false);
    private static final RuntimeException UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION;
    private static final InternalLogger logger;
    final DnsRecord[] additionals;
    /* access modifiers changed from: private */
    public int allowedQueries;
    private final Channel channel;
    private final Future<? extends Channel> channelReadyFuture;
    private boolean completeEarly;
    private final int dnsClass;
    /* access modifiers changed from: private */
    public final DnsRecordType[] expectedTypes;
    private List<T> finalResult;
    /* access modifiers changed from: private */
    public final String hostname;
    private final DnsServerAddressStream nameServerAddrs;
    private final Promise<?> originalPromise;
    final DnsNameResolver parent;
    /* access modifiers changed from: private */
    public final Set<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> queriesInProgress = Collections.newSetFromMap(new IdentityHashMap());
    private boolean triedCNAME;

    private static final class AuthoritativeNameServer {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        /* access modifiers changed from: private */
        public InetSocketAddress address;
        /* access modifiers changed from: private */
        public final String domainName;
        /* access modifiers changed from: private */
        public final int dots;
        final boolean isCopy = false;
        AuthoritativeNameServer next;
        final String nsName;
        /* access modifiers changed from: private */
        public long ttl;

        AuthoritativeNameServer(int i10, long j10, String str, String str2) {
            this.dots = i10;
            this.ttl = j10;
            this.nsName = str2;
            this.domainName = str;
        }

        AuthoritativeNameServer(AuthoritativeNameServer authoritativeNameServer) {
            this.dots = authoritativeNameServer.dots;
            this.ttl = authoritativeNameServer.ttl;
            this.nsName = authoritativeNameServer.nsName;
            this.domainName = authoritativeNameServer.domainName;
        }

        /* access modifiers changed from: package-private */
        public boolean isRootServer() {
            return this.dots == 1;
        }

        /* access modifiers changed from: package-private */
        public void update(InetSocketAddress inetSocketAddress) {
            update(inetSocketAddress, Long.MAX_VALUE);
        }

        /* access modifiers changed from: package-private */
        public void update(InetSocketAddress inetSocketAddress, long j10) {
            this.address = inetSocketAddress;
            this.ttl = Math.min(this.ttl, j10);
        }
    }

    private static final class AuthoritativeNameServerList {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private AuthoritativeNameServer head;
        private int nameServerCount;
        private final String questionName;

        AuthoritativeNameServerList(String str) {
            this.questionName = str.toLowerCase(Locale.US);
        }

        private static void cache(AuthoritativeNameServer authoritativeNameServer, AuthoritativeDnsServerCache authoritativeDnsServerCache, EventLoop eventLoop) {
            if (!authoritativeNameServer.isRootServer()) {
                authoritativeDnsServerCache.cache(authoritativeNameServer.domainName, authoritativeNameServer.address, authoritativeNameServer.ttl, eventLoop);
            }
        }

        private static void cacheUnresolved(AuthoritativeNameServer authoritativeNameServer, AuthoritativeDnsServerCache authoritativeDnsServerCache, EventLoop eventLoop) {
            InetSocketAddress unused = authoritativeNameServer.address = InetSocketAddress.createUnresolved(authoritativeNameServer.nsName, 53);
            cache(authoritativeNameServer, authoritativeDnsServerCache, eventLoop);
        }

        /* access modifiers changed from: package-private */
        public void add(DnsRecord dnsRecord) {
            String decodeDomainName;
            if (dnsRecord.type() == DnsRecordType.NS && (dnsRecord instanceof DnsRawRecord) && this.questionName.length() >= dnsRecord.name().length()) {
                String lowerCase = dnsRecord.name().toLowerCase(Locale.US);
                int length = lowerCase.length() - 1;
                int length2 = this.questionName.length() - 1;
                int i10 = 0;
                while (length >= 0) {
                    char charAt = lowerCase.charAt(length);
                    if (this.questionName.charAt(length2) == charAt) {
                        if (charAt == '.') {
                            i10++;
                        }
                        length--;
                        length2--;
                    } else {
                        return;
                    }
                }
                AuthoritativeNameServer authoritativeNameServer = this.head;
                if ((authoritativeNameServer == null || authoritativeNameServer.dots <= i10) && (decodeDomainName = DnsResolveContext.decodeDomainName(((ByteBufHolder) dnsRecord).content())) != null) {
                    AuthoritativeNameServer authoritativeNameServer2 = this.head;
                    if (authoritativeNameServer2 == null || authoritativeNameServer2.dots < i10) {
                        this.nameServerCount = 1;
                        this.head = new AuthoritativeNameServer(i10, dnsRecord.timeToLive(), lowerCase, decodeDomainName);
                    } else if (this.head.dots == i10) {
                        AuthoritativeNameServer authoritativeNameServer3 = this.head;
                        while (true) {
                            AuthoritativeNameServer authoritativeNameServer4 = authoritativeNameServer3.next;
                            if (authoritativeNameServer4 != null) {
                                authoritativeNameServer3 = authoritativeNameServer4;
                            } else {
                                authoritativeNameServer3.next = new AuthoritativeNameServer(i10, dnsRecord.timeToLive(), lowerCase, decodeDomainName);
                                this.nameServerCount++;
                                return;
                            }
                        }
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public List<InetSocketAddress> addressList() {
            ArrayList arrayList = new ArrayList(this.nameServerCount);
            for (AuthoritativeNameServer authoritativeNameServer = this.head; authoritativeNameServer != null; authoritativeNameServer = authoritativeNameServer.next) {
                if (authoritativeNameServer.address != null) {
                    arrayList.add(authoritativeNameServer.address);
                }
            }
            return arrayList;
        }

        /* access modifiers changed from: package-private */
        public void handleWithAdditional(DnsNameResolver dnsNameResolver, DnsRecord dnsRecord, AuthoritativeDnsServerCache authoritativeDnsServerCache) {
            AuthoritativeNameServer authoritativeNameServer = this.head;
            String name = dnsRecord.name();
            InetAddress decodeAddress = DnsAddressDecoder.decodeAddress(dnsRecord, name, dnsNameResolver.isDecodeIdn());
            if (decodeAddress != null) {
                while (authoritativeNameServer != null) {
                    if (authoritativeNameServer.nsName.equalsIgnoreCase(name)) {
                        if (authoritativeNameServer.address != null) {
                            while (true) {
                                AuthoritativeNameServer authoritativeNameServer2 = authoritativeNameServer.next;
                                if (authoritativeNameServer2 == null || !authoritativeNameServer2.isCopy) {
                                    AuthoritativeNameServer authoritativeNameServer3 = new AuthoritativeNameServer(authoritativeNameServer);
                                    authoritativeNameServer3.next = authoritativeNameServer.next;
                                    authoritativeNameServer.next = authoritativeNameServer3;
                                    this.nameServerCount++;
                                    authoritativeNameServer = authoritativeNameServer3;
                                } else {
                                    authoritativeNameServer = authoritativeNameServer2;
                                }
                            }
                            AuthoritativeNameServer authoritativeNameServer32 = new AuthoritativeNameServer(authoritativeNameServer);
                            authoritativeNameServer32.next = authoritativeNameServer.next;
                            authoritativeNameServer.next = authoritativeNameServer32;
                            this.nameServerCount++;
                            authoritativeNameServer = authoritativeNameServer32;
                        }
                        authoritativeNameServer.update(dnsNameResolver.newRedirectServerAddress(decodeAddress), dnsRecord.timeToLive());
                        cache(authoritativeNameServer, authoritativeDnsServerCache, dnsNameResolver.executor());
                        return;
                    }
                    authoritativeNameServer = authoritativeNameServer.next;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void handleWithoutAdditionals(DnsNameResolver dnsNameResolver, DnsCache dnsCache, AuthoritativeDnsServerCache authoritativeDnsServerCache) {
            InetAddress address;
            AuthoritativeNameServer authoritativeNameServer = this.head;
            while (authoritativeNameServer != null) {
                if (authoritativeNameServer.address == null) {
                    cacheUnresolved(authoritativeNameServer, authoritativeDnsServerCache, dnsNameResolver.executor());
                    List<? extends DnsCacheEntry> list = dnsCache.get(authoritativeNameServer.nsName, (DnsRecord[]) null);
                    if (!(list == null || list.isEmpty() || (address = ((DnsCacheEntry) list.get(0)).address()) == null)) {
                        authoritativeNameServer.update(dnsNameResolver.newRedirectServerAddress(address));
                        int i10 = 1;
                        while (i10 < list.size()) {
                            InetAddress address2 = ((DnsCacheEntry) list.get(i10)).address();
                            AuthoritativeNameServer authoritativeNameServer2 = new AuthoritativeNameServer(authoritativeNameServer);
                            authoritativeNameServer2.next = authoritativeNameServer.next;
                            authoritativeNameServer.next = authoritativeNameServer2;
                            authoritativeNameServer2.update(dnsNameResolver.newRedirectServerAddress(address2));
                            this.nameServerCount++;
                            i10++;
                            authoritativeNameServer = authoritativeNameServer2;
                        }
                    }
                }
                authoritativeNameServer = authoritativeNameServer.next;
            }
        }

        /* access modifiers changed from: package-private */
        public boolean isEmpty() {
            return this.nameServerCount == 0;
        }
    }

    private final class CombinedDnsServerAddressStream implements DnsServerAddressStream {
        private final DnsServerAddressStream originalStream;
        private final InetSocketAddress replaced;
        private Iterator<InetAddress> resolved;
        private final List<InetAddress> resolvedAddresses;

        CombinedDnsServerAddressStream(InetSocketAddress inetSocketAddress, List<InetAddress> list, DnsServerAddressStream dnsServerAddressStream) {
            this.replaced = inetSocketAddress;
            this.resolvedAddresses = list;
            this.originalStream = dnsServerAddressStream;
            this.resolved = list.iterator();
        }

        private InetSocketAddress nextResolved0() {
            return DnsResolveContext.this.parent.newRedirectServerAddress(this.resolved.next());
        }

        public DnsServerAddressStream duplicate() {
            return new CombinedDnsServerAddressStream(this.replaced, this.resolvedAddresses, this.originalStream.duplicate());
        }

        public InetSocketAddress next() {
            if (this.resolved.hasNext()) {
                return nextResolved0();
            }
            InetSocketAddress next = this.originalStream.next();
            if (!next.equals(this.replaced)) {
                return next;
            }
            this.resolved = this.resolvedAddresses.iterator();
            return nextResolved0();
        }

        public int size() {
            return (this.originalStream.size() + this.resolvedAddresses.size()) - 1;
        }
    }

    private static final class DnsAddressStreamList extends AbstractList<InetSocketAddress> {
        private List<InetSocketAddress> addresses;
        /* access modifiers changed from: private */
        public final DnsServerAddressStream duplicate;

        DnsAddressStreamList(DnsServerAddressStream dnsServerAddressStream) {
            this.duplicate = dnsServerAddressStream.duplicate();
        }

        public InetSocketAddress get(int i10) {
            if (this.addresses == null) {
                DnsServerAddressStream duplicate2 = this.duplicate.duplicate();
                this.addresses = new ArrayList(size());
                for (int i11 = 0; i11 < duplicate2.size(); i11++) {
                    this.addresses.add(duplicate2.next());
                }
            }
            return this.addresses.get(i10);
        }

        public Iterator<InetSocketAddress> iterator() {
            return new Iterator<InetSocketAddress>() {

                /* renamed from: i  reason: collision with root package name */
                private int f87917i;
                private final DnsServerAddressStream stream;

                {
                    this.stream = DnsAddressStreamList.this.duplicate.duplicate();
                }

                public boolean hasNext() {
                    return this.f87917i < this.stream.size();
                }

                public InetSocketAddress next() {
                    if (hasNext()) {
                        this.f87917i++;
                        return this.stream.next();
                    }
                    throw new NoSuchElementException();
                }

                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }

        public int size() {
            return this.duplicate.size();
        }
    }

    static final class DnsResolveContextException extends RuntimeException {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final long serialVersionUID = 1209303419266433003L;

        private DnsResolveContextException(String str) {
            super(str);
        }

        @SuppressJava6Requirement(reason = "uses Java 7+ Exception.<init>(String, Throwable, boolean, boolean) but is guarded by version checks")
        private DnsResolveContextException(String str, boolean z10) {
            super(str, (Throwable) null, false, true);
        }

        static DnsResolveContextException newStatic(String str, Class<?> cls, String str2) {
            return (DnsResolveContextException) ThrowableUtil.unknownStackTrace(PlatformDependent.javaVersion() >= 7 ? new DnsResolveContextException(str, true) : new DnsResolveContextException(str), cls, str2);
        }

        public Throwable fillInStackTrace() {
            return this;
        }
    }

    private static final class RedirectAuthoritativeDnsServerCache implements AuthoritativeDnsServerCache {
        private final AuthoritativeDnsServerCache wrapped;

        RedirectAuthoritativeDnsServerCache(AuthoritativeDnsServerCache authoritativeDnsServerCache) {
            this.wrapped = authoritativeDnsServerCache;
        }

        public void cache(String str, InetSocketAddress inetSocketAddress, long j10, EventLoop eventLoop) {
            this.wrapped.cache(str, inetSocketAddress, j10, eventLoop);
        }

        public void clear() {
            this.wrapped.clear();
        }

        public boolean clear(String str) {
            return this.wrapped.clear(str);
        }

        public DnsServerAddressStream get(String str) {
            return null;
        }
    }

    private static final class SearchDomainUnknownHostException extends UnknownHostException {
        private static final long serialVersionUID = -8573510133644997085L;

        SearchDomainUnknownHostException(Throwable th2, String str, DnsRecordType[] dnsRecordTypeArr, String[] strArr) {
            super("Failed to resolve '" + str + "' " + Arrays.toString(dnsRecordTypeArr) + " and search domain query for configured domains failed as well: " + Arrays.toString(strArr));
            setStackTrace(th2.getStackTrace());
            initCause(th2.getCause());
        }

        public Throwable fillInStackTrace() {
            return this;
        }
    }

    static {
        Class<DnsResolveContext> cls = DnsResolveContext.class;
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) cls);
        logger = instance;
        if (instance.isDebugEnabled()) {
            instance.debug("-D{}: {}", PROP_TRY_FINAL_CNAME_ON_ADDRESS_LOOKUPS, Boolean.valueOf(TRY_FINAL_CNAME_ON_ADDRESS_LOOKUPS));
        }
        NXDOMAIN_QUERY_FAILED_EXCEPTION = DnsResolveContextException.newStatic("No answer found and NXDOMAIN response code returned", cls, "onResponse(..)");
        CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION = DnsResolveContextException.newStatic("No matching CNAME record found", cls, "onResponseCNAME(..)");
        NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION = DnsResolveContextException.newStatic("No matching record type found", cls, "onResponseAorAAAA(..)");
        UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION = DnsResolveContextException.newStatic("Response type was unrecognized", cls, "onResponse(..)");
        NAME_SERVERS_EXHAUSTED_EXCEPTION = DnsResolveContextException.newStatic("No name servers returned an answer", cls, "tryToFinishResolve(..)");
        SERVFAIL_QUERY_FAILED_EXCEPTION = DnsErrorCauseException.newStatic("Query failed with SERVFAIL", DnsResponseCode.SERVFAIL, cls, "onResponse(..)");
        NXDOMAIN_CAUSE_QUERY_FAILED_EXCEPTION = DnsErrorCauseException.newStatic("Query failed with NXDOMAIN", DnsResponseCode.NXDOMAIN, cls, "onResponse(..)");
    }

    DnsResolveContext(DnsNameResolver dnsNameResolver, Channel channel2, Future<? extends Channel> future, Promise<?> promise, String str, int i10, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i11) {
        this.parent = dnsNameResolver;
        this.channel = channel2;
        this.channelReadyFuture = future;
        this.originalPromise = promise;
        this.hostname = str;
        this.dnsClass = i10;
        this.expectedTypes = dnsRecordTypeArr;
        this.additionals = dnsRecordArr;
        this.nameServerAddrs = (DnsServerAddressStream) ObjectUtil.checkNotNull(dnsServerAddressStream, "nameServerAddrs");
        this.allowedQueries = i11;
    }

    private static Map<String, String> buildAliasMap(DnsResponse dnsResponse, DnsCnameCache dnsCnameCache, EventLoop eventLoop) {
        String decodeDomainName;
        int count = dnsResponse.count(DnsSection.ANSWER);
        HashMap hashMap = null;
        for (int i10 = 0; i10 < count; i10++) {
            DnsRecord recordAt = dnsResponse.recordAt(DnsSection.ANSWER, i10);
            if (recordAt.type() == DnsRecordType.CNAME && (recordAt instanceof DnsRawRecord) && (decodeDomainName = decodeDomainName(((ByteBufHolder) recordAt).content())) != null) {
                if (hashMap == null) {
                    hashMap = new HashMap(Math.min(8, count));
                }
                String name = recordAt.name();
                Locale locale = Locale.US;
                String lowerCase = name.toLowerCase(locale);
                String lowerCase2 = decodeDomainName.toLowerCase(locale);
                String hostnameWithDot = hostnameWithDot(lowerCase);
                String hostnameWithDot2 = hostnameWithDot(lowerCase2);
                if (!hostnameWithDot.equalsIgnoreCase(hostnameWithDot2)) {
                    dnsCnameCache.cache(hostnameWithDot, hostnameWithDot2, recordAt.timeToLive(), eventLoop);
                    hashMap.put(lowerCase, lowerCase2);
                }
            }
        }
        return hashMap != null ? hashMap : Collections.emptyMap();
    }

    private static Throwable cause(DnsResponseCode dnsResponseCode) {
        if (DnsResponseCode.SERVFAIL.intValue() == dnsResponseCode.intValue()) {
            return SERVFAIL_QUERY_FAILED_EXCEPTION;
        }
        if (DnsResponseCode.NXDOMAIN.intValue() == dnsResponseCode.intValue()) {
            return NXDOMAIN_CAUSE_QUERY_FAILED_EXCEPTION;
        }
        return null;
    }

    private static void checkCnameLoop(String str, String str2, String str3) throws UnknownHostException {
        if (str2.equals(str3)) {
            throw new UnknownHostException("CNAME loop detected for '" + str + '\'');
        }
    }

    static String cnameResolveFromCache(DnsCnameCache dnsCnameCache, String str) throws UnknownHostException {
        String str2 = dnsCnameCache.get(hostnameWithDot(str));
        if (str2 == null) {
            return str;
        }
        String str3 = dnsCnameCache.get(hostnameWithDot(str2));
        if (str3 == null) {
            return str2;
        }
        checkCnameLoop(str, str2, str3);
        return cnameResolveFromCacheLoop(dnsCnameCache, str, str2, str3);
    }

    private static String cnameResolveFromCacheLoop(DnsCnameCache dnsCnameCache, String str, String str2, String str3) throws UnknownHostException {
        boolean z10 = false;
        while (true) {
            String str4 = dnsCnameCache.get(hostnameWithDot(str3));
            if (str4 == null) {
                return str3;
            }
            checkCnameLoop(str, str2, str4);
            if (z10) {
                str2 = dnsCnameCache.get(str2);
            }
            z10 = !z10;
            str3 = str4;
        }
    }

    /* JADX INFO: finally extract failed */
    static String decodeDomainName(ByteBuf byteBuf) {
        byteBuf.markReaderIndex();
        try {
            String decodeName = DefaultDnsRecordDecoder.decodeName(byteBuf);
            byteBuf.resetReaderIndex();
            return decodeName;
        } catch (CorruptedFrameException unused) {
            byteBuf.resetReaderIndex();
            return null;
        } catch (Throwable th2) {
            byteBuf.resetReaderIndex();
            throw th2;
        }
    }

    private static AuthoritativeNameServerList extractAuthoritativeNameServers(String str, DnsResponse dnsResponse) {
        int count = dnsResponse.count(DnsSection.AUTHORITY);
        if (count == 0) {
            return null;
        }
        AuthoritativeNameServerList authoritativeNameServerList = new AuthoritativeNameServerList(str);
        for (int i10 = 0; i10 < count; i10++) {
            authoritativeNameServerList.add(dnsResponse.recordAt(DnsSection.AUTHORITY, i10));
        }
        if (authoritativeNameServerList.isEmpty()) {
            return null;
        }
        return authoritativeNameServerList;
    }

    private void finishResolve(Promise<List<T>> promise, Throwable th2) {
        if (!this.completeEarly && !this.queriesInProgress.isEmpty()) {
            Iterator<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> it2 = this.queriesInProgress.iterator();
            while (it2.hasNext()) {
                it2.remove();
                it2.next().cancel(false);
            }
        }
        if (this.finalResult == null) {
            int maxQueriesPerResolve = this.parent.maxQueriesPerResolve();
            int i10 = maxQueriesPerResolve - this.allowedQueries;
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("Failed to resolve '");
            sb2.append(this.hostname);
            sb2.append("' ");
            sb2.append(Arrays.toString(this.expectedTypes));
            if (i10 > 1) {
                if (i10 < maxQueriesPerResolve) {
                    sb2.append(" after ");
                    sb2.append(i10);
                    sb2.append(" queries ");
                } else {
                    sb2.append(". Exceeded max queries per resolve ");
                    sb2.append(maxQueriesPerResolve);
                    sb2.append(' ');
                }
            }
            UnknownHostException unknownHostException = new UnknownHostException(sb2.toString());
            if (th2 == null) {
                cache(this.hostname, this.additionals, unknownHostException);
            } else {
                unknownHostException.initCause(th2);
            }
            promise.tryFailure(unknownHostException);
        } else if (!promise.isDone()) {
            List<T> filterResults = filterResults(this.finalResult);
            this.finalResult = Collections.emptyList();
            if (!DnsNameResolver.trySuccess(promise, filterResults)) {
                for (T safeRelease : filterResults) {
                    ReferenceCountUtil.safeRelease(safeRelease);
                }
            }
        }
    }

    private void followCname(DnsQuestion dnsQuestion, String str, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        try {
            String cnameResolveFromCache = cnameResolveFromCache(cnameCache(), str);
            DnsServerAddressStream nameServers = getNameServers(cnameResolveFromCache);
            DefaultDnsQuestion defaultDnsQuestion = new DefaultDnsQuestion(cnameResolveFromCache, dnsQuestion.type(), this.dnsClass);
            query(nameServers, 0, defaultDnsQuestion, dnsQueryLifecycleObserver.queryCNAMEd(defaultDnsQuestion), true, promise, (Throwable) null);
        } catch (Throwable th2) {
            dnsQueryLifecycleObserver.queryFailed(th2);
            PlatformDependent.throwException(th2);
        }
    }

    private DnsServerAddressStream getNameServers(String str) {
        DnsServerAddressStream nameServersFromCache = getNameServersFromCache(str);
        return nameServersFromCache == null ? str.equals(this.hostname) ? this.nameServerAddrs.duplicate() : this.parent.newNameServerAddressStream(str) : nameServersFromCache;
    }

    private DnsServerAddressStream getNameServersFromCache(String str) {
        DnsServerAddressStream dnsServerAddressStream;
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (str.charAt(length - 1) != '.') {
            str = str + b.f17338h;
        }
        int indexOf = str.indexOf(46);
        if (indexOf == str.length() - 1) {
            return null;
        }
        do {
            str = str.substring(indexOf + 1);
            indexOf = str.indexOf(46);
            if (indexOf <= 0 || indexOf == str.length() - 1) {
                return null;
            }
            dnsServerAddressStream = authoritativeDnsServerCache().get(str);
        } while (dnsServerAddressStream == null);
        return dnsServerAddressStream;
    }

    private boolean handleRedirect(DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        AuthoritativeNameServerList extractAuthoritativeNameServers;
        DnsResponse content = addressedEnvelope.content();
        if (content.count(DnsSection.ANSWER) == 0 && (extractAuthoritativeNameServers = extractAuthoritativeNameServers(dnsQuestion.name(), content)) != null) {
            int count = content.count(DnsSection.ADDITIONAL);
            AuthoritativeDnsServerCache authoritativeDnsServerCache = authoritativeDnsServerCache();
            for (int i10 = 0; i10 < count; i10++) {
                DnsRecord recordAt = content.recordAt(DnsSection.ADDITIONAL, i10);
                if ((recordAt.type() != DnsRecordType.A || this.parent.supportsARecords()) && (recordAt.type() != DnsRecordType.AAAA || this.parent.supportsAAAARecords())) {
                    extractAuthoritativeNameServers.handleWithAdditional(this.parent, recordAt, authoritativeDnsServerCache);
                }
            }
            extractAuthoritativeNameServers.handleWithoutAdditionals(this.parent, resolveCache(), authoritativeDnsServerCache);
            DnsServerAddressStream newRedirectDnsServerStream = this.parent.newRedirectDnsServerStream(dnsQuestion.name(), extractAuthoritativeNameServers.addressList());
            if (newRedirectDnsServerStream != null) {
                query(newRedirectDnsServerStream, 0, dnsQuestion, dnsQueryLifecycleObserver.queryRedirected(new DnsAddressStreamList(newRedirectDnsServerStream)), true, promise, (Throwable) null);
                return true;
            }
        }
        return false;
    }

    private boolean hasNDots() {
        int i10 = 0;
        for (int length = this.hostname.length() - 1; length >= 0; length--) {
            if (this.hostname.charAt(length) == '.' && (i10 = i10 + 1) >= this.parent.ndots()) {
                return true;
            }
        }
        return false;
    }

    private static String hostnameWithDot(String str) {
        if (StringUtil.endsWith(str, '.')) {
            return str;
        }
        return str + '.';
    }

    /* access modifiers changed from: private */
    public void internalResolve(String str, Promise<List<T>> promise) {
        try {
            String cnameResolveFromCache = cnameResolveFromCache(cnameCache(), str);
            try {
                DnsServerAddressStream nameServers = getNameServers(cnameResolveFromCache);
                int length = this.expectedTypes.length - 1;
                int i10 = 0;
                while (i10 < length) {
                    if (query(cnameResolveFromCache, this.expectedTypes[i10], nameServers.duplicate(), false, promise)) {
                        i10++;
                    } else {
                        return;
                    }
                }
                query(cnameResolveFromCache, this.expectedTypes[length], nameServers, false, promise);
                this.channel.flush();
            } finally {
                this.channel.flush();
            }
        } catch (Throwable th2) {
            promise.tryFailure(th2);
        }
    }

    /* access modifiers changed from: private */
    public DnsQueryLifecycleObserver newDnsQueryLifecycleObserver(DnsQuestion dnsQuestion) {
        return this.parent.dnsQueryLifecycleObserverFactory().newDnsQueryLifecycleObserver(dnsQuestion);
    }

    /* JADX WARNING: Removed duplicated region for block: B:64:0x01a6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void onExpectedResponse(io.netty.handler.codec.dns.DnsQuestion r23, io.netty.channel.AddressedEnvelope<io.netty.handler.codec.dns.DnsResponse, java.net.InetSocketAddress> r24, io.netty.resolver.dns.DnsQueryLifecycleObserver r25, io.netty.util.concurrent.Promise<java.util.List<T>> r26) {
        /*
            r22 = this;
            r0 = r22
            java.lang.Object r1 = r24.content()
            io.netty.handler.codec.dns.DnsResponse r1 = (io.netty.handler.codec.dns.DnsResponse) r1
            io.netty.resolver.dns.DnsCnameCache r2 = r22.cnameCache()
            io.netty.resolver.dns.DnsNameResolver r3 = r0.parent
            io.netty.channel.EventLoop r3 = r3.executor()
            java.util.Map r2 = buildAliasMap(r1, r2, r3)
            io.netty.handler.codec.dns.DnsSection r3 = io.netty.handler.codec.dns.DnsSection.ANSWER
            int r3 = r1.count(r3)
            boolean r4 = r0.completeEarly
            boolean r5 = r2.isEmpty()
            r6 = 1
            r5 = r5 ^ r6
            r8 = 0
            r9 = 0
        L_0x0026:
            if (r8 >= r3) goto L_0x01b1
            io.netty.handler.codec.dns.DnsSection r10 = io.netty.handler.codec.dns.DnsSection.ANSWER
            io.netty.handler.codec.dns.DnsRecord r10 = r1.recordAt(r10, r8)
            io.netty.handler.codec.dns.DnsRecordType r11 = r10.type()
            io.netty.handler.codec.dns.DnsRecordType[] r12 = r0.expectedTypes
            int r13 = r12.length
            r14 = 0
        L_0x0036:
            if (r14 >= r13) goto L_0x0041
            r15 = r12[r14]
            if (r11 != r15) goto L_0x003e
            r11 = r6
            goto L_0x0042
        L_0x003e:
            int r14 = r14 + 1
            goto L_0x0036
        L_0x0041:
            r11 = 0
        L_0x0042:
            if (r11 != 0) goto L_0x0049
            r21 = r3
        L_0x0046:
            r11 = 0
            goto L_0x01aa
        L_0x0049:
            java.lang.String r11 = r23.name()
            java.util.Locale r12 = java.util.Locale.US
            java.lang.String r11 = r11.toLowerCase(r12)
            java.lang.String r13 = r10.name()
            java.lang.String r12 = r13.toLowerCase(r12)
            boolean r13 = r12.equals(r11)
            r16 = 3
            r17 = 2
            if (r13 != 0) goto L_0x0122
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>(r2)
            r14 = r11
        L_0x006b:
            java.lang.Object r14 = r13.remove(r14)
            java.lang.String r14 = (java.lang.String) r14
            boolean r18 = r12.equals(r14)
            if (r18 == 0) goto L_0x0079
            r5 = 0
            goto L_0x007b
        L_0x0079:
            if (r14 != 0) goto L_0x006b
        L_0x007b:
            if (r14 != 0) goto L_0x011b
            io.netty.resolver.dns.DnsNameResolver r13 = r0.parent
            java.lang.String[] r13 = r13.searchDomains()
            int r15 = r13.length
            r7 = 0
        L_0x0085:
            if (r7 >= r15) goto L_0x00d5
            r6 = r13[r7]
            boolean r20 = r6.isEmpty()
            if (r20 == 0) goto L_0x0094
            r21 = r3
            r20 = r5
            goto L_0x00cd
        L_0x0094:
            int r20 = r6.length()
            r21 = r3
            r19 = 1
            int r3 = r20 + -1
            char r3 = r6.charAt(r3)
            r20 = r5
            r5 = 46
            if (r3 != r5) goto L_0x00b4
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r11)
            r3.append(r6)
            goto L_0x00c2
        L_0x00b4:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r11)
            r3.append(r6)
            r3.append(r5)
        L_0x00c2:
            java.lang.String r3 = r3.toString()
            boolean r3 = r12.equals(r3)
            if (r3 == 0) goto L_0x00cd
            goto L_0x00da
        L_0x00cd:
            int r7 = r7 + 1
            r5 = r20
            r3 = r21
            r6 = 1
            goto L_0x0085
        L_0x00d5:
            r21 = r3
            r20 = r5
            r12 = r14
        L_0x00da:
            if (r12 != 0) goto L_0x011f
            io.netty.util.internal.logging.InternalLogger r3 = logger
            boolean r5 = r3.isDebugEnabled()
            if (r5 == 0) goto L_0x0117
            r5 = 7
            java.lang.Object[] r5 = new java.lang.Object[r5]
            io.netty.channel.Channel r6 = r0.channel
            r7 = 0
            r5[r7] = r6
            java.lang.String r6 = r10.toString()
            r7 = 1
            r5[r7] = r6
            int r6 = r1.id()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r17] = r6
            java.net.SocketAddress r6 = r24.sender()
            r5[r16] = r6
            r6 = 4
            r5[r6] = r11
            r6 = 5
            r5[r6] = r2
            io.netty.resolver.dns.DnsNameResolver r6 = r0.parent
            java.lang.String[] r6 = r6.searchDomains()
            r7 = 6
            r5[r7] = r6
            java.lang.String r6 = "{} Ignoring record {} for [{}: {}] as it contains a different name than the question name [{}]. Cnames: {}, Search domains: {}"
            r3.debug((java.lang.String) r6, (java.lang.Object[]) r5)
        L_0x0117:
            r5 = r20
            goto L_0x0046
        L_0x011b:
            r21 = r3
            r20 = r5
        L_0x011f:
            r5 = r20
            goto L_0x0124
        L_0x0122:
            r21 = r3
        L_0x0124:
            java.lang.String r3 = r0.hostname
            io.netty.handler.codec.dns.DnsRecord[] r6 = r0.additionals
            io.netty.resolver.dns.DnsNameResolver r7 = r0.parent
            io.netty.channel.EventLoop r7 = r7.executor()
            java.lang.Object r3 = r0.convertRecord(r10, r3, r6, r7)
            if (r3 != 0) goto L_0x016b
            io.netty.util.internal.logging.InternalLogger r3 = logger
            boolean r6 = r3.isDebugEnabled()
            if (r6 == 0) goto L_0x0046
            r6 = 6
            java.lang.Object[] r6 = new java.lang.Object[r6]
            io.netty.channel.Channel r7 = r0.channel
            r11 = 0
            r6[r11] = r7
            java.lang.String r7 = r10.toString()
            r10 = 1
            r6[r10] = r7
            int r7 = r1.id()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r17] = r7
            java.net.SocketAddress r7 = r24.sender()
            r6[r16] = r7
            java.lang.String r7 = r0.hostname
            r10 = 4
            r6[r10] = r7
            io.netty.handler.codec.dns.DnsRecord[] r7 = r0.additionals
            r10 = 5
            r6[r10] = r7
            java.lang.String r7 = "{} Ignoring record {} for [{}: {}] as the converted record is null. Hostname [{}], Additionals: {}"
            r3.debug((java.lang.String) r7, (java.lang.Object[]) r6)
            goto L_0x01aa
        L_0x016b:
            r11 = 0
            if (r4 != 0) goto L_0x0172
            boolean r4 = r0.isCompleteEarly(r3)
        L_0x0172:
            boolean r6 = r26.isDone()
            if (r6 != 0) goto L_0x019c
            java.util.List<T> r6 = r0.finalResult
            if (r6 != 0) goto L_0x0189
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = 8
            r6.<init>(r7)
            r0.finalResult = r6
        L_0x0185:
            r6.add(r3)
            goto L_0x019a
        L_0x0189:
            boolean r6 = r22.isDuplicateAllowed()
            if (r6 != 0) goto L_0x0197
            java.util.List<T> r6 = r0.finalResult
            boolean r6 = r6.contains(r3)
            if (r6 != 0) goto L_0x019c
        L_0x0197:
            java.util.List<T> r6 = r0.finalResult
            goto L_0x0185
        L_0x019a:
            r6 = r11
            goto L_0x019d
        L_0x019c:
            r6 = 1
        L_0x019d:
            java.lang.String r7 = r0.hostname
            io.netty.handler.codec.dns.DnsRecord[] r9 = r0.additionals
            r0.cache(r7, r9, r10, r3)
            if (r6 == 0) goto L_0x01a9
            io.netty.util.ReferenceCountUtil.release(r3)
        L_0x01a9:
            r9 = 1
        L_0x01aa:
            int r8 = r8 + 1
            r3 = r21
            r6 = 1
            goto L_0x0026
        L_0x01b1:
            if (r9 == 0) goto L_0x01be
            if (r5 != 0) goto L_0x01be
            if (r4 == 0) goto L_0x01ba
            r1 = 1
            r0.completeEarly = r1
        L_0x01ba:
            r25.querySucceed()
            goto L_0x01dc
        L_0x01be:
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L_0x01cc
            java.lang.RuntimeException r1 = NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION
            r3 = r25
            r3.queryFailed(r1)
            goto L_0x01dc
        L_0x01cc:
            r3 = r25
            r25.querySucceed()
            io.netty.resolver.dns.DnsQueryLifecycleObserver r1 = r22.newDnsQueryLifecycleObserver(r23)
            r3 = r23
            r4 = r26
            r0.onResponseCNAME(r3, r2, r1, r4)
        L_0x01dc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsResolveContext.onExpectedResponse(io.netty.handler.codec.dns.DnsQuestion, io.netty.channel.AddressedEnvelope, io.netty.resolver.dns.DnsQueryLifecycleObserver, io.netty.util.concurrent.Promise):void");
    }

    /* access modifiers changed from: private */
    public void onResponse(DnsServerAddressStream dnsServerAddressStream, int i10, DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        int i11;
        DnsQueryLifecycleObserver newDnsQueryLifecycleObserver;
        boolean z10;
        Throwable cause;
        DnsQuestion dnsQuestion2 = dnsQuestion;
        AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope2 = addressedEnvelope;
        DnsQueryLifecycleObserver dnsQueryLifecycleObserver2 = dnsQueryLifecycleObserver;
        Promise<List<T>> promise2 = promise;
        try {
            DnsResponse content = addressedEnvelope.content();
            DnsResponseCode code = content.code();
            if (code != DnsResponseCode.NOERROR) {
                if (code != DnsResponseCode.NXDOMAIN) {
                    i11 = i10 + 1;
                    newDnsQueryLifecycleObserver = dnsQueryLifecycleObserver2.queryNoAnswer(code);
                    z10 = true;
                    cause = cause(code);
                } else {
                    dnsQueryLifecycleObserver2.queryFailed(NXDOMAIN_QUERY_FAILED_EXCEPTION);
                    if (!content.isAuthoritativeAnswer()) {
                        i11 = i10 + 1;
                        newDnsQueryLifecycleObserver = newDnsQueryLifecycleObserver(dnsQuestion);
                        z10 = true;
                        cause = cause(code);
                    } else {
                        tryToFinishResolve(dnsServerAddressStream, i10, dnsQuestion, dnsQueryLifecycleObserver, promise, NXDOMAIN_CAUSE_QUERY_FAILED_EXCEPTION);
                        ReferenceCountUtil.safeRelease(addressedEnvelope);
                    }
                }
                query(dnsServerAddressStream, i11, dnsQuestion, newDnsQueryLifecycleObserver, z10, promise, cause);
                ReferenceCountUtil.safeRelease(addressedEnvelope);
            } else if (!handleRedirect(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver2, promise2)) {
                DnsRecordType type = dnsQuestion.type();
                if (type == DnsRecordType.CNAME) {
                    onResponseCNAME(dnsQuestion, buildAliasMap(addressedEnvelope.content(), cnameCache(), this.parent.executor()), dnsQueryLifecycleObserver2, promise2);
                    ReferenceCountUtil.safeRelease(addressedEnvelope);
                    return;
                }
                for (DnsRecordType dnsRecordType : this.expectedTypes) {
                    if (type == dnsRecordType) {
                        onExpectedResponse(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver2, promise2);
                        ReferenceCountUtil.safeRelease(addressedEnvelope);
                        return;
                    }
                }
                dnsQueryLifecycleObserver2.queryFailed(UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION);
                ReferenceCountUtil.safeRelease(addressedEnvelope);
            }
        } finally {
            ReferenceCountUtil.safeRelease(addressedEnvelope);
        }
    }

    private void onResponseCNAME(DnsQuestion dnsQuestion, Map<String, String> map, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        String remove;
        String lowerCase = dnsQuestion.name().toLowerCase(Locale.US);
        boolean z10 = false;
        while (!map.isEmpty() && (remove = map.remove(lowerCase)) != null) {
            z10 = true;
            lowerCase = remove;
        }
        if (z10) {
            followCname(dnsQuestion, lowerCase, dnsQueryLifecycleObserver, promise);
        } else {
            dnsQueryLifecycleObserver.queryFailed(CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION);
        }
    }

    /* access modifiers changed from: private */
    public void query(DnsServerAddressStream dnsServerAddressStream, int i10, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, boolean z10, Promise<List<T>> promise, Throwable th2) {
        final long j10;
        final boolean z11;
        if (this.completeEarly) {
            DnsServerAddressStream dnsServerAddressStream2 = dnsServerAddressStream;
            int i11 = i10;
        } else if (i10 >= dnsServerAddressStream.size() || this.allowedQueries == 0 || this.originalPromise.isCancelled() || promise.isCancelled()) {
            DnsServerAddressStream dnsServerAddressStream3 = dnsServerAddressStream;
        } else {
            this.allowedQueries--;
            final InetSocketAddress next = dnsServerAddressStream.next();
            if (next.isUnresolved()) {
                queryUnresolvedNameServer(next, dnsServerAddressStream, i10, dnsQuestion, dnsQueryLifecycleObserver, promise, th2);
                return;
            }
            Promise newPromise = this.channel.eventLoop().newPromise();
            if (dnsServerAddressStream instanceof DnsServerResponseFeedbackAddressStream) {
                z11 = true;
                j10 = System.nanoTime();
            } else {
                j10 = -1;
                z11 = false;
            }
            Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> doQuery = this.parent.doQuery(this.channel, this.channelReadyFuture, next, dnsQuestion, dnsQueryLifecycleObserver, this.additionals, z10, newPromise);
            this.queriesInProgress.add(doQuery);
            final Promise<List<T>> promise2 = promise;
            final DnsQueryLifecycleObserver dnsQueryLifecycleObserver2 = dnsQueryLifecycleObserver;
            final DnsServerAddressStream dnsServerAddressStream4 = dnsServerAddressStream;
            final int i12 = i10;
            final DnsQuestion dnsQuestion2 = dnsQuestion;
            doQuery.addListener(new a<AddressedEnvelope<DnsResponse, InetSocketAddress>>() {
                public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) {
                    DnsResolveContext.this.queriesInProgress.remove(future);
                    if (promise2.isDone() || future.isCancelled()) {
                        dnsQueryLifecycleObserver2.queryCancelled(DnsResolveContext.this.allowedQueries);
                        AddressedEnvelope now = future.getNow();
                        if (now != null) {
                            now.release();
                            return;
                        }
                        return;
                    }
                    Throwable cause = future.cause();
                    if (cause == null) {
                        try {
                            if (z11) {
                                ((DnsServerResponseFeedbackAddressStream) dnsServerAddressStream4).feedbackSuccess(next, System.nanoTime() - j10);
                            }
                            DnsResolveContext.this.onResponse(dnsServerAddressStream4, i12, dnsQuestion2, future.getNow(), dnsQueryLifecycleObserver2, promise2);
                        } catch (Throwable th2) {
                            DnsResolveContext.this.tryToFinishResolve(dnsServerAddressStream4, i12, dnsQuestion2, NoopDnsQueryLifecycleObserver.INSTANCE, promise2, cause);
                            throw th2;
                        }
                    } else {
                        if (z11) {
                            ((DnsServerResponseFeedbackAddressStream) dnsServerAddressStream4).feedbackFailure(next, cause, System.nanoTime() - j10);
                        }
                        dnsQueryLifecycleObserver2.queryFailed(cause);
                        DnsResolveContext dnsResolveContext = DnsResolveContext.this;
                        DnsQuestion dnsQuestion = dnsQuestion2;
                        dnsResolveContext.query(dnsServerAddressStream4, i12 + 1, dnsQuestion, dnsResolveContext.newDnsQueryLifecycleObserver(dnsQuestion), true, promise2, cause);
                    }
                    DnsResolveContext.this.tryToFinishResolve(dnsServerAddressStream4, i12, dnsQuestion2, NoopDnsQueryLifecycleObserver.INSTANCE, promise2, cause);
                }
            });
            return;
        }
        tryToFinishResolve(dnsServerAddressStream, i10, dnsQuestion, dnsQueryLifecycleObserver, promise, th2);
    }

    private boolean query(String str, DnsRecordType dnsRecordType, DnsServerAddressStream dnsServerAddressStream, boolean z10, Promise<List<T>> promise) {
        try {
            DefaultDnsQuestion defaultDnsQuestion = new DefaultDnsQuestion(str, dnsRecordType, this.dnsClass);
            query(dnsServerAddressStream, 0, defaultDnsQuestion, newDnsQueryLifecycleObserver(defaultDnsQuestion), z10, promise, (Throwable) null);
            return true;
        } catch (Throwable th2) {
            promise.tryFailure(new IllegalArgumentException("Unable to create DNS Question for: [" + str + ", " + dnsRecordType + ']', th2));
            return false;
        }
    }

    private void queryUnresolvedNameServer(InetSocketAddress inetSocketAddress, DnsServerAddressStream dnsServerAddressStream, int i10, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise, Throwable th2) {
        String hostString = PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
        final Future newSucceededFuture = this.parent.executor().newSucceededFuture(null);
        this.queriesInProgress.add(newSucceededFuture);
        Promise newPromise = this.parent.executor().newPromise();
        final InetSocketAddress inetSocketAddress2 = inetSocketAddress;
        final DnsServerAddressStream dnsServerAddressStream2 = dnsServerAddressStream;
        final int i11 = i10;
        final DnsQuestion dnsQuestion2 = dnsQuestion;
        final DnsQueryLifecycleObserver dnsQueryLifecycleObserver2 = dnsQueryLifecycleObserver;
        final Promise<List<T>> promise2 = promise;
        final Throwable th3 = th2;
        newPromise.addListener(new a<List<InetAddress>>() {
            public void operationComplete(Future<List<InetAddress>> future) {
                DnsResolveContext.this.queriesInProgress.remove(newSucceededFuture);
                if (future.isSuccess()) {
                    DnsResolveContext.this.query(new CombinedDnsServerAddressStream(inetSocketAddress2, future.getNow(), dnsServerAddressStream2), i11, dnsQuestion2, dnsQueryLifecycleObserver2, true, promise2, th3);
                    return;
                }
                DnsResolveContext.this.query(dnsServerAddressStream2, i11 + 1, dnsQuestion2, dnsQueryLifecycleObserver2, true, promise2, th3);
            }
        });
        DnsCache resolveCache = resolveCache();
        if (!DnsNameResolver.doResolveAllCached(hostString, this.additionals, newPromise, resolveCache, this.parent.resolvedInternetProtocolFamiliesUnsafe())) {
            DnsNameResolver dnsNameResolver = this.parent;
            Promise promise3 = newPromise;
            new DnsAddressResolveContext(dnsNameResolver, this.channel, this.channelReadyFuture, this.originalPromise, hostString, this.additionals, dnsNameResolver.newNameServerAddressStream(hostString), this.allowedQueries, resolveCache, redirectAuthoritativeDnsServerCache(authoritativeDnsServerCache()), false).resolve(promise3);
        }
    }

    private static AuthoritativeDnsServerCache redirectAuthoritativeDnsServerCache(AuthoritativeDnsServerCache authoritativeDnsServerCache) {
        return authoritativeDnsServerCache instanceof RedirectAuthoritativeDnsServerCache ? authoritativeDnsServerCache : new RedirectAuthoritativeDnsServerCache(authoritativeDnsServerCache);
    }

    /* access modifiers changed from: private */
    public void tryToFinishResolve(DnsServerAddressStream dnsServerAddressStream, int i10, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise, Throwable th2) {
        boolean z10;
        DnsQueryLifecycleObserver dnsQueryLifecycleObserver2;
        DnsQuestion dnsQuestion2;
        DnsServerAddressStream dnsServerAddressStream2;
        DnsResolveContext dnsResolveContext;
        if (this.completeEarly || this.queriesInProgress.isEmpty()) {
            if (this.finalResult != null) {
                dnsQueryLifecycleObserver.queryCancelled(this.allowedQueries);
            } else if (i10 < dnsServerAddressStream.size()) {
                int i11 = 1 + i10;
                if (dnsQueryLifecycleObserver == NoopDnsQueryLifecycleObserver.INSTANCE) {
                    dnsQueryLifecycleObserver2 = newDnsQueryLifecycleObserver(dnsQuestion);
                    z10 = true;
                    dnsResolveContext = this;
                    dnsServerAddressStream2 = dnsServerAddressStream;
                    dnsQuestion2 = dnsQuestion;
                } else {
                    z10 = true;
                    dnsResolveContext = this;
                    dnsServerAddressStream2 = dnsServerAddressStream;
                    dnsQuestion2 = dnsQuestion;
                    dnsQueryLifecycleObserver2 = dnsQueryLifecycleObserver;
                }
                dnsResolveContext.query(dnsServerAddressStream2, i11, dnsQuestion2, dnsQueryLifecycleObserver2, z10, promise, th2);
                return;
            } else {
                dnsQueryLifecycleObserver.queryFailed(NAME_SERVERS_EXHAUSTED_EXCEPTION);
                if (TRY_FINAL_CNAME_ON_ADDRESS_LOOKUPS) {
                    boolean z11 = th2 == NXDOMAIN_CAUSE_QUERY_FAILED_EXCEPTION || th2 == SERVFAIL_QUERY_FAILED_EXCEPTION;
                    if ((th2 == null || z11) && !this.triedCNAME && (dnsQuestion.type() == DnsRecordType.A || dnsQuestion.type() == DnsRecordType.AAAA)) {
                        this.triedCNAME = true;
                        String str = this.hostname;
                        query(str, DnsRecordType.CNAME, getNameServers(str), true, promise);
                        return;
                    }
                }
            }
            finishResolve(promise, th2);
            return;
        }
        dnsQueryLifecycleObserver.queryCancelled(this.allowedQueries);
    }

    /* access modifiers changed from: package-private */
    public AuthoritativeDnsServerCache authoritativeDnsServerCache() {
        return this.parent.authoritativeDnsServerCache();
    }

    /* access modifiers changed from: package-private */
    public abstract void cache(String str, DnsRecord[] dnsRecordArr, DnsRecord dnsRecord, T t10);

    /* access modifiers changed from: package-private */
    public abstract void cache(String str, DnsRecord[] dnsRecordArr, UnknownHostException unknownHostException);

    /* access modifiers changed from: package-private */
    public Channel channel() {
        return this.channel;
    }

    /* access modifiers changed from: package-private */
    public DnsCnameCache cnameCache() {
        return this.parent.cnameCache();
    }

    /* access modifiers changed from: package-private */
    public abstract T convertRecord(DnsRecord dnsRecord, String str, DnsRecord[] dnsRecordArr, EventLoop eventLoop);

    /* access modifiers changed from: package-private */
    public void doSearchDomainQuery(String str, Promise<List<T>> promise) {
        DnsNameResolver dnsNameResolver = this.parent;
        newResolverContext(dnsNameResolver, this.channel, this.channelReadyFuture, this.originalPromise, str, this.dnsClass, this.expectedTypes, this.additionals, this.nameServerAddrs, dnsNameResolver.maxQueriesPerResolve()).internalResolve(str, promise);
    }

    /* access modifiers changed from: package-private */
    public abstract List<T> filterResults(List<T> list);

    /* access modifiers changed from: package-private */
    public abstract boolean isCompleteEarly(T t10);

    /* access modifiers changed from: package-private */
    public abstract boolean isDuplicateAllowed();

    /* access modifiers changed from: package-private */
    public abstract DnsResolveContext<T> newResolverContext(DnsNameResolver dnsNameResolver, Channel channel2, Future<? extends Channel> future, Promise<?> promise, String str, int i10, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i11);

    /* access modifiers changed from: package-private */
    public void resolve(Promise<List<T>> promise) {
        String str;
        String[] searchDomains = this.parent.searchDomains();
        if (searchDomains.length == 0 || this.parent.ndots() == 0 || StringUtil.endsWith(this.hostname, '.')) {
            internalResolve(this.hostname, promise);
            return;
        }
        boolean hasNDots = hasNDots();
        if (hasNDots) {
            str = this.hostname;
        } else {
            str = this.hostname + '.' + searchDomains[0];
        }
        Promise newPromise = this.parent.executor().newPromise();
        newPromise.addListener(new a<List<T>>(hasNDots ^ true ? 1 : 0, promise, searchDomains, hasNDots) {
            private int searchDomainIdx;
            final /* synthetic */ int val$initialSearchDomainIdx;
            final /* synthetic */ Promise val$promise;
            final /* synthetic */ String[] val$searchDomains;
            final /* synthetic */ boolean val$startWithoutSearchDomain;

            {
                this.val$initialSearchDomainIdx = r2;
                this.val$promise = r3;
                this.val$searchDomains = r4;
                this.val$startWithoutSearchDomain = r5;
                this.searchDomainIdx = r2;
            }

            public void operationComplete(Future<List<T>> future) {
                Promise promise;
                SearchDomainUnknownHostException searchDomainUnknownHostException;
                Throwable cause = future.cause();
                if (cause == null) {
                    List<Object> now = future.getNow();
                    if (!this.val$promise.trySuccess(now)) {
                        for (Object safeRelease : now) {
                            ReferenceCountUtil.safeRelease(safeRelease);
                        }
                        return;
                    }
                    return;
                }
                if (DnsNameResolver.isTransportOrTimeoutError(cause)) {
                    promise = this.val$promise;
                    searchDomainUnknownHostException = new SearchDomainUnknownHostException(cause, DnsResolveContext.this.hostname, DnsResolveContext.this.expectedTypes, this.val$searchDomains);
                } else if (this.searchDomainIdx < this.val$searchDomains.length) {
                    Promise newPromise = DnsResolveContext.this.parent.executor().newPromise();
                    newPromise.addListener(this);
                    DnsResolveContext dnsResolveContext = DnsResolveContext.this;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(DnsResolveContext.this.hostname);
                    sb2.append('.');
                    String[] strArr = this.val$searchDomains;
                    int i10 = this.searchDomainIdx;
                    this.searchDomainIdx = i10 + 1;
                    sb2.append(strArr[i10]);
                    dnsResolveContext.doSearchDomainQuery(sb2.toString(), newPromise);
                    return;
                } else if (!this.val$startWithoutSearchDomain) {
                    DnsResolveContext dnsResolveContext2 = DnsResolveContext.this;
                    dnsResolveContext2.internalResolve(dnsResolveContext2.hostname, this.val$promise);
                    return;
                } else {
                    promise = this.val$promise;
                    searchDomainUnknownHostException = new SearchDomainUnknownHostException(cause, DnsResolveContext.this.hostname, DnsResolveContext.this.expectedTypes, this.val$searchDomains);
                }
                promise.tryFailure(searchDomainUnknownHostException);
            }
        });
        doSearchDomainQuery(str, newPromise);
    }

    /* access modifiers changed from: package-private */
    public DnsCache resolveCache() {
        return this.parent.resolveCache();
    }
}

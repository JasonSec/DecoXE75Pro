package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public final class DnsServerAddressStreamProviders {
    private static final InternalLogger LOGGER;
    private static final String MACOS_PROVIDER_CLASS_NAME = "io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider";
    private static final Constructor<? extends DnsServerAddressStreamProvider> STREAM_PROVIDER_CONSTRUCTOR;

    private static final class DefaultProviderHolder {
        static final DnsServerAddressStreamProvider DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER = new DnsServerAddressStreamProvider() {
            private volatile DnsServerAddressStreamProvider currentProvider = provider();
            private final AtomicLong lastRefresh = new AtomicLong(System.nanoTime());

            private DnsServerAddressStreamProvider provider() {
                return PlatformDependent.isWindows() ? DefaultDnsServerAddressStreamProvider.INSTANCE : UnixResolverDnsServerAddressStreamProvider.parseSilently();
            }

            public DnsServerAddressStream nameServerAddressStream(String str) {
                long j10 = this.lastRefresh.get();
                DnsServerAddressStreamProvider dnsServerAddressStreamProvider = this.currentProvider;
                if (System.nanoTime() - j10 > DefaultProviderHolder.REFRESH_INTERVAL && this.lastRefresh.compareAndSet(j10, System.nanoTime())) {
                    dnsServerAddressStreamProvider = provider();
                    this.currentProvider = dnsServerAddressStreamProvider;
                }
                return dnsServerAddressStreamProvider.nameServerAddressStream(str);
            }
        };
        /* access modifiers changed from: private */
        public static final long REFRESH_INTERVAL = TimeUnit.MINUTES.toNanos(5);

        private DefaultProviderHolder() {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        r2 = LOGGER;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003f, code lost:
        if (r2.isDebugEnabled() != false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0041, code lost:
        r4 = "Unable to load {}, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'";
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0043, code lost:
        r2.error(r4, MACOS_PROVIDER_CLASS_NAME, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0047, code lost:
        r4 = r1.getCause();
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        if (r4 != null) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004d, code lost:
        r1 = r1.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0051, code lost:
        r4 = "Unable to load {}, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'. Use DEBUG level to see the full stack: {}";
        r1 = r1.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        r3 = r2;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038 A[ExcHandler: all (r1v3 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:2:0x0011] */
    static {
        /*
            java.lang.String r0 = "io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider"
            java.lang.Class<io.netty.resolver.dns.DnsServerAddressStreamProviders> r1 = io.netty.resolver.dns.DnsServerAddressStreamProviders.class
            io.netty.util.internal.logging.InternalLogger r1 = io.netty.util.internal.logging.InternalLoggerFactory.getInstance((java.lang.Class<?>) r1)
            LOGGER = r1
            boolean r2 = io.netty.util.internal.PlatformDependent.isOsx()
            r3 = 0
            if (r2 == 0) goto L_0x005f
            io.netty.resolver.dns.DnsServerAddressStreamProviders$1 r2 = new io.netty.resolver.dns.DnsServerAddressStreamProviders$1     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
            r2.<init>()     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
            java.lang.Object r2 = java.security.AccessController.doPrivileged(r2)     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
            boolean r4 = r2 instanceof java.lang.Class     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
            if (r4 == 0) goto L_0x0035
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch:{ ClassNotFoundException -> 0x0033, all -> 0x0038 }
            r2.newInstance(r4)     // Catch:{ ClassNotFoundException -> 0x0033, all -> 0x0038 }
            java.lang.String r4 = "{}: available"
            r1.debug((java.lang.String) r4, (java.lang.Object) r0)     // Catch:{ ClassNotFoundException -> 0x0033, all -> 0x0038 }
            r3 = r2
            goto L_0x005f
        L_0x0033:
            r3 = r2
            goto L_0x0058
        L_0x0035:
            java.lang.Throwable r2 = (java.lang.Throwable) r2     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
            throw r2     // Catch:{ ClassNotFoundException -> 0x0058, all -> 0x0038 }
        L_0x0038:
            r1 = move-exception
            io.netty.util.internal.logging.InternalLogger r2 = LOGGER
            boolean r4 = r2.isDebugEnabled()
            if (r4 == 0) goto L_0x0047
            java.lang.String r4 = "Unable to load {}, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'"
        L_0x0043:
            r2.error(r4, r0, r1)
            goto L_0x005f
        L_0x0047:
            java.lang.Throwable r4 = r1.getCause()
            if (r4 == 0) goto L_0x0051
            java.lang.Throwable r1 = r1.getCause()
        L_0x0051:
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "Unable to load {}, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'. Use DEBUG level to see the full stack: {}"
            goto L_0x0043
        L_0x0058:
            io.netty.util.internal.logging.InternalLogger r1 = LOGGER
            java.lang.String r2 = "Can not find {} in the classpath, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'"
            r1.warn((java.lang.String) r2, (java.lang.Object) r0)
        L_0x005f:
            STREAM_PROVIDER_CONSTRUCTOR = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.resolver.dns.DnsServerAddressStreamProviders.<clinit>():void");
    }

    private DnsServerAddressStreamProviders() {
    }

    public static DnsServerAddressStreamProvider platformDefault() {
        Constructor<? extends DnsServerAddressStreamProvider> constructor = STREAM_PROVIDER_CONSTRUCTOR;
        if (constructor != null) {
            try {
                return (DnsServerAddressStreamProvider) constructor.newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            }
        }
        return unixDefault();
    }

    public static DnsServerAddressStreamProvider unixDefault() {
        return DefaultProviderHolder.DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER;
    }
}

package io.netty.resolver.dns;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import io.netty.util.NetUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.Inet6Address;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DefaultDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
    private static final String DEFAULT_FALLBACK_SERVER_PROPERTY = "io.netty.resolver.dns.defaultNameServerFallback";
    private static final DnsServerAddresses DEFAULT_NAME_SERVERS;
    private static final List<InetSocketAddress> DEFAULT_NAME_SERVER_LIST;
    static final int DNS_PORT = 53;
    public static final DefaultDnsServerAddressStreamProvider INSTANCE = new DefaultDnsServerAddressStreamProvider();
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DefaultDnsServerAddressStreamProvider.class);

    static {
        ArrayList arrayList = new ArrayList(2);
        if (!PlatformDependent.isAndroid()) {
            if (!PlatformDependent.isWindows()) {
                try {
                    arrayList.addAll(ResolvConf.system().getNameservers());
                } catch (IllegalStateException e10) {
                    InternalLogger internalLogger = logger;
                    if (internalLogger.isDebugEnabled()) {
                        internalLogger.info("Failed to get name servers from /etc/resolv.conf; will fall back to JNDI", (Throwable) e10);
                    } else {
                        internalLogger.info("Failed to get name servers from /etc/resolv.conf; will fall back to JNDI");
                    }
                }
            }
            DirContextUtils.addNameServers(arrayList, 53);
        }
        int i10 = 0;
        if (PlatformDependent.javaVersion() < 9 && arrayList.isEmpty()) {
            try {
                Class<?> cls = Class.forName("sun.net.dns.ResolverConfiguration");
                for (String str : (List) cls.getMethod("nameservers", new Class[0]).invoke(cls.getMethod("open", new Class[0]).invoke((Object) null, new Object[0]), new Object[0])) {
                    if (str != null) {
                        arrayList.add(new InetSocketAddress(SocketUtils.addressByName(str), 53));
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (!arrayList.isEmpty()) {
            InternalLogger internalLogger2 = logger;
            if (internalLogger2.isDebugEnabled()) {
                internalLogger2.debug("Default DNS servers: {} (sun.net.dns.ResolverConfiguration)", (Object) arrayList);
            }
        } else {
            String str2 = SystemPropertyUtil.get(DEFAULT_FALLBACK_SERVER_PROPERTY, (String) null);
            if (str2 != null) {
                String[] split = str2.split(AppInfo.f17638o);
                int length = split.length;
                while (i10 < length) {
                    String str3 = split[i10];
                    String trim = str3.trim();
                    if (NetUtil.isValidIpV4Address(trim) || NetUtil.isValidIpV6Address(trim)) {
                        arrayList.add(SocketUtils.socketAddress(str3.trim(), 53));
                        i10++;
                    } else {
                        throw new ExceptionInInitializerError("io.netty.resolver.dns.defaultNameServerFallback doesn't contain a valid list of NameServers: " + str2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    InternalLogger internalLogger3 = logger;
                    if (internalLogger3.isWarnEnabled()) {
                        internalLogger3.warn("Default DNS servers: {} (Configured by {} system property)", arrayList, DEFAULT_FALLBACK_SERVER_PROPERTY);
                    }
                } else {
                    throw new ExceptionInInitializerError("io.netty.resolver.dns.defaultNameServerFallback doesn't contain a valid list of NameServers: " + str2);
                }
            } else {
                if (NetUtil.isIpV6AddressesPreferred() || ((NetUtil.LOCALHOST instanceof Inet6Address) && !NetUtil.isIpV4StackPreferred())) {
                    Collections.addAll(arrayList, new InetSocketAddress[]{SocketUtils.socketAddress("2001:4860:4860::8888", 53), SocketUtils.socketAddress("2001:4860:4860::8844", 53)});
                } else {
                    Collections.addAll(arrayList, new InetSocketAddress[]{SocketUtils.socketAddress("8.8.8.8", 53), SocketUtils.socketAddress("8.8.4.4", 53)});
                }
                InternalLogger internalLogger4 = logger;
                if (internalLogger4.isWarnEnabled()) {
                    internalLogger4.warn("Default DNS servers: {} (Google Public DNS as a fallback)", (Object) arrayList);
                }
            }
        }
        List<InetSocketAddress> unmodifiableList = Collections.unmodifiableList(arrayList);
        DEFAULT_NAME_SERVER_LIST = unmodifiableList;
        DEFAULT_NAME_SERVERS = DnsServerAddresses.sequential((Iterable<? extends InetSocketAddress>) unmodifiableList);
    }

    private DefaultDnsServerAddressStreamProvider() {
    }

    public static List<InetSocketAddress> defaultAddressList() {
        return DEFAULT_NAME_SERVER_LIST;
    }

    public static DnsServerAddresses defaultAddresses() {
        return DEFAULT_NAME_SERVERS;
    }

    public DnsServerAddressStream nameServerAddressStream(String str) {
        return DEFAULT_NAME_SERVERS.stream();
    }
}

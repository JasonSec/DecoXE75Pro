package io.netty.handler.ipfilter;

import com.tplink.tpm5.component.more.wan.b;
import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.SocketUtils;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

public final class IpSubnetFilterRule implements IpFilterRule, Comparable<IpSubnetFilterRule> {
    private final IpFilterRule filterRule;
    private final String ipAddress;

    static final class Ip4SubnetFilterRule implements IpFilterRule {
        /* access modifiers changed from: private */
        public final int networkAddress;
        private final IpFilterRuleType ruleType;
        /* access modifiers changed from: private */
        public final int subnetMask;

        private Ip4SubnetFilterRule(Inet4Address inet4Address, int i10, IpFilterRuleType ipFilterRuleType) {
            if (i10 < 0 || i10 > 32) {
                throw new IllegalArgumentException(String.format("IPv4 requires the subnet prefix to be in range of [0,32]. The prefix was: %d", new Object[]{Integer.valueOf(i10)}));
            }
            int prefixToSubnetMask = prefixToSubnetMask(i10);
            this.subnetMask = prefixToSubnetMask;
            this.networkAddress = NetUtil.ipv4AddressToInt(inet4Address) & prefixToSubnetMask;
            this.ruleType = ipFilterRuleType;
        }

        private static int prefixToSubnetMask(int i10) {
            return (int) (-1 << (32 - i10));
        }

        public boolean matches(InetSocketAddress inetSocketAddress) {
            InetAddress address = inetSocketAddress.getAddress();
            return (address instanceof Inet4Address) && (NetUtil.ipv4AddressToInt((Inet4Address) address) & this.subnetMask) == this.networkAddress;
        }

        public IpFilterRuleType ruleType() {
            return this.ruleType;
        }
    }

    static final class Ip6SubnetFilterRule implements IpFilterRule {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final BigInteger MINUS_ONE = BigInteger.valueOf(-1);
        /* access modifiers changed from: private */
        public final BigInteger networkAddress;
        private final IpFilterRuleType ruleType;
        private final BigInteger subnetMask;

        private Ip6SubnetFilterRule(Inet6Address inet6Address, int i10, IpFilterRuleType ipFilterRuleType) {
            if (i10 < 0 || i10 > 128) {
                throw new IllegalArgumentException(String.format("IPv6 requires the subnet prefix to be in range of [0,128]. The prefix was: %d", new Object[]{Integer.valueOf(i10)}));
            }
            BigInteger prefixToSubnetMask = prefixToSubnetMask(i10);
            this.subnetMask = prefixToSubnetMask;
            this.networkAddress = ipToInt(inet6Address).and(prefixToSubnetMask);
            this.ruleType = ipFilterRuleType;
        }

        /* access modifiers changed from: private */
        public static BigInteger ipToInt(Inet6Address inet6Address) {
            return new BigInteger(inet6Address.getAddress());
        }

        private static BigInteger prefixToSubnetMask(int i10) {
            return MINUS_ONE.shiftLeft(128 - i10);
        }

        public boolean matches(InetSocketAddress inetSocketAddress) {
            InetAddress address = inetSocketAddress.getAddress();
            if (!(address instanceof Inet6Address)) {
                return false;
            }
            BigInteger ipToInt = ipToInt((Inet6Address) address);
            return ipToInt.and(this.subnetMask).equals(this.subnetMask) || ipToInt.and(this.subnetMask).equals(this.networkAddress);
        }

        public IpFilterRuleType ruleType() {
            return this.ruleType;
        }
    }

    public IpSubnetFilterRule(String str, int i10, IpFilterRuleType ipFilterRuleType) {
        try {
            this.ipAddress = str;
            this.filterRule = selectFilterRule(SocketUtils.addressByName(str), i10, ipFilterRuleType);
        } catch (UnknownHostException e10) {
            throw new IllegalArgumentException("ipAddress", e10);
        }
    }

    public IpSubnetFilterRule(String str, IpFilterRuleType ipFilterRuleType) {
        try {
            String[] split = str.split(b.K);
            if (split.length == 2) {
                String str2 = split[0];
                this.ipAddress = str2;
                this.filterRule = selectFilterRule(SocketUtils.addressByName(str2), Integer.parseInt(split[1]), ipFilterRuleType);
                return;
            }
            throw new IllegalArgumentException("ipAddressWithCidr: " + str + " (expected: \"<ip-address>/<mask-size>\")");
        } catch (UnknownHostException e10) {
            throw new IllegalArgumentException("ipAddressWithCidr", e10);
        }
    }

    public IpSubnetFilterRule(InetAddress inetAddress, int i10, IpFilterRuleType ipFilterRuleType) {
        this.ipAddress = inetAddress.getHostAddress();
        this.filterRule = selectFilterRule(inetAddress, i10, ipFilterRuleType);
    }

    private static int compareInt(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    private static IpFilterRule selectFilterRule(InetAddress inetAddress, int i10, IpFilterRuleType ipFilterRuleType) {
        ObjectUtil.checkNotNull(inetAddress, "ipAddress");
        ObjectUtil.checkNotNull(ipFilterRuleType, "ruleType");
        if (inetAddress instanceof Inet4Address) {
            return new Ip4SubnetFilterRule((Inet4Address) inetAddress, i10, ipFilterRuleType);
        }
        if (inetAddress instanceof Inet6Address) {
            return new Ip6SubnetFilterRule((Inet6Address) inetAddress, i10, ipFilterRuleType);
        }
        throw new IllegalArgumentException("Only IPv4 and IPv6 addresses are supported");
    }

    public int compareTo(IpSubnetFilterRule ipSubnetFilterRule) {
        IpFilterRule ipFilterRule = this.filterRule;
        return ipFilterRule instanceof Ip4SubnetFilterRule ? compareInt(((Ip4SubnetFilterRule) ipFilterRule).networkAddress, ((Ip4SubnetFilterRule) ipSubnetFilterRule.filterRule).networkAddress) : ((Ip6SubnetFilterRule) ipFilterRule).networkAddress.compareTo(((Ip6SubnetFilterRule) ipSubnetFilterRule.filterRule).networkAddress);
    }

    /* access modifiers changed from: package-private */
    public int compareTo(InetSocketAddress inetSocketAddress) {
        IpFilterRule ipFilterRule = this.filterRule;
        if (ipFilterRule instanceof Ip4SubnetFilterRule) {
            Ip4SubnetFilterRule ip4SubnetFilterRule = (Ip4SubnetFilterRule) ipFilterRule;
            return compareInt(ip4SubnetFilterRule.networkAddress, NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress.getAddress()) & ip4SubnetFilterRule.subnetMask);
        }
        Ip6SubnetFilterRule ip6SubnetFilterRule = (Ip6SubnetFilterRule) ipFilterRule;
        return ip6SubnetFilterRule.networkAddress.compareTo(Ip6SubnetFilterRule.ipToInt((Inet6Address) inetSocketAddress.getAddress()).and(ip6SubnetFilterRule.networkAddress));
    }

    /* access modifiers changed from: package-private */
    public IpFilterRule getFilterRule() {
        return this.filterRule;
    }

    /* access modifiers changed from: package-private */
    public String getIpAddress() {
        return this.ipAddress;
    }

    public boolean matches(InetSocketAddress inetSocketAddress) {
        return this.filterRule.matches(inetSocketAddress);
    }

    public IpFilterRuleType ruleType() {
        return this.filterRule.ruleType();
    }
}

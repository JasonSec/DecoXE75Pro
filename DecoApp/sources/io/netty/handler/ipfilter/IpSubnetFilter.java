package io.netty.handler.ipfilter;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.ipfilter.IpSubnetFilterRule;
import io.netty.util.internal.ObjectUtil;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@ChannelHandler.Sharable
public class IpSubnetFilter extends AbstractRemoteAddressFilter<InetSocketAddress> {
    private final boolean acceptIfNotFound;
    private final IpFilterRuleType ipFilterRuleTypeIPv4;
    private final IpFilterRuleType ipFilterRuleTypeIPv6;
    private final List<IpSubnetFilterRule> ipv4Rules;
    private final List<IpSubnetFilterRule> ipv6Rules;

    public IpSubnetFilter(List<IpSubnetFilterRule> list) {
        this(true, list);
    }

    public IpSubnetFilter(boolean z10, List<IpSubnetFilterRule> list) {
        IpFilterRuleType ipFilterRuleType;
        ObjectUtil.checkNotNull(list, "rules");
        this.acceptIfNotFound = z10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (IpSubnetFilterRule next : list) {
            ObjectUtil.checkNotNull(next, "rule");
            if (next.getFilterRule() instanceof IpSubnetFilterRule.Ip4SubnetFilterRule) {
                arrayList.add(next);
                if (next.ruleType() == IpFilterRuleType.ACCEPT) {
                    i10++;
                } else {
                    i11++;
                }
            } else {
                arrayList2.add(next);
                if (next.ruleType() == IpFilterRuleType.ACCEPT) {
                    i13++;
                } else {
                    i12++;
                }
            }
        }
        IpFilterRuleType ipFilterRuleType2 = null;
        if (i10 == 0 && i11 > 0) {
            ipFilterRuleType = IpFilterRuleType.REJECT;
        } else if (i10 <= 0 || i11 != 0) {
            this.ipFilterRuleTypeIPv4 = null;
            if (i13 != 0 && i12 > 0) {
                ipFilterRuleType2 = IpFilterRuleType.REJECT;
            } else if (i13 > 0 && i12 == 0) {
                ipFilterRuleType2 = IpFilterRuleType.ACCEPT;
            }
            this.ipFilterRuleTypeIPv6 = ipFilterRuleType2;
            this.ipv4Rules = sortAndFilter(arrayList);
            this.ipv6Rules = sortAndFilter(arrayList2);
        } else {
            ipFilterRuleType = IpFilterRuleType.ACCEPT;
        }
        this.ipFilterRuleTypeIPv4 = ipFilterRuleType;
        if (i13 != 0) {
        }
        ipFilterRuleType2 = IpFilterRuleType.ACCEPT;
        this.ipFilterRuleTypeIPv6 = ipFilterRuleType2;
        this.ipv4Rules = sortAndFilter(arrayList);
        this.ipv6Rules = sortAndFilter(arrayList2);
    }

    public IpSubnetFilter(boolean z10, IpSubnetFilterRule... ipSubnetFilterRuleArr) {
        this(z10, (List<IpSubnetFilterRule>) Arrays.asList((Object[]) ObjectUtil.checkNotNull(ipSubnetFilterRuleArr, "rules")));
    }

    public IpSubnetFilter(IpSubnetFilterRule... ipSubnetFilterRuleArr) {
        this(true, (List<IpSubnetFilterRule>) Arrays.asList((Object[]) ObjectUtil.checkNotNull(ipSubnetFilterRuleArr, "rules")));
    }

    private static List<IpSubnetFilterRule> sortAndFilter(List<IpSubnetFilterRule> list) {
        Collections.sort(list);
        Iterator<IpSubnetFilterRule> it2 = list.iterator();
        ArrayList arrayList = new ArrayList();
        IpSubnetFilterRule next = it2.hasNext() ? it2.next() : null;
        if (next != null) {
            arrayList.add(next);
        }
        while (it2.hasNext()) {
            IpSubnetFilterRule next2 = it2.next();
            if (!next.matches(new InetSocketAddress(next2.getIpAddress(), 1))) {
                arrayList.add(next2);
                next = next2;
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public boolean accept(ChannelHandlerContext channelHandlerContext, InetSocketAddress inetSocketAddress) {
        if (inetSocketAddress.getAddress() instanceof Inet4Address) {
            int binarySearch = Collections.binarySearch(this.ipv4Rules, inetSocketAddress, IpSubnetFilterRuleComparator.INSTANCE);
            if (binarySearch >= 0) {
                IpFilterRuleType ipFilterRuleType = this.ipFilterRuleTypeIPv4;
                return ipFilterRuleType == null ? this.ipv4Rules.get(binarySearch).ruleType() == IpFilterRuleType.ACCEPT : ipFilterRuleType == IpFilterRuleType.ACCEPT;
            }
        } else {
            int binarySearch2 = Collections.binarySearch(this.ipv6Rules, inetSocketAddress, IpSubnetFilterRuleComparator.INSTANCE);
            if (binarySearch2 >= 0) {
                IpFilterRuleType ipFilterRuleType2 = this.ipFilterRuleTypeIPv6;
                return ipFilterRuleType2 == null ? this.ipv6Rules.get(binarySearch2).ruleType() == IpFilterRuleType.ACCEPT : ipFilterRuleType2 == IpFilterRuleType.ACCEPT;
            }
        }
        return this.acceptIfNotFound;
    }
}

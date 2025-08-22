package net.posick.mdns;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import net.posick.mdns.d;
import net.posick.mdns.utils.ListenerProcessor;
import org.xbill.DNS.Message;
import org.xbill.DNS.MulticastDNSUtils;
import org.xbill.DNS.Name;
import org.xbill.DNS.Options;
import org.xbill.DNS.PTRRecord;
import org.xbill.DNS.Record;
import org.xbill.DNS.ResolverListener;
import org.xbill.DNS.Update;

public class i extends f {
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static final Logger f93147n = net.posick.mdns.utils.c.b(i.class, Options.check("mdns_verbose") || Options.check("verbose"));

    /* renamed from: l  reason: collision with root package name */
    protected net.posick.mdns.utils.b f93148l = net.posick.mdns.utils.b.f();

    /* renamed from: m  reason: collision with root package name */
    protected ArrayList<b> f93149m = new ArrayList<>();

    protected class a {

        /* renamed from: a  reason: collision with root package name */
        private final ServiceInstance f93150a;

        /* renamed from: net.posick.mdns.i$a$a  reason: collision with other inner class name */
        class C0586a implements ResolverListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ List f93152a;

            C0586a(List list) {
                this.f93152a = list;
            }

            public void handleException(Object obj, Exception exc) {
                synchronized (this.f93152a) {
                    this.f93152a.add(exc);
                    this.f93152a.notifyAll();
                }
            }

            public void receiveMessage(Object obj, Message message) {
                synchronized (this.f93152a) {
                    this.f93152a.add(message);
                    this.f93152a.notifyAll();
                }
            }
        }

        class b implements ResolverListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ List f93154a;

            b(List list) {
                this.f93154a = list;
            }

            public void handleException(Object obj, Exception exc) {
                synchronized (this.f93154a) {
                    this.f93154a.add(exc);
                    this.f93154a.notifyAll();
                }
            }

            public void receiveMessage(Object obj, Message message) {
                synchronized (this.f93154a) {
                    this.f93154a.add(message);
                    this.f93154a.notifyAll();
                }
            }
        }

        protected a(ServiceInstance serviceInstance) {
            this.f93150a = serviceInstance;
        }

        /* access modifiers changed from: protected */
        public void a() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v26, resolved type: java.lang.Object} */
        /* JADX WARNING: type inference failed for: r29v2, types: [org.xbill.DNS.AAAARecord] */
        /* JADX WARNING: type inference failed for: r23v8, types: [org.xbill.DNS.ARecord] */
        /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
            java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
            	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
            	at java.util.ArrayList.get(ArrayList.java:435)
            	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processExcHandler(RegionMaker.java:1043)
            	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:975)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
            */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x005d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:88:0x0305 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:111:0x0343  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0063  */
        /* JADX WARNING: Removed duplicated region for block: B:92:0x030d A[SYNTHETIC, Splitter:B:92:0x030d] */
        protected net.posick.mdns.ServiceInstance b() throws java.io.IOException {
            /*
                r35 = this;
                r1 = r35
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                net.posick.mdns.ServiceInstance r0 = r1.f93150a
                net.posick.mdns.ServiceName r0 = r0.getName()
                r3 = 255(0xff, float:3.57E-43)
                r4 = 1
                org.xbill.DNS.Record r0 = org.xbill.DNS.Record.newRecord(r0, r3, r4)
                org.xbill.DNS.Message r0 = org.xbill.DNS.Message.newQuery(r0)
                net.posick.mdns.ServiceInstance r5 = r1.f93150a
                org.xbill.DNS.Name r5 = r5.getHost()
                if (r5 == 0) goto L_0x0403
                org.xbill.DNS.SRVRecord r5 = new org.xbill.DNS.SRVRecord
                net.posick.mdns.ServiceInstance r6 = r1.f93150a
                net.posick.mdns.ServiceName r7 = r6.getName()
                r8 = 1
                r9 = 3600(0xe10, double:1.7786E-320)
                r11 = 0
                r12 = 0
                net.posick.mdns.ServiceInstance r6 = r1.f93150a
                int r13 = r6.getPort()
                net.posick.mdns.ServiceInstance r6 = r1.f93150a
                org.xbill.DNS.Name r14 = r6.getHost()
                r6 = r5
                r6.<init>(r7, r8, r9, r11, r12, r13, r14)
                r6 = 0
                r7 = r6
            L_0x003f:
                int r8 = r7 + 1
                r9 = 33
                r10 = 3
                r11 = 2
                if (r7 >= r10) goto L_0x00f7
                net.posick.mdns.i r7 = net.posick.mdns.i.this
                net.posick.mdns.j r7 = r7.f93079b
                net.posick.mdns.i$a$a r12 = new net.posick.mdns.i$a$a
                r12.<init>(r2)
                r7.sendAsync(r0, r12)
                monitor-enter(r2)
                r12 = 500(0x1f4, double:2.47E-321)
                r2.wait(r12)     // Catch:{ InterruptedException -> 0x005d }
                goto L_0x005d
            L_0x005a:
                r0 = move-exception
                goto L_0x00f5
            L_0x005d:
                int r7 = r2.size()     // Catch:{ all -> 0x005a }
                if (r7 <= 0) goto L_0x00f1
                java.util.Iterator r7 = r2.iterator()     // Catch:{ all -> 0x005a }
            L_0x0067:
                boolean r12 = r7.hasNext()     // Catch:{ all -> 0x005a }
                if (r12 == 0) goto L_0x00f1
                java.lang.Object r12 = r7.next()     // Catch:{ all -> 0x005a }
                boolean r13 = r12 instanceof java.lang.Exception     // Catch:{ all -> 0x005a }
                if (r13 == 0) goto L_0x008f
                boolean r0 = r12 instanceof java.io.IOException     // Catch:{ all -> 0x005a }
                if (r0 == 0) goto L_0x007c
                java.io.IOException r12 = (java.io.IOException) r12     // Catch:{ all -> 0x005a }
                throw r12     // Catch:{ all -> 0x005a }
            L_0x007c:
                java.lang.Exception r12 = (java.lang.Exception) r12     // Catch:{ all -> 0x005a }
                java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x005a }
                java.lang.String r3 = r12.getMessage()     // Catch:{ all -> 0x005a }
                r0.<init>(r3)     // Catch:{ all -> 0x005a }
                java.lang.StackTraceElement[] r3 = r12.getStackTrace()     // Catch:{ all -> 0x005a }
                r0.setStackTrace(r3)     // Catch:{ all -> 0x005a }
                throw r0     // Catch:{ all -> 0x005a }
            L_0x008f:
                org.xbill.DNS.Message r12 = (org.xbill.DNS.Message) r12     // Catch:{ all -> 0x005a }
                int r13 = r12.getRcode()     // Catch:{ all -> 0x005a }
                if (r13 == 0) goto L_0x009d
                int r13 = r12.getRcode()     // Catch:{ all -> 0x005a }
                if (r13 != r4) goto L_0x0067
            L_0x009d:
                int[] r13 = new int[r10]     // Catch:{ all -> 0x005a }
                r13[r6] = r4     // Catch:{ all -> 0x005a }
                r13[r4] = r11     // Catch:{ all -> 0x005a }
                r13[r11] = r10     // Catch:{ all -> 0x005a }
                org.xbill.DNS.Record[] r12 = org.xbill.DNS.MulticastDNSUtils.extractRecords(r12, r13)     // Catch:{ all -> 0x005a }
                r13 = r6
            L_0x00aa:
                int r14 = r12.length     // Catch:{ all -> 0x005a }
                if (r13 >= r14) goto L_0x0067
                r14 = r12[r13]     // Catch:{ all -> 0x005a }
                int r14 = r14.getType()     // Catch:{ all -> 0x005a }
                if (r14 != r9) goto L_0x00ee
                r14 = r12[r13]     // Catch:{ all -> 0x005a }
                long r14 = r14.getTTL()     // Catch:{ all -> 0x005a }
                r16 = 0
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 <= 0) goto L_0x00ee
                r14 = r12[r13]     // Catch:{ all -> 0x005a }
                boolean r14 = r5.equals(r14)     // Catch:{ all -> 0x005a }
                if (r14 == 0) goto L_0x00ca
                goto L_0x00ee
            L_0x00ca:
                net.posick.mdns.ServiceRegistrationException r0 = new net.posick.mdns.ServiceRegistrationException     // Catch:{ all -> 0x005a }
                net.posick.mdns.ServiceRegistrationException$Reason r3 = net.posick.mdns.ServiceRegistrationException.Reason.SERVICE_NAME_ALREADY_EXISTS     // Catch:{ all -> 0x005a }
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x005a }
                r4.<init>()     // Catch:{ all -> 0x005a }
                java.lang.String r5 = "A service with name \""
                r4.append(r5)     // Catch:{ all -> 0x005a }
                net.posick.mdns.ServiceInstance r5 = r1.f93150a     // Catch:{ all -> 0x005a }
                net.posick.mdns.ServiceName r5 = r5.getName()     // Catch:{ all -> 0x005a }
                r4.append(r5)     // Catch:{ all -> 0x005a }
                java.lang.String r5 = "\" already exists."
                r4.append(r5)     // Catch:{ all -> 0x005a }
                java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x005a }
                r0.<init>((net.posick.mdns.ServiceRegistrationException.Reason) r3, (java.lang.String) r4)     // Catch:{ all -> 0x005a }
                throw r0     // Catch:{ all -> 0x005a }
            L_0x00ee:
                int r13 = r13 + 1
                goto L_0x00aa
            L_0x00f1:
                monitor-exit(r2)     // Catch:{ all -> 0x005a }
                r7 = r8
                goto L_0x003f
            L_0x00f5:
                monitor-exit(r2)     // Catch:{ all -> 0x005a }
                throw r0
            L_0x00f7:
                r2.clear()
                net.posick.mdns.ServiceInstance r0 = r1.f93150a
                net.posick.mdns.ServiceName r0 = r0.getName()
                org.xbill.DNS.Name r5 = new org.xbill.DNS.Name
                java.lang.String r7 = r0.getDomain()
                r5.<init>((java.lang.String) r7)
                org.xbill.DNS.Update[] r7 = new org.xbill.DNS.Update[r11]
                org.xbill.DNS.Update r8 = new org.xbill.DNS.Update
                r8.<init>(r5)
                r7[r6] = r8
                org.xbill.DNS.Update r8 = new org.xbill.DNS.Update
                r8.<init>(r5)
                r7[r4] = r8
                org.xbill.DNS.Name r8 = new org.xbill.DNS.Name
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>()
                java.lang.String r13 = r0.getFullType()
                r12.append(r13)
                java.lang.String r13 = "."
                r12.append(r13)
                r12.append(r5)
                java.lang.String r12 = r12.toString()
                r8.<init>((java.lang.String) r12)
                org.xbill.DNS.Name r12 = new org.xbill.DNS.Name
                java.lang.StringBuilder r13 = new java.lang.StringBuilder
                r13.<init>()
                java.lang.String r14 = r0.getType()
                r13.append(r14)
                java.lang.String r14 = "."
                r13.append(r14)
                r13.append(r5)
                java.lang.String r13 = r13.toString()
                r12.<init>((java.lang.String) r13)
                org.xbill.DNS.Name r15 = r0.getServiceRRName()
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ Exception -> 0x0324 }
                r0.<init>()     // Catch:{ Exception -> 0x0324 }
                java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ Exception -> 0x0324 }
                r3.<init>()     // Catch:{ Exception -> 0x0324 }
                net.posick.mdns.ServiceInstance r13 = r1.f93150a     // Catch:{ Exception -> 0x0324 }
                java.net.InetAddress[] r13 = r13.getAddresses()     // Catch:{ Exception -> 0x0324 }
                if (r13 == 0) goto L_0x01aa
                r14 = r6
            L_0x016a:
                int r10 = r13.length     // Catch:{ Exception -> 0x0324 }
                if (r14 >= r10) goto L_0x01aa
                r10 = r13[r14]     // Catch:{ Exception -> 0x0324 }
                if (r10 == 0) goto L_0x01a6
                byte[] r10 = r10.getAddress()     // Catch:{ Exception -> 0x0324 }
                int r10 = r10.length     // Catch:{ Exception -> 0x0324 }
                r4 = 4
                if (r10 != r4) goto L_0x0191
                org.xbill.DNS.ARecord r4 = new org.xbill.DNS.ARecord     // Catch:{ Exception -> 0x0324 }
                net.posick.mdns.ServiceInstance r10 = r1.f93150a     // Catch:{ Exception -> 0x0324 }
                org.xbill.DNS.Name r24 = r10.getHost()     // Catch:{ Exception -> 0x0324 }
                r25 = 32769(0x8001, float:4.5919E-41)
                r26 = 120(0x78, double:5.93E-322)
                r28 = r13[r14]     // Catch:{ Exception -> 0x0324 }
                r23 = r4
                r23.<init>(r24, r25, r26, r28)     // Catch:{ Exception -> 0x0324 }
            L_0x018d:
                r3.add(r4)     // Catch:{ Exception -> 0x0324 }
                goto L_0x01a6
            L_0x0191:
                org.xbill.DNS.AAAARecord r4 = new org.xbill.DNS.AAAARecord     // Catch:{ Exception -> 0x0324 }
                net.posick.mdns.ServiceInstance r10 = r1.f93150a     // Catch:{ Exception -> 0x0324 }
                org.xbill.DNS.Name r30 = r10.getHost()     // Catch:{ Exception -> 0x0324 }
                r31 = 32769(0x8001, float:4.5919E-41)
                r32 = 120(0x78, double:5.93E-322)
                r34 = r13[r14]     // Catch:{ Exception -> 0x0324 }
                r29 = r4
                r29.<init>(r30, r31, r32, r34)     // Catch:{ Exception -> 0x0324 }
                goto L_0x018d
            L_0x01a6:
                int r14 = r14 + 1
                r4 = 1
                goto L_0x016a
            L_0x01aa:
                org.xbill.DNS.PTRRecord r4 = new org.xbill.DNS.PTRRecord     // Catch:{ Exception -> 0x0324 }
                r10 = 1
                r18 = 120(0x78, double:5.93E-322)
                r13 = r4
                r14 = r12
                r23 = r15
                r15 = r10
                r16 = r18
                r18 = r23
                r13.<init>(r14, r15, r16, r18)     // Catch:{ Exception -> 0x0322 }
                r0.add(r4)     // Catch:{ Exception -> 0x0322 }
                boolean r4 = r8.equals(r12)     // Catch:{ Exception -> 0x0322 }
                if (r4 != 0) goto L_0x01d5
                org.xbill.DNS.PTRRecord r4 = new org.xbill.DNS.PTRRecord     // Catch:{ Exception -> 0x0322 }
                r14 = 1
                r15 = 120(0x78, double:5.93E-322)
                r10 = r12
                r12 = r4
                r13 = r8
                r17 = r23
                r12.<init>(r13, r14, r15, r17)     // Catch:{ Exception -> 0x0322 }
                r0.add(r4)     // Catch:{ Exception -> 0x0322 }
                goto L_0x01d6
            L_0x01d5:
                r10 = r12
            L_0x01d6:
                org.xbill.DNS.SRVRecord r4 = new org.xbill.DNS.SRVRecord     // Catch:{ Exception -> 0x0322 }
                r16 = 32769(0x8001, float:4.5919E-41)
                r17 = 120(0x78, double:5.93E-322)
                r19 = 0
                r20 = 0
                net.posick.mdns.ServiceInstance r12 = r1.f93150a     // Catch:{ Exception -> 0x0322 }
                int r21 = r12.getPort()     // Catch:{ Exception -> 0x0322 }
                net.posick.mdns.ServiceInstance r12 = r1.f93150a     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.Name r22 = r12.getHost()     // Catch:{ Exception -> 0x0322 }
                r14 = r4
                r15 = r23
                r14.<init>(r15, r16, r17, r19, r20, r21, r22)     // Catch:{ Exception -> 0x0322 }
                r0.add(r4)     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.TXTRecord r4 = new org.xbill.DNS.TXTRecord     // Catch:{ Exception -> 0x0322 }
                r16 = 32769(0x8001, float:4.5919E-41)
                r17 = 4500(0x1194, double:2.2233E-320)
                net.posick.mdns.ServiceInstance r12 = r1.f93150a     // Catch:{ Exception -> 0x0322 }
                java.lang.String[] r12 = r12.getText()     // Catch:{ Exception -> 0x0322 }
                java.util.List r19 = java.util.Arrays.asList(r12)     // Catch:{ Exception -> 0x0322 }
                r14 = r4
                r15 = r23
                r14.<init>((org.xbill.DNS.Name) r15, (int) r16, (long) r17, (java.util.List) r19)     // Catch:{ Exception -> 0x0322 }
                r0.add(r4)     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.NSECRecord r4 = new org.xbill.DNS.NSECRecord     // Catch:{ Exception -> 0x0322 }
                r16 = 32769(0x8001, float:4.5919E-41)
                r17 = 4500(0x1194, double:2.2233E-320)
                int[] r12 = new int[r11]     // Catch:{ Exception -> 0x0322 }
                r13 = 16
                r12[r6] = r13     // Catch:{ Exception -> 0x0322 }
                r13 = 1
                r12[r13] = r9     // Catch:{ Exception -> 0x0322 }
                r14 = r4
                r15 = r23
                r19 = r23
                r20 = r12
                r14.<init>(r15, r16, r17, r19, r20)     // Catch:{ Exception -> 0x0322 }
                r3.add(r4)     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.NSECRecord r4 = new org.xbill.DNS.NSECRecord     // Catch:{ Exception -> 0x0322 }
                net.posick.mdns.ServiceInstance r9 = r1.f93150a     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.Name r25 = r9.getHost()     // Catch:{ Exception -> 0x0322 }
                r26 = 32769(0x8001, float:4.5919E-41)
                r27 = 120(0x78, double:5.93E-322)
                net.posick.mdns.ServiceInstance r9 = r1.f93150a     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.Name r29 = r9.getHost()     // Catch:{ Exception -> 0x0322 }
                int[] r9 = new int[r11]     // Catch:{ Exception -> 0x0322 }
                r12 = 1
                r9[r6] = r12     // Catch:{ Exception -> 0x0322 }
                r13 = 28
                r9[r12] = r13     // Catch:{ Exception -> 0x0322 }
                r24 = r4
                r30 = r9
                r24.<init>(r25, r26, r27, r29, r30)     // Catch:{ Exception -> 0x0322 }
                r3.add(r4)     // Catch:{ Exception -> 0x0322 }
                java.util.Iterator r4 = r0.iterator()     // Catch:{ Exception -> 0x0322 }
            L_0x0257:
                boolean r9 = r4.hasNext()     // Catch:{ Exception -> 0x0322 }
                if (r9 == 0) goto L_0x0269
                java.lang.Object r9 = r4.next()     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.Record r9 = (org.xbill.DNS.Record) r9     // Catch:{ Exception -> 0x0322 }
                r12 = r7[r6]     // Catch:{ Exception -> 0x0322 }
                r12.add((org.xbill.DNS.Record) r9)     // Catch:{ Exception -> 0x0322 }
                goto L_0x0257
            L_0x0269:
                java.util.Iterator r4 = r3.iterator()     // Catch:{ Exception -> 0x0322 }
            L_0x026d:
                boolean r9 = r4.hasNext()     // Catch:{ Exception -> 0x0322 }
                if (r9 == 0) goto L_0x0280
                java.lang.Object r9 = r4.next()     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.Record r9 = (org.xbill.DNS.Record) r9     // Catch:{ Exception -> 0x0322 }
                r12 = r7[r6]     // Catch:{ Exception -> 0x0322 }
                r13 = 3
                r12.addRecord(r9, r13)     // Catch:{ Exception -> 0x0322 }
                goto L_0x026d
            L_0x0280:
                r0.clear()     // Catch:{ Exception -> 0x0322 }
                r3.clear()     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.PTRRecord r3 = new org.xbill.DNS.PTRRecord     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.Name r14 = new org.xbill.DNS.Name     // Catch:{ Exception -> 0x0322 }
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0322 }
                r4.<init>()     // Catch:{ Exception -> 0x0322 }
                java.lang.String r9 = "_services._dns-sd._udp."
                r4.append(r9)     // Catch:{ Exception -> 0x0322 }
                r4.append(r5)     // Catch:{ Exception -> 0x0322 }
                java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0322 }
                r14.<init>((java.lang.String) r4)     // Catch:{ Exception -> 0x0322 }
                r15 = 1
                r16 = 120(0x78, double:5.93E-322)
                r13 = r3
                r18 = r10
                r13.<init>(r14, r15, r16, r18)     // Catch:{ Exception -> 0x0322 }
                r0.add(r3)     // Catch:{ Exception -> 0x0322 }
                boolean r3 = r8.equals(r10)     // Catch:{ Exception -> 0x0322 }
                if (r3 != 0) goto L_0x02d4
                org.xbill.DNS.PTRRecord r3 = new org.xbill.DNS.PTRRecord     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.Name r13 = new org.xbill.DNS.Name     // Catch:{ Exception -> 0x0322 }
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0322 }
                r4.<init>()     // Catch:{ Exception -> 0x0322 }
                java.lang.String r9 = "_services._dns-sd._udp."
                r4.append(r9)     // Catch:{ Exception -> 0x0322 }
                r4.append(r5)     // Catch:{ Exception -> 0x0322 }
                java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0322 }
                r13.<init>((java.lang.String) r4)     // Catch:{ Exception -> 0x0322 }
                r14 = 1
                r15 = 120(0x78, double:5.93E-322)
                r12 = r3
                r17 = r8
                r12.<init>(r13, r14, r15, r17)     // Catch:{ Exception -> 0x0322 }
                r0.add(r3)     // Catch:{ Exception -> 0x0322 }
            L_0x02d4:
                java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x0322 }
            L_0x02d8:
                boolean r3 = r0.hasNext()     // Catch:{ Exception -> 0x0322 }
                if (r3 == 0) goto L_0x02eb
                java.lang.Object r3 = r0.next()     // Catch:{ Exception -> 0x0322 }
                org.xbill.DNS.Record r3 = (org.xbill.DNS.Record) r3     // Catch:{ Exception -> 0x0322 }
                r4 = 1
                r5 = r7[r4]     // Catch:{ Exception -> 0x0322 }
                r5.add((org.xbill.DNS.Record) r3)     // Catch:{ Exception -> 0x0322 }
                goto L_0x02d8
            L_0x02eb:
                net.posick.mdns.i$a$b r0 = new net.posick.mdns.i$a$b     // Catch:{ Exception -> 0x0322 }
                r0.<init>(r2)     // Catch:{ Exception -> 0x0322 }
                r3 = r6
            L_0x02f1:
                int r4 = r3 + 1
                if (r3 >= r11) goto L_0x0313
                net.posick.mdns.i r3 = net.posick.mdns.i.this     // Catch:{ Exception -> 0x0322 }
                net.posick.mdns.j r3 = r3.f93079b     // Catch:{ Exception -> 0x0322 }
                r5 = r7[r6]     // Catch:{ Exception -> 0x0322 }
                r3.sendAsync(r5, r0)     // Catch:{ Exception -> 0x0322 }
                long r8 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0322 }
                r12 = 1000(0x3e8, double:4.94E-321)
                long r8 = r8 + r12
            L_0x0305:
                long r14 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0320 }
                int r3 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
                if (r3 >= 0) goto L_0x0311
                java.lang.Thread.sleep(r12)     // Catch:{ InterruptedException -> 0x0305 }
                goto L_0x0305
            L_0x0311:
                r3 = r4
                goto L_0x02f1
            L_0x0313:
                r12 = 1000(0x3e8, double:4.94E-321)
                net.posick.mdns.i r3 = net.posick.mdns.i.this     // Catch:{ Exception -> 0x0320 }
                net.posick.mdns.j r3 = r3.f93079b     // Catch:{ Exception -> 0x0320 }
                r4 = 1
                r5 = r7[r4]     // Catch:{ Exception -> 0x0320 }
                r3.sendAsync(r5, r0)     // Catch:{ Exception -> 0x0320 }
                goto L_0x0331
            L_0x0320:
                r0 = move-exception
                goto L_0x0329
            L_0x0322:
                r0 = move-exception
                goto L_0x0327
            L_0x0324:
                r0 = move-exception
                r23 = r15
            L_0x0327:
                r12 = 1000(0x3e8, double:4.94E-321)
            L_0x0329:
                monitor-enter(r2)
                r2.add(r0)     // Catch:{ all -> 0x0400 }
                r2.notifyAll()     // Catch:{ all -> 0x0400 }
                monitor-exit(r2)     // Catch:{ all -> 0x0400 }
            L_0x0331:
                long r3 = java.lang.System.currentTimeMillis()
                r7 = 10000(0x2710, double:4.9407E-320)
                long r3 = r3 + r7
                r0 = 0
            L_0x0339:
                if (r0 != 0) goto L_0x03e3
                long r7 = java.lang.System.currentTimeMillis()
                int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                if (r0 >= 0) goto L_0x03e3
                int r0 = r2.size()
                if (r0 != 0) goto L_0x0352
                monitor-enter(r2)     // Catch:{ InterruptedException -> 0x0352 }
                r2.wait(r12)     // Catch:{ all -> 0x034f }
                monitor-exit(r2)     // Catch:{ all -> 0x034f }
                goto L_0x0352
            L_0x034f:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x034f }
                throw r0     // Catch:{ InterruptedException -> 0x0352 }
            L_0x0352:
                net.posick.mdns.d r5 = new net.posick.mdns.d
                r7 = 1
                org.xbill.DNS.Name[] r0 = new org.xbill.DNS.Name[r7]
                r7 = r23
                r0[r6] = r7
                r8 = 255(0xff, float:3.57E-43)
                r5.<init>((org.xbill.DNS.Name[]) r0, (int) r8)
                net.posick.mdns.ServiceInstance[] r0 = r5.E0()     // Catch:{ all -> 0x03de }
                if (r0 == 0) goto L_0x03d6
                int r9 = r0.length     // Catch:{ all -> 0x03de }
                if (r9 <= 0) goto L_0x03d6
                java.util.logging.Logger r2 = net.posick.mdns.i.f93147n     // Catch:{ all -> 0x03de }
                java.util.logging.Level r3 = java.util.logging.Level.FINE     // Catch:{ all -> 0x03de }
                boolean r2 = r2.isLoggable(r3)     // Catch:{ all -> 0x03de }
                if (r2 == 0) goto L_0x0388
                java.util.logging.Logger r2 = net.posick.mdns.i.f93147n     // Catch:{ all -> 0x03de }
                java.lang.Class r4 = r35.getClass()     // Catch:{ all -> 0x03de }
                java.lang.String r4 = r4.getName()     // Catch:{ all -> 0x03de }
                java.lang.String r8 = "register"
                java.lang.String r9 = "Response received."
                r2.logp(r3, r4, r8, r9)     // Catch:{ all -> 0x03de }
            L_0x0388:
                int r2 = r0.length     // Catch:{ all -> 0x03de }
                r9 = 1
                if (r2 > r9) goto L_0x0392
                r0 = r0[r6]     // Catch:{ all -> 0x03de }
                r5.close()
                return r0
            L_0x0392:
                java.util.logging.Logger r2 = net.posick.mdns.i.f93147n     // Catch:{ all -> 0x03de }
                java.util.logging.Level r3 = java.util.logging.Level.WARNING     // Catch:{ all -> 0x03de }
                java.lang.Class r4 = r35.getClass()     // Catch:{ all -> 0x03de }
                java.lang.String r4 = r4.getName()     // Catch:{ all -> 0x03de }
                java.lang.String r6 = "register"
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x03de }
                r8.<init>()     // Catch:{ all -> 0x03de }
                java.lang.String r9 = "Warning: More than one service with the name \""
                r8.append(r9)     // Catch:{ all -> 0x03de }
                r8.append(r7)     // Catch:{ all -> 0x03de }
                java.lang.String r7 = "\" was registered."
                r8.append(r7)     // Catch:{ all -> 0x03de }
                java.lang.String r7 = r8.toString()     // Catch:{ all -> 0x03de }
                r2.logp(r3, r4, r6, r7)     // Catch:{ all -> 0x03de }
                java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x03de }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x03de }
                r3.<init>()     // Catch:{ all -> 0x03de }
                java.lang.String r4 = "Too many services returned! + Instances: "
                r3.append(r4)     // Catch:{ all -> 0x03de }
                java.lang.String r0 = java.util.Arrays.toString(r0)     // Catch:{ all -> 0x03de }
                r3.append(r0)     // Catch:{ all -> 0x03de }
                java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x03de }
                r2.<init>(r0)     // Catch:{ all -> 0x03de }
                throw r2     // Catch:{ all -> 0x03de }
            L_0x03d6:
                r9 = 1
                r5.close()
                r23 = r7
                goto L_0x0339
            L_0x03de:
                r0 = move-exception
                r5.close()
                throw r0
            L_0x03e3:
                java.util.logging.Logger r0 = net.posick.mdns.i.f93147n
                java.util.logging.Level r2 = java.util.logging.Level.WARNING
                java.lang.Class r3 = r35.getClass()
                java.lang.String r3 = r3.getName()
                java.lang.String r4 = "register"
                java.lang.String r5 = "How did the execution path getting here!?"
                r0.logp(r2, r3, r4, r5)
                net.posick.mdns.ServiceRegistrationException r0 = new net.posick.mdns.ServiceRegistrationException
                net.posick.mdns.ServiceRegistrationException$Reason r2 = net.posick.mdns.ServiceRegistrationException.Reason.UNKNOWN
                r0.<init>(r2)
                throw r0
            L_0x0400:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0400 }
                throw r0
            L_0x0403:
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r2 = "Service Records must have a target, aka. Host value set."
                r0.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.i.a.b():net.posick.mdns.ServiceInstance");
        }
    }

    protected class b implements ResolverListener {

        /* renamed from: a  reason: collision with root package name */
        private final a f93156a;

        /* renamed from: b  reason: collision with root package name */
        private final ListenerProcessor<c> f93157b;

        /* renamed from: c  reason: collision with root package name */
        private final Map f93158c;

        b(i iVar, a aVar) {
            this(aVar, (c) null);
        }

        b(a aVar, c cVar) {
            this.f93157b = new ListenerProcessor<>(c.class);
            this.f93158c = new LinkedHashMap();
            this.f93156a = aVar;
            if (cVar != null) {
                i(cVar);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean e(Record record) {
            if (record != null) {
                for (Message extractRecords : this.f93156a.f93084g) {
                    for (Record record2 : MulticastDNSUtils.extractRecords(extractRecords, 0)) {
                        Name name = record2.getName();
                        Name name2 = record.getName();
                        int type = record2.getType();
                        int type2 = record.getType();
                        int dClass = record2.getDClass();
                        int dClass2 = record.getDClass();
                        if (type == 255 || type == type2) {
                            if (!name.equals(name2) && !name.subdomain(name2)) {
                                if (!name2.toString().endsWith(com.alibaba.android.arouter.utils.b.f17338h + name.toString())) {
                                    continue;
                                }
                            }
                            if (dClass == 255 || (dClass & 32767) == (dClass2 & 32767)) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        public void f() {
            this.f93157b.close();
            this.f93156a.close();
        }

        /* access modifiers changed from: package-private */
        public a g() {
            return this.f93156a;
        }

        /* access modifiers changed from: package-private */
        public boolean h(Message message) {
            if (message != null) {
                for (Record e10 : MulticastDNSUtils.extractRecords(message, 1, 2, 3)) {
                    if (e(e10)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void handleException(Object obj, Exception exc) {
            this.f93157b.g().handleException(obj, exc);
        }

        /* access modifiers changed from: package-private */
        public c i(c cVar) {
            return this.f93157b.h(cVar);
        }

        public void j() {
            this.f93156a.N(this);
        }

        /* access modifiers changed from: package-private */
        public c k(c cVar) {
            return this.f93157b.j(cVar);
        }

        /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
            java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
            	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
            	at java.util.ArrayList.get(ArrayList.java:435)
            	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:225)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
            */
        public void receiveMessage(java.lang.Object r12, org.xbill.DNS.Message r13) {
            /*
                r11 = this;
                if (r13 != 0) goto L_0x0003
                return
            L_0x0003:
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                java.util.LinkedList r1 = new java.util.LinkedList
                r1.<init>()
                java.util.LinkedList r2 = new java.util.LinkedList
                r2.<init>()
                r3 = 3
                int[] r3 = new int[r3]
                r3 = {1, 2, 3} // fill-array
                org.xbill.DNS.Record[] r3 = org.xbill.DNS.MulticastDNSUtils.extractRecords(r13, r3)
                int r4 = r3.length
                r5 = 0
                r6 = r5
            L_0x001f:
                r7 = 12
                if (r6 >= r4) goto L_0x005b
                r8 = r3[r6]
                boolean r9 = r11.e(r8)
                if (r9 == 0) goto L_0x0055
                org.xbill.DNS.Name r9 = r8.getAdditionalName()
                if (r9 == 0) goto L_0x0034
                r0.add(r9)
            L_0x0034:
                int r9 = r8.getType()
                if (r9 == r7) goto L_0x0047
                r7 = 33
                if (r9 == r7) goto L_0x003f
                goto L_0x0051
            L_0x003f:
                r7 = r8
                org.xbill.DNS.SRVRecord r7 = (org.xbill.DNS.SRVRecord) r7
                org.xbill.DNS.Name r7 = r7.getTarget()
                goto L_0x004e
            L_0x0047:
                r7 = r8
                org.xbill.DNS.PTRRecord r7 = (org.xbill.DNS.PTRRecord) r7
                org.xbill.DNS.Name r7 = r7.getTarget()
            L_0x004e:
                r0.add(r7)
            L_0x0051:
                r2.add(r8)
                goto L_0x0058
            L_0x0055:
                r1.add(r8)
            L_0x0058:
                int r6 = r6 + 1
                goto L_0x001f
            L_0x005b:
                java.util.Iterator r1 = r1.iterator()
            L_0x005f:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L_0x0079
                java.lang.Object r3 = r1.next()
                org.xbill.DNS.Record r3 = (org.xbill.DNS.Record) r3
                org.xbill.DNS.Name r4 = r3.getName()
                boolean r4 = r0.contains(r4)
                if (r4 == 0) goto L_0x005f
                r2.add(r3)
                goto L_0x005f
            L_0x0079:
                int r0 = r2.size()
                if (r0 <= 0) goto L_0x027a
                net.posick.mdns.utils.ListenerProcessor<net.posick.mdns.c> r0 = r11.f93157b
                java.lang.Object r0 = r0.g()
                net.posick.mdns.c r0 = (net.posick.mdns.c) r0
                r0.receiveMessage(r12, r13)
                java.util.HashMap r13 = new java.util.HashMap
                r13.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                java.util.Iterator r1 = r2.iterator()
            L_0x0098:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x0190
                java.lang.Object r2 = r1.next()
                org.xbill.DNS.Record r2 = (org.xbill.DNS.Record) r2
                int r3 = r2.getType()     // Catch:{ IOException -> 0x0139 }
                if (r3 == r7) goto L_0x00ab
                goto L_0x0098
            L_0x00ab:
                org.xbill.DNS.PTRRecord r2 = (org.xbill.DNS.PTRRecord) r2     // Catch:{ IOException -> 0x0139 }
                long r3 = r2.getTTL()     // Catch:{ IOException -> 0x0139 }
                r8 = 0
                int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                if (r3 <= 0) goto L_0x0112
                r3 = 1
                org.xbill.DNS.Message[] r3 = new org.xbill.DNS.Message[r3]     // Catch:{ IOException -> 0x0139 }
                net.posick.mdns.i r4 = net.posick.mdns.i.this     // Catch:{ IOException -> 0x0139 }
                net.posick.mdns.j r4 = r4.f93079b     // Catch:{ IOException -> 0x0139 }
                org.xbill.DNS.Name r2 = r2.getTarget()     // Catch:{ IOException -> 0x0139 }
                net.posick.mdns.i r6 = net.posick.mdns.i.this     // Catch:{ IOException -> 0x0139 }
                int r6 = r6.f93083f     // Catch:{ IOException -> 0x0139 }
                r8 = 255(0xff, float:3.57E-43)
                org.xbill.DNS.Record r2 = org.xbill.DNS.Record.newRecord(r2, r8, r6)     // Catch:{ IOException -> 0x0139 }
                org.xbill.DNS.Message r2 = org.xbill.DNS.Message.newQuery(r2)     // Catch:{ IOException -> 0x0139 }
                org.xbill.DNS.Message r2 = r4.send(r2)     // Catch:{ IOException -> 0x0139 }
                r3[r5] = r2     // Catch:{ IOException -> 0x0139 }
                net.posick.mdns.ServiceInstance[] r2 = net.posick.mdns.f.j(r3)     // Catch:{ IOException -> 0x0139 }
                int r3 = r2.length     // Catch:{ IOException -> 0x0139 }
                if (r3 <= 0) goto L_0x0098
                java.util.Map r3 = r11.f93158c     // Catch:{ IOException -> 0x0139 }
                monitor-enter(r3)     // Catch:{ IOException -> 0x0139 }
                r4 = r5
            L_0x00e1:
                int r6 = r2.length     // Catch:{ all -> 0x010f }
                if (r4 >= r6) goto L_0x010d
                java.util.Map r6 = r11.f93158c     // Catch:{ all -> 0x010f }
                r8 = r2[r4]     // Catch:{ all -> 0x010f }
                net.posick.mdns.ServiceName r8 = r8.getName()     // Catch:{ all -> 0x010f }
                boolean r6 = r6.containsKey(r8)     // Catch:{ all -> 0x010f }
                if (r6 != 0) goto L_0x010a
                java.util.Map r6 = r11.f93158c     // Catch:{ all -> 0x010f }
                r8 = r2[r4]     // Catch:{ all -> 0x010f }
                net.posick.mdns.ServiceName r8 = r8.getName()     // Catch:{ all -> 0x010f }
                r9 = r2[r4]     // Catch:{ all -> 0x010f }
                r6.put(r8, r9)     // Catch:{ all -> 0x010f }
                r6 = r2[r4]     // Catch:{ all -> 0x010f }
                net.posick.mdns.ServiceName r6 = r6.getName()     // Catch:{ all -> 0x010f }
                r8 = r2[r4]     // Catch:{ all -> 0x010f }
                r13.put(r6, r8)     // Catch:{ all -> 0x010f }
            L_0x010a:
                int r4 = r4 + 1
                goto L_0x00e1
            L_0x010d:
                monitor-exit(r3)     // Catch:{ all -> 0x010f }
                goto L_0x0098
            L_0x010f:
                r2 = move-exception
                monitor-exit(r3)     // Catch:{ all -> 0x010f }
                throw r2     // Catch:{ IOException -> 0x0139 }
            L_0x0112:
                java.util.Map r3 = r11.f93158c     // Catch:{ IOException -> 0x0139 }
                monitor-enter(r3)     // Catch:{ IOException -> 0x0139 }
                java.util.Map r4 = r11.f93158c     // Catch:{ all -> 0x0136 }
                org.xbill.DNS.Name r2 = r2.getTarget()     // Catch:{ all -> 0x0136 }
                java.lang.Object r2 = r4.get(r2)     // Catch:{ all -> 0x0136 }
                net.posick.mdns.ServiceInstance r2 = (net.posick.mdns.ServiceInstance) r2     // Catch:{ all -> 0x0136 }
                if (r2 == 0) goto L_0x0133
                java.util.Map r4 = r11.f93158c     // Catch:{ all -> 0x0136 }
                net.posick.mdns.ServiceName r6 = r2.getName()     // Catch:{ all -> 0x0136 }
                r4.remove(r6)     // Catch:{ all -> 0x0136 }
                net.posick.mdns.ServiceName r4 = r2.getName()     // Catch:{ all -> 0x0136 }
                r0.put(r4, r2)     // Catch:{ all -> 0x0136 }
            L_0x0133:
                monitor-exit(r3)     // Catch:{ all -> 0x0136 }
                goto L_0x0098
            L_0x0136:
                r2 = move-exception
                monitor-exit(r3)     // Catch:{ all -> 0x0136 }
                throw r2     // Catch:{ IOException -> 0x0139 }
            L_0x0139:
                r2 = move-exception
                java.util.logging.Logger r3 = net.posick.mdns.i.f93147n
                java.util.logging.Level r4 = java.util.logging.Level.FINE
                boolean r3 = r3.isLoggable(r4)
                if (r3 == 0) goto L_0x0166
                java.util.logging.Logger r3 = net.posick.mdns.i.f93147n
                java.util.logging.Level r4 = java.util.logging.Level.WARNING
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r8 = "Error parsing SRV record - "
                r6.append(r8)
                java.lang.String r8 = r2.getMessage()
                r6.append(r8)
                java.lang.String r6 = r6.toString()
                r3.log(r4, r6, r2)
                goto L_0x0098
            L_0x0166:
                java.util.logging.Logger r3 = net.posick.mdns.i.f93147n
                java.util.logging.Level r4 = java.util.logging.Level.WARNING
                java.lang.Class r6 = r11.getClass()
                java.lang.String r6 = r6.getName()
                java.lang.String r8 = "receiveMessage"
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                java.lang.String r10 = "Error parsing SRV record - "
                r9.append(r10)
                java.lang.String r2 = r2.getMessage()
                r9.append(r2)
                java.lang.String r2 = r9.toString()
                r3.logp(r4, r6, r8, r2)
                goto L_0x0098
            L_0x0190:
                java.util.Collection r13 = r13.values()
                java.util.Iterator r13 = r13.iterator()
            L_0x0198:
                boolean r1 = r13.hasNext()
                if (r1 == 0) goto L_0x0205
                java.lang.Object r1 = r13.next()
                net.posick.mdns.ServiceInstance r1 = (net.posick.mdns.ServiceInstance) r1
                net.posick.mdns.utils.ListenerProcessor<net.posick.mdns.c> r2 = r11.f93157b     // Catch:{ Exception -> 0x01b0 }
                java.lang.Object r2 = r2.g()     // Catch:{ Exception -> 0x01b0 }
                net.posick.mdns.c r2 = (net.posick.mdns.c) r2     // Catch:{ Exception -> 0x01b0 }
                r2.a(r12, r1)     // Catch:{ Exception -> 0x01b0 }
                goto L_0x0198
            L_0x01b0:
                r1 = move-exception
                java.util.logging.Logger r2 = net.posick.mdns.i.f93147n
                java.util.logging.Level r3 = java.util.logging.Level.FINE
                boolean r2 = r2.isLoggable(r3)
                if (r2 == 0) goto L_0x01dc
                java.util.logging.Logger r2 = net.posick.mdns.i.f93147n
                java.util.logging.Level r3 = java.util.logging.Level.WARNING
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Error sending serviceDiscovered event - "
                r4.append(r5)
                java.lang.String r5 = r1.getMessage()
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                r2.log(r3, r4, r1)
                goto L_0x0198
            L_0x01dc:
                java.util.logging.Logger r2 = net.posick.mdns.i.f93147n
                java.util.logging.Level r3 = java.util.logging.Level.WARNING
                java.lang.Class r4 = r11.getClass()
                java.lang.String r4 = r4.getName()
                java.lang.String r5 = "receiveMessage"
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r7 = "Error sending serviceDiscovered event - "
                r6.append(r7)
                java.lang.String r1 = r1.getMessage()
                r6.append(r1)
                java.lang.String r1 = r6.toString()
                r2.logp(r3, r4, r5, r1)
                goto L_0x0198
            L_0x0205:
                java.util.Collection r13 = r0.values()
                java.util.Iterator r13 = r13.iterator()
            L_0x020d:
                boolean r0 = r13.hasNext()
                if (r0 == 0) goto L_0x027a
                java.lang.Object r0 = r13.next()
                net.posick.mdns.ServiceInstance r0 = (net.posick.mdns.ServiceInstance) r0
                net.posick.mdns.utils.ListenerProcessor<net.posick.mdns.c> r1 = r11.f93157b     // Catch:{ Exception -> 0x0225 }
                java.lang.Object r1 = r1.g()     // Catch:{ Exception -> 0x0225 }
                net.posick.mdns.c r1 = (net.posick.mdns.c) r1     // Catch:{ Exception -> 0x0225 }
                r1.b(r12, r0)     // Catch:{ Exception -> 0x0225 }
                goto L_0x020d
            L_0x0225:
                r0 = move-exception
                java.util.logging.Logger r1 = net.posick.mdns.i.f93147n
                java.util.logging.Level r2 = java.util.logging.Level.FINE
                boolean r1 = r1.isLoggable(r2)
                if (r1 == 0) goto L_0x0251
                java.util.logging.Logger r1 = net.posick.mdns.i.f93147n
                java.util.logging.Level r2 = java.util.logging.Level.WARNING
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "Error sending serviceRemoved event - "
                r3.append(r4)
                java.lang.String r4 = r0.getMessage()
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                r1.log(r2, r3, r0)
                goto L_0x020d
            L_0x0251:
                java.util.logging.Logger r1 = net.posick.mdns.i.f93147n
                java.util.logging.Level r2 = java.util.logging.Level.WARNING
                java.lang.Class r3 = r11.getClass()
                java.lang.String r3 = r3.getName()
                java.lang.String r4 = "receiveMessage"
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "Error sending serviceRemoved event - "
                r5.append(r6)
                java.lang.String r0 = r0.getMessage()
                r5.append(r0)
                java.lang.String r0 = r5.toString()
                r1.logp(r2, r3, r4, r0)
                goto L_0x020d
            L_0x027a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.i.b.receiveMessage(java.lang.Object, org.xbill.DNS.Message):void");
        }
    }

    protected class c {

        /* renamed from: a  reason: collision with root package name */
        private final ServiceName f93160a;

        class a implements ResolverListener {
            a() {
            }

            public void handleException(Object obj, Exception exc) {
            }

            public void receiveMessage(Object obj, Message message) {
            }
        }

        protected c(i iVar, ServiceInstance serviceInstance) {
            this(serviceInstance.getName());
        }

        protected c(ServiceName serviceName) {
            this.f93160a = serviceName;
        }

        /* access modifiers changed from: protected */
        public void a() {
        }

        /* access modifiers changed from: protected */
        public boolean b() throws IOException {
            ArrayList arrayList;
            Name name;
            String domain = this.f93160a.getDomain();
            Name name2 = new Name(this.f93160a.getFullType() + com.alibaba.android.arouter.utils.b.f17338h + domain);
            Name name3 = new Name(this.f93160a.getType() + com.alibaba.android.arouter.utils.b.f17338h + domain);
            Name serviceRRName = this.f93160a.getServiceRRName();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            arrayList2.add(new PTRRecord(name3, 1, 0, serviceRRName));
            if (!name2.equals(name3)) {
                arrayList = arrayList2;
                name = serviceRRName;
                arrayList.add(new PTRRecord(name2, 1, 0, serviceRRName));
            } else {
                arrayList = arrayList2;
                name = serviceRRName;
            }
            Update update = new Update(new Name(domain));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                update.add((Record) it2.next());
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                update.addRecord((Record) it3.next(), 3);
            }
            a aVar = new a();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= 3) {
                    break;
                }
                i.this.f93079b.sendAsync(update, aVar);
                long currentTimeMillis = System.currentTimeMillis() + 2000;
                while (System.currentTimeMillis() < currentTimeMillis) {
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException unused) {
                    }
                }
                i11 = i12;
            }
            d dVar = new d(new Name[]{name3, name2}, 12, 255);
            try {
                Record[] O = dVar.O();
                if (O != null) {
                    int length = O.length;
                    int i13 = 0;
                    while (i10 < length) {
                        if (name.equals(((PTRRecord) O[i10]).getTarget())) {
                            i13 = 1;
                        }
                        i10++;
                    }
                    i10 = i13;
                }
                return i10 ^ true;
            } finally {
                dVar.close();
            }
        }
    }

    public static boolean d0(Message message) {
        Record[] extractRecords = MulticastDNSUtils.extractRecords(message, 0, 1, 2, 3);
        if (extractRecords != null) {
            for (Record name : extractRecords) {
                if (x0(name.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l0(Message message) {
        Record[] extractRecords = MulticastDNSUtils.extractRecords(message, 0, 1, 2, 3);
        if (extractRecords != null) {
            for (Record name : extractRecords) {
                if (!x0(name.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean x0(Name name) {
        for (Name name2 : b.f93033p3) {
            if (name.equals(name2) || name.subdomain(name2)) {
                return true;
            }
        }
        for (Name name3 : b.f93034q3) {
            if (name.equals(name3) || name.subdomain(name3)) {
                return true;
            }
        }
        return false;
    }

    public ServiceInstance D0(ServiceInstance serviceInstance) throws IOException {
        a aVar = new a(serviceInstance);
        try {
            return aVar.b();
        } finally {
            aVar.a();
        }
    }

    public Object E0(a aVar, c cVar) {
        b bVar = new b(aVar, cVar);
        synchronized (this.f93149m) {
            this.f93149m.add(bVar);
        }
        bVar.j();
        return bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0023, code lost:
        if ((r5 instanceof net.posick.mdns.i.b) == false) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
        ((net.posick.mdns.i.b) r5).f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002b, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean L0(java.lang.Object r5) {
        /*
            r4 = this;
            java.util.ArrayList<net.posick.mdns.i$b> r0 = r4.f93149m
            monitor-enter(r0)
            java.util.ArrayList<net.posick.mdns.i$b> r1 = r4.f93149m     // Catch:{ all -> 0x002d }
            int r1 = r1.indexOf(r5)     // Catch:{ all -> 0x002d }
            r2 = 1
            if (r1 < 0) goto L_0x0020
            java.util.ArrayList<net.posick.mdns.i$b> r3 = r4.f93149m     // Catch:{ all -> 0x002d }
            java.lang.Object r3 = r3.get(r1)     // Catch:{ all -> 0x002d }
            net.posick.mdns.i$b r3 = (net.posick.mdns.i.b) r3     // Catch:{ all -> 0x002d }
            if (r3 == 0) goto L_0x0020
            java.util.ArrayList<net.posick.mdns.i$b> r5 = r4.f93149m     // Catch:{ all -> 0x002d }
            r5.remove(r1)     // Catch:{ all -> 0x002d }
            r3.f()     // Catch:{ all -> 0x002d }
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            return r2
        L_0x0020:
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            boolean r0 = r5 instanceof net.posick.mdns.i.b
            if (r0 == 0) goto L_0x002b
            net.posick.mdns.i$b r5 = (net.posick.mdns.i.b) r5
            r5.f()
            return r2
        L_0x002b:
            r5 = 0
            return r5
        L_0x002d:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.i.L0(java.lang.Object):boolean");
    }

    public Set<d.C0584d> O(Set<Name> set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Name dVar : b.f93032o3) {
            linkedHashSet.add(new d.C0584d(dVar));
        }
        linkedHashSet.addAll(U(new String[]{b.f93038u3, b.f93039v3, b.f93040x3}, (Name[]) set.toArray(new Name[set.size()])));
        return linkedHashSet;
    }

    public Set<d.C0584d> P(Set<Name> set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Name dVar : b.f93032o3) {
            linkedHashSet.add(new d.C0584d(dVar));
        }
        set.addAll(Arrays.asList(b.f93032o3));
        linkedHashSet.addAll(U(new String[]{b.f93038u3}, (Name[]) set.toArray(new Name[set.size()])));
        return linkedHashSet;
    }

    public Set<d.C0584d> R(Set<Name> set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Name dVar : b.f93032o3) {
            linkedHashSet.add(new d.C0584d(dVar));
        }
        set.addAll(Arrays.asList(b.f93032o3));
        linkedHashSet.addAll(U(new String[]{b.f93041y3}, (Name[]) set.toArray(new Name[set.size()])));
        return linkedHashSet;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0094 A[SYNTHETIC, Splitter:B:33:0x0094] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009b A[SYNTHETIC, Splitter:B:36:0x009b] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x000d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Set<net.posick.mdns.d.C0584d> U(java.lang.String[] r8, org.xbill.DNS.Name[] r9) {
        /*
            r7 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Stack r1 = new java.util.Stack
            r1.<init>()
            r1.push(r9)
        L_0x000d:
            boolean r9 = r1.isEmpty()
            if (r9 != 0) goto L_0x009f
            java.lang.Object r9 = r1.pop()
            org.xbill.DNS.Name[] r9 = (org.xbill.DNS.Name[]) r9
            r2 = 0
            net.posick.mdns.d r3 = new net.posick.mdns.d     // Catch:{ IOException -> 0x0075 }
            r3.<init>((java.lang.String[]) r8)     // Catch:{ IOException -> 0x0075 }
            r3.M(r9)     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            net.posick.mdns.j r9 = r7.f93079b     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            r3.F(r9)     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            net.posick.mdns.d$d[] r9 = r3.N()     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            if (r9 == 0) goto L_0x0069
            int r2 = r9.length     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            if (r2 <= 0) goto L_0x0069
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            r2.<init>()     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            r4 = 0
        L_0x0036:
            int r5 = r9.length     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            if (r4 >= r5) goto L_0x0056
            r5 = r9[r4]     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            org.xbill.DNS.Name r5 = r5.a()     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            boolean r5 = r0.contains(r5)     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            if (r5 != 0) goto L_0x0053
            r5 = r9[r4]     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            org.xbill.DNS.Name r5 = r5.a()     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            r2.add(r5)     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            r5 = r9[r4]     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            r0.add(r5)     // Catch:{ IOException -> 0x0070, all -> 0x006d }
        L_0x0053:
            int r4 = r4 + 1
            goto L_0x0036
        L_0x0056:
            int r9 = r2.size()     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            if (r9 <= 0) goto L_0x0069
            int r9 = r2.size()     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            org.xbill.DNS.Name[] r9 = new org.xbill.DNS.Name[r9]     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            java.lang.Object[] r9 = r2.toArray(r9)     // Catch:{ IOException -> 0x0070, all -> 0x006d }
            r1.push(r9)     // Catch:{ IOException -> 0x0070, all -> 0x006d }
        L_0x0069:
            r3.close()     // Catch:{ Exception -> 0x000d }
            goto L_0x000d
        L_0x006d:
            r8 = move-exception
            r2 = r3
            goto L_0x0099
        L_0x0070:
            r9 = move-exception
            r2 = r3
            goto L_0x0076
        L_0x0073:
            r8 = move-exception
            goto L_0x0099
        L_0x0075:
            r9 = move-exception
        L_0x0076:
            java.util.logging.Logger r3 = f93147n     // Catch:{ all -> 0x0073 }
            java.util.logging.Level r4 = java.util.logging.Level.SEVERE     // Catch:{ all -> 0x0073 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0073 }
            r5.<init>()     // Catch:{ all -> 0x0073 }
            java.lang.String r6 = "Error getting domains - "
            r5.append(r6)     // Catch:{ all -> 0x0073 }
            java.lang.String r6 = r9.getMessage()     // Catch:{ all -> 0x0073 }
            r5.append(r6)     // Catch:{ all -> 0x0073 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0073 }
            r3.log(r4, r5, r9)     // Catch:{ all -> 0x0073 }
            if (r2 == 0) goto L_0x000d
            r2.close()     // Catch:{ Exception -> 0x000d }
            goto L_0x000d
        L_0x0099:
            if (r2 == 0) goto L_0x009e
            r2.close()     // Catch:{ Exception -> 0x009e }
        L_0x009e:
            throw r8
        L_0x009f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.posick.mdns.i.U(java.lang.String[], org.xbill.DNS.Name[]):java.util.Set");
    }

    public boolean a1(ServiceInstance serviceInstance) throws IOException {
        c cVar = new c(this, serviceInstance);
        try {
            return cVar.b();
        } finally {
            cVar.a();
        }
    }

    public Set<d.C0584d> b0(Set<Name> set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Name dVar : b.f93032o3) {
            linkedHashSet.add(new d.C0584d(dVar));
        }
        linkedHashSet.addAll(U(new String[]{b.f93041y3, b.f93042z3}, (Name[]) set.toArray(new Name[set.size()])));
        return linkedHashSet;
    }

    public void close() {
        Iterator<b> it2 = this.f93149m.iterator();
        while (it2.hasNext()) {
            try {
                it2.next().f();
            } catch (Exception unused) {
            }
        }
    }

    public boolean g1(ServiceName serviceName) throws IOException {
        c cVar = new c(serviceName);
        try {
            return cVar.b();
        } finally {
            cVar.a();
        }
    }
}

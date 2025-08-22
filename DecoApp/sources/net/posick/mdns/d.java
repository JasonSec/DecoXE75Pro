package net.posick.mdns;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.xbill.DNS.Message;
import org.xbill.DNS.MulticastDNSUtils;
import org.xbill.DNS.Name;
import org.xbill.DNS.PTRRecord;
import org.xbill.DNS.Record;
import org.xbill.DNS.ResolverListener;
import org.xbill.DNS.TextParseException;

public class d extends f {

    class a implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f93043a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Set f93044b;

        a(List list, Set set) {
            this.f93043a = list;
            this.f93044b = set;
        }

        public void a(Object obj, Record record) {
            if (record.getTTL() > 0 && record.getType() == 12) {
                String name = ((PTRRecord) record).getTarget().toString();
                if (!name.endsWith(com.alibaba.android.arouter.utils.b.f17338h)) {
                    name = name + com.alibaba.android.arouter.utils.b.f17338h;
                }
                try {
                    this.f93044b.add(new C0584d(new Name(name)));
                } catch (TextParseException e10) {
                    e10.printStackTrace(System.err);
                }
            }
        }

        public void handleException(Object obj, Exception exc) {
            this.f93043a.add(exc);
        }
    }

    class b implements ResolverListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Queue f93046a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Queue f93047b;

        b(Queue queue, Queue queue2) {
            this.f93046a = queue;
            this.f93047b = queue2;
        }

        public void handleException(Object obj, Exception exc) {
            this.f93046a.add(exc);
        }

        public void receiveMessage(Object obj, Message message) {
            this.f93047b.add(message);
        }
    }

    class c implements ResolverListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f93049a;

        c(e eVar) {
            this.f93049a = eVar;
        }

        public void handleException(Object obj, Exception exc) {
            this.f93049a.handleException(obj, exc);
        }

        public void receiveMessage(Object obj, Message message) {
            for (Record a10 : MulticastDNSUtils.extractRecords(message, 1, 3, 2)) {
                this.f93049a.a(obj, a10);
            }
        }
    }

    /* renamed from: net.posick.mdns.d$d  reason: collision with other inner class name */
    public static class C0584d {

        /* renamed from: a  reason: collision with root package name */
        private final Name f93051a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f93052b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f93053c;

        protected C0584d(Name name) {
            this.f93051a = name;
            byte[] label = name.getLabel(0);
            if (label != null) {
                char c10 = (char) label[0];
                if (c10 == 'd') {
                    this.f93052b = true;
                } else if (c10 == 'l') {
                    this.f93053c = true;
                }
            }
        }

        public Name a() {
            return this.f93051a;
        }

        public boolean b() {
            return this.f93052b;
        }

        public boolean c() {
            return this.f93053c;
        }

        public boolean equals(Object obj) {
            Name name;
            if (obj == this || (name = this.f93051a) == obj) {
                return true;
            }
            if (obj instanceof C0584d) {
                return name.equals(((C0584d) obj).f93051a);
            }
            return false;
        }

        public int hashCode() {
            return this.f93051a.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f93051a);
            String str = "";
            sb2.append(this.f93052b ? "  [default]" : str);
            if (this.f93053c) {
                str = "  [legacy]";
            }
            sb2.append(str);
            return sb2.toString();
        }
    }

    public interface e {
        void a(Object obj, Record record);

        void handleException(Object obj, Exception exc);
    }

    protected d() {
    }

    public d(String str, int i10) throws IOException {
        super(str, i10);
    }

    public d(String str, int i10, int i11) throws IOException {
        super(str, i10, i11);
    }

    protected d(Message message) {
        super(message);
    }

    public d(Name name, int i10) {
        super(new Name[]{name}, i10);
    }

    public d(Name name, int i10, int i11) {
        super(new Name[]{name}, i10, i11);
    }

    public d(String... strArr) throws IOException {
        super(strArr);
    }

    public d(String[] strArr, int i10) throws IOException {
        super(strArr, i10);
    }

    public d(String[] strArr, int i10, int i11) throws IOException {
        super(strArr, i10, i11);
    }

    public d(Name... nameArr) {
        super(nameArr);
    }

    public d(Name[] nameArr, int i10) {
        super(nameArr, i10);
    }

    public d(Name[] nameArr, int i10, int i11) {
        super(nameArr, i10, i11);
    }

    public static ServiceInstance[] L0(Name name) {
        return x1(new Name[]{name}, 255, 255);
    }

    public static Record[] P(Name name) {
        return l0(new Name[]{name}, 255, 255);
    }

    public static Record[] R(Name name, int i10) {
        return l0(new Name[]{name}, i10, 255);
    }

    public static Record[] U(Name name, int i10, int i11) {
        return l0(new Name[]{name}, i10, i11);
    }

    public static ServiceInstance[] a1(Name name, int i10) {
        return x1(new Name[]{name}, i10, 255);
    }

    public static Record[] b0(Name[] nameArr) {
        return l0(nameArr, 255, 255);
    }

    public static Record[] d0(Name[] nameArr, int i10) {
        return l0(nameArr, i10, 255);
    }

    public static ServiceInstance[] g1(Name name, int i10, int i11) {
        return x1(new Name[]{name}, i10, i11);
    }

    public static Record[] l0(Name[] nameArr, int i10, int i11) {
        d dVar = new d(nameArr, i10, i11);
        try {
            return dVar.O();
        } finally {
            dVar.close();
        }
    }

    public static ServiceInstance[] l1(Name[] nameArr) {
        return x1(nameArr, 255, 255);
    }

    public static ServiceInstance[] v1(Name[] nameArr, int i10) {
        return x1(nameArr, i10, 255);
    }

    public static ServiceInstance[] x1(Name[] nameArr, int i10, int i11) {
        d dVar = new d(nameArr, i10, i11);
        try {
            return dVar.E0();
        } finally {
            dVar.close();
        }
    }

    public Object[] D0(ResolverListener resolverListener) {
        ArrayList arrayList = new ArrayList(this.f93084g.length);
        for (Message sendAsync : this.f93084g) {
            x().sendAsync(sendAsync, resolverListener);
        }
        return arrayList.toArray();
    }

    public ServiceInstance[] E0() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(f.l(O())));
        return (ServiceInstance[]) arrayList.toArray(new ServiceInstance[arrayList.size()]);
    }

    public C0584d[] N() {
        Set synchronizedSet = Collections.synchronizedSet(new HashSet());
        List synchronizedList = Collections.synchronizedList(new LinkedList());
        Message[] messageArr = this.f93084g;
        if (messageArr != null && messageArr.length > 0) {
            x0(new a(synchronizedList, synchronizedSet));
            net.posick.mdns.utils.d.a(synchronizedSet);
        }
        for (Name dVar : this.f93080c) {
            synchronizedSet.add(new C0584d(dVar));
        }
        return (C0584d[]) synchronizedSet.toArray(new C0584d[synchronizedSet.size()]);
    }

    public Record[] O() {
        ConcurrentLinkedQueue<Message> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        D0(new b(new ConcurrentLinkedQueue(), concurrentLinkedQueue));
        net.posick.mdns.utils.d.a(concurrentLinkedQueue);
        ArrayList arrayList = new ArrayList();
        for (Message message : concurrentLinkedQueue) {
            if (message.getRcode() == 0) {
                arrayList.addAll(Arrays.asList(MulticastDNSUtils.extractRecords(message, 1, 2, 3)));
            }
        }
        return (Record[]) arrayList.toArray(new Record[arrayList.size()]);
    }

    public void close() {
    }

    public Object[] x0(e eVar) {
        return D0(new c(eVar));
    }
}

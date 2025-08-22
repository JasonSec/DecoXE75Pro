package defpackage;

import com.alibaba.android.arouter.utils.b;
import java.io.PrintStream;
import java.net.InetAddress;
import net.posick.mdns.ServiceInstance;
import net.posick.mdns.ServiceName;
import net.posick.mdns.d;
import net.posick.mdns.i;
import org.xbill.DNS.Name;
import org.xbill.DNS.Record;

/* renamed from: a  reason: default package */
public class a {
    public static void a(String[] strArr) {
        PrintStream printStream;
        String str;
        PrintStream printStream2;
        String str2;
        try {
            i iVar = new i();
            Name name = new Name("TestHost" + b.f17338h + net.posick.mdns.b.f93031n3);
            boolean z10 = true;
            ServiceInstance D0 = iVar.D0(new ServiceInstance(new ServiceName("TestHost" + b.f17338h + "_org.smpte.st2071:device_v1.0._sub._mdc._tcp" + b.f17338h + net.posick.mdns.b.f93031n3), 10, 10, 8080, name, new InetAddress[]{InetAddress.getByName("192.168.1.74")}, "textvers=1", "rn=urn:smpte:udn:local:id=1234567890ABCDEF", "proto=mdcp", "path=/Device"));
            if (D0 != null) {
                System.out.println("Services Successfully Registered: \n\t" + D0);
            } else {
                Record[] O = new d(name).O();
                if (O != null && O.length > 0) {
                    int length = O.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        Record record = O[i10];
                        int type = record.getType();
                        if (type == 1 || type == 5 || type == 12 || type == 28 || type == 38 || type == 39) {
                            if (record.getName().equals(name)) {
                                break;
                            }
                        }
                        i10++;
                    }
                }
                z10 = false;
                System.err.println("Services Registration for UCN \"" + "urn:smpte:ucn:org.smpte.st2071:device_v1.0" + "\" in domain \"" + net.posick.mdns.b.f93031n3 + "\" Failed!");
                if (z10) {
                    printStream2 = System.err;
                    str2 = "Hostname \"" + name + "\" can be resolved.";
                } else {
                    printStream2 = System.err;
                    str2 = "Hostname \"" + name + "\" cannot be resolved!";
                }
                printStream2.println(str2);
            }
            do {
                Thread.sleep(10);
            } while (System.in.read() != 113);
            if (iVar.a1(D0)) {
                printStream = System.out;
                str = "Services Successfully Unregistered: \n\t" + D0;
            } else {
                printStream = System.err;
                str = "Services was not Unregistered: \n\t" + D0;
            }
            printStream.println(str);
            iVar.close();
            System.exit(0);
        } catch (Exception e10) {
            System.err.println("Error Registering Capability \"" + "urn:smpte:ucn:org.smpte.st2071:device_v1.0" + "\" for Discovery - " + e10.getMessage());
            e10.printStackTrace(System.err);
        }
    }
}

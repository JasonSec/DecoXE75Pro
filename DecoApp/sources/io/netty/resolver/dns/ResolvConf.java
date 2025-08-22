package io.netty.resolver.dns;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class ResolvConf {
    private final List<InetSocketAddress> nameservers;

    private static final class ResolvConfLazy {
        static final ResolvConf machineResolvConf;

        static {
            ResolvConf resolvConf;
            try {
                resolvConf = ResolvConf.fromFile("/etc/resolv.conf");
            } catch (IOException unused) {
                resolvConf = null;
            }
            machineResolvConf = resolvConf;
        }

        private ResolvConfLazy() {
        }
    }

    private ResolvConf(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                String trim = readLine.trim();
                if (!trim.isEmpty() && trim.startsWith("nameserver")) {
                    arrayList.add(new InetSocketAddress(trim.substring(10).trim(), 53));
                }
            } else {
                this.nameservers = Collections.unmodifiableList(arrayList);
                return;
            }
        }
    }

    static ResolvConf fromFile(String str) throws IOException {
        FileReader fileReader = new FileReader(str);
        try {
            return fromReader(new BufferedReader(new FileReader(str)));
        } finally {
            fileReader.close();
        }
    }

    static ResolvConf fromReader(BufferedReader bufferedReader) throws IOException {
        return new ResolvConf(bufferedReader);
    }

    static ResolvConf system() {
        ResolvConf resolvConf = ResolvConfLazy.machineResolvConf;
        if (resolvConf != null) {
            return resolvConf;
        }
        throw new IllegalStateException("/etc/resolv.conf could not be read");
    }

    /* access modifiers changed from: package-private */
    public List<InetSocketAddress> getNameservers() {
        return this.nameservers;
    }
}

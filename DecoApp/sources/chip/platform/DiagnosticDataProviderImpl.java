package chip.platform;

import android.content.Context;
import android.util.Log;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;

public class DiagnosticDataProviderImpl implements DiagnosticDataProvider {
    private static final String TAG = "DiagnosticDataProviderImpl";
    private Context mContext;

    public DiagnosticDataProviderImpl(Context context) {
        this.mContext = context;
    }

    public NetworkInterface[] getNetworkInterfaces() {
        try {
            ArrayList<T> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            int size = list.size();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < size; i10++) {
                NetworkInterface networkInterface = (NetworkInterface) list.get(i10);
                String name = networkInterface.getName();
                if (name != null) {
                    if (!name.startsWith("eth")) {
                        if (!name.startsWith("wlan")) {
                        }
                    }
                    NetworkInterface networkInterface2 = new NetworkInterface();
                    networkInterface2.isOperational = networkInterface.isUp();
                    networkInterface2.hardwareAddress = networkInterface.getHardwareAddress();
                    networkInterface2.name = networkInterface.getName();
                    networkInterface2.type = name.startsWith("wlan") ? 1 : 2;
                    Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement = inetAddresses.nextElement();
                        if (nextElement instanceof Inet4Address) {
                            if (networkInterface2.ipv4Address == null) {
                                networkInterface2.ipv4Address = nextElement.getAddress();
                            }
                        } else if ((nextElement instanceof InetAddress) && networkInterface2.ipv6Address == null) {
                            networkInterface2.ipv6Address = nextElement.getAddress();
                        }
                    }
                    arrayList.add(networkInterface2);
                }
            }
            NetworkInterface[] networkInterfaceArr = new NetworkInterface[arrayList.size()];
            arrayList.toArray(networkInterfaceArr);
            return networkInterfaceArr;
        } catch (SocketException e10) {
            Log.e(TAG, "getNetworkInterfaces: " + e10.getMessage());
            return new NetworkInterface[0];
        }
    }

    public int getRebootCount() {
        return 100;
    }
}

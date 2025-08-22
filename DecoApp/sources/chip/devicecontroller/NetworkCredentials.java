package chip.devicecontroller;

import javax.annotation.Nullable;

public class NetworkCredentials {
    @Nullable
    private ThreadCredentials threadCredentials;
    @Nullable
    private WiFiCredentials wifiCredentials;

    public static class ThreadCredentials {
        private byte[] operationalDataset;

        public ThreadCredentials(byte[] bArr) {
            set(bArr);
        }

        public byte[] getOperationalDataset() {
            return this.operationalDataset;
        }

        public void set(byte[] bArr) {
            this.operationalDataset = bArr;
        }
    }

    public static class WiFiCredentials {
        private String password;
        private String ssid;

        public WiFiCredentials(String str, String str2) {
            set(str, str2);
        }

        public String getPassword() {
            return this.password;
        }

        public String getSsid() {
            return this.ssid;
        }

        public void set(String str, String str2) {
            this.ssid = str;
            this.password = str2;
        }
    }

    public NetworkCredentials() {
    }

    private NetworkCredentials(@Nullable WiFiCredentials wiFiCredentials, @Nullable ThreadCredentials threadCredentials2) {
        this.wifiCredentials = wiFiCredentials;
        this.threadCredentials = threadCredentials2;
    }

    public static NetworkCredentials forThread(ThreadCredentials threadCredentials2) {
        return new NetworkCredentials((WiFiCredentials) null, threadCredentials2);
    }

    public static NetworkCredentials forWiFi(WiFiCredentials wiFiCredentials) {
        return new NetworkCredentials(wiFiCredentials, (ThreadCredentials) null);
    }

    public ThreadCredentials getThreadCredentials() {
        return this.threadCredentials;
    }

    public WiFiCredentials getWiFiCredentials() {
        return this.wifiCredentials;
    }

    public void setThreadCredentials(byte[] bArr) {
        this.threadCredentials.set(bArr);
    }

    public void setWiFiCredentials(String str, String str2) {
        this.wifiCredentials.set(str, str2);
    }
}

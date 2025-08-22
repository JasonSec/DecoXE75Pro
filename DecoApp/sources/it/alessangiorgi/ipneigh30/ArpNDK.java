package it.alessangiorgi.ipneigh30;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class ArpNDK {

    /* renamed from: a  reason: collision with root package name */
    private static final String f90605a = "ArpNDK";

    /* renamed from: b  reason: collision with root package name */
    private static final String f90606b = "Arp table reading failed, are you using targetSdk 32 and an Android 13 device?";

    static {
        System.loadLibrary("ipneigh-android");
    }

    private static native int ARPFromJNI(int i10);

    public static String a() {
        StringBuilder sb2 = new StringBuilder();
        try {
            ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
            ParcelFileDescriptor parcelFileDescriptor = createPipe[0];
            ParcelFileDescriptor parcelFileDescriptor2 = createPipe[1];
            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
            if (ARPFromJNI(parcelFileDescriptor2.detachFd()) != 0) {
                return f90606b;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(autoCloseInputStream, StandardCharsets.UTF_8));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                Log.e(f90605a, "getARP: " + readLine);
                sb2.append(readLine);
                sb2.append("\n");
            }
            return sb2.toString();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }
}

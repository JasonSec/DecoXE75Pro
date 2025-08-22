package com.tplink.tpble;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;

public class c0 {
    private static BluetoothAdapter a(Context context) {
        BluetoothManager bluetoothManager;
        if (context == null || (bluetoothManager = (BluetoothManager) context.getSystemService(OnBoardingAnalysisBean.APEntry.BLUETOOTH)) == null) {
            return null;
        }
        return bluetoothManager.getAdapter();
    }

    public static void b(Activity activity) {
        activity.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    public static boolean c(Context context) {
        BluetoothAdapter a10 = a(context);
        return a10 != null && a10.isEnabled();
    }

    public static boolean d(Context context) {
        LocationManager locationManager;
        if (context == null || (locationManager = (LocationManager) context.getSystemService("location")) == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    public static void e(Context context) {
        BluetoothAdapter a10 = a(context);
        if (a10 != null) {
            a10.enable();
        }
    }
}

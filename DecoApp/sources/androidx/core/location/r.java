package androidx.core.location;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public interface r extends LocationListener {
    void onFlushComplete(int i10) {
    }

    void onLocationChanged(@NonNull List<Location> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            onLocationChanged(list.get(i10));
        }
    }

    void onProviderDisabled(@NonNull String str) {
    }

    void onProviderEnabled(@NonNull String str) {
    }

    void onStatusChanged(@NonNull String str, int i10, @Nullable Bundle bundle) {
    }
}

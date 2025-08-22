package chip.platform;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

public class PreferencesKeyValueStoreManager implements KeyValueStoreManager {
    private final String PREFERENCE_FILE_KEY = "chip.platform.KeyValueStore";
    private final String TAG = KeyValueStoreManager.class.getSimpleName();
    private SharedPreferences preferences;

    public PreferencesKeyValueStoreManager(Context context) {
        this.preferences = context.getSharedPreferences("chip.platform.KeyValueStore", 0);
    }

    public void delete(String str) {
        this.preferences.edit().remove(str).apply();
    }

    public String get(String str) {
        String string = this.preferences.getString(str, (String) null);
        if (string == null) {
            String str2 = this.TAG;
            Log.d(str2, "Key '" + str + "' not found in shared preferences");
        }
        return string;
    }

    public void set(String str, String str2) {
        this.preferences.edit().putString(str, str2).apply();
    }
}

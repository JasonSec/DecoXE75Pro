package chip.platform;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Base64;
import java.util.Map;
import java.util.UUID;

public class PreferencesConfigurationManager implements ConfigurationManager {
    private final String PREFERENCE_FILE_KEY = "chip.platform.ConfigurationManager";
    private final String TAG = KeyValueStoreManager.class.getSimpleName();
    private SharedPreferences preferences;

    public PreferencesConfigurationManager(Context context) {
        this.preferences = context.getSharedPreferences("chip.platform.ConfigurationManager", 0);
        try {
            String key = getKey(ConfigurationManager.kConfigNamespace_ChipFactory, ConfigurationManager.kConfigKey_UniqueId);
            if (!this.preferences.contains(key)) {
                this.preferences.edit().putString(key, UUID.randomUUID().toString().replaceAll("-", "")).apply();
            }
        } catch (AndroidChipPlatformException e10) {
            e10.printStackTrace();
        }
    }

    private String getKey(String str, String str2) throws AndroidChipPlatformException {
        if (str != null && str2 != null) {
            return str + ":" + str2;
        } else if (str == null || str2 != null) {
            throw new AndroidChipPlatformException();
        } else {
            return str + ":";
        }
    }

    public void clearConfigValue(String str, String str2) throws AndroidChipPlatformException {
        SharedPreferences.Editor clear;
        if (str != null && str2 != null) {
            clear = this.preferences.edit().remove(getKey(str, str2));
        } else if (str != null && str2 == null) {
            String key = getKey(str, (String) null);
            SharedPreferences.Editor edit = this.preferences.edit();
            for (Map.Entry<String, ?> key2 : this.preferences.getAll().entrySet()) {
                String str3 = (String) key2.getKey();
                if (str3.startsWith(key)) {
                    edit.remove(str3);
                }
            }
            edit.apply();
            return;
        } else if (str == null && str2 == null) {
            clear = this.preferences.edit().clear();
        } else {
            return;
        }
        clear.apply();
    }

    public boolean configValueExists(String str, String str2) throws AndroidChipPlatformException {
        return this.preferences.contains(getKey(str, str2));
    }

    public byte[] readConfigValueBin(String str, String str2) throws AndroidChipPlatformException {
        String key = getKey(str, str2);
        if (this.preferences.contains(key)) {
            return Base64.getDecoder().decode(this.preferences.getString(key, (String) null));
        }
        String str3 = this.TAG;
        Log.d(str3, "Key '" + key + "' not found in shared preferences");
        throw new AndroidChipPlatformException();
    }

    public long readConfigValueLong(String str, String str2) throws AndroidChipPlatformException {
        String key = getKey(str, str2);
        key.hashCode();
        char c10 = 65535;
        switch (key.hashCode()) {
            case -1052036721:
                if (key.equals("chip-factory:hardware-ver")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1038552502:
                if (key.equals("chip-factory:product-id")) {
                    c10 = 1;
                    break;
                }
                break;
            case -881918589:
                if (key.equals("chip-factory:software-version")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 1;
            case 1:
                return 32771;
            case 2:
                return 1;
            default:
                if (this.preferences.contains(key)) {
                    return this.preferences.getLong(key, Long.MAX_VALUE);
                }
                String str3 = this.TAG;
                Log.d(str3, "Key '" + key + "' not found in shared preferences");
                throw new AndroidChipPlatformException();
        }
    }

    public String readConfigValueStr(String str, String str2) throws AndroidChipPlatformException {
        String key = getKey(str, str2);
        key.hashCode();
        char c10 = 65535;
        switch (key.hashCode()) {
            case -2130344416:
                if (key.equals("chip-factory:product-url")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1929739266:
                if (key.equals("chip-factory:mfg-date")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1616392198:
                if (key.equals("chip-factory:product-name")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1254840078:
                if (key.equals("chip-factory:part-number")) {
                    c10 = 3;
                    break;
                }
                break;
            case -566229773:
                if (key.equals("chip-factory:hardware-ver-str")) {
                    c10 = 4;
                    break;
                }
                break;
            case 903669694:
                if (key.equals("chip-factory:serial-num")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1429591909:
                if (key.equals("chip-factory:product-label")) {
                    c10 = 6;
                    break;
                }
                break;
            case 1492432615:
                if (key.equals("chip-factory:software-version-str")) {
                    c10 = 7;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "https://buildwithmatter.com/";
            case 1:
                return "2021-12-06";
            case 2:
                return "TEST_ANDROID_PRODUCT";
            case 3:
                return "TEST_ANDROID_PRODUCT_BLUE";
            case 4:
                return "TEST_ANDROID_VERSION";
            case 5:
                return "TEST_ANDROID_SN";
            case 6:
                return "X10";
            case 7:
                return "prerelease(android)";
            default:
                if (this.preferences.contains(key)) {
                    return this.preferences.getString(key, (String) null);
                }
                String str3 = this.TAG;
                Log.d(str3, "Key '" + key + "' not found in shared preferences");
                throw new AndroidChipPlatformException();
        }
    }

    public void writeConfigValueBin(String str, String str2, byte[] bArr) throws AndroidChipPlatformException {
        SharedPreferences.Editor editor;
        String key = getKey(str, str2);
        if (bArr != null) {
            editor = this.preferences.edit().putString(key, Base64.getEncoder().encodeToString(bArr));
        } else {
            editor = this.preferences.edit().remove(key);
        }
        editor.apply();
    }

    public void writeConfigValueLong(String str, String str2, long j10) throws AndroidChipPlatformException {
        this.preferences.edit().putLong(getKey(str, str2), j10).apply();
    }

    public void writeConfigValueStr(String str, String str2, String str3) throws AndroidChipPlatformException {
        this.preferences.edit().putString(getKey(str, str2), str3).apply();
    }
}

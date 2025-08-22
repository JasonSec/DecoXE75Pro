package com.tplink.apps.network.kasa.base.devices;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.apps.network.kasa.base.devices.common.TPTimeZone;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

public class TimeZoneInfo {
    private static final String LOG_TAG = "TimeZoneInfo";
    public static final String TIMEZONE_ID_CONFIG_FILENAME = "timezone_id.json";
    public static final String TIMEZONE_KEY_DST = "dst";
    public static final String TIMEZONE_KEY_INDEX = "index";
    public static final String TIMEZONE_KEY_OFFSET = "offset";
    private Calendar calendar;
    private Context context;
    private TPTimeZone sdkTimezone;
    private TimeZone timezone;
    private JSONObject timezoneFwIndexJson;
    private JSONObject timezoneIDJson = null;
    private String timezoneId = null;

    public TimeZoneInfo(Context context2) {
        this.context = context2;
        Calendar instance = Calendar.getInstance();
        this.calendar = instance;
        this.timezone = instance.getTimeZone();
    }

    private String getBestMatchedTimezoneId(TimeZone timeZone) {
        if (this.timezoneIDJson == null || this.timezoneFwIndexJson == null) {
            try {
                this.timezoneIDJson = new JSONObject(loadJSONFromAsset(TIMEZONE_ID_CONFIG_FILENAME));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        if (this.timezoneIDJson.has(timeZone.getID())) {
            Log.d(LOG_TAG, "timezone precise index match!");
            return timeZone.getID();
        }
        String uTCOffsetString = getUTCOffsetString(timeZone);
        boolean useDaylightTime = timeZone.useDaylightTime();
        Iterator<String> keys = this.timezoneIDJson.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                JSONObject jSONObject = this.timezoneIDJson.getJSONObject(next);
                if (jSONObject.has("offset") && jSONObject.has(TIMEZONE_KEY_DST) && uTCOffsetString.equals(jSONObject.getString("offset")) && useDaylightTime == jSONObject.getBoolean(TIMEZONE_KEY_DST)) {
                    Log.d(LOG_TAG, "timezone best index match found!");
                    Log.d(LOG_TAG, jSONObject.toString());
                    return next;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        Log.d(LOG_TAG, "timezone no index match! Fall back to Pacific Time");
        return "US/Pacific";
    }

    public static int getDayCount(int i10, int i11) {
        Calendar instance = Calendar.getInstance();
        instance.clear();
        instance.set(1, i10);
        instance.set(2, i11 - 1);
        int actualMaximum = instance.getActualMaximum(5);
        if (actualMaximum < 28 || actualMaximum > 31) {
            return 0;
        }
        return actualMaximum;
    }

    private String getUTCOffsetString(TimeZone timeZone) {
        double rawOffset = (double) (timeZone.getRawOffset() / 3600000);
        if (rawOffset == 0.0d) {
            return "UTC";
        }
        return ("UTC" + String.format("%+06.2f", new Object[]{Double.valueOf(rawOffset)})).replace('.', ':');
    }

    public int getDay() {
        return this.calendar.get(5);
    }

    public int getDayOfWeek() {
        return this.calendar.get(7) - 1;
    }

    public int getHour() {
        return this.calendar.get(11);
    }

    public int getMin() {
        return this.calendar.get(12);
    }

    public int getMonth() {
        return this.calendar.get(2) + 1;
    }

    public TPTimeZone getSdkTimezone() {
        return this.sdkTimezone;
    }

    public int getSec() {
        return this.calendar.get(13);
    }

    public String getTimezoneId() {
        return !TextUtils.isEmpty(this.timezoneId) ? this.timezoneId : getTimezoneIdFromLocal();
    }

    public String getTimezoneIdFromLocal() {
        if (this.timezone == null) {
            Log.d(LOG_TAG, "timezone object null | reinit");
            Calendar instance = Calendar.getInstance();
            this.calendar = instance;
            this.timezone = instance.getTimeZone();
        }
        Log.d(LOG_TAG, "get local index " + this.timezone.getID());
        return getBestMatchedTimezoneId(this.timezone);
    }

    public int getTzHour() {
        return 7;
    }

    public int getTzMin() {
        return 0;
    }

    public int getTzSec() {
        return 0;
    }

    public int getYear() {
        return this.calendar.get(1);
    }

    public String loadJSONFromAsset(String str) {
        try {
            InputStream open = this.context.getAssets().open(str);
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            return new String(bArr, "UTF-8");
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public void setSdkTimezone(TPTimeZone tPTimeZone) {
        this.sdkTimezone = tPTimeZone;
    }
}

package chip.devicecontroller.model;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

public final class EventState {
    private static final String TAG = "EventState";
    private long eventNumber;
    private JSONObject json;
    private int priorityLevel;
    private long systemTimeStamp;
    private byte[] tlv;
    private Object valueObject;

    public EventState(long j10, int i10, long j11, Object obj, byte[] bArr, String str) {
        this.eventNumber = j10;
        this.priorityLevel = i10;
        this.systemTimeStamp = j11;
        this.valueObject = obj;
        this.tlv = bArr;
        try {
            this.json = new JSONObject(str);
        } catch (JSONException e10) {
            Log.e(TAG, "Error parsing JSON string", e10);
        }
    }

    public long getEventNumber() {
        return this.eventNumber;
    }

    public JSONObject getJson() {
        return this.json;
    }

    public int getPriorityLevel() {
        return this.priorityLevel;
    }

    public long getSystemTimeStamp() {
        return this.systemTimeStamp;
    }

    public byte[] getTlv() {
        return this.tlv;
    }

    public Object getValue() {
        return this.valueObject;
    }

    public String toString() {
        return this.valueObject.toString();
    }
}

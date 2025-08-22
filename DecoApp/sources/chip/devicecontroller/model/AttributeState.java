package chip.devicecontroller.model;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

public final class AttributeState {
    private static final String TAG = "AttributeState";
    private JSONObject json;
    private byte[] tlv;
    private Object valueObject;

    public AttributeState(Object obj, byte[] bArr, String str) {
        this.valueObject = obj;
        this.tlv = bArr;
        try {
            this.json = new JSONObject(str);
        } catch (JSONException e10) {
            Log.e(TAG, "Error parsing JSON string", e10);
        }
    }

    public JSONObject getJson() {
        return this.json;
    }

    public byte[] getTlv() {
        return this.tlv;
    }

    public Object getValue() {
        return this.valueObject;
    }
}

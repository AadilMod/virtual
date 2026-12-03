package p000;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class tg3 {

    /* JADX INFO: renamed from: a */
    public static final HashMap f12379a;

    static {
        HashMap map = new HashMap();
        f12379a = map;
        map.put("auth/invalid-provider-id", "INVALID_PROVIDER_ID");
        map.put("auth/invalid-cert-hash", "INVALID_CERT_HASH");
        map.put("auth/network-request-failed", "WEB_NETWORK_REQUEST_FAILED");
        map.put("auth/web-storage-unsupported", "WEB_STORAGE_UNSUPPORTED");
        map.put("auth/operation-not-allowed", "OPERATION_NOT_ALLOWED");
    }

    /* JADX INFO: renamed from: a */
    public static Status m7542a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("code");
            String string2 = jSONObject.getString("message");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                HashMap map = f12379a;
                if (map.containsKey(string)) {
                    return mb1.m5288F(((String) map.get(string)) + ':' + string2);
                }
            }
            return mb1.m5288F("WEB_INTERNAL_ERROR:" + str);
        } catch (JSONException e) {
            return mb1.m5288F("WEB_INTERNAL_ERROR:" + str + "[ " + e.getLocalizedMessage() + " ]");
        }
    }
}

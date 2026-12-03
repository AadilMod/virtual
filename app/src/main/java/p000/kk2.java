package p000;

import android.text.TextUtils;
import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class kk2 {

    /* JADX INFO: renamed from: a */
    public final String f6828a;

    /* JADX INFO: renamed from: b */
    public final String f6829b;

    /* JADX INFO: renamed from: c */
    public final long f6830c;

    public kk2(String str, String str2, long j) {
        this.f6828a = str;
        this.f6829b = str2;
        this.f6830c = j;
    }

    /* JADX INFO: renamed from: a */
    public static String m4798a(String str, String str2, long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static kk2 m4799b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new kk2(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new kk2(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }
}

package p000;

import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class hf3 {

    /* JADX INFO: renamed from: a */
    public static final e31 f4956a = new e31("JSONParser", new String[0]);

    /* JADX INFO: renamed from: a */
    public static ArrayList m3702a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objM3705d = jSONArray.get(i);
            if (objM3705d instanceof JSONArray) {
                objM3705d = m3702a((JSONArray) objM3705d);
            } else if (objM3705d instanceof JSONObject) {
                objM3705d = m3705d((JSONObject) objM3705d);
            }
            arrayList.add(objM3705d);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static Map m3703b(String str) {
        do0.m2304g(str);
        List listM9068w = new z42(new wz1(new vi3('.'), 19)).m9068w(str);
        if (listM9068w.size() < 2) {
            f4956a.m2578b("Invalid idToken ".concat(str), new Object[0]);
            return new HashMap();
        }
        String str2 = (String) listM9068w.get(1);
        C0942va c0942vaM3704c = m3704c(new String(str2 == null ? null : Base64.decode(str2, 11), StandardCharsets.UTF_8));
        return c0942vaM3704c == null ? new HashMap() : c0942vaM3704c;
    }

    /* JADX INFO: renamed from: c */
    public static C0942va m3704c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject != JSONObject.NULL) {
                return m3705d(jSONObject);
            }
            return null;
        } catch (Exception e) {
            throw new wa3(e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C0942va m3705d(JSONObject jSONObject) throws JSONException {
        C0942va c0942va = new C0942va(0);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objM3705d = jSONObject.get(next);
            if (objM3705d instanceof JSONArray) {
                objM3705d = m3702a((JSONArray) objM3705d);
            } else if (objM3705d instanceof JSONObject) {
                objM3705d = m3705d((JSONObject) objM3705d);
            }
            c0942va.put(next, objM3705d);
        }
        return c0942va;
    }
}

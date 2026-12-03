package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class mc3 implements cc3 {

    /* JADX INFO: renamed from: a */
    public wz1 f7725a;

    @Override // p000.cc3
    public final cc3 zza(String str) throws ib3 {
        wz1 wz1Var;
        nc3 nc3Var;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("users")) {
                this.f7725a = new wz1(14);
                return this;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("users");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                wz1Var = new wz1(new ArrayList());
            } else {
                ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                boolean z = false;
                int i = 0;
                while (i < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    if (jSONObject2 == null) {
                        nc3Var = new nc3();
                        nc3Var.f8371f = new z42();
                        int i2 = pb3.f10263b;
                        nc3Var.f8378m = ad3.f195e;
                    } else {
                        String strM9217a = zk2.m9217a(jSONObject2.optString("localId", null));
                        String strM9217a2 = zk2.m9217a(jSONObject2.optString("email", null));
                        boolean zOptBoolean = jSONObject2.optBoolean("emailVerified", z);
                        String strM9217a3 = zk2.m9217a(jSONObject2.optString("displayName", null));
                        String strM9217a4 = zk2.m9217a(jSONObject2.optString("photoUrl", null));
                        z42 z42VarM9056s = z42.m9056s(jSONObject2.optJSONArray("providerUserInfo"));
                        zk2.m9217a(jSONObject2.optString("rawPassword", null));
                        nc3Var = new nc3(strM9217a, strM9217a2, zOptBoolean, strM9217a3, strM9217a4, z42VarM9056s, zk2.m9217a(jSONObject2.optString("phoneNumber", null)), jSONObject2.optLong("createdAt", 0L), jSONObject2.optLong("lastLoginAt", 0L), qc3.m6725a(jSONObject2.optJSONArray("mfaInfo")), de3.m2237c(jSONObject2.optJSONArray("passkeyInfo")));
                    }
                    arrayList.add(nc3Var);
                    i++;
                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                    z = false;
                }
                wz1Var = new wz1(arrayList);
            }
            this.f7725a = wz1Var;
            return this;
        } catch (NullPointerException e) {
            e = e;
            throw v41.m7875A(e, "mc3", str);
        } catch (JSONException e2) {
            e = e2;
            throw v41.m7875A(e, "mc3", str);
        }
    }
}

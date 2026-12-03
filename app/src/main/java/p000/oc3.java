package p000;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class oc3 implements cc3 {

    /* JADX INFO: renamed from: a */
    public String f8939a;

    /* JADX INFO: renamed from: b */
    public ad3 f8940b;

    @Override // p000.cc3
    public final cc3 zza(String str) throws ib3 {
        ad3 ad3VarM6441u;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f8939a = zk2.m9217a(jSONObject.optString("recaptchaKey"));
            if (jSONObject.has("recaptchaEnforcementState")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recaptchaEnforcementState");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    int i = pb3.f10263b;
                    ad3VarM6441u = ad3.f195e;
                } else {
                    Object[] objArrCopyOf = new Object[4];
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                        jc3 jc3Var = jSONObject2 == null ? new jc3(null, null) : new jc3(zk2.m9217a(jSONObject2.optString("provider")), zk2.m9217a(jSONObject2.optString("enforcementState")));
                        int length = objArrCopyOf.length;
                        int i4 = i3 + 1;
                        int iM4239K = iw2.m4239K(length, i4);
                        if (iM4239K > length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM4239K);
                        }
                        objArrCopyOf[i3] = jc3Var;
                        i2++;
                        i3 = i4;
                    }
                    ad3VarM6441u = pb3.m6441u(i3, objArrCopyOf);
                }
                this.f8940b = ad3VarM6441u;
            }
            return this;
        } catch (NullPointerException e) {
            e = e;
            throw v41.m7875A(e, "oc3", str);
        } catch (JSONException e2) {
            e = e2;
            throw v41.m7875A(e, "oc3", str);
        }
    }
}

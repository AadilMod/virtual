package p000;

import android.text.TextUtils;
import android.util.Log;
import java.text.ParseException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class qc3 {

    /* JADX INFO: renamed from: a */
    public final String f10855a;

    /* JADX INFO: renamed from: b */
    public final String f10856b;

    /* JADX INFO: renamed from: c */
    public final String f10857c;

    /* JADX INFO: renamed from: d */
    public final long f10858d;

    /* JADX INFO: renamed from: e */
    public final uc3 f10859e;

    public qc3(String str, String str2, String str3, long j, uc3 uc3Var) {
        if (!TextUtils.isEmpty(str) && uc3Var != null) {
            Log.e("MfaInfo", "Cannot have both MFA phone_info and totp_info");
            pt1.m6581o("Cannot have both MFA phone_info and totp_info");
            throw null;
        }
        this.f10855a = str;
        do0.m2304g(str2);
        this.f10856b = str2;
        this.f10857c = str3;
        this.f10858d = j;
        this.f10859e = uc3Var;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m6725a(JSONArray jSONArray) throws JSONException {
        long jM4017v;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String strM9217a = zk2.m9217a(jSONObject.optString("phoneInfo"));
            String strM9217a2 = zk2.m9217a(jSONObject.optString("mfaEnrollmentId"));
            String strM9217a3 = zk2.m9217a(jSONObject.optString("displayName"));
            String strOptString = jSONObject.optString("enrolledAt", "");
            try {
                ie3 ie3VarM7268b = se3.m7268b(strOptString);
                se3.m7267a(ie3VarM7268b);
                jM4017v = ie3VarM7268b.m4017v();
            } catch (ParseException e) {
                Log.w("MfaInfo", "Could not parse timestamp as ISOString. Invalid ISOString \"" + strOptString + '\"', e);
                jM4017v = 0;
            }
            qc3 qc3Var = new qc3(strM9217a, strM9217a2, strM9217a3, jM4017v, jSONObject.opt("totpInfo") != null ? new uc3() : null);
            jSONObject.optString("unobfuscatedPhoneInfo");
            arrayList.add(qc3Var);
        }
        return arrayList;
    }
}

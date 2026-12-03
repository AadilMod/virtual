package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class de3 extends AbstractC0333f1 {
    public static final Parcelable.Creator<de3> CREATOR = new m73(28);

    /* JADX INFO: renamed from: a */
    public final String f2971a;

    /* JADX INFO: renamed from: b */
    public final String f2972b;

    /* JADX INFO: renamed from: c */
    public final String f2973c;

    public de3(String str, String str2, String str3) {
        this.f2971a = str;
        this.f2972b = str2;
        this.f2973c = str3;
    }

    /* JADX INFO: renamed from: c */
    public static ad3 m2237c(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            int i = pb3.f10263b;
            return ad3.f195e;
        }
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            de3 de3Var = new de3(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName"));
            int length = objArrCopyOf.length;
            int i4 = i3 + 1;
            int iM4239K = iw2.m4239K(length, i4);
            if (iM4239K > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM4239K);
            }
            objArrCopyOf[i3] = de3Var;
            i2++;
            i3 = i4;
        }
        return pb3.m6441u(i3, objArrCopyOf);
    }

    /* JADX INFO: renamed from: d */
    public static final de3 m2238d(JSONObject jSONObject) {
        return new de3(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName"));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f2971a, false);
        f40.m2904I(parcel, 2, this.f2972b, false);
        f40.m2904I(parcel, 3, this.f2973c, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

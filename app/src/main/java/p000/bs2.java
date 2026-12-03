package p000;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class bs2 extends cp1 {
    public static final Parcelable.Creator<bs2> CREATOR = new ue3(2);

    /* JADX INFO: renamed from: a */
    public final String f1423a;

    /* JADX INFO: renamed from: b */
    public final String f1424b;

    /* JADX INFO: renamed from: c */
    public final long f1425c;

    /* JADX INFO: renamed from: d */
    public final uc3 f1426d;

    public bs2(String str, String str2, long j, uc3 uc3Var) {
        do0.m2304g(str);
        this.f1423a = str;
        this.f1424b = str2;
        this.f1425c = j;
        do0.m2307j(uc3Var, "totpInfo cannot be null.");
        this.f1426d = uc3Var;
    }

    @Override // p000.cp1
    /* JADX INFO: renamed from: c */
    public final String mo1194c() {
        return "totp";
    }

    @Override // p000.cp1
    /* JADX INFO: renamed from: d */
    public final JSONObject mo1195d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "totp");
            jSONObject.putOpt("uid", this.f1423a);
            jSONObject.putOpt("displayName", this.f1424b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f1425c));
            jSONObject.putOpt("totpInfo", this.f1426d);
            return jSONObject;
        } catch (JSONException e) {
            throw new wa3(e);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f1423a, false);
        f40.m2904I(parcel, 2, this.f1424b, false);
        f40.m2915V(parcel, 3, 8);
        parcel.writeLong(this.f1425c);
        f40.m2903H(parcel, 4, this.f1426d, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

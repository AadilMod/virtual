package p000;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class hx1 extends cp1 {
    public static final Parcelable.Creator<hx1> CREATOR = new ue3(0);

    /* JADX INFO: renamed from: a */
    public final String f5268a;

    /* JADX INFO: renamed from: b */
    public final String f5269b;

    /* JADX INFO: renamed from: c */
    public final long f5270c;

    /* JADX INFO: renamed from: d */
    public final String f5271d;

    public hx1(String str, String str2, long j, String str3) {
        do0.m2304g(str);
        this.f5268a = str;
        this.f5269b = str2;
        this.f5270c = j;
        do0.m2304g(str3);
        this.f5271d = str3;
    }

    @Override // p000.cp1
    /* JADX INFO: renamed from: c */
    public final String mo1194c() {
        return "phone";
    }

    @Override // p000.cp1
    /* JADX INFO: renamed from: d */
    public final JSONObject mo1195d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "phone");
            jSONObject.putOpt("uid", this.f5268a);
            jSONObject.putOpt("displayName", this.f5269b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f5270c));
            jSONObject.putOpt("phoneNumber", this.f5271d);
            return jSONObject;
        } catch (JSONException e) {
            throw new wa3(e);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f5268a, false);
        f40.m2904I(parcel, 2, this.f5269b, false);
        f40.m2915V(parcel, 3, 8);
        parcel.writeLong(this.f5270c);
        f40.m2904I(parcel, 4, this.f5271d, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

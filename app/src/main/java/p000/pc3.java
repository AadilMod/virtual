package p000;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class pc3 extends AbstractC0333f1 implements cc3 {
    public static final Parcelable.Creator<pc3> CREATOR = new m73(22);

    /* JADX INFO: renamed from: a */
    public String f10273a;

    /* JADX INFO: renamed from: b */
    public String f10274b;

    /* JADX INFO: renamed from: c */
    public Long f10275c;

    /* JADX INFO: renamed from: d */
    public String f10276d;

    /* JADX INFO: renamed from: e */
    public Long f10277e;

    public pc3(String str, String str2, Long l) {
        this(str, str2, l, "Bearer", Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: c */
    public static pc3 m6446c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            pc3 pc3Var = new pc3();
            pc3Var.f10273a = jSONObject.optString("refresh_token", null);
            pc3Var.f10274b = jSONObject.optString("access_token", null);
            pc3Var.f10275c = Long.valueOf(jSONObject.optLong("expires_in"));
            pc3Var.f10276d = jSONObject.optString("token_type", null);
            pc3Var.f10277e = Long.valueOf(jSONObject.optLong("issued_at"));
            return pc3Var;
        } catch (JSONException e) {
            throw new wa3(e);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m6447d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refresh_token", this.f10273a);
            jSONObject.put("access_token", this.f10274b);
            jSONObject.put("expires_in", this.f10275c);
            jSONObject.put("token_type", this.f10276d);
            jSONObject.put("issued_at", this.f10277e);
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new wa3(e);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6448e() {
        return System.currentTimeMillis() + 300000 < (this.f10275c.longValue() * 1000) + this.f10277e.longValue();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 2, this.f10273a, false);
        f40.m2904I(parcel, 3, this.f10274b, false);
        Long l = this.f10275c;
        f40.m2902G(parcel, 4, Long.valueOf(l == null ? 0L : l.longValue()));
        f40.m2904I(parcel, 5, this.f10276d, false);
        Long l2 = this.f10277e;
        l2.getClass();
        f40.m2902G(parcel, 6, l2);
        f40.m2926d0(parcel, iM2916W);
    }

    @Override // p000.cc3
    public final /* bridge */ /* synthetic */ cc3 zza(String str) throws ib3 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f10273a = zk2.m9217a(jSONObject.optString("refresh_token"));
            this.f10274b = zk2.m9217a(jSONObject.optString("access_token"));
            this.f10275c = Long.valueOf(jSONObject.optLong("expires_in", 0L));
            this.f10276d = zk2.m9217a(jSONObject.optString("token_type"));
            this.f10277e = Long.valueOf(System.currentTimeMillis());
            return this;
        } catch (NullPointerException | JSONException e) {
            throw v41.m7875A(e, "pc3", str);
        }
    }

    public pc3(String str, String str2, Long l, String str3, Long l2) {
        this.f10273a = str;
        this.f10274b = str2;
        this.f10275c = l;
        this.f10276d = str3;
        this.f10277e = l2;
    }

    public pc3() {
        this.f10277e = Long.valueOf(System.currentTimeMillis());
    }
}

package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class rj3 extends AbstractC0333f1 {
    public static final Parcelable.Creator<rj3> CREATOR = new ue3(22);

    /* JADX INFO: renamed from: a */
    public final boolean f11573a;

    /* JADX INFO: renamed from: b */
    public final pj3 f11574b;

    public rj3(boolean z, pj3 pj3Var) {
        this.f11573a = z;
        this.f11574b = pj3Var;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m7040c() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f11573a) {
                jSONObject.put("enabled", true);
            }
            pj3 pj3Var = this.f11574b;
            byte[] bArrM6500x = pj3Var == null ? null : pj3Var.m6500x();
            if (bArrM6500x != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("first", Base64.encodeToString(Arrays.copyOf(bArrM6500x, 32), 11));
                if (bArrM6500x.length == 64) {
                    jSONObject2.put("second", Base64.encodeToString(Arrays.copyOfRange(bArrM6500x, 32, 64), 11));
                }
                jSONObject.put("results", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e) {
            C0933v1.m7863j("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rj3)) {
            return false;
        }
        rj3 rj3Var = (rj3) obj;
        return this.f11573a == rj3Var.f11573a && gf2.m3360n(this.f11574b, rj3Var.f11574b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f11573a), this.f11574b});
    }

    public final String toString() {
        return hl0.m3742g("AuthenticationExtensionsPrfOutputs{", m7040c().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f11573a ? 1 : 0);
        pj3 pj3Var = this.f11574b;
        f40.m2900A(parcel, 2, pj3Var == null ? null : pj3Var.m6500x(), false);
        f40.m2926d0(parcel, iM2916W);
    }
}

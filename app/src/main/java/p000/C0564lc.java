package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lc */
/* JADX INFO: loaded from: classes.dex */
public final class C0564lc extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0564lc> CREATOR = new ue3(12);

    /* JADX INFO: renamed from: a */
    public final yw2 f7172a;

    /* JADX INFO: renamed from: b */
    public final mi3 f7173b;

    /* JADX INFO: renamed from: c */
    public final C0601mc f7174c;

    /* JADX INFO: renamed from: d */
    public final rj3 f7175d;

    /* JADX INFO: renamed from: e */
    public final String f7176e;

    public C0564lc(yw2 yw2Var, mi3 mi3Var, C0601mc c0601mc, rj3 rj3Var, String str) {
        this.f7172a = yw2Var;
        this.f7173b = mi3Var;
        this.f7174c = c0601mc;
        this.f7175d = rj3Var;
        this.f7176e = str;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m5012c() {
        try {
            JSONObject jSONObject = new JSONObject();
            C0601mc c0601mc = this.f7174c;
            if (c0601mc != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", c0601mc.f7714a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            yw2 yw2Var = this.f7172a;
            if (yw2Var != null) {
                jSONObject.put("uvm", yw2Var.m8959c());
            }
            rj3 rj3Var = this.f7175d;
            if (rj3Var != null) {
                jSONObject.put("prf", rj3Var.m7040c());
            }
            String str = this.f7176e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            C0933v1.m7863j("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0564lc)) {
            return false;
        }
        C0564lc c0564lc = (C0564lc) obj;
        return gf2.m3360n(this.f7172a, c0564lc.f7172a) && gf2.m3360n(this.f7173b, c0564lc.f7173b) && gf2.m3360n(this.f7174c, c0564lc.f7174c) && gf2.m3360n(this.f7175d, c0564lc.f7175d) && gf2.m3360n(this.f7176e, c0564lc.f7176e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7172a, this.f7173b, this.f7174c, this.f7175d, this.f7176e});
    }

    public final String toString() {
        return hl0.m3742g("AuthenticationExtensionsClientOutputs{", m5012c().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f7172a, i, false);
        f40.m2903H(parcel, 2, this.f7173b, i, false);
        f40.m2903H(parcel, 3, this.f7174c, i, false);
        f40.m2903H(parcel, 4, this.f7175d, i, false);
        f40.m2904I(parcel, 5, this.f7176e, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

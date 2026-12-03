package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: nc */
/* JADX INFO: loaded from: classes.dex */
public final class C0638nc extends AbstractC0527kc {
    public static final Parcelable.Creator<C0638nc> CREATOR = new ue3(23);

    /* JADX INFO: renamed from: a */
    public final pj3 f8357a;

    /* JADX INFO: renamed from: b */
    public final pj3 f8358b;

    /* JADX INFO: renamed from: c */
    public final pj3 f8359c;

    /* JADX INFO: renamed from: d */
    public final pj3 f8360d;

    /* JADX INFO: renamed from: e */
    public final pj3 f8361e;

    public C0638nc(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        do0.m2306i(bArr);
        pj3 pj3VarM6498w = pj3.m6498w(bArr, bArr.length);
        do0.m2306i(bArr2);
        pj3 pj3VarM6498w2 = pj3.m6498w(bArr2, bArr2.length);
        do0.m2306i(bArr3);
        pj3 pj3VarM6498w3 = pj3.m6498w(bArr3, bArr3.length);
        do0.m2306i(bArr4);
        pj3 pj3VarM6498w4 = pj3.m6498w(bArr4, bArr4.length);
        pj3 pj3VarM6498w5 = bArr5 == null ? null : pj3.m6498w(bArr5, bArr5.length);
        this.f8357a = pj3VarM6498w;
        this.f8358b = pj3VarM6498w2;
        this.f8359c = pj3VarM6498w3;
        this.f8360d = pj3VarM6498w4;
        this.f8361e = pj3VarM6498w5;
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m5603e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", do0.m2314q(this.f8358b.m6500x()));
            jSONObject.put("authenticatorData", do0.m2314q(this.f8359c.m6500x()));
            jSONObject.put("signature", do0.m2314q(this.f8360d.m6500x()));
            pj3 pj3Var = this.f8361e;
            if (pj3Var == null) {
                return jSONObject;
            }
            jSONObject.put("userHandle", do0.m2314q(pj3Var == null ? null : pj3Var.m6500x()));
            return jSONObject;
        } catch (JSONException e) {
            C0933v1.m7863j("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0638nc)) {
            return false;
        }
        C0638nc c0638nc = (C0638nc) obj;
        return gf2.m3360n(this.f8357a, c0638nc.f8357a) && gf2.m3360n(this.f8358b, c0638nc.f8358b) && gf2.m3360n(this.f8359c, c0638nc.f8359c) && gf2.m3360n(this.f8360d, c0638nc.f8360d) && gf2.m3360n(this.f8361e, c0638nc.f8361e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.f8357a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f8358b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f8359c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f8360d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f8361e}))});
    }

    public final String toString() {
        za3 za3Var = new za3(getClass().getSimpleName());
        zi3 zi3Var = bj3.f1315d;
        byte[] bArrM6500x = this.f8357a.m6500x();
        za3Var.m9101d(zi3Var.m1069c(bArrM6500x, bArrM6500x.length), "keyHandle");
        byte[] bArrM6500x2 = this.f8358b.m6500x();
        za3Var.m9101d(zi3Var.m1069c(bArrM6500x2, bArrM6500x2.length), "clientDataJSON");
        byte[] bArrM6500x3 = this.f8359c.m6500x();
        za3Var.m9101d(zi3Var.m1069c(bArrM6500x3, bArrM6500x3.length), "authenticatorData");
        byte[] bArrM6500x4 = this.f8360d.m6500x();
        za3Var.m9101d(zi3Var.m1069c(bArrM6500x4, bArrM6500x4.length), "signature");
        pj3 pj3Var = this.f8361e;
        byte[] bArrM6500x5 = pj3Var == null ? null : pj3Var.m6500x();
        if (bArrM6500x5 != null) {
            za3Var.m9101d(zi3Var.m1069c(bArrM6500x5, bArrM6500x5.length), "userHandle");
        }
        return za3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2900A(parcel, 2, this.f8357a.m6500x(), false);
        f40.m2900A(parcel, 3, this.f8358b.m6500x(), false);
        f40.m2900A(parcel, 4, this.f8359c.m6500x(), false);
        f40.m2900A(parcel, 5, this.f8360d.m6500x(), false);
        pj3 pj3Var = this.f8361e;
        f40.m2900A(parcel, 6, pj3Var == null ? null : pj3Var.m6500x(), false);
        f40.m2926d0(parcel, iM2916W);
    }
}

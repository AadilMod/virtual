package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: oc */
/* JADX INFO: loaded from: classes.dex */
public final class C0675oc extends AbstractC0527kc {
    public static final Parcelable.Creator<C0675oc> CREATOR = new ue3(25);

    /* JADX INFO: renamed from: a */
    public final pj3 f8933a;

    /* JADX INFO: renamed from: b */
    public final pj3 f8934b;

    /* JADX INFO: renamed from: c */
    public final pj3 f8935c;

    /* JADX INFO: renamed from: d */
    public final String[] f8936d;

    public C0675oc(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        do0.m2306i(bArr);
        pj3 pj3VarM6498w = pj3.m6498w(bArr, bArr.length);
        do0.m2306i(bArr2);
        pj3 pj3VarM6498w2 = pj3.m6498w(bArr2, bArr2.length);
        do0.m2306i(bArr3);
        pj3 pj3VarM6498w3 = pj3.m6498w(bArr3, bArr3.length);
        this.f8933a = pj3VarM6498w;
        this.f8934b = pj3VarM6498w2;
        this.f8935c = pj3VarM6498w3;
        do0.m2306i(strArr);
        this.f8936d = strArr;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x014b A[Catch: JSONException -> 0x01ae, dk3 -> 0x01b1, TRY_LEAVE, TryCatch #4 {dk3 -> 0x01b1, blocks: (B:49:0x0140, B:51:0x014b, B:56:0x0160, B:59:0x017c, B:61:0x0191, B:63:0x0196, B:68:0x01b4, B:69:0x01b9, B:70:0x01ba, B:71:0x01bf, B:76:0x01ca, B:78:0x01d7, B:80:0x01e4, B:81:0x01f8, B:82:0x01fd, B:83:0x01fe, B:84:0x0203, B:91:0x0229, B:92:0x022e), top: B:148:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:85:0x0204  */
    /* JADX WARN: Code duplicated, block: B:90:0x0228  */
    /* JADX INFO: renamed from: e */
    public final JSONObject m5844e() {
        JSONObject jSONObject;
        ek3 ek3Var;
        byte[] bArrM1233H;
        String[] strArr = this.f8936d;
        try {
            JSONObject jSONObject2 = new JSONObject();
            pj3 pj3Var = this.f8934b;
            if (pj3Var != null) {
                jSONObject2.put("clientDataJSON", do0.m2314q(pj3Var.m6500x()));
            }
            pj3 pj3Var2 = this.f8935c;
            if (pj3Var2 != null) {
                jSONObject2.put("attestationObject", do0.m2314q(pj3Var2.m6500x()));
            }
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < strArr.length; i++) {
                if (strArr[i].equals("cable")) {
                    jSONArray.put(i, "hybrid");
                } else {
                    jSONArray.put(i, strArr[i]);
                }
            }
            try {
                jSONObject2.put("transports", jSONArray);
                try {
                    try {
                        ek3 ek3Var2 = (ek3) ((bk3) ek3.m2749q(pj3Var2.m6500x()).m2750c(bk3.class)).f1326b.get(new ck3("authData"));
                        if (ek3Var2 != null) {
                            pj3 pj3Var3 = ((yj3) ek3Var2.m2750c(yj3.class)).f15007a;
                            byte[] bArr = pj3Var3.f10362b;
                            ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(bArr, 0, pj3Var3.mo5374s()).asReadOnlyBuffer();
                            try {
                                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 32);
                                if ((byteBufferAsReadOnlyBuffer.get() & 64) != 0) {
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 4);
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 16);
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + byteBufferAsReadOnlyBuffer.getShort());
                                    try {
                                        try {
                                            int iPosition = byteBufferAsReadOnlyBuffer.position();
                                            int iM6497v = pj3.m6497v(iPosition, bArr.length, pj3Var3.mo5374s());
                                            gk3 gk3Var = new gk3((iM6497v == 0 ? pj3.f10360c : new mj3(bArr, iPosition, iM6497v)).m6499u());
                                            try {
                                                ek3 ek3VarM2444C = dy0.m2444C(gk3Var);
                                                try {
                                                    gk3Var.close();
                                                } catch (IOException unused) {
                                                }
                                                yg3 yg3Var = ((bk3) ek3VarM2444C.m2750c(bk3.class)).f1326b;
                                                ek3 ek3Var3 = (ek3) yg3Var.get(new ak3(3L));
                                                ek3 ek3Var4 = (ek3) yg3Var.get(new ak3(1L));
                                                if (ek3Var3 == null || ek3Var4 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                try {
                                                    long j = ((ak3) ek3Var3.m2750c(ak3.class)).f315a;
                                                    long j2 = ((ak3) ek3Var4.m2750c(ak3.class)).f315a;
                                                    if (j2 == 1) {
                                                        jSONObject = jSONObject2;
                                                        try {
                                                            ek3Var = (ek3) yg3Var.get(new ak3(-1L));
                                                            if (ek3Var != null) {
                                                                throw new IllegalArgumentException("COSE key missing required fields");
                                                            }
                                                            long j3 = ((ak3) ek3Var.m2750c(ak3.class)).f315a;
                                                            if (j2 != 2 && j3 == 1) {
                                                                ek3 ek3Var5 = (ek3) yg3Var.get(new ak3(-2L));
                                                                ek3 ek3Var6 = (ek3) yg3Var.get(new ak3(-3L));
                                                                if (ek3Var5 == null || ek3Var6 == null) {
                                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                                }
                                                                pj3 pj3Var4 = ((yj3) ek3Var5.m2750c(yj3.class)).f15007a;
                                                                pj3 pj3Var5 = ((yj3) ek3Var6.m2750c(yj3.class)).f15007a;
                                                                if (pj3Var4.f10362b.length != 32 || pj3Var5.f10362b.length != 32) {
                                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                                }
                                                                bArrM1233H = by0.m1233H(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), pj3Var4.m6500x(), pj3Var5.m6500x());
                                                            } else if (j2 == 1 || j3 != 6) {
                                                                bArrM1233H = null;
                                                            } else {
                                                                ek3 ek3Var7 = (ek3) yg3Var.get(new ak3(-2L));
                                                                if (ek3Var7 == null) {
                                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                                }
                                                                pj3 pj3Var6 = ((yj3) ek3Var7.m2750c(yj3.class)).f15007a;
                                                                if (pj3Var6.f10362b.length != 32) {
                                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                                }
                                                                bArrM1233H = by0.m1233H(Base64.decode("MCowBQYDK2VwAyEA", 0), pj3Var6.m6500x());
                                                            }
                                                        } catch (dk3 e) {
                                                            e = e;
                                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                                        }
                                                    } else if (j2 == 2) {
                                                        j2 = 2;
                                                        jSONObject = jSONObject2;
                                                        ek3Var = (ek3) yg3Var.get(new ak3(-1L));
                                                        if (ek3Var != null) {
                                                            throw new IllegalArgumentException("COSE key missing required fields");
                                                        }
                                                        long j4 = ((ak3) ek3Var.m2750c(ak3.class)).f315a;
                                                        if (j2 != 2) {
                                                            if (j2 == 1) {
                                                                bArrM1233H = null;
                                                            } else {
                                                                bArrM1233H = null;
                                                            }
                                                        } else if (j2 == 1) {
                                                            bArrM1233H = null;
                                                        } else {
                                                            bArrM1233H = null;
                                                        }
                                                    } else {
                                                        jSONObject = jSONObject2;
                                                        bArrM1233H = null;
                                                    }
                                                    JSONObject jSONObject3 = jSONObject;
                                                    jSONObject3.put("authenticatorData", do0.m2314q(pj3Var3.m6500x()));
                                                    jSONObject3.put("publicKeyAlgorithm", j);
                                                    if (bArrM1233H != null) {
                                                        jSONObject3.put("publicKey", Base64.encodeToString(bArrM1233H, 11));
                                                    }
                                                    return jSONObject3;
                                                } catch (dk3 e2) {
                                                    e = e2;
                                                }
                                            } catch (Throwable th) {
                                                try {
                                                    try {
                                                        gk3Var.close();
                                                    } catch (IOException unused2) {
                                                    }
                                                    try {
                                                        throw th;
                                                    } catch (zj3 e3) {
                                                        e = e3;
                                                        throw new IllegalArgumentException("failed to parse COSE key", e);
                                                    }
                                                } catch (dk3 e4) {
                                                    e = e4;
                                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                                }
                                            }
                                        } catch (dk3 e5) {
                                            e = e5;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    } catch (zj3 e6) {
                                        e = e6;
                                        throw new IllegalArgumentException("failed to parse COSE key", e);
                                    }
                                    C0933v1.m7863j("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                                    return null;
                                }
                                try {
                                    throw new IllegalArgumentException("authData does not include credential data");
                                } catch (IllegalArgumentException e7) {
                                    e = e7;
                                }
                            } catch (IllegalArgumentException e8) {
                                e = e8;
                            }
                            throw new IllegalArgumentException("ill-formed authenticator data", e);
                        }
                        try {
                            throw new IllegalArgumentException("attestation object missing authData");
                        } catch (dk3 e9) {
                            e = e9;
                        }
                    } catch (dk3 e10) {
                        e = e10;
                    }
                    throw new IllegalArgumentException("authData value has wrong type", e);
                } catch (dk3 e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (zj3 e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0675oc)) {
            return false;
        }
        C0675oc c0675oc = (C0675oc) obj;
        return gf2.m3360n(this.f8933a, c0675oc.f8933a) && gf2.m3360n(this.f8934b, c0675oc.f8934b) && gf2.m3360n(this.f8935c, c0675oc.f8935c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.f8933a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f8934b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f8935c}))});
    }

    public final String toString() {
        za3 za3Var = new za3(getClass().getSimpleName());
        zi3 zi3Var = bj3.f1315d;
        byte[] bArrM6500x = this.f8933a.m6500x();
        za3Var.m9101d(zi3Var.m1069c(bArrM6500x, bArrM6500x.length), "keyHandle");
        byte[] bArrM6500x2 = this.f8934b.m6500x();
        za3Var.m9101d(zi3Var.m1069c(bArrM6500x2, bArrM6500x2.length), "clientDataJSON");
        byte[] bArrM6500x3 = this.f8935c.m6500x();
        za3Var.m9101d(zi3Var.m1069c(bArrM6500x3, bArrM6500x3.length), "attestationObject");
        za3Var.m9101d(Arrays.toString(this.f8936d), "transports");
        return za3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2900A(parcel, 2, this.f8933a.m6500x(), false);
        f40.m2900A(parcel, 3, this.f8934b.m6500x(), false);
        f40.m2900A(parcel, 4, this.f8935c.m6500x(), false);
        String[] strArr = this.f8936d;
        if (strArr != null) {
            int iM2916W2 = f40.m2916W(parcel, 5);
            parcel.writeStringArray(strArr);
            f40.m2926d0(parcel, iM2916W2);
        }
        f40.m2926d0(parcel, iM2916W);
    }
}

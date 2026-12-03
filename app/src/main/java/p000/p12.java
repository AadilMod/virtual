package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p12 extends AbstractC0333f1 {
    public static final Parcelable.Creator<p12> CREATOR = new m73(27);

    /* JADX INFO: renamed from: a */
    public final String f10065a;

    /* JADX INFO: renamed from: b */
    public final String f10066b;

    /* JADX INFO: renamed from: c */
    public final pj3 f10067c;

    /* JADX INFO: renamed from: d */
    public final C0675oc f10068d;

    /* JADX INFO: renamed from: e */
    public final C0638nc f10069e;

    /* JADX INFO: renamed from: f */
    public final C0720pc f10070f;

    /* JADX INFO: renamed from: m */
    public final C0564lc f10071m;

    /* JADX INFO: renamed from: n */
    public final String f10072n;

    public p12(String str, String str2, byte[] bArr, C0675oc c0675oc, C0638nc c0638nc, C0720pc c0720pc, C0564lc c0564lc, String str3) {
        pj3 pj3VarM6498w = bArr == null ? null : pj3.m6498w(bArr, bArr.length);
        boolean z = false;
        do0.m2301d("Must provide a response object.", (c0675oc != null && c0638nc == null && c0720pc == null) || (c0675oc == null && c0638nc != null && c0720pc == null) || (c0675oc == null && c0638nc == null && c0720pc != null));
        if (c0720pc != null || (str != null && pj3VarM6498w != null)) {
            z = true;
        }
        do0.m2301d("Must provide id and rawId if not an error response.", z);
        this.f10065a = str;
        this.f10066b = str2;
        this.f10067c = pj3VarM6498w;
        this.f10068d = c0675oc;
        this.f10069e = c0638nc;
        this.f10070f = c0720pc;
        this.f10071m = c0564lc;
        this.f10072n = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p12)) {
            return false;
        }
        p12 p12Var = (p12) obj;
        return gf2.m3360n(this.f10065a, p12Var.f10065a) && gf2.m3360n(this.f10066b, p12Var.f10066b) && gf2.m3360n(this.f10067c, p12Var.f10067c) && gf2.m3360n(this.f10068d, p12Var.f10068d) && gf2.m3360n(this.f10069e, p12Var.f10069e) && gf2.m3360n(this.f10070f, p12Var.f10070f) && gf2.m3360n(this.f10071m, p12Var.f10071m) && gf2.m3360n(this.f10072n, p12Var.f10072n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10065a, this.f10066b, this.f10067c, this.f10069e, this.f10068d, this.f10070f, this.f10071m, this.f10072n});
    }

    public final String toString() {
        pj3 pj3Var = this.f10067c;
        String strM2314q = do0.m2314q(pj3Var == null ? null : pj3Var.m6500x());
        String strValueOf = String.valueOf(this.f10068d);
        String strValueOf2 = String.valueOf(this.f10069e);
        String strValueOf3 = String.valueOf(this.f10070f);
        String strValueOf4 = String.valueOf(this.f10071m);
        StringBuilder sbM5074o = li2.m5074o("PublicKeyCredential{\n id='", this.f10065a, "', \n type='", this.f10066b, "', \n rawId=");
        sbM5074o.append(strM2314q);
        sbM5074o.append(", \n registerResponse=");
        sbM5074o.append(strValueOf);
        sbM5074o.append(", \n signResponse=");
        sbM5074o.append(strValueOf2);
        sbM5074o.append(", \n errorResponse=");
        sbM5074o.append(strValueOf3);
        sbM5074o.append(", \n extensionsClientOutputs=");
        sbM5074o.append(strValueOf4);
        sbM5074o.append(", \n authenticatorAttachment='");
        sbM5074o.append(this.f10072n);
        sbM5074o.append("'}");
        return sbM5074o.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        nk3.f8517a.getClass();
        if (AbstractC0694on.f9871k == null) {
            AbstractC0694on.f9871k = new tm0();
        }
        synchronized (AbstractC0694on.f9870j) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }
}

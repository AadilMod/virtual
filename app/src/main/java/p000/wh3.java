package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class wh3 extends AbstractC0527kc {
    public static final Parcelable.Creator<wh3> CREATOR = new ue3(18);

    /* JADX INFO: renamed from: a */
    public final String f13896a;

    /* JADX INFO: renamed from: b */
    public final String f13897b;

    /* JADX INFO: renamed from: c */
    public final String f13898c;

    /* JADX INFO: renamed from: d */
    public final vc3 f13899d;

    /* JADX INFO: renamed from: e */
    public final String f13900e;

    /* JADX INFO: renamed from: f */
    public final String f13901f;

    /* JADX INFO: renamed from: m */
    public final String f13902m;

    public wh3(String str, String str2, String str3, vc3 vc3Var, String str4, String str5, String str6) {
        this.f13896a = str == null ? "" : str;
        this.f13897b = str2;
        this.f13898c = str3;
        this.f13899d = vc3Var;
        this.f13900e = str4;
        this.f13901f = str5;
        this.f13902m = str6;
    }

    /* JADX INFO: renamed from: e */
    public static wh3 m8271e(vc3 vc3Var) {
        do0.m2307j(vc3Var, "Must specify a non-null webSignInCredential");
        return new wh3(null, null, null, vc3Var, null, null, null);
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: c */
    public final String mo1267c() {
        return this.f13896a;
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: d */
    public final AbstractC0527kc mo1268d() {
        return new wh3(this.f13896a, this.f13897b, this.f13898c, this.f13899d, this.f13900e, this.f13901f, this.f13902m);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f13896a, false);
        f40.m2904I(parcel, 2, this.f13897b, false);
        f40.m2904I(parcel, 3, this.f13898c, false);
        f40.m2903H(parcel, 4, this.f13899d, i, false);
        f40.m2904I(parcel, 5, this.f13900e, false);
        f40.m2904I(parcel, 6, this.f13901f, false);
        f40.m2904I(parcel, 7, this.f13902m, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

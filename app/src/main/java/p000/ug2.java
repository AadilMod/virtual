package p000;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ug2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<ug2> CREATOR = new m73(12);

    /* JADX INFO: renamed from: a */
    public final String f12787a;

    /* JADX INFO: renamed from: b */
    public final String f12788b;

    /* JADX INFO: renamed from: c */
    public final String f12789c;

    /* JADX INFO: renamed from: d */
    public final String f12790d;

    /* JADX INFO: renamed from: e */
    public final Uri f12791e;

    /* JADX INFO: renamed from: f */
    public final String f12792f;

    /* JADX INFO: renamed from: m */
    public final String f12793m;

    /* JADX INFO: renamed from: n */
    public final String f12794n;

    /* JADX INFO: renamed from: o */
    public final p12 f12795o;

    public ug2(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, p12 p12Var) {
        do0.m2306i(str);
        this.f12787a = str;
        this.f12788b = str2;
        this.f12789c = str3;
        this.f12790d = str4;
        this.f12791e = uri;
        this.f12792f = str5;
        this.f12793m = str6;
        this.f12794n = str7;
        this.f12795o = p12Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ug2)) {
            return false;
        }
        ug2 ug2Var = (ug2) obj;
        return gf2.m3360n(this.f12787a, ug2Var.f12787a) && gf2.m3360n(this.f12788b, ug2Var.f12788b) && gf2.m3360n(this.f12789c, ug2Var.f12789c) && gf2.m3360n(this.f12790d, ug2Var.f12790d) && gf2.m3360n(this.f12791e, ug2Var.f12791e) && gf2.m3360n(this.f12792f, ug2Var.f12792f) && gf2.m3360n(this.f12793m, ug2Var.f12793m) && gf2.m3360n(this.f12794n, ug2Var.f12794n) && gf2.m3360n(this.f12795o, ug2Var.f12795o);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12787a, this.f12788b, this.f12789c, this.f12790d, this.f12791e, this.f12792f, this.f12793m, this.f12794n, this.f12795o});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f12787a, false);
        f40.m2904I(parcel, 2, this.f12788b, false);
        f40.m2904I(parcel, 3, this.f12789c, false);
        f40.m2904I(parcel, 4, this.f12790d, false);
        f40.m2903H(parcel, 5, this.f12791e, i, false);
        f40.m2904I(parcel, 6, this.f12792f, false);
        f40.m2904I(parcel, 7, this.f12793m, false);
        f40.m2904I(parcel, 8, this.f12794n, false);
        f40.m2903H(parcel, 9, this.f12795o, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

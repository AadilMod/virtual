package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class bz0 extends AbstractC0527kc {
    public static final Parcelable.Creator<bz0> CREATOR = new m73(26);

    /* JADX INFO: renamed from: a */
    public final String f1503a;

    /* JADX INFO: renamed from: b */
    public final String f1504b;

    public bz0(String str, String str2) {
        if (str == null && str2 == null) {
            pt1.m6581o("Must specify an idToken or an accessToken.");
            throw null;
        }
        if (str != null && str.length() == 0) {
            pt1.m6581o("idToken cannot be empty");
            throw null;
        }
        if (str2 != null && str2.length() == 0) {
            pt1.m6581o("accessToken cannot be empty");
            throw null;
        }
        this.f1503a = str;
        this.f1504b = str2;
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: c */
    public final String mo1267c() {
        return "google.com";
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: d */
    public final AbstractC0527kc mo1268d() {
        return new bz0(this.f1503a, this.f1504b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f1503a, false);
        f40.m2904I(parcel, 2, this.f1504b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

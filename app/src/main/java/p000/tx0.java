package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class tx0 extends AbstractC0527kc {
    public static final Parcelable.Creator<tx0> CREATOR = new m73(25);

    /* JADX INFO: renamed from: a */
    public final String f12561a;

    public tx0(String str) {
        do0.m2304g(str);
        this.f12561a = str;
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: c */
    public final String mo1267c() {
        return "github.com";
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: d */
    public final AbstractC0527kc mo1268d() {
        return new tx0(this.f12561a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f12561a, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

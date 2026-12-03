package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class kt2 extends AbstractC0527kc {
    public static final Parcelable.Creator<kt2> CREATOR = new ue3(3);

    /* JADX INFO: renamed from: a */
    public final String f6945a;

    /* JADX INFO: renamed from: b */
    public final String f6946b;

    public kt2(String str, String str2) {
        do0.m2304g(str);
        this.f6945a = str;
        do0.m2304g(str2);
        this.f6946b = str2;
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: c */
    public final String mo1267c() {
        return "twitter.com";
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: d */
    public final AbstractC0527kc mo1268d() {
        return new kt2(this.f6945a, this.f6946b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f6945a, false);
        f40.m2904I(parcel, 2, this.f6946b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class wg2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<wg2> CREATOR = new a72(2);

    /* JADX INFO: renamed from: a */
    public final String f13876a;

    /* JADX INFO: renamed from: b */
    public final String f13877b;

    /* JADX INFO: renamed from: c */
    public final Bundle f13878c;

    public wg2(String str, String str2, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.f13876a = str;
        this.f13877b = str2;
        this.f13878c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f13876a, false);
        f40.m2904I(parcel, 2, this.f13877b, false);
        f40.m2959z(parcel, 3, this.f13878c);
        f40.m2926d0(parcel, iM2916W);
    }
}

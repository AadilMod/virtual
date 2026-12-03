package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: tz */
/* JADX INFO: loaded from: classes.dex */
public final class C0893tz extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0893tz> CREATOR = new c83(20);

    /* JADX INFO: renamed from: a */
    public final String f12573a;

    /* JADX INFO: renamed from: b */
    public final Bundle f12574b;

    public C0893tz(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.f12573a = str;
        this.f12574b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f12573a, false);
        f40.m2959z(parcel, 2, this.f12574b);
        f40.m2926d0(parcel, iM2916W);
    }
}

package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ki0 extends AbstractC0333f1 {
    public static final Parcelable.Creator<ki0> CREATOR = new c83(26);

    /* JADX INFO: renamed from: a */
    public final Bundle f6793a;

    public ki0(Bundle bundle) {
        bundle.getClass();
        this.f6793a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2959z(parcel, 1, this.f6793a);
        f40.m2926d0(parcel, iM2916W);
    }
}

package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: wz */
/* JADX INFO: loaded from: classes.dex */
public final class C1004wz extends AbstractC0333f1 {
    public static final Parcelable.Creator<C1004wz> CREATOR = new c83(22);

    /* JADX INFO: renamed from: a */
    public final Bundle f14155a;

    public C1004wz(Bundle bundle) {
        bundle.getClass();
        this.f14155a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2959z(parcel, 1, this.f14155a);
        f40.m2926d0(parcel, iM2916W);
    }
}

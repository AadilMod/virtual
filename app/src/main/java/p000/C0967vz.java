package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: vz */
/* JADX INFO: loaded from: classes.dex */
public final class C0967vz extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0967vz> CREATOR = new c83(21);

    /* JADX INFO: renamed from: a */
    public final Bundle f13654a;

    public C0967vz(Bundle bundle) {
        bundle.getClass();
        this.f13654a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2959z(parcel, 1, this.f13654a);
        f40.m2926d0(parcel, iM2916W);
    }
}

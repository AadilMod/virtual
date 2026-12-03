package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: hq */
/* JADX INFO: loaded from: classes.dex */
public final class C0432hq extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0432hq> CREATOR = new c83(15);

    /* JADX INFO: renamed from: a */
    public final Bundle f5138a;

    public C0432hq(Bundle bundle) {
        bundle.getClass();
        this.f5138a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2959z(parcel, 1, this.f5138a);
        f40.m2926d0(parcel, iM2916W);
    }
}

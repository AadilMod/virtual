package p000;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ur */
/* JADX INFO: loaded from: classes.dex */
public final class C0922ur extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0922ur> CREATOR = new m73(14);

    /* JADX INFO: renamed from: a */
    public final Intent f12955a;

    public C0922ur(Intent intent) {
        this.f12955a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f12955a, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

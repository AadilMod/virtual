package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class nw1 extends AbstractC0333f1 {
    public static final Parcelable.Creator<nw1> CREATOR = new ww0(20);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f8716a;

    public nw1(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.f8716a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f8716a, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class uo1 extends AbstractC0333f1 {
    public static final Parcelable.Creator<uo1> CREATOR = new a72(11);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f12906a;

    public uo1(PendingIntent pendingIntent) {
        this.f12906a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f12906a, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

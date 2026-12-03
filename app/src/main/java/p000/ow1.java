package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ow1 extends AbstractC0333f1 {
    public static final Parcelable.Creator<ow1> CREATOR = new ww0(21);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f10009a;

    public ow1(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.f10009a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f10009a, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

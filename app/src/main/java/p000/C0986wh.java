package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: wh */
/* JADX INFO: loaded from: classes.dex */
public final class C0986wh extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0986wh> CREATOR = new m73(3);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f13881a;

    public C0986wh(PendingIntent pendingIntent) {
        do0.m2306i(pendingIntent);
        this.f13881a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f13881a, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

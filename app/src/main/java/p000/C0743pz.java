package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: pz */
/* JADX INFO: loaded from: classes.dex */
public final class C0743pz extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0743pz> CREATOR = new c83(18);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f10594a;

    /* JADX INFO: renamed from: b */
    public final C0893tz f10595b;

    public C0743pz(C0893tz c0893tz, PendingIntent pendingIntent) {
        this.f10594a = pendingIntent;
        this.f10595b = c0893tz;
        if (pendingIntent == null && c0893tz == null) {
            pt1.m6581o("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f10594a, i, false);
        f40.m2903H(parcel, 2, this.f10595b, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

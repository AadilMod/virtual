package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ic2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<ic2> CREATOR = new m73(10);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f5475a;

    public ic2(PendingIntent pendingIntent) {
        do0.m2306i(pendingIntent);
        this.f5475a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ic2) {
            return gf2.m3360n(this.f5475a, ((ic2) obj).f5475a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5475a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f5475a, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class hc2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<hc2> CREATOR = new m73(9);

    /* JADX INFO: renamed from: a */
    public final PendingIntent f4916a;

    public hc2(PendingIntent pendingIntent) {
        this.f4916a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hc2) {
            return gf2.m3360n(this.f4916a, ((hc2) obj).f4916a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4916a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f4916a, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

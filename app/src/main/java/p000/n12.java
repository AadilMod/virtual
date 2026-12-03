package p000;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class n12 extends AbstractC0333f1 {
    public static final Parcelable.Creator<n12> CREATOR = new ue3(4);

    /* JADX INFO: renamed from: a */
    public final int f8131a;

    /* JADX INFO: renamed from: b */
    public final PendingIntent f8132b;

    /* JADX INFO: renamed from: c */
    public final int f8133c;

    /* JADX INFO: renamed from: d */
    public final byte[] f8134d;

    /* JADX INFO: renamed from: e */
    public final int f8135e;

    /* JADX INFO: renamed from: f */
    public final Bundle f8136f;

    public n12(int i, int i2, PendingIntent pendingIntent, int i3, Bundle bundle, byte[] bArr) {
        this.f8135e = i;
        this.f8131a = i2;
        this.f8133c = i3;
        this.f8136f = bundle;
        this.f8134d = bArr;
        this.f8132b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f8131a);
        f40.m2903H(parcel, 2, this.f8132b, i, false);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f8133c);
        f40.m2959z(parcel, 4, this.f8136f);
        f40.m2900A(parcel, 5, this.f8134d, false);
        f40.m2915V(parcel, 1000, 4);
        parcel.writeInt(this.f8135e);
        f40.m2926d0(parcel, iM2916W);
    }
}

package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ka2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<ka2> CREATOR = new m73(19);

    /* JADX INFO: renamed from: a */
    public final int f6702a;

    /* JADX INFO: renamed from: b */
    public final boolean f6703b;

    /* JADX INFO: renamed from: c */
    public final boolean f6704c;

    /* JADX INFO: renamed from: d */
    public final int f6705d;

    /* JADX INFO: renamed from: e */
    public final int f6706e;

    public ka2(int i, boolean z, boolean z2, int i2, int i3) {
        this.f6702a = i;
        this.f6703b = z;
        this.f6704c = z2;
        this.f6705d = i2;
        this.f6706e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f6702a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f6703b ? 1 : 0);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f6704c ? 1 : 0);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f6705d);
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f6706e);
        f40.m2926d0(parcel, iM2916W);
    }
}

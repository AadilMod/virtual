package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class tn3 extends AbstractC0333f1 {
    public static final Parcelable.Creator<tn3> CREATOR = new in3(1);

    /* JADX INFO: renamed from: a */
    public final boolean f12464a;

    /* JADX INFO: renamed from: b */
    public final String f12465b;

    /* JADX INFO: renamed from: c */
    public final int f12466c;

    /* JADX INFO: renamed from: d */
    public final int f12467d;

    /* JADX INFO: renamed from: e */
    public final long f12468e;

    public tn3(int i, int i2, long j, String str, boolean z) {
        int i3;
        int i4;
        this.f12464a = z;
        this.f12465b = str;
        int[] iArr = {1, 2, 3, 4, 5, 6};
        int i5 = 0;
        while (true) {
            i3 = 1;
            if (i5 >= 6) {
                i4 = 1;
                break;
            }
            i4 = iArr[i5];
            int i6 = i4 - 1;
            if (i4 == 0) {
                throw null;
            }
            if (i6 == i) {
                break;
            } else {
                i5++;
            }
        }
        this.f12466c = i4 - 1;
        int[] iArr2 = {1, 2, 3};
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = iArr2[i7];
            int i9 = i8 - 1;
            if (i8 == 0) {
                throw null;
            }
            if (i9 == i2) {
                i3 = i8;
                break;
            }
        }
        this.f12467d = i3 - 1;
        this.f12468e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f12464a ? 1 : 0);
        f40.m2904I(parcel, 2, this.f12465b, false);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f12466c);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f12467d);
        f40.m2915V(parcel, 5, 8);
        parcel.writeLong(this.f12468e);
        f40.m2926d0(parcel, iM2916W);
    }
}

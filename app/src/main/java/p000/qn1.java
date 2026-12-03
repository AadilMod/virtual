package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class qn1 extends AbstractC0333f1 {
    public static final Parcelable.Creator<qn1> CREATOR = new a72(26);

    /* JADX INFO: renamed from: a */
    public final int f11057a;

    /* JADX INFO: renamed from: b */
    public final int f11058b;

    /* JADX INFO: renamed from: c */
    public final int f11059c;

    /* JADX INFO: renamed from: d */
    public final long f11060d;

    /* JADX INFO: renamed from: e */
    public final long f11061e;

    /* JADX INFO: renamed from: f */
    public final String f11062f;

    /* JADX INFO: renamed from: m */
    public final String f11063m;

    /* JADX INFO: renamed from: n */
    public final int f11064n;

    /* JADX INFO: renamed from: o */
    public final int f11065o;

    public qn1(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.f11057a = i;
        this.f11058b = i2;
        this.f11059c = i3;
        this.f11060d = j;
        this.f11061e = j2;
        this.f11062f = str;
        this.f11063m = str2;
        this.f11064n = i4;
        this.f11065o = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f11057a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f11058b);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f11059c);
        f40.m2915V(parcel, 4, 8);
        parcel.writeLong(this.f11060d);
        f40.m2915V(parcel, 5, 8);
        parcel.writeLong(this.f11061e);
        f40.m2904I(parcel, 6, this.f11062f, false);
        f40.m2904I(parcel, 7, this.f11063m, false);
        f40.m2915V(parcel, 8, 4);
        parcel.writeInt(this.f11064n);
        f40.m2915V(parcel, 9, 4);
        parcel.writeInt(this.f11065o);
        f40.m2926d0(parcel, iM2916W);
    }
}

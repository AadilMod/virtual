package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class f62 extends AbstractC0333f1 {
    public static final Parcelable.Creator<f62> CREATOR = new ww0(24);

    /* JADX INFO: renamed from: a */
    public final byte[] f3802a;

    /* JADX INFO: renamed from: b */
    public final byte[] f3803b;

    /* JADX INFO: renamed from: c */
    public final String f3804c;

    /* JADX INFO: renamed from: d */
    public final String f3805d;

    /* JADX INFO: renamed from: e */
    public final String f3806e;

    public f62(byte[] bArr, byte[] bArr2, String str, String str2, String str3) {
        bArr.getClass();
        bArr2.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f3802a = bArr;
        this.f3803b = bArr2;
        this.f3804c = str;
        this.f3805d = str2;
        this.f3806e = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2900A(parcel, 1, this.f3802a, false);
        f40.m2900A(parcel, 2, this.f3803b, false);
        f40.m2904I(parcel, 3, this.f3804c, false);
        f40.m2904I(parcel, 4, this.f3805d, false);
        f40.m2904I(parcel, 5, this.f3806e, false);
        f40.m2926d0(parcel, iM2916W);
    }
}

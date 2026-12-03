package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b63 extends AbstractC0333f1 {
    public static final Parcelable.Creator<b63> CREATOR = new a72(20);

    /* JADX INFO: renamed from: a */
    public final int f1180a;

    /* JADX INFO: renamed from: b */
    public final String f1181b;

    /* JADX INFO: renamed from: c */
    public final int f1182c;

    public b63(String str, int i) {
        this.f1180a = 1;
        this.f1181b = str;
        this.f1182c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f1180a);
        f40.m2904I(parcel, 2, this.f1181b, false);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f1182c);
        f40.m2926d0(parcel, iM2916W);
    }

    public b63(int i, int i2, String str) {
        this.f1180a = i;
        this.f1181b = str;
        this.f1182c = i2;
    }
}

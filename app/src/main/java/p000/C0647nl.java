package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: nl */
/* JADX INFO: loaded from: classes.dex */
public final class C0647nl implements Parcelable {
    public static final Parcelable.Creator<C0647nl> CREATOR = new c83(7);

    /* JADX INFO: renamed from: a */
    public final String f8518a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f8519b;

    /* JADX INFO: renamed from: c */
    public final String f8520c;

    public C0647nl(String str, ArrayList arrayList, String str2) {
        this.f8518a = str;
        this.f8519b = arrayList;
        this.f8520c = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.f8518a);
        ArrayList arrayList = this.f8519b;
        parcel.writeInt(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        parcel.writeString(this.f8520c);
    }
}

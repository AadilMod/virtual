package p000;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class yf3 {

    /* JADX INFO: renamed from: a */
    public static final ClassLoader f14946a = yf3.class.getClassLoader();

    /* JADX INFO: renamed from: a */
    public static Parcelable m8852a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m8853b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(hl0.m3740e(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}

package p000;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class e53 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3341a = 0;

    static {
        e53.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m2595a(Parcel parcel) {
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m2596b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(hl0.m3740e(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}

package p000;

import android.os.BadParcelableException;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class fg3 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3947a = 0;

    static {
        fg3.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static void m3062a(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(hl0.m3740e(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}

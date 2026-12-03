package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class gg3 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f4511a = 0;

    static {
        gg3.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m3385a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}

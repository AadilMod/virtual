package p000;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class kn3 extends u43 {
    /* JADX INFO: renamed from: k */
    public final IObjectWrapper m4840k(IObjectWrapper iObjectWrapper, int i, IObjectWrapper iObjectWrapper2) {
        Parcel parcelM7638h = m7638h();
        xf3.m8550c(parcelM7638h, iObjectWrapper);
        parcelM7638h.writeString("com.google.android.gms.providerinstaller.dynamite");
        parcelM7638h.writeInt(i);
        xf3.m8550c(parcelM7638h, iObjectWrapper2);
        Parcel parcelM7637g = m7637g(parcelM7638h, 2);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelM7637g.readStrongBinder());
        parcelM7637g.recycle();
        return iObjectWrapperAsInterface;
    }

    /* JADX INFO: renamed from: l */
    public final IObjectWrapper m4841l(IObjectWrapper iObjectWrapper, int i, IObjectWrapper iObjectWrapper2) {
        Parcel parcelM7638h = m7638h();
        xf3.m8550c(parcelM7638h, iObjectWrapper);
        parcelM7638h.writeString("com.google.android.gms.providerinstaller.dynamite");
        parcelM7638h.writeInt(i);
        xf3.m8550c(parcelM7638h, iObjectWrapper2);
        Parcel parcelM7637g = m7637g(parcelM7638h, 3);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelM7637g.readStrongBinder());
        parcelM7637g.recycle();
        return iObjectWrapperAsInterface;
    }
}

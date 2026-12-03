package p000;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class wm3 extends u43 {
    /* JADX INFO: renamed from: k */
    public final IObjectWrapper m8289k(IObjectWrapper iObjectWrapper, int i) {
        Parcel parcelM7638h = m7638h();
        xf3.m8550c(parcelM7638h, iObjectWrapper);
        parcelM7638h.writeString("com.google.android.gms.providerinstaller.dynamite");
        parcelM7638h.writeInt(i);
        Parcel parcelM7637g = m7637g(parcelM7638h, 2);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelM7637g.readStrongBinder());
        parcelM7637g.recycle();
        return iObjectWrapperAsInterface;
    }

    /* JADX INFO: renamed from: l */
    public final IObjectWrapper m8290l(IObjectWrapper iObjectWrapper, int i) {
        Parcel parcelM7638h = m7638h();
        xf3.m8550c(parcelM7638h, iObjectWrapper);
        parcelM7638h.writeString("com.google.android.gms.providerinstaller.dynamite");
        parcelM7638h.writeInt(i);
        Parcel parcelM7637g = m7637g(parcelM7638h, 4);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelM7637g.readStrongBinder());
        parcelM7637g.recycle();
        return iObjectWrapperAsInterface;
    }

    /* JADX INFO: renamed from: m */
    public final IObjectWrapper m8291m(IObjectWrapper iObjectWrapper, boolean z, long j) {
        Parcel parcelM7638h = m7638h();
        xf3.m8550c(parcelM7638h, iObjectWrapper);
        parcelM7638h.writeString("com.google.android.gms.providerinstaller.dynamite");
        parcelM7638h.writeInt(z ? 1 : 0);
        parcelM7638h.writeLong(j);
        Parcel parcelM7637g = m7637g(parcelM7638h, 7);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelM7637g.readStrongBinder());
        parcelM7637g.recycle();
        return iObjectWrapperAsInterface;
    }

    /* JADX INFO: renamed from: n */
    public final IObjectWrapper m8292n(IObjectWrapper iObjectWrapper, int i, IObjectWrapper iObjectWrapper2) {
        Parcel parcelM7638h = m7638h();
        xf3.m8550c(parcelM7638h, iObjectWrapper);
        parcelM7638h.writeString("com.google.android.gms.providerinstaller.dynamite");
        parcelM7638h.writeInt(i);
        xf3.m8550c(parcelM7638h, iObjectWrapper2);
        Parcel parcelM7637g = m7637g(parcelM7638h, 8);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelM7637g.readStrongBinder());
        parcelM7637g.recycle();
        return iObjectWrapperAsInterface;
    }
}

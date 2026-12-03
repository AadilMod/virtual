package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class pq1 extends AbstractC0588m {
    public static final Parcelable.Creator<pq1> CREATOR = new C0551l(5);

    /* JADX INFO: renamed from: c */
    public Bundle f10451c;

    public pq1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f10451c = parcel.readBundle(classLoader == null ? pq1.class.getClassLoader() : classLoader);
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeBundle(this.f10451c);
    }
}

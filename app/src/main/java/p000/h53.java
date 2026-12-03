package p000;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.play.integrity.internal.InterfaceC0239n;
import com.google.android.play.integrity.internal.InterfaceC0241p;
import com.google.android.play.integrity.internal.InterfaceC0243r;

/* JADX INFO: loaded from: classes.dex */
public final class h53 extends u43 implements InterfaceC0239n {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC0239n
    /* JADX INFO: renamed from: c */
    public final void mo1713c(Bundle bundle, InterfaceC0243r interfaceC0243r) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f12647c);
        int i = e53.f3341a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(interfaceC0243r);
        m7631a(parcelObtain, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC0239n
    /* JADX INFO: renamed from: d */
    public final void mo1714d(Bundle bundle, InterfaceC0241p interfaceC0241p) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f12647c);
        int i = e53.f3341a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(interfaceC0241p);
        m7631a(parcelObtain, 2);
    }
}

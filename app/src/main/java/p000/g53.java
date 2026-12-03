package p000;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.play.integrity.internal.InterfaceC0235i;
import com.google.android.play.integrity.internal.InterfaceC0237k;
import com.google.android.play.integrity.internal.InterfaceC0243r;

/* JADX INFO: loaded from: classes.dex */
public final class g53 extends u43 implements InterfaceC0235i {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC0235i
    /* JADX INFO: renamed from: c */
    public final void mo1709c(Bundle bundle, InterfaceC0243r interfaceC0243r) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f12647c);
        int i = e53.f3341a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(interfaceC0243r);
        m7631a(parcelObtain, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC0235i
    /* JADX INFO: renamed from: d */
    public final void mo1710d(Bundle bundle, InterfaceC0237k interfaceC0237k) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f12647c);
        int i = e53.f3341a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(interfaceC0237k);
        m7631a(parcelObtain, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC0235i
    /* JADX INFO: renamed from: e */
    public final void mo1711e(Bundle bundle, InterfaceC0237k interfaceC0237k) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f12647c);
        int i = e53.f3341a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(interfaceC0237k);
        m7631a(parcelObtain, 2);
    }
}

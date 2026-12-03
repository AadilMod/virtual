package p000;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.identitycredentials.ExportCredentialsToDeviceSetupRequest;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c83 implements Parcelable.Creator {

    /* JADX INFO: renamed from: b */
    public static final c83 f1608b = new c83(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1609a;

    public /* synthetic */ c83(int i) {
        this.f1609a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList;
        boolean zM2513F = false;
        boolean zM2513F2 = false;
        boolean zM2513F3 = false;
        boolean zM2513F4 = false;
        boolean zM2513F5 = false;
        boolean zM2513F6 = false;
        C1072yt c1072yt = null;
        Bundle bundleM2543f = null;
        Uri uri = null;
        Bundle bundleM2543f2 = null;
        Bundle bundleM2543f3 = null;
        Bundle bundleM2543f4 = null;
        String strM2553k = null;
        PendingIntent pendingIntent = null;
        String strM2553k2 = null;
        Bundle bundleM2543f5 = null;
        C0321eq c0321eq = null;
        C0994wp c0994wp = null;
        switch (this.f1609a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return C0901u6.f12656d;
                }
                int iM2532Z = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        c1072yt = (C1072yt) e20.m2551j(parcel, i, C1072yt.CREATOR);
                    } else if (c != 2) {
                        e20.m2527U(parcel, i);
                    } else {
                        zM2513F = e20.m2513F(parcel, i);
                    }
                }
                e20.m2563s(parcel, iM2532Z);
                return new C0901u6(c1072yt, zM2513F);
            case 1:
                C0666o3 c0666o3 = new C0666o3();
                c0666o3.f8821a = parcel.readInt();
                return c0666o3;
            case 2:
                parcel.getClass();
                return new C0005a4(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 3:
                C0671o8 c0671o8 = new C0671o8(parcel);
                c0671o8.f8885a = parcel.readByte() != 0;
                return c0671o8;
            case 4:
                return new C0678of(parcel);
            case 5:
                return new C0723pf(parcel);
            case 6:
                C0017ag c0017ag = new C0017ag();
                c0017ag.f252o = 255;
                c0017ag.f254q = -2;
                c0017ag.f255r = -2;
                c0017ag.f256s = -2;
                c0017ag.f263z = Boolean.TRUE;
                c0017ag.f244a = parcel.readInt();
                c0017ag.f245b = (Integer) parcel.readSerializable();
                c0017ag.f246c = (Integer) parcel.readSerializable();
                c0017ag.f247d = (Integer) parcel.readSerializable();
                c0017ag.f248e = (Integer) parcel.readSerializable();
                c0017ag.f249f = (Integer) parcel.readSerializable();
                c0017ag.f250m = (Integer) parcel.readSerializable();
                c0017ag.f251n = (Integer) parcel.readSerializable();
                c0017ag.f252o = parcel.readInt();
                c0017ag.f253p = parcel.readString();
                c0017ag.f254q = parcel.readInt();
                c0017ag.f255r = parcel.readInt();
                c0017ag.f256s = parcel.readInt();
                c0017ag.f258u = parcel.readString();
                c0017ag.f259v = parcel.readString();
                c0017ag.f260w = parcel.readInt();
                c0017ag.f262y = (Integer) parcel.readSerializable();
                c0017ag.f233A = (Integer) parcel.readSerializable();
                c0017ag.f234B = (Integer) parcel.readSerializable();
                c0017ag.f235C = (Integer) parcel.readSerializable();
                c0017ag.f236D = (Integer) parcel.readSerializable();
                c0017ag.f237E = (Integer) parcel.readSerializable();
                c0017ag.f238F = (Integer) parcel.readSerializable();
                c0017ag.f241I = (Integer) parcel.readSerializable();
                c0017ag.f239G = (Integer) parcel.readSerializable();
                c0017ag.f240H = (Integer) parcel.readSerializable();
                c0017ag.f263z = (Boolean) parcel.readSerializable();
                c0017ag.f257t = (Locale) parcel.readSerializable();
                c0017ag.f242J = (Boolean) parcel.readSerializable();
                c0017ag.f243K = (Integer) parcel.readSerializable();
                return c0017ag;
            case 7:
                parcel.getClass();
                String string = parcel.readString();
                int i2 = parcel.readInt();
                if (i2 < 0) {
                    arrayList = null;
                } else if (i2 == 0) {
                    arrayList = new ArrayList();
                } else {
                    ArrayList arrayList2 = new ArrayList(i2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        byte[] bArr = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr);
                        arrayList2.add(bArr);
                    }
                    arrayList = arrayList2;
                }
                String string2 = parcel.readString();
                if (string == null || arrayList == null) {
                    return null;
                }
                return new C0647nl(string, arrayList, string2);
            case 8:
                int iM2532Z2 = e20.m2532Z(parcel);
                boolean zM2513F7 = true;
                while (parcel.dataPosition() < iM2532Z2) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 1) {
                        zM2513F7 = e20.m2513F(parcel, i4);
                    } else if (c2 != 2) {
                        e20.m2527U(parcel, i4);
                    } else {
                        c0994wp = (C0994wp) e20.m2551j(parcel, i4, C0994wp.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z2);
                return new C1031xp(zM2513F7, c0994wp);
            case 9:
                int iM2532Z3 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z3) {
                    int i5 = parcel.readInt();
                    if (((char) i5) != 1) {
                        e20.m2527U(parcel, i5);
                    } else {
                        zM2513F6 = e20.m2513F(parcel, i5);
                    }
                }
                e20.m2563s(parcel, iM2532Z3);
                return new C1068yp(zM2513F6);
            case 10:
                int iM2532Z4 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z4) {
                    e20.m2527U(parcel, parcel.readInt());
                }
                e20.m2563s(parcel, iM2532Z4);
                return new C0042aq();
            case 11:
                int iM2532Z5 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z5) {
                    e20.m2527U(parcel, parcel.readInt());
                }
                e20.m2563s(parcel, iM2532Z5);
                return new C0248cq();
            case 12:
                int iM2532Z6 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z6) {
                    int i6 = parcel.readInt();
                    if (((char) i6) != 1) {
                        e20.m2527U(parcel, i6);
                    } else {
                        zM2513F5 = e20.m2513F(parcel, i6);
                    }
                }
                e20.m2563s(parcel, iM2532Z6);
                return new C0284dq(zM2513F5);
            case 13:
                int iM2532Z7 = e20.m2532Z(parcel);
                boolean zM2513F8 = true;
                while (parcel.dataPosition() < iM2532Z7) {
                    int i7 = parcel.readInt();
                    char c3 = (char) i7;
                    if (c3 == 1) {
                        zM2513F8 = e20.m2513F(parcel, i7);
                    } else if (c3 != 2) {
                        e20.m2527U(parcel, i7);
                    } else {
                        c0321eq = (C0321eq) e20.m2551j(parcel, i7, C0321eq.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z7);
                return new C0358fq(zM2513F8, c0321eq);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                int iM2532Z8 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z8) {
                    int i8 = parcel.readInt();
                    if (((char) i8) != 1) {
                        e20.m2527U(parcel, i8);
                    } else {
                        zM2513F4 = e20.m2513F(parcel, i8);
                    }
                }
                e20.m2563s(parcel, iM2532Z8);
                return new C0395gq(zM2513F4);
            case 15:
                int iM2532Z9 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z9) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 1) {
                        e20.m2527U(parcel, i9);
                    } else {
                        bundleM2543f5 = e20.m2543f(parcel, i9);
                    }
                }
                e20.m2563s(parcel, iM2532Z9);
                return new C0432hq(bundleM2543f5);
            case 16:
                int iM2532Z10 = e20.m2532Z(parcel);
                ArrayList arrayListM2555l = null;
                while (parcel.dataPosition() < iM2532Z10) {
                    int i10 = parcel.readInt();
                    char c4 = (char) i10;
                    if (c4 == 1) {
                        zM2513F3 = e20.m2513F(parcel, i10);
                    } else if (c4 == 2) {
                        strM2553k2 = e20.m2553k(parcel, i10);
                    } else if (c4 != 3) {
                        e20.m2527U(parcel, i10);
                    } else {
                        arrayListM2555l = e20.m2555l(parcel, i10);
                    }
                }
                e20.m2563s(parcel, iM2532Z10);
                return new C0994wp(zM2513F3, strM2553k2, arrayListM2555l);
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                int iM2532Z11 = e20.m2532Z(parcel);
                String strM2553k3 = null;
                ArrayList arrayListM2555l2 = null;
                boolean zM2513F9 = false;
                while (parcel.dataPosition() < iM2532Z11) {
                    int i11 = parcel.readInt();
                    char c5 = (char) i11;
                    if (c5 == 1) {
                        zM2513F2 = e20.m2513F(parcel, i11);
                    } else if (c5 == 2) {
                        strM2553k3 = e20.m2553k(parcel, i11);
                    } else if (c5 == 3) {
                        zM2513F9 = e20.m2513F(parcel, i11);
                    } else if (c5 != 4) {
                        e20.m2527U(parcel, i11);
                    } else {
                        arrayListM2555l2 = e20.m2555l(parcel, i11);
                    }
                }
                e20.m2563s(parcel, iM2532Z11);
                return new C0321eq(zM2513F2, strM2553k3, zM2513F9, arrayListM2555l2);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                int iM2532Z12 = e20.m2532Z(parcel);
                C0893tz c0893tz = null;
                while (parcel.dataPosition() < iM2532Z12) {
                    int i12 = parcel.readInt();
                    char c6 = (char) i12;
                    if (c6 == 1) {
                        pendingIntent = (PendingIntent) e20.m2551j(parcel, i12, PendingIntent.CREATOR);
                    } else if (c6 != 2) {
                        e20.m2527U(parcel, i12);
                    } else {
                        c0893tz = (C0893tz) e20.m2551j(parcel, i12, C0893tz.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z12);
                return new C0743pz(c0893tz, pendingIntent);
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                int iM2532Z13 = e20.m2532Z(parcel);
                String strM2553k4 = null;
                Bundle bundleM2543f6 = null;
                Bundle bundleM2543f7 = null;
                String strM2553k5 = null;
                String strM2553k6 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < iM2532Z13) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            strM2553k4 = e20.m2553k(parcel, i13);
                            break;
                        case 2:
                            bundleM2543f6 = e20.m2543f(parcel, i13);
                            break;
                        case 3:
                            bundleM2543f7 = e20.m2543f(parcel, i13);
                            break;
                        case 4:
                            strM2553k5 = e20.m2553k(parcel, i13);
                            break;
                        case 5:
                            strM2553k6 = e20.m2553k(parcel, i13);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) e20.m2551j(parcel, i13, ResultReceiver.CREATOR);
                            break;
                        default:
                            e20.m2527U(parcel, i13);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z13);
                return new C0818rz(strM2553k4, bundleM2543f6, bundleM2543f7, strM2553k5, strM2553k6, resultReceiver);
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                int iM2532Z14 = e20.m2532Z(parcel);
                Bundle bundleM2543f8 = null;
                while (parcel.dataPosition() < iM2532Z14) {
                    int i14 = parcel.readInt();
                    char c7 = (char) i14;
                    if (c7 == 1) {
                        strM2553k = e20.m2553k(parcel, i14);
                    } else if (c7 != 2) {
                        e20.m2527U(parcel, i14);
                    } else {
                        bundleM2543f8 = e20.m2543f(parcel, i14);
                    }
                }
                e20.m2563s(parcel, iM2532Z14);
                return new C0893tz(strM2553k, bundleM2543f8);
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                int iM2532Z15 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z15) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 1) {
                        e20.m2527U(parcel, i15);
                    } else {
                        bundleM2543f4 = e20.m2543f(parcel, i15);
                    }
                }
                e20.m2563s(parcel, iM2532Z15);
                return new C0967vz(bundleM2543f4);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                int iM2532Z16 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z16) {
                    int i16 = parcel.readInt();
                    if (((char) i16) != 1) {
                        e20.m2527U(parcel, i16);
                    } else {
                        bundleM2543f3 = e20.m2543f(parcel, i16);
                    }
                }
                e20.m2563s(parcel, iM2532Z16);
                return new C1004wz(bundleM2543f3);
            case 23:
                int iM2532Z17 = e20.m2532Z(parcel);
                String strM2553k7 = "";
                String strM2553k8 = strM2553k7;
                String strM2553k9 = strM2553k8;
                Bundle bundleM2543f9 = null;
                Bundle bundleM2543f10 = null;
                String strM2553k10 = null;
                while (parcel.dataPosition() < iM2532Z17) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            strM2553k7 = e20.m2553k(parcel, i17);
                            break;
                        case 2:
                            bundleM2543f9 = e20.m2543f(parcel, i17);
                            break;
                        case 3:
                            bundleM2543f10 = e20.m2543f(parcel, i17);
                            break;
                        case 4:
                            strM2553k10 = e20.m2553k(parcel, i17);
                            break;
                        case 5:
                            strM2553k8 = e20.m2553k(parcel, i17);
                            break;
                        case 6:
                            strM2553k9 = e20.m2553k(parcel, i17);
                            break;
                        default:
                            e20.m2527U(parcel, i17);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z17);
                return new c00(strM2553k7, bundleM2543f9, bundleM2543f10, strM2553k10, strM2553k8, strM2553k9);
            case 24:
                int iM2532Z18 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z18) {
                    int i18 = parcel.readInt();
                    if (((char) i18) != 1) {
                        e20.m2527U(parcel, i18);
                    } else {
                        bundleM2543f2 = e20.m2543f(parcel, i18);
                    }
                }
                e20.m2563s(parcel, iM2532Z18);
                return new y00(bundleM2543f2);
            case 25:
                int iM2532Z19 = e20.m2532Z(parcel);
                Bundle bundleM2543f11 = null;
                while (parcel.dataPosition() < iM2532Z19) {
                    int i19 = parcel.readInt();
                    char c8 = (char) i19;
                    if (c8 == 1) {
                        uri = (Uri) e20.m2551j(parcel, i19, Uri.CREATOR);
                    } else if (c8 != 2) {
                        e20.m2527U(parcel, i19);
                    } else {
                        bundleM2543f11 = e20.m2543f(parcel, i19);
                    }
                }
                e20.m2563s(parcel, iM2532Z19);
                return new ExportCredentialsToDeviceSetupRequest(uri, bundleM2543f11);
            case 26:
                int iM2532Z20 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z20) {
                    int i20 = parcel.readInt();
                    if (((char) i20) != 1) {
                        e20.m2527U(parcel, i20);
                    } else {
                        bundleM2543f = e20.m2543f(parcel, i20);
                    }
                }
                e20.m2563s(parcel, iM2532Z20);
                return new ki0(bundleM2543f);
            case 27:
                xs0 xs0Var = new xs0();
                xs0Var.f14581a = parcel.readString();
                xs0Var.f14582b = parcel.readInt();
                return xs0Var;
            case 28:
                bt0 bt0Var = new bt0();
                bt0Var.f1437e = null;
                bt0Var.f1438f = new ArrayList();
                bt0Var.f1439m = new ArrayList();
                bt0Var.f1433a = parcel.createStringArrayList();
                bt0Var.f1434b = parcel.createStringArrayList();
                bt0Var.f1435c = (C0678of[]) parcel.createTypedArray(C0678of.CREATOR);
                bt0Var.f1436d = parcel.readInt();
                bt0Var.f1437e = parcel.readString();
                bt0Var.f1438f = parcel.createStringArrayList();
                bt0Var.f1439m = parcel.createTypedArrayList(C0723pf.CREATOR);
                bt0Var.f1440n = parcel.createTypedArrayList(xs0.CREATOR);
                return bt0Var;
            default:
                return new gt0(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f1609a) {
            case 0:
                return new C0901u6[i];
            case 1:
                return new C0666o3[i];
            case 2:
                return new C0005a4[i];
            case 3:
                return new C0671o8[i];
            case 4:
                return new C0678of[i];
            case 5:
                return new C0723pf[i];
            case 6:
                return new C0017ag[i];
            case 7:
                return new C0647nl[i];
            case 8:
                return new C1031xp[i];
            case 9:
                return new C1068yp[i];
            case 10:
                return new C0042aq[i];
            case 11:
                return new C0248cq[i];
            case 12:
                return new C0284dq[i];
            case 13:
                return new C0358fq[i];
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return new C0395gq[i];
            case 15:
                return new C0432hq[i];
            case 16:
                return new C0994wp[i];
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new C0321eq[i];
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new C0743pz[i];
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return new C0818rz[i];
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return new C0893tz[i];
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return new C0967vz[i];
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                return new C1004wz[i];
            case 23:
                return new c00[i];
            case 24:
                return new y00[i];
            case 25:
                return new ExportCredentialsToDeviceSetupRequest[i];
            case 26:
                return new ki0[i];
            case 27:
                return new xs0[i];
            case 28:
                return new bt0[i];
            default:
                return new gt0[i];
        }
    }
}

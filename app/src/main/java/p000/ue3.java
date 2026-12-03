package p000;

import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C0130a;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ue3 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12762a;

    public /* synthetic */ ue3(int i) {
        this.f12762a = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m7685a(C0130a c0130a, Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        int i2 = c0130a.f1920a;
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = c0130a.f1921b;
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = c0130a.f1922c;
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(i4);
        f40.m2904I(parcel, 4, c0130a.f1923d, false);
        f40.m2901D(parcel, 5, c0130a.f1924e);
        f40.m2906L(parcel, 6, c0130a.f1925f, i);
        f40.m2959z(parcel, 7, c0130a.f1926m);
        f40.m2903H(parcel, 8, c0130a.f1927n, i, false);
        f40.m2906L(parcel, 10, c0130a.f1928o, i);
        f40.m2906L(parcel, 11, c0130a.f1929p, i);
        boolean z = c0130a.f1930q;
        f40.m2915V(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = c0130a.f1931r;
        f40.m2915V(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = c0130a.f1932s;
        f40.m2915V(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        f40.m2904I(parcel, 15, c0130a.f1933t, false);
        f40.m2926d0(parcel, iM2916W);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM2516I = 0;
        int iM2516I2 = 0;
        int iM2516I3 = 0;
        boolean zM2513F = false;
        boolean zM2513F2 = false;
        int iM2516I4 = 0;
        int iM2516I5 = 0;
        int iM2516I6 = 0;
        int iM2516I7 = 0;
        int iM2516I8 = 0;
        String strM2553k = null;
        String strM2553k2 = null;
        Bundle bundleM2543f = null;
        String strM2553k3 = null;
        String strM2553k4 = null;
        Bundle bundleM2543f2 = null;
        String strM2553k5 = null;
        ArrayList arrayListM2559n = null;
        ArrayList arrayListM2559n2 = null;
        ArrayList arrayListM2559n3 = null;
        String strM2553k6 = null;
        String strM2553k7 = null;
        switch (this.f12762a) {
            case 0:
                int iM2532Z = e20.m2532Z(parcel);
                long jM2518K = 0;
                String strM2553k8 = null;
                String strM2553k9 = null;
                String strM2553k10 = null;
                while (parcel.dataPosition() < iM2532Z) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        strM2553k8 = e20.m2553k(parcel, i);
                    } else if (c == 2) {
                        strM2553k9 = e20.m2553k(parcel, i);
                    } else if (c == 3) {
                        jM2518K = e20.m2518K(parcel, i);
                    } else if (c != 4) {
                        e20.m2527U(parcel, i);
                    } else {
                        strM2553k10 = e20.m2553k(parcel, i);
                    }
                }
                e20.m2563s(parcel, iM2532Z);
                return new hx1(strM2553k8, strM2553k9, jM2518K, strM2553k10);
            case 1:
                int iM2532Z2 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z2) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 1) {
                        e20.m2527U(parcel, i2);
                    } else {
                        strM2553k = e20.m2553k(parcel, i2);
                    }
                }
                e20.m2563s(parcel, iM2532Z2);
                return new ky1(strM2553k);
            case 2:
                int iM2532Z3 = e20.m2532Z(parcel);
                long jM2518K2 = 0;
                String strM2553k11 = null;
                String strM2553k12 = null;
                uc3 uc3Var = null;
                while (parcel.dataPosition() < iM2532Z3) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        strM2553k11 = e20.m2553k(parcel, i3);
                    } else if (c2 == 2) {
                        strM2553k12 = e20.m2553k(parcel, i3);
                    } else if (c2 == 3) {
                        jM2518K2 = e20.m2518K(parcel, i3);
                    } else if (c2 != 4) {
                        e20.m2527U(parcel, i3);
                    } else {
                        uc3Var = (uc3) e20.m2551j(parcel, i3, uc3.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z3);
                return new bs2(strM2553k11, strM2553k12, jM2518K2, uc3Var);
            case 3:
                int iM2532Z4 = e20.m2532Z(parcel);
                String strM2553k13 = null;
                while (parcel.dataPosition() < iM2532Z4) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        strM2553k7 = e20.m2553k(parcel, i4);
                    } else if (c3 != 2) {
                        e20.m2527U(parcel, i4);
                    } else {
                        strM2553k13 = e20.m2553k(parcel, i4);
                    }
                }
                e20.m2563s(parcel, iM2532Z4);
                return new kt2(strM2553k7, strM2553k13);
            case 4:
                int iM2532Z5 = e20.m2532Z(parcel);
                int iM2516I9 = 0;
                int iM2516I10 = 0;
                int iM2516I11 = 0;
                PendingIntent pendingIntent = null;
                Bundle bundleM2543f3 = null;
                byte[] bArrM2545g = null;
                while (parcel.dataPosition() < iM2532Z5) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 1) {
                        iM2516I10 = e20.m2516I(parcel, i5);
                    } else if (c4 == 2) {
                        pendingIntent = (PendingIntent) e20.m2551j(parcel, i5, PendingIntent.CREATOR);
                    } else if (c4 == 3) {
                        iM2516I11 = e20.m2516I(parcel, i5);
                    } else if (c4 == 4) {
                        bundleM2543f3 = e20.m2543f(parcel, i5);
                    } else if (c4 == 5) {
                        bArrM2545g = e20.m2545g(parcel, i5);
                    } else if (c4 != 1000) {
                        e20.m2527U(parcel, i5);
                    } else {
                        iM2516I9 = e20.m2516I(parcel, i5);
                    }
                }
                e20.m2563s(parcel, iM2532Z5);
                return new n12(iM2516I9, iM2516I10, pendingIntent, iM2516I11, bundleM2543f3, bArrM2545g);
            case 5:
                return new ph3(parcel.readStrongBinder());
            case 6:
                int iM2532Z6 = e20.m2532Z(parcel);
                long jM2518K3 = -1;
                int iM2516I12 = 0;
                boolean zM2513F3 = false;
                String strM2553k14 = null;
                while (parcel.dataPosition() < iM2532Z6) {
                    int i6 = parcel.readInt();
                    char c5 = (char) i6;
                    if (c5 == 1) {
                        strM2553k14 = e20.m2553k(parcel, i6);
                    } else if (c5 == 2) {
                        iM2516I12 = e20.m2516I(parcel, i6);
                    } else if (c5 == 3) {
                        jM2518K3 = e20.m2518K(parcel, i6);
                    } else if (c5 != 4) {
                        e20.m2527U(parcel, i6);
                    } else {
                        zM2513F3 = e20.m2513F(parcel, i6);
                    }
                }
                e20.m2563s(parcel, iM2532Z6);
                return new rj0(strM2553k14, iM2516I12, jM2518K3, zM2513F3);
            case 7:
                int iM2532Z7 = e20.m2532Z(parcel);
                int iM2516I13 = 0;
                Account account = null;
                while (parcel.dataPosition() < iM2532Z7) {
                    int i7 = parcel.readInt();
                    char c6 = (char) i7;
                    if (c6 == 1) {
                        iM2516I = e20.m2516I(parcel, i7);
                    } else if (c6 == 2) {
                        iM2516I13 = e20.m2516I(parcel, i7);
                    } else if (c6 == 3) {
                        strM2553k6 = e20.m2553k(parcel, i7);
                    } else if (c6 != 4) {
                        e20.m2527U(parcel, i7);
                    } else {
                        account = (Account) e20.m2551j(parcel, i7, Account.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z7);
                return new C0897u2(iM2516I, iM2516I13, strM2553k6, account);
            case 8:
                int iM2532Z8 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z8) {
                    int i8 = parcel.readInt();
                    if (((char) i8) != 1) {
                        e20.m2527U(parcel, i8);
                    } else {
                        arrayListM2559n3 = e20.m2559n(parcel, i8, zw2.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z8);
                return new yw2(arrayListM2559n3);
            case 9:
                int iM2532Z9 = e20.m2532Z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < iM2532Z9) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iM2516I8 = e20.m2516I(parcel, i9);
                    } else if (c7 == 2) {
                        e20.m2544f0(parcel, i9, 4);
                        s = (short) parcel.readInt();
                    } else if (c7 != 3) {
                        e20.m2527U(parcel, i9);
                    } else {
                        e20.m2544f0(parcel, i9, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                e20.m2563s(parcel, iM2532Z9);
                return new zw2(iM2516I8, s, s2);
            case 10:
                int iM2532Z10 = e20.m2532Z(parcel);
                ArrayList arrayListM2559n4 = null;
                while (parcel.dataPosition() < iM2532Z10) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 1) {
                        arrayListM2559n2 = e20.m2559n(parcel, i10, hx1.CREATOR);
                    } else if (c8 != 2) {
                        e20.m2527U(parcel, i10);
                    } else {
                        arrayListM2559n4 = e20.m2559n(parcel, i10, bs2.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z10);
                return new if3(arrayListM2559n2, arrayListM2559n4);
            case 11:
                int iM2532Z11 = e20.m2532Z(parcel);
                int iM2516I14 = 0;
                int iM2516I15 = 0;
                boolean zM2513F4 = true;
                while (parcel.dataPosition() < iM2532Z11) {
                    int i11 = parcel.readInt();
                    char c9 = (char) i11;
                    if (c9 == 1) {
                        iM2516I7 = e20.m2516I(parcel, i11);
                    } else if (c9 == 2) {
                        iM2516I14 = e20.m2516I(parcel, i11);
                    } else if (c9 == 3) {
                        iM2516I15 = e20.m2516I(parcel, i11);
                    } else if (c9 != 4) {
                        e20.m2527U(parcel, i11);
                    } else {
                        zM2513F4 = e20.m2513F(parcel, i11);
                    }
                }
                e20.m2563s(parcel, iM2532Z11);
                return new C1072yt(iM2516I7, iM2516I14, iM2516I15, zM2513F4);
            case 12:
                int iM2532Z12 = e20.m2532Z(parcel);
                yw2 yw2Var = null;
                mi3 mi3Var = null;
                C0601mc c0601mc = null;
                rj3 rj3Var = null;
                String strM2553k15 = null;
                while (parcel.dataPosition() < iM2532Z12) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        yw2Var = (yw2) e20.m2551j(parcel, i12, yw2.CREATOR);
                    } else if (c10 == 2) {
                        mi3Var = (mi3) e20.m2551j(parcel, i12, mi3.CREATOR);
                    } else if (c10 == 3) {
                        c0601mc = (C0601mc) e20.m2551j(parcel, i12, C0601mc.CREATOR);
                    } else if (c10 == 4) {
                        rj3Var = (rj3) e20.m2551j(parcel, i12, rj3.CREATOR);
                    } else if (c10 != 5) {
                        e20.m2527U(parcel, i12);
                    } else {
                        strM2553k15 = e20.m2553k(parcel, i12);
                    }
                }
                e20.m2563s(parcel, iM2532Z12);
                return new C0564lc(yw2Var, mi3Var, c0601mc, rj3Var, strM2553k15);
            case 13:
                int iM2532Z13 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z13) {
                    int i13 = parcel.readInt();
                    char c11 = (char) i13;
                    if (c11 == 1) {
                        iM2516I6 = e20.m2516I(parcel, i13);
                    } else if (c11 != 2) {
                        e20.m2527U(parcel, i13);
                    } else {
                        arrayListM2559n = e20.m2559n(parcel, i13, C0860t2.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z13);
                return new C0934v2(iM2516I6, arrayListM2559n);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                int iM2532Z14 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z14) {
                    int i14 = parcel.readInt();
                    char c12 = (char) i14;
                    if (c12 == 1) {
                        iM2516I5 = e20.m2516I(parcel, i14);
                    } else if (c12 != 2) {
                        e20.m2527U(parcel, i14);
                    } else {
                        strM2553k5 = e20.m2553k(parcel, i14);
                    }
                }
                e20.m2563s(parcel, iM2532Z14);
                return new Scope(iM2516I5, strM2553k5);
            case 15:
                int iM2532Z15 = e20.m2532Z(parcel);
                ArrayList arrayListM2559n5 = null;
                while (parcel.dataPosition() < iM2532Z15) {
                    int i15 = parcel.readInt();
                    char c13 = (char) i15;
                    if (c13 == 1) {
                        bundleM2543f2 = e20.m2543f(parcel, i15);
                    } else if (c13 != 2) {
                        e20.m2527U(parcel, i15);
                    } else {
                        arrayListM2559n5 = e20.m2559n(parcel, i15, z92.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z15);
                return new aa2(bundleM2543f2, arrayListM2559n5);
            case 16:
                int iM2532Z16 = e20.m2532Z(parcel);
                PendingIntent pendingIntent2 = null;
                C0926uv c0926uv = null;
                while (parcel.dataPosition() < iM2532Z16) {
                    int i16 = parcel.readInt();
                    char c14 = (char) i16;
                    if (c14 == 1) {
                        iM2516I4 = e20.m2516I(parcel, i16);
                    } else if (c14 == 2) {
                        strM2553k4 = e20.m2553k(parcel, i16);
                    } else if (c14 == 3) {
                        pendingIntent2 = (PendingIntent) e20.m2551j(parcel, i16, PendingIntent.CREATOR);
                    } else if (c14 != 4) {
                        e20.m2527U(parcel, i16);
                    } else {
                        c0926uv = (C0926uv) e20.m2551j(parcel, i16, C0926uv.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z16);
                return new Status(iM2516I4, strM2553k4, pendingIntent2, c0926uv);
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                int iM2532Z17 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z17) {
                    int i17 = parcel.readInt();
                    if (((char) i17) != 1) {
                        e20.m2527U(parcel, i17);
                    } else {
                        zM2513F2 = e20.m2513F(parcel, i17);
                    }
                }
                e20.m2563s(parcel, iM2532Z17);
                return new C0601mc(zM2513F2);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                int iM2532Z18 = e20.m2532Z(parcel);
                String strM2553k16 = null;
                String strM2553k17 = null;
                String strM2553k18 = null;
                vc3 vc3Var = null;
                String strM2553k19 = null;
                String strM2553k20 = null;
                String strM2553k21 = null;
                while (parcel.dataPosition() < iM2532Z18) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 1:
                            strM2553k16 = e20.m2553k(parcel, i18);
                            break;
                        case 2:
                            strM2553k17 = e20.m2553k(parcel, i18);
                            break;
                        case 3:
                            strM2553k18 = e20.m2553k(parcel, i18);
                            break;
                        case 4:
                            vc3Var = (vc3) e20.m2551j(parcel, i18, vc3.CREATOR);
                            break;
                        case 5:
                            strM2553k19 = e20.m2553k(parcel, i18);
                            break;
                        case 6:
                            strM2553k20 = e20.m2553k(parcel, i18);
                            break;
                        case 7:
                            strM2553k21 = e20.m2553k(parcel, i18);
                            break;
                        default:
                            e20.m2527U(parcel, i18);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z18);
                return new wh3(strM2553k16, strM2553k17, strM2553k18, vc3Var, strM2553k19, strM2553k20, strM2553k21);
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                int iM2532Z19 = e20.m2532Z(parcel);
                boolean zM2513F5 = false;
                String strM2553k22 = null;
                String strM2553k23 = null;
                String strM2553k24 = null;
                String strM2553k25 = null;
                while (parcel.dataPosition() < iM2532Z19) {
                    int i19 = parcel.readInt();
                    char c15 = (char) i19;
                    if (c15 == 1) {
                        strM2553k22 = e20.m2553k(parcel, i19);
                    } else if (c15 == 2) {
                        strM2553k23 = e20.m2553k(parcel, i19);
                    } else if (c15 == 3) {
                        strM2553k24 = e20.m2553k(parcel, i19);
                    } else if (c15 == 4) {
                        strM2553k25 = e20.m2553k(parcel, i19);
                    } else if (c15 != 5) {
                        e20.m2527U(parcel, i19);
                    } else {
                        zM2513F5 = e20.m2513F(parcel, i19);
                    }
                }
                e20.m2563s(parcel, iM2532Z19);
                return new de0(strM2553k22, strM2553k23, strM2553k24, strM2553k25, zM2513F5);
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                int iM2532Z20 = e20.m2532Z(parcel);
                byte[] bArrM2545g2 = null;
                byte[] bArrM2545g3 = null;
                while (parcel.dataPosition() < iM2532Z20) {
                    int i20 = parcel.readInt();
                    char c16 = (char) i20;
                    if (c16 == 1) {
                        bArrM2545g2 = e20.m2545g(parcel, i20);
                    } else if (c16 != 2) {
                        e20.m2527U(parcel, i20);
                    } else {
                        bArrM2545g3 = e20.m2545g(parcel, i20);
                    }
                }
                e20.m2563s(parcel, iM2532Z20);
                return new mi3(bArrM2545g2 == null ? null : pj3.m6498w(bArrM2545g2, bArrM2545g2.length), bArrM2545g3 != null ? pj3.m6498w(bArrM2545g3, bArrM2545g3.length) : null);
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                int iM2532Z21 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z21) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 1) {
                        e20.m2527U(parcel, i21);
                    } else {
                        strM2553k3 = e20.m2553k(parcel, i21);
                    }
                }
                e20.m2563s(parcel, iM2532Z21);
                return new wi0(strM2553k3);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                int iM2532Z22 = e20.m2532Z(parcel);
                byte[] bArrM2545g4 = null;
                while (parcel.dataPosition() < iM2532Z22) {
                    int i22 = parcel.readInt();
                    char c17 = (char) i22;
                    if (c17 == 1) {
                        zM2513F = e20.m2513F(parcel, i22);
                    } else if (c17 != 2) {
                        e20.m2527U(parcel, i22);
                    } else {
                        bArrM2545g4 = e20.m2545g(parcel, i22);
                    }
                }
                e20.m2563s(parcel, iM2532Z22);
                return new rj3(zM2513F, bArrM2545g4 != null ? pj3.m6498w(bArrM2545g4, bArrM2545g4.length) : null);
            case 23:
                int iM2532Z23 = e20.m2532Z(parcel);
                byte[] bArrM2545g5 = null;
                byte[] bArrM2545g6 = null;
                byte[] bArrM2545g7 = null;
                byte[] bArrM2545g8 = null;
                byte[] bArrM2545g9 = null;
                while (parcel.dataPosition() < iM2532Z23) {
                    int i23 = parcel.readInt();
                    char c18 = (char) i23;
                    if (c18 == 2) {
                        bArrM2545g5 = e20.m2545g(parcel, i23);
                    } else if (c18 == 3) {
                        bArrM2545g6 = e20.m2545g(parcel, i23);
                    } else if (c18 == 4) {
                        bArrM2545g7 = e20.m2545g(parcel, i23);
                    } else if (c18 == 5) {
                        bArrM2545g8 = e20.m2545g(parcel, i23);
                    } else if (c18 != 6) {
                        e20.m2527U(parcel, i23);
                    } else {
                        bArrM2545g9 = e20.m2545g(parcel, i23);
                    }
                }
                e20.m2563s(parcel, iM2532Z23);
                return new C0638nc(bArrM2545g5, bArrM2545g6, bArrM2545g7, bArrM2545g8, bArrM2545g9);
            case 24:
                int iM2532Z24 = e20.m2532Z(parcel);
                rj0[] rj0VarArr = null;
                C1037xv c1037xv = null;
                while (parcel.dataPosition() < iM2532Z24) {
                    int i24 = parcel.readInt();
                    char c19 = (char) i24;
                    if (c19 == 1) {
                        bundleM2543f = e20.m2543f(parcel, i24);
                    } else if (c19 == 2) {
                        rj0VarArr = (rj0[]) e20.m2557m(parcel, i24, rj0.CREATOR);
                    } else if (c19 == 3) {
                        iM2516I3 = e20.m2516I(parcel, i24);
                    } else if (c19 != 4) {
                        e20.m2527U(parcel, i24);
                    } else {
                        c1037xv = (C1037xv) e20.m2551j(parcel, i24, C1037xv.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z24);
                vk3 vk3Var = new vk3();
                vk3Var.f13406a = bundleM2543f;
                vk3Var.f13407b = rj0VarArr;
                vk3Var.f13408c = iM2516I3;
                vk3Var.f13409d = c1037xv;
                return vk3Var;
            case 25:
                int iM2532Z25 = e20.m2532Z(parcel);
                byte[] bArrM2545g10 = null;
                byte[] bArrM2545g11 = null;
                byte[] bArrM2545g12 = null;
                String[] strArr = null;
                while (parcel.dataPosition() < iM2532Z25) {
                    int i25 = parcel.readInt();
                    char c20 = (char) i25;
                    if (c20 == 2) {
                        bArrM2545g10 = e20.m2545g(parcel, i25);
                    } else if (c20 == 3) {
                        bArrM2545g11 = e20.m2545g(parcel, i25);
                    } else if (c20 == 4) {
                        bArrM2545g12 = e20.m2545g(parcel, i25);
                    } else if (c20 != 5) {
                        e20.m2527U(parcel, i25);
                    } else {
                        int iM2524Q = e20.m2524Q(parcel, i25);
                        int iDataPosition = parcel.dataPosition();
                        if (iM2524Q == 0) {
                            strArr = null;
                        } else {
                            String[] strArrCreateStringArray = parcel.createStringArray();
                            parcel.setDataPosition(iDataPosition + iM2524Q);
                            strArr = strArrCreateStringArray;
                        }
                    }
                }
                e20.m2563s(parcel, iM2532Z25);
                return new C0675oc(bArrM2545g10, bArrM2545g11, bArrM2545g12, strArr);
            case 26:
                int iM2532Z26 = e20.m2532Z(parcel);
                boolean zM2513F6 = false;
                boolean zM2513F7 = false;
                int iM2516I16 = 0;
                ka2 ka2Var = null;
                int[] iArrM2549i = null;
                int[] iArrM2549i2 = null;
                while (parcel.dataPosition() < iM2532Z26) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 1:
                            ka2Var = (ka2) e20.m2551j(parcel, i26, ka2.CREATOR);
                            break;
                        case 2:
                            zM2513F6 = e20.m2513F(parcel, i26);
                            break;
                        case 3:
                            zM2513F7 = e20.m2513F(parcel, i26);
                            break;
                        case 4:
                            iArrM2549i = e20.m2549i(parcel, i26);
                            break;
                        case 5:
                            iM2516I16 = e20.m2516I(parcel, i26);
                            break;
                        case 6:
                            iArrM2549i2 = e20.m2549i(parcel, i26);
                            break;
                        default:
                            e20.m2527U(parcel, i26);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z26);
                return new C1037xv(ka2Var, zM2513F6, zM2513F7, iArrM2549i, iM2516I16, iArrM2549i2);
            case 27:
                int iM2532Z27 = e20.m2532Z(parcel);
                int iM2516I17 = 0;
                while (parcel.dataPosition() < iM2532Z27) {
                    int i27 = parcel.readInt();
                    char c21 = (char) i27;
                    if (c21 == 2) {
                        iM2516I2 = e20.m2516I(parcel, i27);
                    } else if (c21 == 3) {
                        strM2553k2 = e20.m2553k(parcel, i27);
                    } else if (c21 != 4) {
                        e20.m2527U(parcel, i27);
                    } else {
                        iM2516I17 = e20.m2516I(parcel, i27);
                    }
                }
                e20.m2563s(parcel, iM2532Z27);
                return new C0720pc(iM2516I2, iM2516I17, strM2553k2);
            case 28:
                int iM2532Z28 = e20.m2532Z(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = C0130a.f1918u;
                rj0[] rj0VarArr2 = C0130a.f1919v;
                rj0[] rj0VarArr3 = rj0VarArr2;
                int iM2516I18 = 0;
                int iM2516I19 = 0;
                int iM2516I20 = 0;
                boolean zM2513F8 = false;
                int iM2516I21 = 0;
                boolean zM2513F9 = false;
                String strM2553k26 = null;
                IBinder iBinderM2515H = null;
                Account account2 = null;
                String strM2553k27 = null;
                while (parcel.dataPosition() < iM2532Z28) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            iM2516I18 = e20.m2516I(parcel, i28);
                            break;
                        case 2:
                            iM2516I19 = e20.m2516I(parcel, i28);
                            break;
                        case 3:
                            iM2516I20 = e20.m2516I(parcel, i28);
                            break;
                        case 4:
                            strM2553k26 = e20.m2553k(parcel, i28);
                            break;
                        case 5:
                            iBinderM2515H = e20.m2515H(parcel, i28);
                            break;
                        case 6:
                            scopeArr = (Scope[]) e20.m2557m(parcel, i28, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = e20.m2543f(parcel, i28);
                            break;
                        case '\b':
                            account2 = (Account) e20.m2551j(parcel, i28, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            e20.m2527U(parcel, i28);
                            break;
                        case '\n':
                            rj0VarArr2 = (rj0[]) e20.m2557m(parcel, i28, rj0.CREATOR);
                            break;
                        case 11:
                            rj0VarArr3 = (rj0[]) e20.m2557m(parcel, i28, rj0.CREATOR);
                            break;
                        case '\f':
                            zM2513F8 = e20.m2513F(parcel, i28);
                            break;
                        case '\r':
                            iM2516I21 = e20.m2516I(parcel, i28);
                            break;
                        case NativeBridge.STR_DF_PROJECT /* 14 */:
                            zM2513F9 = e20.m2513F(parcel, i28);
                            break;
                        case 15:
                            strM2553k27 = e20.m2553k(parcel, i28);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z28);
                return new C0130a(iM2516I18, iM2516I19, iM2516I20, strM2553k26, iBinderM2515H, scopeArr, bundle, account2, rj0VarArr2, rj0VarArr3, zM2513F8, iM2516I21, zM2513F9, strM2553k27);
            default:
                int iM2532Z29 = e20.m2532Z(parcel);
                HashSet hashSet = new HashSet();
                int iM2516I22 = 0;
                int iM2516I23 = 0;
                ArrayList arrayListM2559n6 = null;
                jo3 jo3Var = null;
                while (parcel.dataPosition() < iM2532Z29) {
                    int i29 = parcel.readInt();
                    char c22 = (char) i29;
                    if (c22 == 1) {
                        iM2516I22 = e20.m2516I(parcel, i29);
                        hashSet.add(1);
                    } else if (c22 == 2) {
                        arrayListM2559n6 = e20.m2559n(parcel, i29, hp3.CREATOR);
                        hashSet.add(2);
                    } else if (c22 == 3) {
                        iM2516I23 = e20.m2516I(parcel, i29);
                        hashSet.add(3);
                    } else if (c22 != 4) {
                        e20.m2527U(parcel, i29);
                    } else {
                        jo3Var = (jo3) e20.m2551j(parcel, i29, jo3.CREATOR);
                        hashSet.add(4);
                    }
                }
                if (parcel.dataPosition() == iM2532Z29) {
                    return new om3(hashSet, iM2516I22, arrayListM2559n6, iM2516I23, jo3Var);
                }
                throw new C0961vt(hl0.m3740e(iM2532Z29, "Overread allowed size end="), parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f12762a) {
            case 0:
                return new hx1[i];
            case 1:
                return new ky1[i];
            case 2:
                return new bs2[i];
            case 3:
                return new kt2[i];
            case 4:
                return new n12[i];
            case 5:
                return new ph3[i];
            case 6:
                return new rj0[i];
            case 7:
                return new C0897u2[i];
            case 8:
                return new yw2[i];
            case 9:
                return new zw2[i];
            case 10:
                return new if3[i];
            case 11:
                return new C1072yt[i];
            case 12:
                return new C0564lc[i];
            case 13:
                return new C0934v2[i];
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return new Scope[i];
            case 15:
                return new aa2[i];
            case 16:
                return new Status[i];
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new C0601mc[i];
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new wh3[i];
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return new de0[i];
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return new mi3[i];
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return new wi0[i];
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                return new rj3[i];
            case 23:
                return new C0638nc[i];
            case 24:
                return new vk3[i];
            case 25:
                return new C0675oc[i];
            case 26:
                return new C1037xv[i];
            case 27:
                return new C0720pc[i];
            case 28:
                return new C0130a[i];
            default:
                return new om3[i];
        }
    }
}

package p000;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.C0037c;
import android.support.v4.os.IResultReceiver;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C0131b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a72 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f94a;

    public /* synthetic */ a72(int i) {
        this.f94a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM2516I = 0;
        int iM2516I2 = 0;
        int iM2516I3 = 0;
        int iM2516I4 = 0;
        int iM2516I5 = 0;
        int iM2516I6 = 0;
        int iM2516I7 = 0;
        int iM2516I8 = 0;
        int iM2516I9 = 0;
        int iM2516I10 = 0;
        int iM2516I11 = 0;
        int iM2516I12 = 0;
        boolean zM2513F = false;
        int iM2516I13 = 0;
        Bundle bundleM2543f = null;
        Account account = null;
        String strM2553k = null;
        ArrayList arrayListM2559n = null;
        C0926uv c0926uv = null;
        String strM2553k2 = null;
        ArrayList arrayListM2555l = null;
        String strM2553k3 = null;
        ArrayList arrayListM2559n2 = null;
        ArrayList arrayListM2559n3 = null;
        Intent intent = null;
        wk2 wk2Var = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayListM2559n4 = null;
        Bundle bundleM2543f2 = null;
        String strM2553k4 = null;
        switch (this.f94a) {
            case 0:
                int iM2532Z = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z) {
                    int i = parcel.readInt();
                    if (((char) i) != 2) {
                        e20.m2527U(parcel, i);
                    } else {
                        bundleM2543f = e20.m2543f(parcel, i);
                    }
                }
                e20.m2563s(parcel, iM2532Z);
                return new z62(bundleM2543f);
            case 1:
                C0037c c0037c = new C0037c();
                c0037c.f418a = IResultReceiver.Stub.asInterface(parcel.readStrongBinder());
                return c0037c;
            case 2:
                int iM2532Z2 = e20.m2532Z(parcel);
                String strM2553k5 = null;
                Bundle bundleM2543f3 = null;
                while (parcel.dataPosition() < iM2532Z2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        strM2553k4 = e20.m2553k(parcel, i2);
                    } else if (c == 2) {
                        strM2553k5 = e20.m2553k(parcel, i2);
                    } else if (c != 3) {
                        e20.m2527U(parcel, i2);
                    } else {
                        bundleM2543f3 = e20.m2543f(parcel, i2);
                    }
                }
                e20.m2563s(parcel, iM2532Z2);
                return new wg2(strM2553k4, strM2553k5, bundleM2543f3);
            case 3:
                int iM2532Z3 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z3) {
                    e20.m2527U(parcel, parcel.readInt());
                }
                e20.m2563s(parcel, iM2532Z3);
                return new yg2();
            case 4:
                gj2 gj2Var = new gj2();
                gj2Var.f4546a = parcel.readInt();
                gj2Var.f4547b = parcel.readInt();
                gj2Var.f4549d = parcel.readInt() == 1;
                int i3 = parcel.readInt();
                if (i3 > 0) {
                    int[] iArr = new int[i3];
                    gj2Var.f4548c = iArr;
                    parcel.readIntArray(iArr);
                }
                return gj2Var;
            case 5:
                hj2 hj2Var = new hj2();
                hj2Var.f5003a = parcel.readInt();
                hj2Var.f5004b = parcel.readInt();
                int i4 = parcel.readInt();
                hj2Var.f5005c = i4;
                if (i4 > 0) {
                    int[] iArr2 = new int[i4];
                    hj2Var.f5006d = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i5 = parcel.readInt();
                hj2Var.f5007e = i5;
                if (i5 > 0) {
                    int[] iArr3 = new int[i5];
                    hj2Var.f5008f = iArr3;
                    parcel.readIntArray(iArr3);
                }
                hj2Var.f5010n = parcel.readInt() == 1;
                hj2Var.f5011o = parcel.readInt() == 1;
                hj2Var.f5012p = parcel.readInt() == 1;
                hj2Var.f5009m = parcel.readArrayList(gj2.class.getClassLoader());
                return hj2Var;
            case 6:
                return new mn2(parcel);
            case 7:
                parcel.getClass();
                return new fr2(parcel.readInt(), parcel.readLong());
            case 8:
                int iM2532Z4 = e20.m2532Z(parcel);
                int iM2516I14 = 0;
                while (parcel.dataPosition() < iM2532Z4) {
                    int i6 = parcel.readInt();
                    char c2 = (char) i6;
                    if (c2 == 1) {
                        iM2516I13 = e20.m2516I(parcel, i6);
                    } else if (c2 == 2) {
                        iM2516I14 = e20.m2516I(parcel, i6);
                    } else if (c2 != 3) {
                        e20.m2527U(parcel, i6);
                    } else {
                        bundleM2543f2 = e20.m2543f(parcel, i6);
                    }
                }
                e20.m2563s(parcel, iM2532Z4);
                return new k01(iM2516I13, iM2516I14, bundleM2543f2);
            case 9:
                int iM2532Z5 = e20.m2532Z(parcel);
                int iM2516I15 = 0;
                while (parcel.dataPosition() < iM2532Z5) {
                    int i7 = parcel.readInt();
                    char c3 = (char) i7;
                    if (c3 == 1) {
                        zM2513F = e20.m2513F(parcel, i7);
                    } else if (c3 != 2) {
                        e20.m2527U(parcel, i7);
                    } else {
                        iM2516I15 = e20.m2516I(parcel, i7);
                    }
                }
                e20.m2563s(parcel, iM2532Z5);
                return new to1(iM2516I15, zM2513F);
            case 10:
                int iM2532Z6 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z6) {
                    int i8 = parcel.readInt();
                    char c4 = (char) i8;
                    if (c4 == 1) {
                        iM2516I12 = e20.m2516I(parcel, i8);
                    } else if (c4 != 2) {
                        e20.m2527U(parcel, i8);
                    } else {
                        arrayListM2559n4 = e20.m2559n(parcel, i8, qn1.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z6);
                return new rp2(iM2516I12, arrayListM2559n4);
            case 11:
                int iM2532Z7 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z7) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 1) {
                        e20.m2527U(parcel, i9);
                    } else {
                        pendingIntent = (PendingIntent) e20.m2551j(parcel, i9, PendingIntent.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z7);
                return new uo1(pendingIntent);
            case 12:
                int iM2532Z8 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z8) {
                    int i10 = parcel.readInt();
                    char c5 = (char) i10;
                    if (c5 == 1) {
                        iM2516I11 = e20.m2516I(parcel, i10);
                    } else if (c5 != 2) {
                        e20.m2527U(parcel, i10);
                    } else {
                        wk2Var = (wk2) e20.m2551j(parcel, i10, wk2.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z8);
                return new n53(iM2516I11, wk2Var);
            case 13:
                int iM2532Z9 = e20.m2532Z(parcel);
                int iM2516I16 = 0;
                while (parcel.dataPosition() < iM2532Z9) {
                    int i11 = parcel.readInt();
                    char c6 = (char) i11;
                    if (c6 == 1) {
                        iM2516I10 = e20.m2516I(parcel, i11);
                    } else if (c6 == 2) {
                        iM2516I16 = e20.m2516I(parcel, i11);
                    } else if (c6 != 3) {
                        e20.m2527U(parcel, i11);
                    } else {
                        intent = (Intent) e20.m2551j(parcel, i11, Intent.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z9);
                return new o53(iM2516I10, iM2516I16, intent);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                int iM2532Z10 = e20.m2532Z(parcel);
                long jM2518K = 0;
                String strM2553k6 = null;
                String strM2553k7 = null;
                String strM2553k8 = null;
                String strM2553k9 = null;
                Uri uri = null;
                String strM2553k10 = null;
                String strM2553k11 = null;
                ArrayList arrayListM2559n5 = null;
                String strM2553k12 = null;
                String strM2553k13 = null;
                while (parcel.dataPosition() < iM2532Z10) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 2:
                            strM2553k6 = e20.m2553k(parcel, i12);
                            break;
                        case 3:
                            strM2553k7 = e20.m2553k(parcel, i12);
                            break;
                        case 4:
                            strM2553k8 = e20.m2553k(parcel, i12);
                            break;
                        case 5:
                            strM2553k9 = e20.m2553k(parcel, i12);
                            break;
                        case 6:
                            uri = (Uri) e20.m2551j(parcel, i12, Uri.CREATOR);
                            break;
                        case 7:
                            strM2553k10 = e20.m2553k(parcel, i12);
                            break;
                        case '\b':
                            jM2518K = e20.m2518K(parcel, i12);
                            break;
                        case '\t':
                            strM2553k11 = e20.m2553k(parcel, i12);
                            break;
                        case '\n':
                            arrayListM2559n5 = e20.m2559n(parcel, i12, Scope.CREATOR);
                            break;
                        case 11:
                            strM2553k12 = e20.m2553k(parcel, i12);
                            break;
                        case '\f':
                            strM2553k13 = e20.m2553k(parcel, i12);
                            break;
                        default:
                            e20.m2527U(parcel, i12);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z10);
                return new GoogleSignInAccount(strM2553k6, strM2553k7, strM2553k8, strM2553k9, uri, strM2553k10, jM2518K, strM2553k11, arrayListM2559n5, strM2553k12, strM2553k13);
            case 15:
                int iM2532Z11 = e20.m2532Z(parcel);
                long jM2518K2 = 0;
                int iM2516I17 = 0;
                int iM2516I18 = 0;
                boolean zM2513F2 = false;
                String strM2553k14 = null;
                while (parcel.dataPosition() < iM2532Z11) {
                    int i13 = parcel.readInt();
                    char c7 = (char) i13;
                    if (c7 == 1) {
                        iM2516I17 = e20.m2516I(parcel, i13);
                    } else if (c7 == 2) {
                        strM2553k14 = e20.m2553k(parcel, i13);
                    } else if (c7 == 3) {
                        jM2518K2 = e20.m2518K(parcel, i13);
                    } else if (c7 == 4) {
                        iM2516I18 = e20.m2516I(parcel, i13);
                    } else if (c7 != 5) {
                        e20.m2527U(parcel, i13);
                    } else {
                        zM2513F2 = e20.m2513F(parcel, i13);
                    }
                }
                e20.m2563s(parcel, iM2532Z11);
                return new s53(iM2516I17, iM2516I18, jM2518K2, strM2553k14, zM2513F2);
            case 16:
                int iM2532Z12 = e20.m2532Z(parcel);
                boolean zM2513F3 = false;
                while (parcel.dataPosition() < iM2532Z12) {
                    int i14 = parcel.readInt();
                    char c8 = (char) i14;
                    if (c8 == 1) {
                        iM2516I9 = e20.m2516I(parcel, i14);
                    } else if (c8 != 2) {
                        e20.m2527U(parcel, i14);
                    } else {
                        zM2513F3 = e20.m2513F(parcel, i14);
                    }
                }
                e20.m2563s(parcel, iM2532Z12);
                return new vo1(iM2516I9, zM2513F3);
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                int iM2532Z13 = e20.m2532Z(parcel);
                int iM2516I19 = 0;
                int iM2516I20 = 0;
                int iM2516I21 = 0;
                Long lM2519L = null;
                Long lM2519L2 = null;
                while (parcel.dataPosition() < iM2532Z13) {
                    int i15 = parcel.readInt();
                    char c9 = (char) i15;
                    if (c9 == 1) {
                        iM2516I19 = e20.m2516I(parcel, i15);
                    } else if (c9 == 2) {
                        iM2516I20 = e20.m2516I(parcel, i15);
                    } else if (c9 == 3) {
                        lM2519L = e20.m2519L(parcel, i15);
                    } else if (c9 == 4) {
                        lM2519L2 = e20.m2519L(parcel, i15);
                    } else if (c9 != 5) {
                        e20.m2527U(parcel, i15);
                    } else {
                        iM2516I21 = e20.m2516I(parcel, i15);
                    }
                }
                e20.m2563s(parcel, iM2532Z13);
                return new wo1(iM2516I19, iM2516I20, lM2519L, lM2519L2, iM2516I21);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                int iM2532Z14 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z14) {
                    int i16 = parcel.readInt();
                    char c10 = (char) i16;
                    if (c10 == 1) {
                        iM2516I8 = e20.m2516I(parcel, i16);
                    } else if (c10 != 2) {
                        e20.m2527U(parcel, i16);
                    } else {
                        arrayListM2559n3 = e20.m2559n(parcel, i16, b63.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z14);
                return new wk2(iM2516I8, arrayListM2559n3);
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                int iM2532Z15 = e20.m2532Z(parcel);
                int iM2516I22 = 0;
                boolean zM2513F4 = false;
                boolean zM2513F5 = false;
                boolean zM2513F6 = false;
                ArrayList arrayListM2559n6 = null;
                Account account2 = null;
                String strM2553k15 = null;
                String strM2553k16 = null;
                String strM2553k17 = null;
                while (parcel.dataPosition() < iM2532Z15) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            iM2516I22 = e20.m2516I(parcel, i17);
                            break;
                        case 2:
                            arrayListM2559n6 = e20.m2559n(parcel, i17, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) e20.m2551j(parcel, i17, Account.CREATOR);
                            break;
                        case 4:
                            zM2513F4 = e20.m2513F(parcel, i17);
                            break;
                        case 5:
                            zM2513F5 = e20.m2513F(parcel, i17);
                            break;
                        case 6:
                            zM2513F6 = e20.m2513F(parcel, i17);
                            break;
                        case 7:
                            strM2553k15 = e20.m2553k(parcel, i17);
                            break;
                        case '\b':
                            strM2553k16 = e20.m2553k(parcel, i17);
                            break;
                        case '\t':
                            arrayListM2559n2 = e20.m2559n(parcel, i17, k01.CREATOR);
                            break;
                        case '\n':
                            strM2553k17 = e20.m2553k(parcel, i17);
                            break;
                        default:
                            e20.m2527U(parcel, i17);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z15);
                return new GoogleSignInOptions(iM2516I22, arrayListM2559n6, account2, zM2513F4, zM2513F5, zM2513F6, strM2553k15, strM2553k16, GoogleSignInOptions.m1498d(arrayListM2559n2), strM2553k17);
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                int iM2532Z16 = e20.m2532Z(parcel);
                int iM2516I23 = 0;
                while (parcel.dataPosition() < iM2532Z16) {
                    int i18 = parcel.readInt();
                    char c11 = (char) i18;
                    if (c11 == 1) {
                        iM2516I7 = e20.m2516I(parcel, i18);
                    } else if (c11 == 2) {
                        strM2553k3 = e20.m2553k(parcel, i18);
                    } else if (c11 != 3) {
                        e20.m2527U(parcel, i18);
                    } else {
                        iM2516I23 = e20.m2516I(parcel, i18);
                    }
                }
                e20.m2563s(parcel, iM2532Z16);
                return new b63(iM2516I7, iM2516I23, strM2553k3);
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                int iM2532Z17 = e20.m2532Z(parcel);
                String strM2553k18 = null;
                while (parcel.dataPosition() < iM2532Z17) {
                    int i19 = parcel.readInt();
                    char c12 = (char) i19;
                    if (c12 == 1) {
                        arrayListM2555l = e20.m2555l(parcel, i19);
                    } else if (c12 != 2) {
                        e20.m2527U(parcel, i19);
                    } else {
                        strM2553k18 = e20.m2553k(parcel, i19);
                    }
                }
                e20.m2563s(parcel, iM2532Z17);
                return new o63(strM2553k18, arrayListM2555l);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                int iM2532Z18 = e20.m2532Z(parcel);
                ij0 ij0Var = null;
                while (parcel.dataPosition() < iM2532Z18) {
                    int i20 = parcel.readInt();
                    char c13 = (char) i20;
                    if (c13 == 1) {
                        iM2516I6 = e20.m2516I(parcel, i20);
                    } else if (c13 == 2) {
                        strM2553k2 = e20.m2553k(parcel, i20);
                    } else if (c13 != 3) {
                        e20.m2527U(parcel, i20);
                    } else {
                        ij0Var = (ij0) e20.m2551j(parcel, i20, ij0.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z18);
                return new y63(iM2516I6, strM2553k2, ij0Var);
            case 23:
                int iM2532Z19 = e20.m2532Z(parcel);
                C0131b c0131b = null;
                while (parcel.dataPosition() < iM2532Z19) {
                    int i21 = parcel.readInt();
                    char c14 = (char) i21;
                    if (c14 == 1) {
                        iM2516I5 = e20.m2516I(parcel, i21);
                    } else if (c14 == 2) {
                        c0926uv = (C0926uv) e20.m2551j(parcel, i21, C0926uv.CREATOR);
                    } else if (c14 != 3) {
                        e20.m2527U(parcel, i21);
                    } else {
                        c0131b = (C0131b) e20.m2551j(parcel, i21, C0131b.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z19);
                return new w63(iM2516I5, c0926uv, c0131b);
            case 24:
                int iM2532Z20 = e20.m2532Z(parcel);
                String strM2553k19 = null;
                while (parcel.dataPosition() < iM2532Z20) {
                    int i22 = parcel.readInt();
                    char c15 = (char) i22;
                    if (c15 == 1) {
                        iM2516I4 = e20.m2516I(parcel, i22);
                    } else if (c15 == 2) {
                        arrayListM2559n = e20.m2559n(parcel, i22, x63.CREATOR);
                    } else if (c15 != 3) {
                        e20.m2527U(parcel, i22);
                    } else {
                        strM2553k19 = e20.m2553k(parcel, i22);
                    }
                }
                e20.m2563s(parcel, iM2532Z20);
                return new z63(iM2516I4, strM2553k19, arrayListM2559n);
            case 25:
                int iM2532Z21 = e20.m2532Z(parcel);
                ArrayList arrayListM2559n7 = null;
                while (parcel.dataPosition() < iM2532Z21) {
                    int i23 = parcel.readInt();
                    char c16 = (char) i23;
                    if (c16 == 1) {
                        iM2516I3 = e20.m2516I(parcel, i23);
                    } else if (c16 == 2) {
                        strM2553k = e20.m2553k(parcel, i23);
                    } else if (c16 != 3) {
                        e20.m2527U(parcel, i23);
                    } else {
                        arrayListM2559n7 = e20.m2559n(parcel, i23, y63.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z21);
                return new x63(iM2516I3, strM2553k, arrayListM2559n7);
            case 26:
                int iM2532Z22 = e20.m2532Z(parcel);
                long jM2518K3 = 0;
                long jM2518K4 = 0;
                int iM2516I24 = -1;
                int iM2516I25 = 0;
                int iM2516I26 = 0;
                int iM2516I27 = 0;
                int iM2516I28 = 0;
                String strM2553k20 = null;
                String strM2553k21 = null;
                while (parcel.dataPosition() < iM2532Z22) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 1:
                            iM2516I25 = e20.m2516I(parcel, i24);
                            break;
                        case 2:
                            iM2516I26 = e20.m2516I(parcel, i24);
                            break;
                        case 3:
                            iM2516I27 = e20.m2516I(parcel, i24);
                            break;
                        case 4:
                            jM2518K3 = e20.m2518K(parcel, i24);
                            break;
                        case 5:
                            jM2518K4 = e20.m2518K(parcel, i24);
                            break;
                        case 6:
                            strM2553k20 = e20.m2553k(parcel, i24);
                            break;
                        case 7:
                            strM2553k21 = e20.m2553k(parcel, i24);
                            break;
                        case '\b':
                            iM2516I28 = e20.m2516I(parcel, i24);
                            break;
                        case '\t':
                            iM2516I24 = e20.m2516I(parcel, i24);
                            break;
                        default:
                            e20.m2527U(parcel, i24);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z22);
                return new qn1(iM2516I25, iM2516I26, iM2516I27, jM2518K3, jM2518K4, strM2553k20, strM2553k21, iM2516I28, iM2516I24);
            case 27:
                int iM2532Z23 = e20.m2532Z(parcel);
                Parcel parcel2 = null;
                z63 z63Var = null;
                while (parcel.dataPosition() < iM2532Z23) {
                    int i25 = parcel.readInt();
                    char c17 = (char) i25;
                    if (c17 == 1) {
                        iM2516I2 = e20.m2516I(parcel, i25);
                    } else if (c17 == 2) {
                        int iM2524Q = e20.m2524Q(parcel, i25);
                        int iDataPosition = parcel.dataPosition();
                        if (iM2524Q == 0) {
                            parcel2 = null;
                        } else {
                            Parcel parcelObtain = Parcel.obtain();
                            parcelObtain.appendFrom(parcel, iDataPosition, iM2524Q);
                            parcel.setDataPosition(iDataPosition + iM2524Q);
                            parcel2 = parcelObtain;
                        }
                    } else if (c17 != 3) {
                        e20.m2527U(parcel, i25);
                    } else {
                        z63Var = (z63) e20.m2551j(parcel, i25, z63.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z23);
                return new fc2(iM2516I2, parcel2, z63Var);
            case 28:
                int iM2532Z24 = e20.m2532Z(parcel);
                int iM2516I29 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iM2532Z24) {
                    int i26 = parcel.readInt();
                    char c18 = (char) i26;
                    if (c18 == 1) {
                        iM2516I = e20.m2516I(parcel, i26);
                    } else if (c18 == 2) {
                        account = (Account) e20.m2551j(parcel, i26, Account.CREATOR);
                    } else if (c18 == 3) {
                        iM2516I29 = e20.m2516I(parcel, i26);
                    } else if (c18 != 4) {
                        e20.m2527U(parcel, i26);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) e20.m2551j(parcel, i26, GoogleSignInAccount.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z24);
                return new e73(iM2516I, account, iM2516I29, googleSignInAccount);
            default:
                int iM2532Z25 = e20.m2532Z(parcel);
                int iM2516I30 = 0;
                boolean zM2513F7 = false;
                boolean zM2513F8 = false;
                IBinder iBinderM2515H = null;
                C0926uv c0926uv2 = null;
                while (parcel.dataPosition() < iM2532Z25) {
                    int i27 = parcel.readInt();
                    char c19 = (char) i27;
                    if (c19 == 1) {
                        iM2516I30 = e20.m2516I(parcel, i27);
                    } else if (c19 == 2) {
                        iBinderM2515H = e20.m2515H(parcel, i27);
                    } else if (c19 == 3) {
                        c0926uv2 = (C0926uv) e20.m2551j(parcel, i27, C0926uv.CREATOR);
                    } else if (c19 == 4) {
                        zM2513F7 = e20.m2513F(parcel, i27);
                    } else if (c19 != 5) {
                        e20.m2527U(parcel, i27);
                    } else {
                        zM2513F8 = e20.m2513F(parcel, i27);
                    }
                }
                e20.m2563s(parcel, iM2532Z25);
                return new C0131b(iM2516I30, iBinderM2515H, c0926uv2, zM2513F7, zM2513F8);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f94a) {
            case 0:
                return new z62[i];
            case 1:
                return new C0037c[i];
            case 2:
                return new wg2[i];
            case 3:
                return new yg2[i];
            case 4:
                return new gj2[i];
            case 5:
                return new hj2[i];
            case 6:
                return new mn2[i];
            case 7:
                return new fr2[i];
            case 8:
                return new k01[i];
            case 9:
                return new to1[i];
            case 10:
                return new rp2[i];
            case 11:
                return new uo1[i];
            case 12:
                return new n53[i];
            case 13:
                return new o53[i];
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return new GoogleSignInAccount[i];
            case 15:
                return new s53[i];
            case 16:
                return new vo1[i];
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new wo1[i];
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new wk2[i];
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return new GoogleSignInOptions[i];
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return new b63[i];
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return new o63[i];
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                return new y63[i];
            case 23:
                return new w63[i];
            case 24:
                return new z63[i];
            case 25:
                return new x63[i];
            case 26:
                return new qn1[i];
            case 27:
                return new fc2[i];
            case 28:
                return new e73[i];
            default:
                return new C0131b[i];
        }
    }
}

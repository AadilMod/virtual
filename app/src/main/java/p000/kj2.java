package p000;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.helper.NativeBridge;
import com.aadil.virtual.ui.fragments.mods.AppData;
import com.google.android.gms.common.api.Scope;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kj2 implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final kj2 f6806b = new kj2(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ kj2 f6807c = new kj2(20);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6808a;

    public /* synthetic */ kj2(int i) {
        this.f6808a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        switch (this.f6808a) {
            case 0:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 1:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 2:
                return e20.m2539d(((AppData) obj2).getUploadDate(), ((AppData) obj).getUploadDate());
            case 3:
                return ((C1067yo) obj).compareTo((C1067yo) obj2);
            case 4:
                WeakHashMap weakHashMap = fz2.f4305a;
                float z = ((View) obj).getZ();
                float z2 = ((View) obj2).getZ();
                if (z > z2) {
                    return -1;
                }
                return z < z2 ? 1 : 0;
            case 5:
                return e20.m2539d(((File) obj2).getName(), ((File) obj).getName());
            case 6:
                return e20.m2539d(((File) obj).getName(), ((File) obj2).getName());
            case 7:
                return Long.valueOf(((s70) obj2).f11854c).compareTo(Long.valueOf(((s70) obj).f11854c));
            case 8:
                return Long.valueOf(((File) obj2).lastModified()).compareTo(Long.valueOf(((File) obj).lastModified()));
            case 9:
                String str = ((v70) obj).f13192b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((v70) obj2).f13192b.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 10:
                return ((d90) obj).f2892a - ((d90) obj2).f2892a;
            case 11:
                return Integer.valueOf(((AppData) obj).getRank()).compareTo(Integer.valueOf(((AppData) obj2).getRank()));
            case 12:
                cw0 cw0Var = (cw0) obj;
                cw0 cw0Var2 = (cw0) obj2;
                RecyclerView recyclerView = cw0Var.f2734d;
                if ((recyclerView == null) == (cw0Var2.f2734d == null)) {
                    boolean z3 = cw0Var.f2731a;
                    if (z3 == cw0Var2.f2731a) {
                        int i2 = cw0Var2.f2732b - cw0Var.f2732b;
                        if (i2 != 0) {
                            return i2;
                        }
                        int i3 = cw0Var.f2733c - cw0Var2.f2733c;
                        if (i3 != 0) {
                            return i3;
                        }
                        return 0;
                    }
                    if (!z3) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 13:
                return Integer.valueOf(((bx2) ((wv1) obj).f14112b).ordinal()).compareTo(Integer.valueOf(((bx2) ((wv1) obj2).f14112b).ordinal()));
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                uh1 uh1Var = (uh1) obj2;
                ((ot1) ((uh1) obj)).getClass();
                int i4 = 3;
                try {
                    Class.forName("android.app.Application", false, ot1.class.getClassLoader());
                    i = 8;
                } catch (Exception unused) {
                    i = 3;
                }
                ((ot1) uh1Var).getClass();
                try {
                    Class.forName("android.app.Application", false, ot1.class.getClassLoader());
                    i4 = 8;
                } catch (Exception unused2) {
                }
                return i - i4;
            case 15:
                return ((mi2) obj).f7817b - ((mi2) obj2).f7817b;
            case 16:
                return Long.compare(((r32) obj).f11356b, ((r32) obj2).f11356b);
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return Integer.valueOf(((cx2) obj).f2749a).compareTo(Integer.valueOf(((cx2) obj2).f2749a));
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                nz2 nz2Var = (nz2) obj;
                nz2 nz2Var2 = (nz2) obj2;
                if (nz2Var.m5750a() > nz2Var2.m5750a()) {
                    return -1;
                }
                return nz2Var.m5750a() < nz2Var2.m5750a() ? 1 : 0;
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return e20.m2539d(((j43) obj).f6000a, ((j43) obj2).f6000a);
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return ((Scope) obj).f1888b.compareTo(((Scope) obj2).f1888b);
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return ((Scope) obj).f1888b.compareTo(((Scope) obj2).f1888b);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                Objects.requireNonNull(entry);
                Objects.requireNonNull(entry2);
                Comparable comparable = (Comparable) entry.getKey();
                Comparable comparable2 = (Comparable) entry2.getKey();
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                return Long.compare(((vo3) obj).f13485a, ((vo3) obj2).f13485a);
        }
    }
}

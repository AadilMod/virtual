package p000;

import android.database.Cursor;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kb2 implements InterfaceC1075yw {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6719a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6720b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6721c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f6722d;

    public /* synthetic */ kb2(Object obj, Object obj2, Object obj3, int i) {
        this.f6719a = i;
        this.f6720b = obj;
        this.f6721c = obj2;
        this.f6722d = obj3;
    }

    @Override // p000.InterfaceC1075yw
    public final void accept(Object obj) {
        int i = this.f6719a;
        Object obj2 = this.f6722d;
        Object obj3 = this.f6721c;
        Object obj4 = this.f6720b;
        switch (i) {
            case 0:
                C0482j4 c0482j4 = (C0482j4) obj4;
                HashSet hashSet = (HashSet) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Cursor cursor = (Cursor) obj;
                int i2 = cursor.getInt(0);
                if (!hashSet.contains(Integer.valueOf(i2))) {
                    hashSet.add(Integer.valueOf(i2));
                    arrayList.add(c0482j4.m4347e(cursor.getBlob(1), i2));
                }
                break;
            case 1:
                if2 if2Var = (if2) obj4;
                C1021xf c1021xf = (C1021xf) obj3;
                HashMap map = (HashMap) obj2;
                Cursor cursor2 = (Cursor) obj;
                byte[] blob = cursor2.getBlob(0);
                int i3 = cursor2.getInt(5);
                if (blob == null && i3 > 0) {
                    blob = if2.m4027x((ob2) if2Var.f5506b, cursor2.getString(4), i3);
                }
                if2Var.m4058e0(c1021xf, map, cursor2, blob, null);
                break;
            default:
                ub2 ub2Var = (ub2) obj4;
                int[] iArr = (int[]) obj2;
                ub2Var.getClass();
                int i4 = ((Cursor) obj).getInt(0);
                if (((SparseArray) obj3).get(i4) == null) {
                    ob2 ob2Var = ub2Var.f12726a;
                    ob2Var.m5835b("DELETE FROM target_documents WHERE target_id = ?", Integer.valueOf(i4));
                    ob2Var.m5835b("DELETE FROM targets WHERE target_id = ?", Integer.valueOf(i4));
                    ub2Var.f12731f--;
                    iArr[0] = iArr[0] + 1;
                }
                break;
        }
    }
}

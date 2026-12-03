package p000;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ib2 implements InterfaceC1075yw {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5457a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5458b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5459c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5460d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f5461e;

    public /* synthetic */ ib2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f5457a = i;
        this.f5458b = obj;
        this.f5459c = obj2;
        this.f5460d = obj3;
        this.f5461e = obj4;
    }

    @Override // p000.InterfaceC1075yw
    public final void accept(Object obj) {
        boolean zMoveToFirst;
        int i = this.f5457a;
        Object obj2 = this.f5461e;
        Object obj3 = this.f5460d;
        Object obj4 = this.f5459c;
        Object obj5 = this.f5458b;
        switch (i) {
            case 0:
                jb2 jb2Var = (jb2) obj5;
                int[] iArr = (int[]) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                v82[] v82VarArr = (v82[]) obj2;
                ob2 ob2Var = jb2Var.f6110a;
                v82 v82VarM5302f = mb1.m5302f(((Cursor) obj).getString(0));
                jb0 jb0Var = new jb0(v82VarM5302f);
                boolean zM2840m = jb2Var.f6114e.m2840m(jb0Var);
                v82 v82Var = jb0Var.f6106a;
                if (zM2840m) {
                    zMoveToFirst = true;
                } else {
                    s31 s31VarM5840g = ob2Var.m5840g("SELECT 1 FROM document_mutations WHERE path = ?");
                    s31VarM5840g.m7203m(mb1.m5304h(v82Var));
                    Cursor cursorM7194V = s31VarM5840g.m7194V();
                    try {
                        zMoveToFirst = cursorM7194V.moveToFirst();
                        cursorM7194V.close();
                    } catch (Throwable th) {
                        if (cursorM7194V == null) {
                            throw th;
                        }
                        try {
                            cursorM7194V.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                if (!zMoveToFirst) {
                    iArr[0] = iArr[0] + 1;
                    arrayList.add(jb0Var);
                    ob2Var.m5835b("DELETE FROM target_documents WHERE path = ? AND target_id = 0", mb1.m5304h(v82Var));
                }
                v82VarArr[0] = v82VarM5302f;
                return;
            default:
                if2 if2Var = (if2) obj5;
                C1021xf c1021xf = (C1021xf) obj4;
                HashMap map = (HashMap) obj3;
                tu0 tu0Var = (tu0) obj2;
                Cursor cursor = (Cursor) obj;
                byte[] blob = cursor.getBlob(0);
                int i2 = cursor.getInt(5);
                if (blob == null && i2 > 0) {
                    blob = if2.m4027x((ob2) if2Var.f5506b, cursor.getString(4), i2);
                }
                if2Var.m4058e0(c1021xf, map, cursor, blob, tu0Var);
                return;
        }
    }
}

package p000;

import android.database.Cursor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gb2 implements InterfaceC1075yw {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4423b;

    public /* synthetic */ gb2(Object obj, int i) {
        this.f4422a = i;
        this.f4423b = obj;
    }

    @Override // p000.InterfaceC1075yw
    public final void accept(Object obj) {
        int i = this.f4422a;
        Object obj2 = this.f4423b;
        switch (i) {
            case 0:
                Cursor cursor = (Cursor) obj;
                ((HashMap) obj2).put(Integer.valueOf(cursor.getInt(0)), new C0346fe(cursor.getLong(1), new C0309ee(new gi2(new fr2(cursor.getInt(3), cursor.getLong(2))), new jb0(mb1.m5302f(cursor.getString(4))), cursor.getInt(5))));
                return;
            case 1:
                Boolean[] boolArr = (Boolean[]) obj2;
                try {
                    if ("BUILD_OVERLAYS".equals(((Cursor) obj).getString(0))) {
                        boolArr[0] = Boolean.TRUE;
                        return;
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    iw2.m4262l("SQLitePersistence.DataMigration failed to parse: %s", e);
                    throw null;
                }
            default:
                ub2 ub2Var = (ub2) obj2;
                Cursor cursor2 = (Cursor) obj;
                ub2Var.getClass();
                ub2Var.f12728c = cursor2.getInt(0);
                ub2Var.f12729d = cursor2.getInt(1);
                ub2Var.f12730e = new gi2(new fr2(cursor2.getInt(3), cursor2.getLong(2)));
                ub2Var.f12731f = cursor2.getLong(4);
                return;
        }
    }
}

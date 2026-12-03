package p000;

import android.database.sqlite.SQLiteTransactionListener;

/* JADX INFO: loaded from: classes.dex */
public final class lb2 implements SQLiteTransactionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ob2 f7169a;

    public lb2(ob2 ob2Var) {
        this.f7169a = ob2Var;
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onBegin() {
        jb2 jb2Var = this.f7169a.f8928e;
        iw2.m4271v(jb2Var.f6112c == -1, "Starting a transaction without committing the previous one", new Object[0]);
        C0326ev c0326ev = jb2Var.f6111b;
        long j = c0326ev.f3677a + 1;
        c0326ev.f3677a = j;
        jb2Var.f6112c = j;
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onCommit() {
        jb2 jb2Var = this.f7169a.f8928e;
        iw2.m4271v(jb2Var.f6112c != -1, "Committing a transaction without having started one", new Object[0]);
        jb2Var.f6112c = -1L;
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onRollback() {
    }
}

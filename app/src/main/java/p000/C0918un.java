package p000;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: renamed from: un */
/* JADX INFO: loaded from: classes.dex */
public final class C0918un {

    /* JADX INFO: renamed from: c */
    public static final Logger f12893c = Logger.getLogger(AbstractC0694on.class.getName());

    /* JADX INFO: renamed from: a */
    public final Object f12894a = new Object();

    /* JADX INFO: renamed from: b */
    public final j71 f12895b;

    public C0918un(j71 j71Var, long j, String str) {
        this.f12895b = j71Var;
        m7779b(new d71(str.concat(" created"), c71.f1587a, j, null));
    }

    /* JADX INFO: renamed from: a */
    public static void m7778a(j71 j71Var, Level level, String str) {
        Logger logger = f12893c;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + j71Var + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7779b(d71 d71Var) {
        Level level;
        int iOrdinal = d71Var.f2881b.ordinal();
        if (iOrdinal != 2) {
            level = iOrdinal != 3 ? Level.FINEST : Level.FINE;
        } else {
            level = Level.FINER;
        }
        synchronized (this.f12894a) {
        }
        m7778a(this.f12895b, level, d71Var.f2880a);
    }
}

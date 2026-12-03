package p000;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class ii2 extends C0344fc {

    /* JADX INFO: renamed from: n */
    public final Socket f5584n;

    public ii2(Socket socket) {
        socket.getClass();
        this.f5584n = socket;
    }

    @Override // p000.C0344fc
    /* JADX INFO: renamed from: j */
    public final void mo3034j() {
        Socket socket = this.f5584n;
        try {
            socket.close();
        } catch (AssertionError e) {
            if (!s43.m7218a(e)) {
                throw e;
            }
            s43.f11828a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
        } catch (Exception e2) {
            s43.f11828a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: k */
    public final IOException m4107k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}

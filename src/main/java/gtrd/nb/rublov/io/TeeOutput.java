package gtrd.nb.rublov.io;

import java.io.IOException;
import java.io.OutputStream;

public final class TeeOutput extends OutputStream {
    private final OutputStream console;
    private final OutputStream file;

    public TeeOutput(OutputStream console, OutputStream file) {
        this.console = console;
        this.file = file;
    }

    @Override
    public void write(int value) throws IOException {
        console.write(value);
        file.write(value);
    }

    @Override
    public void write(byte[] bytes, int offset, int length) throws IOException {
        console.write(bytes, offset, length);
        file.write(bytes, offset, length);
    }

    @Override
    public void flush() throws IOException {
        console.flush();
        file.flush();
    }

    @Override
    public void close() throws IOException {
        flush();
        file.close();
    }
}

package valid.uph.webapp.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.jxls.builder.JxlsOutput;

/**
 * implementation of jxlsoutput.
 */
public class JxlsOutputStream implements JxlsOutput {
    ByteArrayOutputStream outputStream;

    public JxlsOutputStream() {
        outputStream = new ByteArrayOutputStream();
    }

    public byte[] getByteArray() {
        return outputStream.toByteArray();
    }

    @Override
    public OutputStream getOutputStream() throws IOException {
        return outputStream;
    }

}

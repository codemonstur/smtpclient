package smtpclient;

import javax.mail.MessagingException;
import javax.naming.NamingException;
import java.io.IOException;
import java.nio.charset.Charset;

/**
 * The {@code SmtpCallContent} interface.
 */
public interface SmtpCallContent {

    /**
     * Returns the result of {@code addBodyText}.
     *
     * @param message the message
     * @param charset the charset
     * @return the result
     * @throws MessagingException if the operation fails
     */
    SmtpCallContent addBodyText(String message, Charset charset) throws MessagingException;
    /**
     * Returns the result of {@code addBodyHtml}.
     *
     * @param message the message
     * @param charset the charset
     * @return the result
     * @throws MessagingException if the operation fails
     */
    SmtpCallContent addBodyHtml(String message, Charset charset) throws MessagingException;
    /**
     * Returns the result of {@code addAttachment}.
     *
     * @param name the name
     * @param type the type
     * @param data the data
     * @return the result
     * @throws MessagingException if the operation fails
     */
    SmtpCallContent addAttachment(String name, String type, byte[] data) throws MessagingException;
    /**
     * Performs the {@code send} operation.
     *
     * @throws NamingException if the operation fails
     * @throws IOException if the operation fails
     */
    void send() throws NamingException, IOException;

}

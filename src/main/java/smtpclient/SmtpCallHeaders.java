package smtpclient;

import javax.mail.Address;
import javax.mail.internet.InternetAddress;

/**
 * The {@code SmtpCallHeaders} interface.
 */
public interface SmtpCallHeaders {

    /**
     * Returns the result of {@code ehlo}.
     *
     * @param identity the identity
     * @return the result
     */
    SmtpCallHeaders ehlo(String identity);
    /**
     * Returns the result of {@code mailserver}.
     *
     * @param server the server
     * @return the result
     */
    SmtpCallHeaders mailserver(String server);
    /**
     * Returns the result of {@code sender}.
     *
     * @param sender the sender
     * @return the result
     */
    SmtpCallHeaders sender(Address sender);

    /**
     * The address is assumed to be a syntactically valid RFC822 address.
     
     * @param name the name
     * @param emailAddress the email address
     * @return the result
     */
    SmtpCallHeaders sender(String name, String emailAddress);
    /**
     * Returns the result of {@code recipient}.
     *
     * @param recipient the recipient
     * @return the result
     */
    SmtpCallHeaders recipient(InternetAddress recipient);
    /**
     * The address is assumed to be a syntactically valid RFC822 address.
     
     * @param name the name
     * @param emailAddress the email address
     * @return the result
     */
    SmtpCallHeaders recipient(String name, String emailAddress);
    /**
     * Returns the result of {@code subject}.
     *
     * @param subject the subject
     * @return the result
     */
    SmtpCallHeaders subject(String subject);

    /**
     * Returns the result of {@code useMultipartAlternative}.
     *
     * @return the result
     */
    SmtpCallContent useMultipartAlternative();
    /**
     * Returns the result of {@code useMultipartMixed}.
     *
     * @return the result
     */
    SmtpCallContent useMultipartMixed();

}
